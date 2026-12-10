const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_learner_01";
const BOB_UID = "bob_learner_02";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

function validProfile(uid, ts) {
  return {
    userId: uid,
    learnerName: "Alex",
    totalStars: 0,
    completedSessions: 0,
    caregiverPin: "2468",
    largeButtons: false,
    simpleNavigation: false,
    simplifiedLanguage: true,
    ttsEnabled: true,
    autoRead: false,
    speechRate: 0.9,
    selectedVoice: "",
    pictureSupport: true,
    highContrast: false,
    reducedMotion: false,
    fontScale: 1.0,
    alternativeInput: false,
    unlockedDomains: [
      "alltag",
      "sicherheit",
      "kommunikation",
      "lesen",
      "rechnen",
      "mobilitaet",
      "gesundheit",
      "digital"
    ],
    earnedBadges: [],
    createdAt: ts,
    updatedAt: ts,
  };
}

function validUnitProgress(uid, unitId, ts) {
  return {
    userId: uid,
    unitId: unitId,
    masteredTaskIds: ["u01_t01", "u01_t02"],
    reviewTaskIds: ["u01_t03"],
    practiceCount: 3,
    correctCount: 2,
    starsEarned: 2,
    everydayMissionDone: false,
    simplifiedActive: false,
    createdAt: ts,
    updatedAt: ts,
  };
}

function validGoal(uid, ts) {
  return {
    userId: uid,
    title: "Notruf 112 sicher ueben",
    description: "Die 5 W-Fragen ruhig nennen koennen",
    domainId: "sicherheit",
    targetUnitId: "u06_notruf",
    targetSessions: 3,
    completedSessions: 1,
    achieved: false,
    createdAt: ts,
    updatedAt: ts,
  };
}

function validDevNote(uid, ts) {
  return {
    userId: uid,
    title: "Einkaufen im Supermarkt",
    observation: "Hat die Einkaufsliste selbststaendig genutzt und ruhig bezahlt.",
    domainId: "mobilitaet",
    supportLevel: "MIT_IMPULS",
    strengthHighlight: "Sehr sicher beim Erkennen von 5-Euro-Scheinen.",
    createdAt: ts,
    updatedAt: ts,
  };
}

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated user cannot read or write any collection", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const past = new Date(Date.now() - 5000);

  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).set(validProfile(ALICE_UID, past)));
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("unitProgress").get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("learningGoals").get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("developmentNotes").get());
});

test("UserProfile: owner create, partial update, immutability, shadow field & future timestamp rejection", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 10000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set(validProfile(ALICE_UID, created))
  );
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).get());

  // Partial update of accessibility settings & rewards succeeds
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      highContrast: true,
      largeButtons: true,
      fontScale: 1.3,
      speechRate: 0.75,
      totalStars: 5,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject modifying createdAt
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      createdAt: new Date(Date.now() - 1000),
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject ghost / shadow field
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      isAdmin: true,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject future timestamp
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      learnerName: "Future",
      updatedAt: new Date(Date.now() + 60000),
    })
  );

  // Reject out-of-range fontScale
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      fontScale: 4.5,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject listing /users root collection
  await assertFails(aliceDb.collection("users").get());
});

test("Cross-user isolation: Bob cannot access or modify Alice's profile or subcollections", async () => {
  const past = new Date(Date.now() - 10000);
  await testEnv.withSecurityRulesDisabled(async (ctx) => {
    const db = ctx.firestore();
    await db.collection("users").doc(ALICE_UID).set(validProfile(ALICE_UID, past));
    await db.collection("users").doc(ALICE_UID).collection("unitProgress").doc("u01_tagesplan").set(validUnitProgress(ALICE_UID, "u01_tagesplan", past));
    await db.collection("users").doc(ALICE_UID).collection("learningGoals").doc("goal_1").set(validGoal(ALICE_UID, past));
    await db.collection("users").doc(ALICE_UID).collection("developmentNotes").doc("note_1").set(validDevNote(ALICE_UID, past));
  });

  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).update({ learnerName: "Hacked", updatedAt: new Date(Date.now() - 1000) }));
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("unitProgress").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("unitProgress").doc("u01_tagesplan").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("learningGoals").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("developmentNotes").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("developmentNotes").doc("note_1").delete());
});

test("UnitProgress: owner create, list, partial update, and invalid unitId mismatch rejection", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 10000);

  // Empty list query succeeds
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("unitProgress").get());

  // Valid create
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("unitProgress").doc("u01_tagesplan").set(
      validUnitProgress(ALICE_UID, "u01_tagesplan", created)
    )
  );

  // Valid partial update
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("unitProgress").doc("u01_tagesplan").update({
      masteredTaskIds: ["u01_t01", "u01_t02", "u01_t03"],
      reviewTaskIds: [],
      practiceCount: 4,
      correctCount: 3,
      starsEarned: 3,
      everydayMissionDone: true,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject mismatched unitId vs path
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("unitProgress").doc("u02_kueche_kochen").set(
      validUnitProgress(ALICE_UID, "u01_tagesplan", created)
    )
  );

  // Reject @DocumentId "id" key inside payload
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("unitProgress").doc("u03_waesche_kleidung").set({
      ...validUnitProgress(ALICE_UID, "u03_waesche_kleidung", created),
      id: "u03_waesche_kleidung",
    })
  );
});

test("LearningGoals & DevelopmentNotes: full owner CRUD and schema validation", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 10000);

  // Goals CRUD
  const goalRef = aliceDb.collection("users").doc(ALICE_UID).collection("learningGoals").doc("goal_1");
  await assertSucceeds(goalRef.set(validGoal(ALICE_UID, created)));
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("learningGoals").get());
  await assertSucceeds(goalRef.update({ completedSessions: 3, achieved: true, updatedAt: new Date(Date.now() - 1000) }));
  await assertSucceeds(goalRef.delete());

  // Reject invalid targetSessions
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("learningGoals").doc("goal_bad").set({
      ...validGoal(ALICE_UID, created),
      targetSessions: 0,
    })
  );

  // DevelopmentNotes CRUD
  const noteRef = aliceDb.collection("users").doc(ALICE_UID).collection("developmentNotes").doc("note_1");
  await assertSucceeds(noteRef.set(validDevNote(ALICE_UID, created)));
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("developmentNotes").get());
  await assertSucceeds(noteRef.update({ supportLevel: "SELBSTAENDIG", updatedAt: new Date(Date.now() - 1000) }));
  await assertSucceeds(noteRef.delete());

  // Reject invalid supportLevel enum
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("developmentNotes").doc("note_bad").set({
      ...validDevNote(ALICE_UID, created),
      supportLevel: "INVALID_ENUM",
    })
  );
});

test("CommCards, Routines & SafetyCards: owner CRUD, validation, and cross-user isolation", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const created = new Date(Date.now() - 10000);

  // CommCard CRUD
  const cardRef = aliceDb.collection("users").doc(ALICE_UID).collection("commCards").doc("card_1");
  await assertSucceeds(cardRef.set({
    userId: ALICE_UID,
    label: "Pause bitte",
    spokenText: "Ich brauche bitte kurz eine ruhige Pause.",
    category: "Hilfe",
    iconKey: "chat",
    createdAt: created,
    updatedAt: created,
  }));
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("commCards").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("commCards").get());
  await assertSucceeds(cardRef.delete());

  // Routine CRUD
  const routineRef = aliceDb.collection("users").doc(ALICE_UID).collection("routines").doc("routine_1");
  await assertSucceeds(routineRef.set({
    userId: ALICE_UID,
    title: "Morgen-Routine",
    timeOfDay: "Morgens",
    steps: ["Aufstehen", "Zähne putzen", "Frühstücken"],
    completedCount: 0,
    createdAt: created,
    updatedAt: created,
  }));
  await assertSucceeds(routineRef.update({ completedCount: 1, updatedAt: new Date(Date.now() - 1000) }));
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("routines").doc("routine_1").get());
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("routines").doc("routine_bad").set({
      userId: ALICE_UID,
      title: "Leer",
      timeOfDay: "Morgens",
      steps: [],
      completedCount: 0,
      createdAt: created,
      updatedAt: created,
    })
  );
  await assertSucceeds(routineRef.delete());

  // SafetyCard CRUD
  const safetyRef = aliceDb.collection("users").doc(ALICE_UID).collection("safetyCards").doc("main");
  await assertSucceeds(safetyRef.set({
    userId: ALICE_UID,
    fullName: "Alex Beispiel",
    addressInfo: "Lindenweg 4",
    contactOneName: "Maria Beispiel",
    contactOnePhone: "01511234567",
    contactTwoName: "",
    contactTwoPhone: "",
    medicalNote: "Keine Allergien",
    supportNote: "Bitte ruhig und langsam sprechen.",
    createdAt: created,
    updatedAt: created,
  }));
  await assertSucceeds(safetyRef.update({ supportNote: "Kurze Sätze helfen mir.", updatedAt: new Date(Date.now() - 1000) }));
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("safetyCards").doc("main").get());
});

