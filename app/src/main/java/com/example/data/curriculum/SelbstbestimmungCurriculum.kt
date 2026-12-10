package com.example.data.curriculum

import com.example.R
import com.example.model.EverydayMission
import com.example.model.LearningUnit
import com.example.model.VisualDiagramType

object SelbstbestimmungCurriculum {
    val units: List<LearningUnit> = listOf(
        unit46BriefeAemterKrankenkasse(),
        unit47VertraegeAbosKuendigung(),
        unit48BewerbungPraktikumGespraech(),
        unit49NachbarschaftHausordnung(),
        unit50StaerkenZukunftsziele()
    )

    private fun unit46BriefeAemterKrankenkasse() = LearningUnit(
        id = "u46_briefe_aemter_krankenkasse",
        number = 46,
        domainId = "selbstbestimmung",
        title = "Briefe von Amt & Krankenkasse",
        subtitle = "Offizielle Schreiben sortieren, Fristen erkennen und rechtzeitig Hilfe holen",
        easyExplanation = listOf(
            "Briefe von Ämtern, Krankenkasse, Jobcenter oder Vermieter klingen oft kompliziert. Das liegt nicht an dir — Behördensprache ist schwer.",
            "Schau bei jedem Brief zuerst auf drei Dinge: Wer schreibt? Was will die Stelle von mir? Und bis zu welchem Datum (Frist) muss ich antworten?",
            "Wenn du einen Brief nicht verstehst, lege ihn NICHT einfach weg. Hole dir in Ruhe Hilfe von einer Vertrauensperson, einer Beratungsstelle (z. B. EUTB) oder ruf beim Amt an."
        ),
        ultraSimpleSummary = listOf(
            "Öffne wichtige Briefe zeitnah.",
            "Prüfe immer: Wer schreibt und bis wann (Frist)?",
            "Bei schwierigen Briefen darfst du immer Hilfe holen."
        ),
        keyRules = listOf(
            "Niemals offizielle Briefe ungeöffnet stapeln — Fristen laufen sonst ab.",
            "Wichtige Dokumente geordnet in einem Ordner abheften.",
            "Beratungsstellen wie die EUTB beraten kostenlos und unabhängig."
        ),
        everydaySituation = "Im Briefkasten liegt ein Schreiben deiner Krankenkasse. Du öffnest ihn am selben Tag, markierst das Rücksende-Datum mit einem Textmarker und besprichst ihn am nächsten Tag mit deiner Begleitperson.",
        mission = EverydayMission(
            title = "Mein Briefe-Ordner-Check",
            scenario = "Richte dir einen festen Platz für wichtige Briefe ein.",
            steps = listOf(
                "Bestimme einen Ordner oder eine Ablage für offizielle Post.",
                "Prüfe, ob noch ein offener Brief mit einer Frist daliegt.",
                "Notiere wichtige Termine oder Rücksende-Daten im Kalender."
            )
        ),
        diagramType = VisualDiagramType.CONTRACT_CHECK,
        illustrationRes = R.drawable.img_domain_alltag_sicherheit_1796892597218,
        tasks = listOf(
            TaskBuilder.mc("u46_briefe_aemter_krankenkasse", 1, "Was prüfst du bei einem Brief vom Amt oder der Krankenkasse zuerst?", "Drei wichtige Fragen.", listOf("Wer schreibt, worum es geht und bis wann ich antworten muss", "Welche Farbe der Briefumschlag hat", "Wie schwer das Papier ist"), 0, "Genau! Absender, Anliegen und Frist sind das Wichtigste."),
            TaskBuilder.tf("u46_briefe_aemter_krankenkasse", 2, "Man sollte schwierige Briefe einfach ungeöffnet in eine Schublade legen.", "Fristen laufen trotzdem weiter.", false, "Genau — falsch! Rechtzeitig öffnen schützt vor Problemen."),
            TaskBuilder.mc("u46_briefe_aemter_krankenkasse", 3, "Was bedeutet das Wort „Frist“ in einem Brief?", "Es hat mit Zeit zu tun.", listOf("Das letzte Datum, bis zu dem du antworten oder etwas einreichen musst", "Ein freundlicher Gruß", "Die Telefonnummer"), 0, "Richtig erklärt!"),
            TaskBuilder.scenario("u46_briefe_aemter_krankenkasse", 4, "Du verstehst einen Brief vom Amt nicht. Was ist der beste Weg?", "Niemand muss das allein lösen.", listOf("Den Brief einer Vertrauensperson oder Beratungsstelle zeigen", "Den Brief zerreißen und vergessen", "Wütend nichts tun"), 0, "Sehr klug! Hilfe holen ist eine Stärke."),
            TaskBuilder.tf("u46_briefe_aemter_krankenkasse", 5, "Die EUTB (Ergänzende unabhängige Teilhabeberatung) berät Menschen mit Behinderungen kostenlos.", "Wichtige Anlaufstelle in Deutschland.", true, "Stimmt genau!"),
            TaskBuilder.mc("u46_briefe_aemter_krankenkasse", 6, "Was steht meist ganz oben rechts oder im Betreff eines Amtsbriefes?", "Wichtig bei Rückfragen.", listOf("Das Datum und das Aktenzeichen oder die Kundennummer", "Ein Kochrezept", "Der Wetterbericht"), 0, "Super! Das Aktenzeichen hilft am Telefon sofort weiter."),
            TaskBuilder.seq("u46_briefe_aemter_krankenkasse", 7, "Ordne den guten Umgang mit einem offiziellen Brief:", "Öffnen, prüfen, handeln.", listOf("Brief am selben Tag öffnen", "Absender und Frist prüfen", "Antworten oder Hilfe holen und danach abheften"), "Klasse Ablauf!"),
            TaskBuilder.mc("u46_briefe_aemter_krankenkasse", 8, "Warum sollte man Kopien behalten, wenn man Unterlagen per Post ans Amt schickt?", "Als sicherer Nachweis.", listOf("Falls ein Brief verloren geht, hat man noch alles da", "Zum Basteln", "Weil Kopien verboten sind"), 0, "Sehr umsichtig!"),
            TaskBuilder.tf("u46_briefe_aemter_krankenkasse", 9, "Man darf beim Amt freundlich nachfragen, wenn man ein Schreiben nicht versteht.", "Ämter haben eine Auskunftspflicht.", true, "Richtig! Nachfragen ist dein gutes Recht."),
            TaskBuilder.scenario("u46_briefe_aemter_krankenkasse", 10, "In einem Brief steht: „Bitte reichen Sie die Bescheinigung bis zum 15. Mai ein.“ Wann handelst du?", "Nicht bis zur letzten Sekunde warten.", listOf("Mindestens einige Tage vor dem 15. Mai abschicken oder abgeben", "Erst am 30. Mai", "Gar nicht"), 0, "Genau! So kommt alles pünktlich an."),
            TaskBuilder.mc("u46_briefe_aemter_krankenkasse", 11, "Was gehört in deinen persönlichen Dokumente-Ordner?", "Wichtige Papiere sicher sammeln.", listOf("Verträge, Bescheide, Ausweis-Kopien und wichtige Briefe", "Werbeprospekte vom Supermarkt", "Alte Einkaufszettel"), 0, "Prima Ordnung!"),
            TaskBuilder.tf("u46_briefe_aemter_krankenkasse", 12, "Zu einem wichtigen Termin beim Amt darf man eine Vertrauensperson als Beistand mitnehmen.", "Unterstützung ist erlaubt.", true, "Stimmt! Du musst nicht allein zu schwierigen Terminen."),
            TaskBuilder.mc("u46_briefe_aemter_krankenkasse", 13, "Was bedeutet das Wort „Bescheid“?", "Ein typisches Wort von Behörden.", listOf("Die offizielle schriftliche Entscheidung eines Amtes", "Eine Einladung zum Geburtstag", "Eine Werbung"), 0, "Gut gewusst!"),
            TaskBuilder.scenario("u46_briefe_aemter_krankenkasse", 14, "Du bekommst eine Mahnung, obwohl du die Rechnung schon bezahlt hast. Was tust du?", "Ruhig prüfen.", listOf("Kontoauszug als Beleg prüfen und freundlich bei der Firma anrufen oder schreiben", "Sofort einfach doppelt zahlen ohne zu schauen", "Die Mahnung wegwerfen"), 0, "Sehr besonnen und sicher gehandelt!"),
            TaskBuilder.tf("u46_briefe_aemter_krankenkasse", 15, "Wenn man umzieht, muss man die neue Adresse beim Einwohnermeldeamt, der Bank und der Krankenkasse melden.", "Damit wichtige Post ankommt.", true, "Richtig!"),
            TaskBuilder.mc("u46_briefe_aemter_krankenkasse", 16, "Was ist eine Vollmacht?", "Wichtiges Wort bei Unterstützung.", listOf("Eine schriftliche Erlaubnis, dass eine Vertrauensperson dich bei bestimmten Aufgaben unterstützen darf", "Ein Ticket für den Bus", "Eine Rechnung"), 0, "Genau richtig erklärt!"),
            TaskBuilder.seq("u46_briefe_aemter_krankenkasse", 17, "Ordne die Vorbereitung für ein Telefonat mit dem Amt:", "Alles bereitlegen macht sicher.", listOf("Brief mit Aktenzeichen bereitlegen", "Kurze Frage auf einen Zettel schreiben", "Anrufen und wichtige Infos mitschreiben"), "Super vorbereitet!"),
            TaskBuilder.mc("u46_briefe_aemter_krankenkasse", 18, "Was ist ein „Widerspruch“ bei einem Bescheid?", "Wenn eine Entscheidung nicht stimmt.", listOf("Man teilt dem Amt schriftlich innerhalb der Frist mit, dass man die Entscheidung prüfen lassen möchte", "Ein Werbebrief", "Ein Vertrag"), 0, "Starkes Wissen! Dafür hilft eine Beratungsstelle gern."),
            TaskBuilder.tf("u46_briefe_aemter_krankenkasse", 19, "Originale wie den Personalausweis oder Geburtsurkunde schickt man normalerweise NICHT einfach mit der normalen Post weg.", "Lieber Kopien einreichen.", true, "Richtig! Originale bleiben sicher bei dir."),
            TaskBuilder.scenario("u46_briefe_aemter_krankenkasse", 20, "Du schaffst es nicht rechtzeitig bis zur Frist, ein Dokument zu besorgen. Was machst du?", "Vorher melden!", listOf("Vor Ablauf der Frist beim Amt anrufen und um eine kurze Fristverlängerung bitten", "Nichts sagen und hoffen", "Das Telefon ausschalten"), 0, "Sehr klug! Rechtzeitig melden wird fast immer freundlich akzeptiert."),
            TaskBuilder.mc("u46_briefe_aemter_krankenkasse", 21, "Woran erkennst du Werbung im Briefkasten im Unterschied zu wichtiger Post?", "Absender genau ansehen.", listOf("Werbung hat oft bunte Angebote oder „An alle Haushalte“, Amtsbriefe tragen deinen Namen und ein Amt", "Wichtige Post ist immer rosa", "Man kann es nie unterscheiden"), 0, "Gut erkannt!"),
            TaskBuilder.tf("u46_briefe_aemter_krankenkasse", 22, "Du darfst am Telefon bitten: „Sprechen Sie bitte etwas langsamer, ich möchte mir das aufschreiben.“", "Das ist absolut normal und höflich.", true, "Ja, unbedingt!"),
            TaskBuilder.mc("u46_briefe_aemter_krankenkasse", 23, "Wann ist ein Brief mit „Einschreiben“ sinnvoll?", "Bei sehr wichtigen Schreiben.", listOf("Wenn man sicher beweisen möchte, dass ein wichtiger Brief (z. B. Kündigung) angekommen ist", "Für eine Postkarte aus dem Urlaub", "Für Werbung"), 0, "Richtig! Der Einlieferungsbeleg schützt dich."),
            TaskBuilder.scenario("u46_briefe_aemter_krankenkasse", 24, "Dein Briefkasten ist oft voll. Welche Gewohnheit hilft dir?", "Regelmäßigkeit schafft Ruhe.", listOf("Jeden zweiten Tag kurz in den Briefkasten schauen und Post direkt sortieren", "Nur einmal im Jahr leeren", "Alle Briefe ungeöffnet wegwerfen"), 0, "Klasse Routine für deinen Alltag!")
        )
    )

    private fun unit47VertraegeAbosKuendigung() = LearningUnit(
        id = "u47_vertraege_abos_kuendigung",
        number = 47,
        domainId = "selbstbestimmung",
        title = "Verträge, Abos & Kündigungen",
        subtitle = "Kosten erkennen, niemals unter Druck unterschreiben und Abos sicher beenden",
        easyExplanation = listOf(
            "Ein Vertrag ist eine feste Abmachung — zum Beispiel für ein Handy, das Fitnessstudio, eine Zeitschrift oder Streaming. Meist kostet ein Abo jeden Monat Geld.",
            "Goldene Regel: Unterschreibe niemals etwas unter Zeitdruck — weder an der Haustür, noch auf der Straße oder am Telefon! Du hast immer das Recht zu sagen: „Ich nehme das mit und prüfe es in Ruhe.“",
            "Wenn du ein Abo nicht mehr brauchst, kannst du es kündigen. Achte auf die Kündigungsfrist und bewahre die Kündigungsbestätigung gut auf."
        ),
        ultraSimpleSummary = listOf(
            "Nie unter Druck unterschreiben.",
            "Prüfe immer: Was kostet es jeden Monat?",
            "Bei Kündigung immer eine Bestätigung aufbewahren."
        ),
        keyRules = listOf(
            "„Ich schlafe erst eine Nacht darüber“ schützt vor teuren Fehlern.",
            "Abo-Fallen verstecken sich oft in kostenlosen Probe-Wochen — rechtzeitig kündigen!",
            "Bei Verträgen am Telefon oder an der Haustür gibt es meist ein 14-tägiges Widerrufsrecht."
        ),
        everydaySituation = "In der Fußgängerzone möchte jemand, dass du sofort für ein Zeitschriften-Abo unterschreibst. Du bleibst ruhig und sagst bestimmt: „Nein danke, ich unterschreibe nichts auf der Straße“ und gehst weiter.",
        mission = EverydayMission(
            title = "Meine monatlichen Abos prüfen",
            scenario = "Verschaffe dir einen klaren Überblick über laufende Verträge oder Abos.",
            steps = listOf(
                "Liste auf, welche festen Verträge du hast (z. B. Handy, Musik, Verein).",
                "Prüfe gemeinsam mit einer Vertrauensperson, ob du alle wirklich nutzt.",
                "Merke dir den Satz: „Ich unterschreibe nichts unter Druck.“"
            )
        ),
        diagramType = VisualDiagramType.CONTRACT_CHECK,
        illustrationRes = R.drawable.img_domain_geld_mobilitaet_1796892597784,
        tasks = listOf(
            TaskBuilder.mc("u47_vertraege_abos_kuendigung", 1, "Was ist die wichtigste Regel, bevor du einen Vertrag unterschreibst?", "Zeit nehmen.", listOf("Erst alles in Ruhe lesen, Kosten prüfen und bei Fragen Hilfe holen", "Sofort unterschreiben, wenn jemand lächelt", "Nur den ersten Satz lesen"), 0, "Genau! Nie unter Druck unterschreiben."),
            TaskBuilder.tf("u47_vertraege_abos_kuendigung", 2, "Ein kostenloses Probe-Abo verlängert sich oft automatisch kostenpflichtig, wenn man es nicht rechtzeitig kündigt.", "Kleingedrucktes beachten.", true, "Stimmt! Deswegen direkt eine Erinnerung setzen."),
            TaskBuilder.mc("u47_vertraege_abos_kuendigung", 3, "Jemand an der Haustür drängt dich: „Das Angebot gilt nur in den nächsten 2 Minuten!“ Wie reagierst du?", "Zeitdruck ist ein Warnsignal.", listOf("Freundlich ablehnen: „Nein danke, ich schließe keine Verträge an der Haustür ab.“", "Schnell unterschreiben", "Deine Bankkarte herausgeben"), 0, "Stark und sicher reagiert!"),
            TaskBuilder.scenario("u47_vertraege_abos_kuendigung", 4, "Du möchtest dein Streaming-Abo beenden. Was solltest du nach der Kündigung aufbewahren?", "Ein Beweis schützt dich.", listOf("Die schriftliche Kündigungsbestätigung (E-Mail oder Brief)", "Gar nichts", "Nur dein Passwort"), 0, "Sehr gut! Mit Bestätigung bist du auf der sicheren Seite."),
            TaskBuilder.tf("u47_vertraege_abos_kuendigung", 5, "Auch ein „Ja“ am Telefon oder ein Klick auf „Zahlungspflichtig bestellen“ kann ein verbindlicher Vertrag sein.", "Vorsicht bei unbekannten Werbeanrufen.", true, "Richtig!"),
            TaskBuilder.mc("u47_vertraege_abos_kuendigung", 6, "Was bedeutet „monatliche Grundgebühr“ bei einem Handyvertrag?", "Regelmäßige Kosten.", listOf("Der feste Betrag, den du jeden Monat bezahlen musst", "Ein einmaliges Geschenk", "Die Telefonnummer"), 0, "Genau richtig erkannt!"),
            TaskBuilder.seq("u47_vertraege_abos_kuendigung", 7, "Ordne die Schritte beim Prüfen eines neuen Vertrags:", "Mitnehmen, prüfen, entscheiden.", listOf("Unterlagen mit nach Hause nehmen", "Kosten und Laufzeit mit Vertrauensperson prüfen", "Erst dann in Ruhe entscheiden"), "Perfekte Reihenfolge!"),
            TaskBuilder.mc("u47_vertraege_abos_kuendigung", 8, "Was bedeutet „Mindestlaufzeit: 24 Monate“?", "Wie lange du gebunden bist.", listOf("Du bist 2 Jahre lang an den Vertrag gebunden und musst jeden Monat zahlen", "Der Vertrag endet nach 24 Tagen", "Es ist kostenlos"), 0, "Sehr wichtig zu wissen! 24 Monate sind 2 ganze Jahre."),
            TaskBuilder.tf("u47_vertraege_abos_kuendigung", 9, "Wenn man online etwas bestellt hat, hat man meist ein 14-tägiges Widerrufsrecht.", "Schutz für Verbraucher.", true, "Stimmt! Bei Bedarf schnell Hilfe holen."),
            TaskBuilder.scenario("u47_vertraege_abos_kuendigung", 10, "In einer kostenlosen Handy-App taucht plötzlich ein Button „Jetzt 9,99 € pro Woche starten“ auf. Was machst du?", "Genau hinschauen!", listOf("Auf „Abbrechen“ oder das Schließen-Kreuz tippen und nichts bestätigen", "Schnell draufklicken", "Das Handy wegwerfen"), 0, "Super aufgepasst! 9,99 € pro Woche wären über 40 € im Monat."),
            TaskBuilder.mc("u47_vertraege_abos_kuendigung", 11, "Wo findest du heraus, welche Abos jeden Monat von deinem Konto abgebucht werden?", "Regelmäßiger Konto-Check.", listOf("Auf deinen Kontoauszügen oder in der Banking-App", "Im Wetterbericht", "Im Kochbuch"), 0, "Genau! Ein monatlicher Blick schützt vor Überraschungen."),
            TaskBuilder.tf("u47_vertraege_abos_kuendigung", 12, "Du hast immer das Recht, einen unbekannten Werbeanruf freundlich zu beenden und aufzulegen.", "Niemand muss Werbeanrufe aushalten.", true, "Richtig! „Kein Interesse, auf Wiederhören“ reicht völlig."),
            TaskBuilder.mc("u47_vertraege_abos_kuendigung", 13, "Was gehört in eine schriftliche Kündigung?", "Klar und eindeutig.", listOf("Dein Name, deine Kundennummer, der Satz „Hiermit kündige ich zum nächstmöglichen Termin“ und deine Unterschrift", "Nur das Wort „Tschüss“", "Deine Geheimzahl"), 0, "Top! So ist jede Kündigung wirksam."),
            TaskBuilder.scenario("u47_vertraege_abos_kuendigung", 14, "Du hast aus Versehen doch etwas an der Haustür unterschrieben und bereust es am nächsten Tag. Was tust du?", "Schnell handeln — Widerrufsrecht!", listOf("Sofort einer Vertrauensperson oder der Verbraucherzentrale zeigen, um den Vertrag zu widerrufen", "Dich schämen und 2 Jahre lang still bezahlen", "Den Zettel verstecken"), 0, "Sehr gut! Schnell Hilfe holen rettet fast immer."),
            TaskBuilder.tf("u47_vertraege_abos_kuendigung", 15, "Die Verbraucherzentrale hilft Menschen bei Problemen mit Verträgen und Abos.", "Gute Schutz-Anlaufstelle.", true, "Richtig!"),
            TaskBuilder.mc("u47_vertraege_abos_kuendigung", 16, "Was ist eine „Prepaid-Karte“ beim Handy?", "Volle Kostenkontrolle.", listOf("Du lädst vorher Guthaben auf und gibst nie mehr aus, als drauf ist", "Eine unendliche Rechnung", "Ein Festnetztelefon"), 0, "Genau! Prepaid schützt super vor hohen Kosten."),
            TaskBuilder.seq("u47_vertraege_abos_kuendigung", 17, "Ordne die Schritte einer sicheren Kündigung:", "Prüfen, abschicken, aufbewahren.", listOf("Kündigungsfrist und Kundennummer nachschauen", "Kündigung schriftlich oder über den Kündigungs-Button absenden", "Bestätigung speichern oder abheften"), "Klasse geordnet!"),
            TaskBuilder.mc("u47_vertraege_abos_kuendigung", 18, "Warum sollte man seine IBAN (Kontonummer) nicht an fremde Anrufer geben?", "Schutz deines Geldes.", listOf("Damit niemand ohne dein echtes Einverständnis Geld abbuchen kann", "Weil die IBAN geheimnisvoll klingt", "Weil Banken keine Nummern mögen"), 0, "Sehr sicher gedacht!"),
            TaskBuilder.tf("u47_vertraege_abos_kuendigung", 19, "Wenn man ein Paket online zurückschickt, bewahrt man den Einlieferungsbeleg der Post auf.", "Beweis für die Rücksendung.", true, "Stimmt genau!"),
            TaskBuilder.scenario("u47_vertraege_abos_kuendigung", 20, "Ein Verkäufer sagt: „Es ist fast kostenlos, nur 1 Euro heute!“ Was solltest du prüfen?", "Was kommt ab Monat 2?", listOf("Was der Vertrag ab dem zweiten Monat kostet und wie lange er läuft", "Gar nichts, 1 Euro ist super", "Welche Farbe der Stift hat"), 0, "Super durchschaut! Oft steigen die Kosten danach stark an."),
            TaskBuilder.mc("u47_vertraege_abos_kuendigung", 21, "Was bedeutet „Ratenzahlung“ beim Kauf eines Fernsehers?", "Schrittweise bezahlen.", listOf("Man zahlt jeden Monat einen Teilbetrag — oft mit zusätzlichen Zinsen", "Man bekommt ihn geschenkt", "Man tauscht ihn gegen Brot"), 0, "Richtig! Vorher genau rechnen, ob man es sich leisten kann."),
            TaskBuilder.tf("u47_vertraege_abos_kuendigung", 22, "Bei Websites von großen Anbietern gibt es in Deutschland einen Pflicht-Button zum Kündigen („Verträge hier kündigen“).", "Macht Kündigen leichter.", true, "Stimmt!"),
            TaskBuilder.mc("u47_vertraege_abos_kuendigung", 23, "Woran erkennst du ein seriöses Angebot?", "Offenheit und Ruhe.", listOf("Alle Preise sind klar sichtbar und du bekommst genug Zeit zum Überlegen", "Du wirst unter Druck gesetzt", "Die Preise sind versteckt"), 0, "Genau!"),
            TaskBuilder.scenario("u47_vertraege_abos_kuendigung", 24, "Ein Freund bittet dich, einen Handyvertrag auf deinen Namen für ihn abzuschließen. Was machst du?", "Du würdest rechtlich für alle Schulden haften!", listOf("Freundlich aber klar Nein sagen — Verträge schließt jeder nur für sich selbst ab", "Sofort unterschreiben", "Ihm deinen Ausweis geben"), 0, "Sehr stark und schützend entschieden!")
        )
    )

    private fun unit48BewerbungPraktikumGespraech() = LearningUnit(
        id = "u48_bewerbung_praktikum_gespraech",
        number = 48,
        domainId = "selbstbestimmung",
        title = "Bewerbung, Praktikum & Gespräch",
        subtitle = "Stärken zeigen, ein Praktikum vorbereiten und ein Gespräch souverän meistern",
        easyExplanation = listOf(
            "Ein Praktikum ist eine wunderbare Möglichkeit, einen Arbeitsplatz in Ruhe kennenzulernen — egal ob im Büro, im Gartenbau, in der Küche, im Verkauf, in der Pflege oder in einer Werkstatt.",
            "In einer Bewerbung erzählst du kurz, wer du bist, was du gut kannst und warum dich die Stelle interessiert. Niemand muss alles schon können — Interesse und Zuverlässigkeit zählen sehr!",
            "Beim Kennenlern-Gespräch helfen drei Dinge: Pünktlich kommen, saubere Alltagskleidung tragen und vorher zwei eigene Stärken sowie eine Frage an den Betrieb überlegen."
        ),
        ultraSimpleSummary = listOf(
            "Ein Praktikum hilft dir, Berufe auszuprobieren.",
            "Überlege vorher: Was kann ich gut? Was möchte ich lernen?",
            "Pünktlich sein und freundlich grüßen macht einen tollen Eindruck."
        ),
        keyRules = listOf(
            "Vor dem Gespräch den Weg zum Betrieb einmal prüfen.",
            "Ehrlich sagen, wobei man Unterstützung braucht — das schafft Vertrauen.",
            "Nervös sein ist völlig normal! Kurz durchatmen hilft."
        ),
        everydaySituation = "Du hast morgen ein Kennenlern-Gespräch für ein Praktikum in einer Gärtnerei. Heute Abend legst du deine Kleidung bereit, prüfst die Busverbindung und überlegst dir zwei Dinge, die dir an der Arbeit mit Pflanzen gefallen.",
        mission = EverydayMission(
            title = "Mein kleines Stärken-Profil",
            scenario = "Sammle deine wichtigsten Stärken für Schule, Praktikum oder Arbeit.",
            steps = listOf(
                "Nenne zwei Dinge, die du besonders zuverlässig oder gern machst.",
                "Überlege einen Arbeitsbereich, der dich neugierig macht.",
                "Übe einmal laut eine freundliche Begrüßung: „Guten Tag, mein Name ist …“"
            )
        ),
        diagramType = VisualDiagramType.COMMUNICATION_STEPS,
        illustrationRes = R.drawable.img_hero_welcome_1796892595418,
        tasks = listOf(
            TaskBuilder.mc("u48_bewerbung_praktikum_gespraech", 1, "Wofür ist ein Praktikum besonders hilfreich?", "Ausprobieren und kennenlernen.", listOf("Um einen Beruf und ein Team in Ruhe kennenzulernen", "Um nie wieder arbeiten zu müssen", "Um Geld zu verlieren"), 0, "Genau! Ein Praktikum zeigt dir, was zu dir passt."),
            TaskBuilder.tf("u48_bewerbung_praktikum_gespraech", 2, "Es ist ganz normal, vor einem Vorstellungsgespräch etwas aufgeregt zu sein.", "Das geht fast jedem Menschen so.", true, "Stimmt! Aufregung zeigt nur, dass es dir wichtig ist."),
            TaskBuilder.mc("u48_bewerbung_praktikum_gespraech", 3, "Was macht beim Kennenlern-Gespräch direkt einen guten ersten Eindruck?", "Einfach und wirksam.", listOf("Pünktlich ankommen, freundlich grüßen und gepflegte Kleidung tragen", "20 Minuten zu spät kommen", "Während des Gesprächs am Handy spielen"), 0, "Sehr gut!"),
            TaskBuilder.scenario("u48_bewerbung_praktikum_gespraech", 4, "Dein Bus hat Verspätung und du kommst 10 Minuten später zum Gespräch. Was tust du?", "Zuverlässigkeit zeigen.", listOf("Sofort dort anrufen, Bescheid sagen und dich entschuldigen", "Einfach nicht hingehen", "Gar nichts sagen"), 0, "Vorbildlich! Anrufen zeigt Verlässlichkeit."),
            TaskBuilder.tf("u48_bewerbung_praktikum_gespraech", 5, "In einem Bewerbungsgespräch darf man auch eigene Fragen zum Arbeitsplatz stellen.", "Das zeigt echtes Interesse.", true, "Richtig!"),
            TaskBuilder.mc("u48_bewerbung_praktikum_gespraech", 6, "Was gehört in einen kurzen Lebenslauf?", "Überblick über dich.", listOf("Name, Kontaktdaten, Schule/Ausbildung, bisherige Erfahrungen und Stärken", "Deine Bank-PIN", "Was du gestern gegessen hast"), 0, "Genau richtig!"),
            TaskBuilder.seq("u48_bewerbung_praktikum_gespraech", 7, "Ordne die Vorbereitung auf ein Gespräch:", "Vorbereiten, ankommen, sprechen.", listOf("Weg, Uhrzeit und Kleidung am Vortag prüfen", "10 Minuten früher ankommen und freundlich anmelden", "Ruhig zuhören, über eigene Stärken sprechen und Fragen stellen"), "Klasse geordnet!"),
            TaskBuilder.mc("u48_bewerbung_praktikum_gespraech", 8, "Welche Frage ist im Gespräch besonders sinnvoll?", "Interesse am Alltag vor Ort.", listOf("„Wie sieht ein typischer Tag hier aus und wer ist meine Ansprechperson?“", "„Wann darf ich nach Hause gehen?“", "„Muss ich hier wirklich etwas tun?“"), 0, "Super Frage! Chefs freuen sich über echtes Interesse."),
            TaskBuilder.tf("u48_bewerbung_praktikum_gespraech", 9, "Integrationsfachdienste (IFD) oder Jobcoaches können Menschen mit Behinderungen bei der Arbeitssuche unterstützen.", "Wichtige Hilfe auf dem Arbeitsmarkt.", true, "Richtig! Niemand muss allein suchen."),
            TaskBuilder.scenario("u48_bewerbung_praktikum_gespraech", 10, "Im Gespräch verstehst du eine Frage nicht sofort. Wie reagierst du souverän?", "Ruhig nachfragen.", listOf("„Könnten Sie die Frage bitte noch einmal anders formulieren?“", "Stumm auf den Boden starren und weglaufen", "Irgendetwas erfinden"), 0, "Sehr professionell und klar!"),
            TaskBuilder.mc("u48_bewerbung_praktikum_gespraech", 11, "Was ist eine echte Stärke, die viele Betriebe schätzen?", "Charakter zählt genauso wie Fachwissen.", listOf("Pünktlichkeit, Freundlichkeit, Sorgfalt und Lernbereitschaft", "Nie fragen, wenn man etwas nicht weiß", "Immer laut streiten"), 0, "Ganz genau!"),
            TaskBuilder.tf("u48_bewerbung_praktikum_gespraech", 12, "Im Praktikum darfst du immer nachfragen, wenn eine Aufgabe noch neu für dich ist.", "Dafür ist ein Praktikum da.", true, "Stimmt!"),
            TaskBuilder.mc("u48_bewerbung_praktikum_gespraech", 13, "Was machst du mit deinem Handy während eines Bewerbungsgesprächs?", "Volle Aufmerksamkeit.", listOf("Ganz ausschalten oder auf lautlos in der Tasche lassen", "Auf den Tisch legen und Nachrichten tippen", "Musik anmachen"), 0, "Richtig!"),
            TaskBuilder.scenario("u48_bewerbung_praktikum_gespraech", 14, "Du hast eine Absage nach einer Bewerbung bekommen und bist traurig. Was hilft dir?", "Absagen gehören dazu.", listOf("Kurz durchatmen, mit jemandem reden und weiter nach der passenden Stelle schauen", "Glauben, dass du nichts kannst", "Nie wieder etwas probieren"), 0, "Stark! Eine Absage heißt nur, dass diese eine Stelle nicht gepasst hat — nicht, dass du nicht wertvoll bist."),
            TaskBuilder.tf("u48_bewerbung_praktikum_gespraech", 15, "Man darf vor dem Gespräch mit einer Vertrauensperson eine kleine Übungsrunde spielen.", "Üben nimmt Nervosität.", true, "Super Idee!"),
            TaskBuilder.mc("u48_bewerbung_praktikum_gespraech", 16, "Welche Kleidung passt zu einem Gespräch in einer Werkstatt oder Gärtnerei?", "Sauber und passend zum Beruf.", listOf("Saubere, ordentliche Alltagskleidung und feste Schuhe", "Badehose", "Schlafanzug"), 0, "Passt perfekt!"),
            TaskBuilder.seq("u48_bewerbung_praktikum_gespraech", 17, "Ordne die ersten Tage im Praktikum:", "Ankommen, lernen, Feedback.", listOf("Team kennenlernen und Arbeitsplatz zeigen lassen", "Aufgaben Schritt für Schritt üben und Fragen stellen", "Am Ende um kurze Rückmeldung bitten"), "Super Ablauf!"),
            TaskBuilder.mc("u48_bewerbung_praktikum_gespraech", 18, "Wofür sind ein Notizblock und ein Stift beim Praktikum nützlich?", "Gedächtnisstütze.", listOf("Um wichtige Abläufe, Namen und Arbeitszeiten aufzuschreiben", "Zum Wegwerfen", "Nur für Lehrer"), 0, "Sehr praktisch — das macht einen engagierten Eindruck!"),
            TaskBuilder.tf("u48_bewerbung_praktikum_gespraech", 19, "Nach dem Praktikum darfst du um eine kurze Praktikumsbescheinigung bitten.", "Hilft bei späteren Bewerbungen.", true, "Richtig!"),
            TaskBuilder.scenario("u48_bewerbung_praktikum_gespraech", 20, "Am Arbeitsplatz brauchst du eine klare schriftliche Checkliste, damit du die Schritte sicher schaffst. Was tust du?", "Bedarf offen ansprechen.", listOf("Freundlich fragen: „Darf ich mir die Schritte als Checkliste aufschreiben? Dann arbeite ich sehr sicher.“", "Nichts sagen und ständig unsicher sein", "Einfach kündigen"), 0, "Wunderbar gelöst! Klarheit hilft dir und dem Betrieb."),
            TaskBuilder.mc("u48_bewerbung_praktikum_gespraech", 21, "Was machst du am ersten Praktikumstag, wenn du mit einer Aufgabe fertig bist?", "Mitdenken zeigen.", listOf("Kurz Bescheid sagen und fragen, was du als Nächstes helfen kannst", "Einfach heimlich nach Hause gehen", "Auf dem Boden schlafen"), 0, "Prima! Das kommt immer gut an."),
            TaskBuilder.tf("u48_bewerbung_praktikum_gespraech", 22, "Zuverlässig abmelden, wenn man krank ist, gehört auch im Praktikum dazu.", "Morgens vor Arbeitsbeginn anrufen.", true, "Stimmt genau!"),
            TaskBuilder.mc("u48_bewerbung_praktikum_gespraech", 23, "Wer kann dir beim Schreiben einer Bewerbung helfen?", "Unterstützung nutzen.", listOf("Vertrauenspersonen, Schule, Arbeitsagentur oder Integrationsfachdienst", "Niemand auf der Welt", "Fremde auf der Straße"), 0, "Genau!"),
            TaskBuilder.scenario("u48_bewerbung_praktikum_gespraech", 24, "Am Ende des Gesprächs bedankst du dich. Was sagst du?", "Freundlicher Abschluss.", listOf("„Vielen Dank für Ihre Zeit und das freundliche Gespräch! Auf Wiedersehen.“", "Ohne Wort rauslaufen", "„Endlich vorbei!“"), 0, "Ein toller, respektvoller Abschluss!")
        )
    )

    private fun unit49NachbarschaftHausordnung() = LearningUnit(
        id = "u49_nachbarschaft_hausordnung",
        number = 49,
        domainId = "selbstbestimmung",
        title = "Wohnen, Nachbarschaft & Hausordnung",
        subtitle = "Gut im Mehrfamilienhaus zusammenleben, Ruhezeiten, Müll und Lüften",
        easyExplanation = listOf(
            "In einem Haus mit mehreren Wohnungen leben viele Menschen zusammen. Eine Hausordnung hilft, dass sich alle wohlfühlen.",
            "Wichtige Regeln sind: Nachtruhe ab 22 Uhr (Musik und Fernseher leise stellen), Treppenhaus als Fluchtweg freihalten, Müll richtig trennen und regelmäßig Stoßlüften gegen Schimmel.",
            "Ein freundliches „Hallo“ im Flur macht das Zusammenleben leichter. Und bei Problemen — wie einem tropfenden Wasserhahn — informiert man ruhig die Hausverwaltung oder den Vermieter."
        ),
        ultraSimpleSummary = listOf(
            "Ab 22 Uhr ist Nachtruhe — Musik und TV leise stellen.",
            "Treppenhaus immer freihalten (Fluchtweg!).",
            "Jeden Tag kurz Stoßlüften schützt die Wohnung."
        ),
        keyRules = listOf(
            "Nachtruhe: Zwischen 22:00 und 06:00 Uhr Rücksicht auf Nachbarn nehmen.",
            "Stoßlüften: Fenster 5–10 Minuten weit öffnen, Heizung dabei kurz runterdrehen.",
            "Mängel in der Wohnung (z. B. Wasserfleck, defekte Heizung) zeitnah dem Vermieter melden."
        ),
        everydaySituation = "Du hörst abends um 22:15 Uhr noch gern deine Lieblingsmusik. Damit deine Nachbarn gut schlafen können, setzt du einfach Kopfhörer auf.",
        mission = EverydayMission(
            title = "Mein Wohnungs-Wohlfühl-Check",
            scenario = "Prüfe heute die wichtigsten Regeln für angenehmes Wohnen.",
            steps = listOf(
                "Lüfte heute einmal für 5 Minuten mit weit geöffnetem Fenster.",
                "Prüfe, ob Flur und Eingangstür frei von Stolperfallen sind.",
                "Überlege, wie du abends ab 22 Uhr leise Musik oder Videos genießt."
            )
        ),
        diagramType = VisualDiagramType.FIRE_AND_HOME_SAFETY,
        illustrationRes = R.drawable.img_domain_alltag_sicherheit_1796892597218,
        tasks = listOf(
            TaskBuilder.mc("u49_nachbarschaft_hausordnung", 1, "Ab welcher Uhrzeit gilt in Deutschland meistens die Nachtruhe?", "Abends Rücksicht nehmen.", listOf("Ab 22:00 Uhr bis 06:00 Uhr morgens", "Ab 14:00 Uhr", "Es gibt keine Ruhezeiten"), 0, "Genau! Ab 22 Uhr heißt es Zimmerlautstärke."),
            TaskBuilder.tf("u49_nachbarschaft_hausordnung", 2, "Im Treppenhaus sollte man keine großen Kisten oder Fahrräder vor den Ausgang stellen.", "Das Treppenhaus ist der Fluchtweg bei Feuer.", true, "Richtig! Freie Wege retten Leben."),
            TaskBuilder.mc("u49_nachbarschaft_hausordnung", 3, "Wie lüftet man eine Wohnung im Winter am besten gegen Schimmel?", "Kurz und kräftig.", listOf("5 bis 10 Minuten Fenster weit öffnen (Stoßlüften) und Heizung kurz runterdrehen", "Das Fenster den ganzen Tag nur kippen bei voller Heizung", "Nie lüften"), 0, "Super! Stoßlüften tauscht die feuchte Luft schnell aus."),
            TaskBuilder.scenario("u49_nachbarschaft_hausordnung", 4, "Es ist 22:30 Uhr und du willst noch laut Musik hören. Was ist rücksichtsvoll?", "Lösung für alle.", listOf("Kopfhörer nutzen oder die Lautstärke deutlich leiser stellen", "Die Boxen noch lauter drehen", "Gegen die Wand klopfen"), 0, "Prima! Mit Kopfhörern hast du super Klang und Ruhe im Haus."),
            TaskBuilder.tf("u49_nachbarschaft_hausordnung", 5, "Wenn in der Wohnung ein Wasserrohr tropft oder Schimmel entsteht, informiert man zeitnah den Vermieter.", "Kleine Schäden sonst werden teuer.", true, "Stimmt genau!"),
            TaskBuilder.mc("u49_nachbarschaft_hausordnung", 6, "Was gehört in den Papiermüll (blaue Tonne)?", "Saubere Trennung.", listOf("Zeitungen, Kartons und Briefumschläge ohne Plastik", "Bananenschalen", "Altglas"), 0, "Richtig sortiert!"),
            TaskBuilder.seq("u49_nachbarschaft_hausordnung", 7, "Ordne richtiges Stoßlüften im Winter:", "Heizung runter, öffnen, schließen.", listOf("Heizung kurz herunterdrehen", "Fenster 5 bis 10 Minuten ganz öffnen", "Fenster wieder schließen und Heizung normal einstellen"), "Perfekte Reihenfolge!"),
            TaskBuilder.mc("u49_nachbarschaft_hausordnung", 8, "Wofür gibt es die Hausordnung in einem Mehrfamilienhaus?", "Gutes Miteinander.", listOf("Sie erklärt gemeinsame Regeln für Ruhe, Sauberkeit und Sicherheit", "Sie verbietet Besuch für immer", "Sie ist nur Dekoration"), 0, "Genau!"),
            TaskBuilder.tf("u49_nachbarschaft_hausordnung", 9, "Am Sonntag sollte man auf lautes Bohren, Hämmern oder Staubsaugen verzichten.", "Sonntag ist Ruhetag.", true, "Richtig!"),
            TaskBuilder.scenario("u49_nachbarschaft_hausordnung", 10, "Der Nachbar über dir hört um Mitternacht sehr laute Musik. Wie reagierst du zuerst?", "Freundlich klären.", listOf("Ruhig klingeln oder am nächsten Tag freundlich ansprechen", "Gegen die Decke schlagen und schreien", "Sofort die Tür eintreten"), 0, "Sehr besonnen! Ein ruhiges Gespräch löst fast alles."),
            TaskBuilder.mc("u49_nachbarschaft_hausordnung", 11, "Wo entsorgst du leere Glasflaschen?", "Nicht in den normalen Hausmüll.", listOf("In den Altglas-Container (nach Farben getrennt) oder als Pfand im Supermarkt", "In die Papiertonne", "Auf den Gehweg"), 0, "Super! Und tagsüber einwerfen, damit es nachts leise bleibt."),
            TaskBuilder.tf("u49_nachbarschaft_hausordnung", 12, "Die Haustür sollte nachts sicher ins Schloss fallen, aber niemals von innen abgeschlossen sein, wenn kein Panikschloss da ist.", "Man muss im Notfall schnell rauskommen.", true, "Wichtiges Sicherheitswissen!"),
            TaskBuilder.mc("u49_nachbarschaft_hausordnung", 13, "Was machst du, wenn du versehentlich deinen Wohnungsschlüssel verloren hast?", "Sicherheit geht vor.", listOf("Schnell deiner Vertrauensperson und dem Vermieter Bescheid sagen", "Niemandem etwas sagen", "Die Wohnungstür offen lassen"), 0, "Sehr verantwortungsvoll!"),
            TaskBuilder.scenario("u49_nachbarschaft_hausordnung", 14, "Ein Paketbote klingelt für eine Nachbarin, die nicht zu Hause ist. Was kannst du tun?", "Freundliche Nachbarschaft.", listOf("Du darfst es annehmen, wenn du magst — oder freundlich Nein sagen, wenn du gleich weg musst", "Das Paket selbst behalten", "Es einfach vor die Straße werfen"), 0, "Genau! Helfen ist schön, aber du darfst auch Nein sagen."),
            TaskBuilder.tf("u49_nachbarschaft_hausordnung", 15, "Nach dem Duschen sollte man das Badezimmer gut lüften, damit die Feuchtigkeit abzieht.", "Schützt vor Schimmel.", true, "Stimmt genau!"),
            TaskBuilder.mc("u49_nachbarschaft_hausordnung", 16, "Was gehört in den Gelben Sack / die Gelbe Tonne?", "Verpackungen.", listOf("Leere Verpackungen aus Kunststoff, Metall oder Verbundstoff (z. B. Joghurtbecher)", "Alte Schuhe", "Essensreste"), 0, "Prima gewusst!"),
            TaskBuilder.seq("u49_nachbarschaft_hausordnung", 17, "Ordne die Schritte, wenn die Heizung im Winter kalt bleibt:", "Prüfen, melden, lösen.", listOf("Prüfen, ob das Thermostat aufgedreht ist", "Vermieter oder Hausverwaltung anrufen oder schreiben", "Termin für den Handwerker notieren"), "Sehr gut strukturiert!"),
            TaskBuilder.mc("u49_nachbarschaft_hausordnung", 18, "Warum ist ein höfliches „Guten Tag“ im Hausflur so wertvoll?", "Gutes Klima im Haus.", listOf("Es schafft Vertrauen und ein freundliches Miteinander", "Es ist gesetzlich strafbar, nicht zu singen", "Es spart Strom"), 0, "Genau! Freundlichkeit öffnet Türen."),
            TaskBuilder.tf("u49_nachbarschaft_hausordnung", 19, "Batterien und alte Elektrogeräte gehören niemals in den normalen Restmüll.", "Sondermüll wird kostenlos im Laden oder Wertstoffhof abgegeben.", true, "Richtig! Das schützt Umwelt und verhindert Brände."),
            TaskBuilder.scenario("u49_nachbarschaft_hausordnung", 20, "Du möchtest deinen Geburtstag mit ein paar Freunden feiern. Was ist eine nette Geste?", "Nachbarn freuen sich über Infos.", listOf("Vorher kurz Bescheid sagen oder einen freundlichen Zettel in den Flur hängen und ab 22 Uhr leiser sein", "Niemandem etwas sagen und bis 4 Uhr morgens brüllen", "Alle Nachbarn ausschließen"), 0, "Sehr rücksichtsvoll!"),
            TaskBuilder.mc("u49_nachbarschaft_hausordnung", 21, "Wofür sind Rauchmelder an der Zimmerdecke da?", "Lebensretter in der Wohnung.", listOf("Sie warnen sofort mit einem lauten Ton bei Rauch oder Feuer", "Sie machen Musik", "Sie messen die Uhrzeit"), 0, "Genau! Niemals abmontieren oder überkleben."),
            TaskBuilder.tf("u49_nachbarschaft_hausordnung", 22, "Jeder Mensch darf in seiner Wohnung selbst entscheiden, wen er einlädt.", "Deine Wohnung ist dein geschützter Raum.", true, "Stimmt!"),
            TaskBuilder.mc("u49_nachbarschaft_hausordnung", 23, "Wie schützt du dich vor hohen Strom- und Heizkosten?", "Einfache Spar-Gewohnheiten.", listOf("Licht ausschalten, wenn du den Raum verlässt, und Türen zu kühlen Räumen schließen", "Heizung bei offenem Fenster auf Stufe 5 lassen", "Alle Geräte Tag und Nacht laufen lassen"), 0, "Super Spar-Tipp!"),
            TaskBuilder.scenario("u49_nachbarschaft_hausordnung", 24, "Im Briefkasten liegt ein Zettel: „Morgen kommt der Schornsteinfeger zwischen 9 und 11 Uhr.“ Was machst du?", "Termin ernst nehmen.", listOf("Den Termin im Kalender notieren und sicherstellen, dass jemand öffnen kann", "Den Zettel wegwerfen", "Genau dann verreisen ohne Bescheid zu sagen"), 0, "Prima mitgedacht!")
        )
    )

    private fun unit50StaerkenZukunftsziele() = LearningUnit(
        id = "u50_staerken_zukunftsziele",
        number = 50,
        domainId = "selbstbestimmung",
        title = "Eigene Stärken & Zukunftsziele",
        subtitle = "Selbstvertrauen aufbauen, Wünsche formulieren und Schritt für Schritt wachsen",
        easyExplanation = listOf(
            "Jeder Mensch hat besondere Stärken — zum Beispiel Hilfsbereitschaft, Geduld, Humor, Ordnungssinn, Kreativität, Genauigkeit oder Mut.",
            "Ein großes Ziel wirkt am Anfang manchmal riesig. Wenn du es in kleine, machbare Schritte teilst, wird jeder Weg schaffbar.",
            "Du darfst stolz auf alles sein, was du schon gelernt hast. Rückschläge gehören zum Leben dazu — sie bedeuten niemals, dass du nicht weiterkommst."
        ),
        ultraSimpleSummary = listOf(
            "Du hast eigene Stärken — sei stolz darauf.",
            "Teile große Ziele in kleine Schritte.",
            "Jeder kleine Fortschritt zählt!"
        ),
        keyRules = listOf(
            "Vergleiche dich mit deinem eigenen Weg — nicht mit anderen.",
            "Große Wünsche in 3 kleine, klare nächste Schritte aufteilen.",
            "Erfolge feiern — auch die kleinen Alltagserfolge!"
        ),
        everydaySituation = "Du möchtest bald allein mit dem Zug deine Familie besuchen. Du teilst dein Ziel in drei Schritte: erst die Strecke auf dem Plan anschauen, dann einmal mit Begleitung fahren, und beim dritten Mal allein fahren.",
        mission = EverydayMission(
            title = "Mein nächstes persönliches Ziel",
            scenario = "Wähle ein Ziel, das dir wirklich wichtig ist, und plane den allerersten kleinen Schritt.",
            steps = listOf(
                "Nenne eine Sache, auf die du heute schon stolz bist.",
                "Formuliere ein Ziel, das du in den nächsten Wochen üben möchtest.",
                "Trage dein Ziel gern direkt im LernWeg-Lernzielbereich ein."
            )
        ),
        diagramType = VisualDiagramType.DAILY_TIMELINE,
        illustrationRes = R.drawable.img_hero_welcome_1796892595418,
        tasks = listOf(
            TaskBuilder.mc("u50_staerken_zukunftsziele", 1, "Wie schafft man ein großes Ziel am leichtesten?", "Schritt für Schritt.", listOf("Indem man es in kleine, gut machbare Schritte aufteilt", "Indem man alles in einer einzigen Stunde erzwingt", "Indem man nie anfängt"), 0, "Genau! Kleine Schritte führen sicher ans Ziel."),
            TaskBuilder.tf("u50_staerken_zukunftsziele", 2, "Jeder Mensch hat wertvolle Stärken — auch wenn manche Dinge schwerer fallen.", "Niemand kann alles, jeder kann vieles.", true, "Absolut richtig!"),
            TaskBuilder.mc("u50_staerken_zukunftsziele", 3, "Was hilft, wenn etwas beim ersten Versuch nicht klappt?", "Freundlich mit sich selbst bleiben.", listOf("Durchatmen, schauen was man gelernt hat und es noch einmal probieren", "Sich selbst beschimpfen", "Sofort alles hinwerfen"), 0, "Wunderbare Haltung! Fehler sind Helfer beim Lernen."),
            TaskBuilder.scenario("u50_staerken_zukunftsziele", 4, "Du hast heute zum ersten Mal ganz allein ein neues Gericht gekocht. Wie gehst du damit um?", "Erfolge würdigen.", listOf("Stolz auf dich sein und dich über deinen Fortschritt freuen", "Sagen, das war doch nichts", "Es sofort vergessen"), 0, "Ganz genau! Feiere deine Erfolge."),
            TaskBuilder.tf("u50_staerken_zukunftsziele", 5, "Sich Hilfe zu holen bedeutet nicht, schwach zu sein — sondern klug für sich zu sorgen.", "Selbstbestimmung mit Unterstützung.", true, "Stimmt zu 100 Prozent!"),
            TaskBuilder.mc("u50_staerken_zukunftsziele", 6, "Womit solltest du deine Lernfortschritte am besten vergleichen?", "Dein eigenes Tempo zählt.", listOf("Mit dir selbst von vor ein paar Monaten", "Immer mit den Schnellsten auf der Welt", "Mit niemandem, Lernen lohnt sich nie"), 0, "Sehr weise! Dein eigener Weg zählt."),
            TaskBuilder.seq("u50_staerken_zukunftsziele", 7, "Ordne die Schritte zum Erreichen eines Ziels:", "Wunsch, erster Schritt, feiern.", listOf("Eigenen Wunsch klar benennen", "Den ersten kleinen Schritt üben", "Fortschritt bemerken und stolz sein"), "Klasse Reihenfolge!"),
            TaskBuilder.mc("u50_staerken_zukunftsziele", 8, "Was ist ein Beispiel für ein klares, realistisches Ziel?", "Konkret und greifbar.", listOf("„Diese Woche übe ich zweimal das Bezahlen mit 10 Euro.“", "„Ich lerne bis morgen alle Sprachen der Welt.“", "„Ich darf nie wieder Fehler machen.“"), 0, "Perfekt! Ein konkretes Ziel macht Erfolge sichtbar."),
            TaskBuilder.tf("u50_staerken_zukunftsziele", 9, "Man darf seine Wünsche und Ziele im Laufe des Lebens anpassen.", "Ziele sind für dich da, nicht umgekehrt.", true, "Richtig!"),
            TaskBuilder.scenario("u50_staerken_zukunftsziele", 10, "Jemand sagt zu dir: „Das schaffst du sowieso nicht.“ Was kannst du dir selbst sagen?", "An dich glauben.", listOf("„Ich lerne in meinem Tempo und probiere es Schritt für Schritt aus.“", "„Stimmt, ich kann gar nichts.“", "Nie wieder etwas lernen"), 0, "Sehr stark! Dein Mut gehört dir."),
            TaskBuilder.mc("u50_staerken_zukunftsziele", 11, "Was bedeutet „Selbstbestimmung“?", "Ein wichtiges Grundrecht.", listOf("Über das eigene Leben, Wünsche und Entscheidungen mitzubestimmen", "Alles allein ohne Hilfe schaffen müssen", "Immer tun, was Fremde befehlen"), 0, "Genau! Selbstbestimmung heißt: Deine Stimme zählt."),
            TaskBuilder.tf("u50_staerken_zukunftsziele", 12, "Auch Zuhören, Freundlichkeit und Geduld sind wichtige menschliche Stärken.", "Nicht nur Schulnoten sind Stärken.", true, "Stimmt genau!"),
            TaskBuilder.mc("u50_staerken_zukunftsziele", 13, "Wann hilft ein kleines Erfolgs-Tagebuch?", "Gute Momente festhalten.", listOf("Wenn man sehen möchte, was man schon alles geschafft hat", "Um Fehler zu sammeln", "Es hilft nie"), 0, "Super Idee! An schweren Tagen macht es neuen Mut."),
            TaskBuilder.scenario("u50_staerken_zukunftsziele", 14, "Du möchtest bald selbstständiger einkaufen. Was ist ein guter erster Schritt?", "Klein beginnen.", listOf("Erst mit einer kurzen Liste 3 Dinge allein holen und bezahlen", "Sofort einen Großeinkauf für 20 Personen machen", "Gar nicht in den Laden gehen"), 0, "Genau richtig! So wächst dein Vertrauen sicher."),
            TaskBuilder.tf("u50_staerken_zukunftsziele", 15, "Lernen hört nach der Schule nicht auf — jeder Mensch lernt ein ganzes Leben lang.", "Lebenslanges Lernen.", true, "Richtig! Und es darf Freude machen."),
            TaskBuilder.mc("u50_staerken_zukunftsziele", 16, "Was kannst du tun, wenn du dich von einem Ziel überfordert fühlst?", "Tempo anpassen.", listOf("Den Schritt noch kleiner machen und kurz Pause einlegen", "Alles hinschmeißen", "Ohne Schlaf weiterarbeiten"), 0, "Sehr klug! Ein kleinerer Schritt bringt wieder Ruhe."),
            TaskBuilder.seq("u50_staerken_zukunftsziele", 17, "Ordne einen guten Umgang mit einem Rückschlag:", "Annehmen, lernen, weitergehen.", listOf("Kurz durchatmen und das Gefühl annehmen", "Überlegen, welcher Tipp beim nächsten Mal hilft", "Mutig den nächsten Versuch starten"), "Stark geordnet!"),
            TaskBuilder.mc("u50_staerken_zukunftsziele", 18, "Wer sollte über deine persönlichen Ziele mitentscheiden?", "Es ist dein Leben.", listOf("Vor allem du selbst — gern gemeinsam mit Menschen, denen du vertraust", "Nur fremde Leute", "Niemand"), 0, "Genau richtig!"),
            TaskBuilder.tf("u50_staerken_zukunftsziele", 19, "Lob von anderen anzunehmen und „Danke!“ zu sagen darf man üben.", "Freude teilen tut gut.", true, "Stimmt! Du hast Anerkennung verdient."),
            TaskBuilder.scenario("u50_staerken_zukunftsziele", 20, "Du merkst, dass dir ein Thema in LernWeg jetzt viel leichter fällt als am Anfang. Was zeigt das?", "Echter Lernfortschritt!", listOf("Dass dein Gehirn durch regelmäßiges Üben wirklich dazugelernt hat", "Dass es nur Zufall war", "Dass du aufhören musst zu lernen"), 0, "Genau! Übung macht dich spürbar sicherer."),
            TaskBuilder.mc("u50_staerken_zukunftsziele", 21, "Was hilft, an einem guten Ziel dranzubleiben?", "Motivation erhalten.", listOf("Regelmäßig kurz üben und kleine Meilensteine feiern", "Nur einmal im Jahr 10 Stunden üben", "Sich selbst bestrafen"), 0, "Richtig! Kurz und regelmäßig wirkt am besten."),
            TaskBuilder.tf("u50_staerken_zukunftsziele", 22, "Es ist okay, wenn man für manche Fähigkeiten mehr Zeit braucht als andere.", "Jeder Mensch lernt anders.", true, "Ja — das ist eines unserer wichtigsten Grundprinzipien!"),
            TaskBuilder.mc("u50_staerken_zukunftsziele", 23, "Welcher Satz passt am besten zu deinem eigenen LernWeg?", "Mut und Vertrauen.", listOf("„Ich kann lernen — in meinem Tempo und Schritt für Schritt.“", "„Fehler sind verboten.“", "„Ich muss alles sofort perfekt können.“"), 0, "Wunderbar! Genau das ist der Geist von LernWeg."),
            TaskBuilder.scenario("u50_staerken_zukunftsziele", 24, "Du hast alle 50 Themen kennengelernt oder gerade eine wichtige Einheit gemeistert. Was ist jetzt dran?", "Stolz sein und anwenden!", listOf("Das Gelernte im Alltag ausprobieren und stolz auf deinen Weg sein", "Glauben, es war nicht genug", "Alles verstecken"), 0, "Herzlichen Glückwunsch — dein Vertrauen in dich selbst wächst jeden Tag!")
        )
    )
}
