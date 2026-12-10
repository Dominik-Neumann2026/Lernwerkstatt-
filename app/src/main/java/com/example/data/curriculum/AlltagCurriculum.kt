package com.example.data.curriculum

import com.example.R
import com.example.model.EverydayMission
import com.example.model.LearningTask
import com.example.model.LearningUnit
import com.example.model.TaskType
import com.example.model.VisualDiagramType

internal object TaskBuilder {
    fun mc(
        unitId: String,
        index: Int,
        prompt: String,
        hint: String,
        options: List<String>,
        correct: Int,
        explanation: String,
        difficulty: Int = 1,
        tag: String = "Alltag"
    ) = LearningTask(
        id = "${unitId}_t${index.toString().padStart(2, '0')}",
        unitId = unitId,
        type = TaskType.SINGLE_CHOICE,
        prompt = prompt,
        simplifiedHint = hint,
        options = options,
        correctIndex = correct,
        encouragingExplanation = explanation,
        difficulty = difficulty,
        everydayTag = tag
    )

    fun tf(
        unitId: String,
        index: Int,
        prompt: String,
        hint: String,
        isTrue: Boolean,
        explanation: String,
        difficulty: Int = 1,
        tag: String = "Wissen"
    ) = LearningTask(
        id = "${unitId}_t${index.toString().padStart(2, '0')}",
        unitId = unitId,
        type = TaskType.TRUE_FALSE,
        prompt = prompt,
        simplifiedHint = hint,
        options = listOf("Richtig", "Falsch"),
        correctIndex = if (isTrue) 0 else 1,
        encouragingExplanation = explanation,
        difficulty = difficulty,
        everydayTag = tag
    )

    fun scenario(
        unitId: String,
        index: Int,
        prompt: String,
        hint: String,
        options: List<String>,
        correct: Int,
        explanation: String,
        difficulty: Int = 2,
        tag: String = "Alltagssituation"
    ) = LearningTask(
        id = "${unitId}_t${index.toString().padStart(2, '0')}",
        unitId = unitId,
        type = TaskType.SCENARIO_DECISION,
        prompt = prompt,
        simplifiedHint = hint,
        options = options,
        correctIndex = correct,
        encouragingExplanation = explanation,
        difficulty = difficulty,
        everydayTag = tag
    )

    fun seq(
        unitId: String,
        index: Int,
        prompt: String,
        hint: String,
        orderedSteps: List<String>,
        explanation: String,
        difficulty: Int = 2,
        tag: String = "Schritt für Schritt"
    ): LearningTask {
        // Deterministically present steps in a non-trivial display order so learner taps 1->2->3
        val displayOrder = when (orderedSteps.size) {
            3 -> listOf(1, 2, 0)
            4 -> listOf(2, 0, 3, 1)
            else -> orderedSteps.indices.toList().reversed()
        }
        val displayedOptions = displayOrder.map { orderedSteps[it] }
        val correctSequence = orderedSteps.indices.map { stepIdx -> displayOrder.indexOf(stepIdx) }
        return LearningTask(
            id = "${unitId}_t${index.toString().padStart(2, '0')}",
            unitId = unitId,
            type = TaskType.SEQUENCE_ORDER,
            prompt = prompt,
            simplifiedHint = hint,
            options = displayedOptions,
            correctOrder = correctSequence,
            encouragingExplanation = explanation,
            difficulty = difficulty,
            everydayTag = tag
        )
    }
}

object AlltagCurriculum {
    private val img = R.drawable.img_domain_alltag_sicherheit_1796892597218

    val units: List<LearningUnit> = listOf(
        buildUnit01Tagesplan(),
        buildUnit02Kueche(),
        buildUnit03Waesche(),
        buildUnit04Ordnung(),
        buildUnit05PostTermine()
    )

    private fun buildUnit01Tagesplan(): LearningUnit {
        val id = "u01_tagesplan"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Wofür hilft dir ein Tagesplan?", "Ein Plan zeigt dir, was heute dran ist.", listOf("Er gibt dir Ruhe und Überblick", "Er macht den Tag stressiger", "Er ersetzt den Schlaf"), 0, "Genau! Ein Tagesplan hilft dir, Schritt für Schritt durch den Tag zu gehen.", 1),
            TaskBuilder.mc(id, 2, "Wann schaust du am besten zuerst auf deinen Tagesplan?", "Direkt am Anfang des Tages.", listOf("Am Morgen nach dem Aufstehen", "Erst mitten in der Nacht", "Gar nicht"), 0, "Super! Morgens weißt du direkt, welche Termine heute anstehen.", 1),
            TaskBuilder.tf(id, 3, "Pausen gehören genauso in einen guten Tagesplan wie Aufgaben.", "Jeder Mensch braucht Erholung.", true, "Richtig! Pausen geben dir neue Kraft zum Lernen und Arbeiten.", 1),
            TaskBuilder.seq(id, 4, "Bringe deine Morgen-Routine in die richtige Reihenfolge:", "Erst aufwachen, dann fertig machen.", listOf("Aufstehen und Gesicht waschen", "Anziehen und frühstücken", "Zähne putzen und Tasche prüfen"), "Toll gemacht! Mit einer festen Morgen-Routine startest du entspannt.", 2),
            TaskBuilder.scenario(id, 5, "Du hast heute einen Arzttermin um 14 Uhr und willst noch einkaufen. Was hilft dir?", "Plane genug Zeit ein.", listOf("Beides mit Pufferzeit in den Plan schreiben", "Alles gleichzeitig ohne Plan versuchen", "Den Arzttermin vergessen"), 0, "Sehr klug! Pufferzeit verhindert Hektik.", 2),
            TaskBuilder.mc(id, 6, "Was machst du am besten schon am Abend vor einem wichtigen Tag?", "Vorbereitung spart morgens Zeit.", listOf("Kleidung und Tasche bereitlegen", "Den Wecker ausschalten", "Alle Lichter anlassen"), 0, "Genau! Dann hast du am nächsten Morgen keinen Stress.", 1),
            TaskBuilder.tf(id, 7, "Wenn eine Aufgabe nicht sofort klappt, ist der ganze Tag verdorben.", "Man darf Pläne immer anpassen.", false, "Richtig erkannt! Ein Plan ist für dich da. Du kannst ihn ruhig anpassen.", 1),
            TaskBuilder.mc(id, 8, "Welche Hilfe erinnert dich zuverlässig an eine Uhrzeit?", "Etwas, das klingelt oder vibriert.", listOf("Ein Wecker oder Handy-Erinnerung", "Ein leerer Zettel im Schrank", "Das Wetter draußen"), 0, "Super! Eine Erinnerung gibt dir Sicherheit bei Terminen.", 1),
            TaskBuilder.scenario(id, 9, "Du merkst am Nachmittag, dass du sehr müde bist. Was ist eine gute Entscheidung?", "Höre auf deinen Körper.", listOf("Eine kurze Pause machen und etwas trinken", "Ohne Pause weiterhetzen", "Wütend auf dich selbst werden"), 0, "Sehr gut! Eine kleine Pause hilft dir, wieder klar zu denken.", 2),
            TaskBuilder.seq(id, 10, "Ordne die Abend-Routine vor dem Schlafen:", "Erst vorbereiten, dann zur Ruhe kommen.", listOf("Abendessen und aufräumen", "Tasche für morgen packen", "Zähne putzen und schlafen gehen"), "Klasse! So schläfst du ruhiger und wachst entspannter auf.", 2),
            TaskBuilder.mc(id, 11, "Was bedeutet Pufferzeit im Tagesplan?", "Extra Zeit, falls etwas länger dauert.", listOf("10 bis 15 Minuten extra Zeit einplanen", "Schneller rennen müssen", "Termine ausfallen lassen"), 0, "Genau! Pufferzeit schützt dich vor Verspätungen.", 2),
            TaskBuilder.tf(id, 12, "Bilder und Symbole auf einem Wochenplan sind für Erwachsene genauso hilfreich wie für Jugendliche.", "Visuelle Hilfen sind für alle da.", true, "Absolut richtig! Symbole machen Pläne auf einen Blick klar.", 1),
            TaskBuilder.mc(id, 13, "Woran erkennst du, dass du eine Aufgabe erledigt hast?", "Abhaken macht Fortschritt sichtbar.", listOf("Du kannst sie auf deiner Liste abhaken", "Du musst sie dreimal neu schreiben", "Sie verschwindet von selbst"), 0, "Ja! Abhaken zeigt dir, was du heute schon alles geschafft hast.", 1),
            TaskBuilder.scenario(id, 14, "Dein Bus fällt aus und du kommst 10 Minuten später zu einem Treffen. Was tust du?", "Kurz Bescheid geben hilft immer.", listOf("Ruhig bleiben und kurz anrufen oder schreiben", "Einfach umdrehen und nach Hause gehen", "Gar nichts sagen"), 0, "Sehr verantwortungsbewusst! Kurz Bescheid zu geben nimmt den Druck raus.", 3),
            TaskBuilder.mc(id, 15, "Wo hängt ein Papier-Tagesplan am besten?", "An einem Ort, den du jeden Tag siehst.", listOf("Gut sichtbar, zum Beispiel an der Tür oder am Kühlschrank", "Unter dem Bett", "In einem geschlossenen Karton"), 0, "Genau! So siehst du deine Aufgaben ganz leicht.", 1),
            TaskBuilder.tf(id, 16, "Jeder Mensch darf sich seinen Tag in kleine, machbare Schritte einteilen.", "Kleine Schritte führen sicher ans Ziel.", true, "Stimmt genau! Kleine Schritte machen große Aufgaben viel leichter.", 1),
            TaskBuilder.seq(id, 17, "So gehst du eine große Aufgabe ruhig an:", "Teile sie auf.", listOf("Aufgabe in kleine Schritte teilen", "Mit dem ersten Schritt anfangen", "Nach jedem Schritt kurz durchatmen"), "Wunderbar! Schritt für Schritt kommst du sicher ans Ziel.", 2),
            TaskBuilder.mc(id, 18, "Welche Tageszeit ist zwischen 12 Uhr und 14 Uhr?", "Dann essen viele zu Mittag.", listOf("Mittag", "Mitternacht", "Früher Morgen"), 0, "Richtig! Zwischen 12 und 14 Uhr ist Mittagszeit.", 1),
            TaskBuilder.scenario(id, 19, "Du hast heute drei Dinge vor: Einkaufen, Wäsche waschen und spazieren gehen. Womit startest du?", "Wähle das Wichtigste zuerst.", listOf("Mit einer Sache starten und dann die nächste", "Alle drei in 5 Minuten machen", "Alles auf nächste Woche schieben"), 0, "Sehr gut! Eins nach dem anderen klappt am besten.", 2),
            TaskBuilder.tf(id, 20, "Ein fester Schlaf-Rhythmus hilft dir, morgens leichter aufzustehen.", "Regelmäßiger Schlaf tut gut.", true, "Genau! Dein Körper gewöhnt sich an feste Zeiten.", 1),
            TaskBuilder.mc(id, 21, "Was gehört vor dem Verlassen der Wohnung in den Kurz-Check?", "Denke an die wichtigsten Dinge für draußen.", listOf("Schlüssel, Geld, Fahrkarte und Handy", "Ein Kochtopf", "Das Kopfkissen"), 0, "Perfekt! Ein kurzer Tür-Check gibt dir Sicherheit.", 1),
            TaskBuilder.scenario(id, 22, "Ein Termin wird kurzfristig verschoben. Wie reagierst du?", "Änderungen passieren im Alltag.", listOf("Die neue Zeit ruhig aufschreiben oder im Handy speichern", "Den Plan zerreißen", "Nie wieder Termine machen"), 0, "Stark gelöst! So behältst du trotzdem den Überblick.", 2),
            TaskBuilder.mc(id, 23, "Wie viele große Hauptaufgaben reichen oft für einen normalen Nachmittag?", "Weniger ist oft entspannter.", listOf("1 bis 3 klare Aufgaben mit Pausen", "20 Aufgaben ohne Pause", "Keine Struktur"), 0, "Genau! Realistische Pläne machen zufriedener.", 2),
            TaskBuilder.tf(id, 24, "Abends kurz zu überlegen, was heute gut geklappt hat, stärkt dein Selbstvertrauen.", "Stolz auf kleine Erfolge sein.", true, "Ja! Jeder geschaffte Schritt zählt.", 1)
        )
        return LearningUnit(
            id = id, number = 1, domainId = "alltag",
            title = "Tagesplan & Struktur",
            subtitle = "Den Tag ruhig und klar planen",
            easyExplanation = listOf(
                "Ein Tagesplan zeigt dir auf einen Blick, was heute wichtig ist.",
                "Du teilst den Tag in klare Abschnitte: Morgen, Mittag, Nachmittag und Abend.",
                "Schreibe Aufgaben in kleinen Schritten auf und plane immer Pausen ein.",
                "Wenn sich etwas ändert, ist das in Ordnung. Du kannst deinen Plan einfach anpassen."
            ),
            ultraSimpleSummary = listOf(
                "Morgens auf den Plan schauen.",
                "Eins nach dem anderen erledigen.",
                "Pausen fest einplanen.",
                "Erledigtes abhaken."
            ),
            keyRules = listOf(
                "10 Minuten Pufferzeit vor jedem Termin einplanen.",
                "Abends Tasche und Kleidung für morgen bereitlegen.",
                "Wecker oder Handy-Erinnerung als Hilfe nutzen."
            ),
            everydaySituation = "Du möchtest heute pünktlich zur Arbeit oder zu einem Termin kommen und danach noch entspannt einkaufen.",
            mission = EverydayMission(
                title = "Mein Plan für heute",
                scenario = "Erstelle heute einen kleinen Plan mit drei klaren Punkten und einer Pause.",
                steps = listOf(
                    "Wähle 2 wichtige Aufgaben für heute aus.",
                    "Plane bewusst eine Pause von 15 Minuten ein.",
                    "Hake ab, was du geschafft hast, und freue dich über deinen Fortschritt."
                )
            ),
            diagramType = VisualDiagramType.DAILY_TIMELINE,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit02Kueche(): LearningUnit {
        val id = "u02_kueche_kochen"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Was machst du IMMER, bevor du Essen zubereitest?", "Saubere Hände schützen vor Keimen.", listOf("Hände gründlich mit Seife waschen", "Sofort den Herd auf höchste Stufe stellen", "Ein Handtuch auf die Herdplatte legen"), 0, "Genau! Händewaschen ist der erste Schritt in der Küche.", 1),
            TaskBuilder.mc(id, 2, "Wohin drehst du den Griff von einer Pfanne auf dem Herd?", "Niemand soll daran hängen bleiben.", listOf("Zur Seite oder leicht nach hinten, weg von der Kante", "Weit über die vordere Kante hinaus", "Direkt über eine andere heiße Platte"), 0, "Super! So stößt niemand aus Versehen die heiße Pfanne herunter.", 1),
            TaskBuilder.tf(id, 3, "Ein heißes Backblech fasst du immer mit Topflappen oder Ofenhandschuhen an.", "Schütze deine Hände vor Hitze.", true, "Richtig! Topflappen schützen zuverlässig vor Verbrennungen.", 1),
            TaskBuilder.seq(id, 4, "Bringe das sichere Kochen von Nudeln in die richtige Reihenfolge:", "Erst Wasser, dann kochen, dann ausschalten.", listOf("Topf mit Wasser auf den Herd stellen und einschalten", "Nudeln ins kochende Wasser geben und Timer stellen", "Herd ausschalten und Wasser vorsichtig abgießen"), "Klasse! Du kochst sicher und Schritt für Schritt.", 2),
            TaskBuilder.scenario(id, 5, "Öl in einer Pfanne fängt an zu rauchen oder zu brennen. Was machst du auf KEINEN Fall?", "Wasser macht Fettbrand gefährlich!", listOf("Wasser hineinschütten", "Herd ausschalten", "Einen passenden Metalldeckel vorsichtig auflegen"), 0, "Sehr wichtig! Niemals Wasser auf brennendes Fett gießen. Herd aus und Deckel drauf oder 112 rufen.", 3),
            TaskBuilder.mc(id, 6, "Was machst du sofort nach dem Kochen mit den Herdknöpfen?", "Kurz doppelt prüfen gibt Sicherheit.", listOf("Prüfen, ob alle Knöpfe auf 0 stehen", "Einfach die Küche verlassen", "Ein Papier darauf legen"), 0, "Genau! Der kurze Herd-Check schützt deine Wohnung.", 1),
            TaskBuilder.tf(id, 7, "Nasse Hände und elektrische Küchengeräte wie der Toaster passen gut zusammen.", "Wasser und Strom sind gefährlich.", false, "Sehr gut erkannt! Trockne deine Hände immer ab, bevor du Stecker oder Geräte anfasst.", 1),
            TaskBuilder.mc(id, 8, "Wie trägst du ein scharfes Messer sicher durch die Küche?", "Die Spitze darf auf niemanden zeigen.", listOf("Mit der Spitze nach unten an deiner Seite", "Mit der Spitze nach vorne und schnell laufen", "Zusammen mit dem Handtuch in einer Hand"), 0, "Prima! Spitze nach unten ist die sicherste Haltung.", 1),
            TaskBuilder.scenario(id, 9, "Dein Toast klemmt im Toaster fest. Wie holst du ihn sicher heraus?", "Erst Strom weg!", listOf("Zuerst den Stecker ziehen und kurz abkühlen lassen", "Mit einer Metallgabel hineinstechen", "Wasser in den Toaster gießen"), 0, "Perfekt! Niemals Metall in einen eingesteckten Toaster stecken.", 2),
            TaskBuilder.mc(id, 10, "Woran erkennst du, ob Milch oder Joghurt noch frisch ist?", "Deine Sinne und das Datum helfen.", listOf("Datum prüfen, riechen und anschauen", "Einfach trinken ohne zu schauen", "Nur die Farbe der Verpackung ansehen"), 0, "Richtig! Sehen, riechen und Datum lesen schützen deinen Bauch.", 1),
            TaskBuilder.tf(id, 11, "Auf dem Herd dürfen keine Geschirrtücher, Papierrollen oder Plastikdosen liegen.", "Die Platte könnte noch heiß sein.", true, "Genau! Der Herd bleibt immer frei von brennbaren Dingen.", 1),
            TaskBuilder.seq(id, 12, "So schneidest du Gemüse sicher:", "Ruhig arbeiten und Finger schützen.", listOf("Gemüse abwaschen und auf ein festes Schneidebrett legen", "Finger der Haltehand leicht nach innen krümmen", "Langsam und ruhig mit dem Messer schneiden"), "Sehr sicher! Mit gekrümmten Fingern bleiben deine Hände geschützt.", 2),
            TaskBuilder.mc(id, 13, "Wofür ist ein Küchen-Timer praktisch?", "Du vergisst das Essen nicht.", listOf("Er erinnert dich, wenn das Essen fertig ist", "Er kühlt das Essen ab", "Er wäscht das Geschirr"), 0, "Super! Ein Timer gibt dir Ruhe beim Kochen.", 1),
            TaskBuilder.scenario(id, 14, "Dir fällt ein Glas auf den Küchenboden und zerbricht. Was machst du zuerst?", "Schütze deine Füße und Hände.", listOf("Schuhe anziehen und Scherben mit Besen und Schaufel zusammenfegen", "Barfuß durch die Scherben laufen", "Scherben mit der bloßen Hand aufsammeln"), 0, "Sehr umsichtig! Besen und Schaufel schützen vor Schnitten.", 2),
            TaskBuilder.mc(id, 15, "Wo gehören rohes Fleisch, Milch und Käse nach dem Einkaufen hin?", "Kälte hält sie frisch.", listOf("In den Kühlschrank", "Auf die Heizung", "In die Sonne ans Fenster"), 0, "Genau! Im Kühlschrank bleiben empfindliche Lebensmittel frisch.", 1),
            TaskBuilder.tf(id, 16, "Das Mindesthaltbarkeitsdatum (MHD) bedeutet: Danach ist das Essen sofort giftig.", "Oft ist es noch gut — prüfen hilft.", false, "Gut gewusst! Bei 'mindestens haltbar bis' kannst du schauen, riechen und vorsichtig probieren.", 2),
            TaskBuilder.mc(id, 17, "Was machst du, wenn Wasser aus dem Topf überkocht?", "Hitze schnell kleiner stellen.", listOf("Deckel vorsichtig etwas anheben und Herd herunterdrehen", "Hand über den heißen Dampf halten", "Nichts tun und weggehen"), 0, "Richtig! Hitze runter und Abstand vom heißen Dampf halten.", 2),
            TaskBuilder.scenario(id, 18, "Du hast dir leicht den Finger an einem warmen Topf verbrannt. Was hilft sofort?", "Kühlen tut gut.", listOf("Den Finger unter handwarmes bis kühles Leitungswasser halten", "Butter oder Mehl darauf schmieren", "Eiswürfel fest draufdrücken"), 0, "Sehr gut! Fließendes kühles Wasser lindert den Schmerz schonend.", 2),
            TaskBuilder.mc(id, 19, "Warum wäschst du Obst und Gemüse vor dem Essen ab?", "So entfernst du Schmutz.", listOf("Um Erde und Rückstände abzuspülen", "Damit es wärmer wird", "Damit es schwerer wird"), 0, "Genau! Frisches Wasser macht Obst und Gemüse sauber.", 1),
            TaskBuilder.tf(id, 20, "Nach dem Schneiden von rohem Fleisch solltest du Brett und Messer gründlich mit heißem Wasser und Spülmittel reinigen.", "So verbreiten sich keine Keime.", true, "Sehr wichtig und richtig!", 2),
            TaskBuilder.seq(id, 21, "Aufräumen nach dem Kochen:", "Schritt für Schritt bleibt es leicht.", listOf("Herd und Ofen auf 0 prüfen", "Reste abgedeckt in den Kühlschrank stellen", "Geschirr spülen und Arbeitsfläche abwischen"), "Super! Eine saubere Küche macht beim nächsten Mal wieder Freude.", 2),
            TaskBuilder.mc(id, 22, "Woran erkennst du, dass der Wasserkocher fertig ist?", "Er zeigt es deutlich an.", listOf("Er klickt und schaltet sich selbst aus", "Er bleibt für immer an", "Er wird kalt"), 0, "Genau! Danach gießt du das heiße Wasser langsam ein.", 1),
            TaskBuilder.scenario(id, 23, "Du möchtest ein neues Rezept kochen, aber verstehst einen Schritt nicht. Was hilft dir?", "Du musst nicht alles allein raten.", listOf("In Ruhe nachlesen oder jemanden kurz fragen", "Einfach irgendetwas in den Topf werfen", "Aufgeben"), 0, "Genau! Nachfragen oder ein einfaches Bild-Rezept nutzen ist super.", 1),
            TaskBuilder.tf(id, 24, "Ein feuchtes Tuch unter dem Schneidebrett verhindert, dass das Brett wegrutscht.", "Ein praktischer Küchentrick!", true, "Toller Trick! So liegt dein Brett fest und sicher.", 2)
        )
        return LearningUnit(
            id = id, number = 2, domainId = "alltag",
            title = "Sicher in der Küche",
            subtitle = "Kochen, Herd, Messer und Frische",
            easyExplanation = listOf(
                "In der Küche kannst du selbst leckeres Essen machen. Sicherheit steht dabei immer zuerst.",
                "Wasche dir vor dem Kochen die Hände. Halte den Herd frei von Tüchern und Papier.",
                "Nutze Topflappen für heiße Töpfe und stelle einen Timer, damit nichts anbrennt.",
                "Prüfe nach dem Kochen immer: Sind alle Herdknöpfe auf Null?"
            ),
            ultraSimpleSummary = listOf(
                "Hände waschen.",
                "Herd frei halten.",
                "Topflappen benutzen.",
                "Nachher: Alle Knöpfe auf 0 prüfen."
            ),
            keyRules = listOf(
                "Pfannengriffe immer zur Seite drehen.",
                "Niemals Wasser auf brennendes Öl schütten.",
                "Vor dem Reinigen von Elektrogeräten Stecker ziehen."
            ),
            everydaySituation = "Du bereitest dir selbst ein warmes Abendessen zu und möchtest sicher und ruhig kochen.",
            mission = EverydayMission(
                title = "Sicherheits-Check in der Küche",
                scenario = "Mache heute beim Zubereiten einer Mahlzeit den kurzen Küchen-Check.",
                steps = listOf(
                    "Wasche deine Hände gründlich mit Seife.",
                    "Lege alle Zutaten und einen Topflappen bereit.",
                    "Prüfe am Ende alle Knöpfe am Herd und am Wasserkocher."
                )
            ),
            diagramType = VisualDiagramType.KITCHEN_SAFETY,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit03Waesche(): LearningUnit {
        val id = "u03_waesche_kleidung"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Warum sortierst du Wäsche vor dem Waschen nach Farben?", "Bunte Farben können abfärben.", listOf("Damit weiße Kleidung nicht verfärbt wird", "Damit die Maschine leiser ist", "Damit die Kleidung kleiner wird"), 0, "Genau! Helle und dunkle Wäsche getrennt zu waschen hält sie schön.", 1),
            TaskBuilder.mc(id, 2, "Was prüfst du IMMER in allen Hosentaschen vor dem Waschen?", "Vergessene Dinge können kaputt gehen.", listOf("Ob Taschentücher, Geld oder Schlüssel drin sind", "Ob die Hose sauber riecht", "Welche Farbe die Knöpfe haben"), 0, "Super! Leere Taschen schützen Kleidung und Waschmaschine.", 1),
            TaskBuilder.tf(id, 3, "Bei 30 oder 40 Grad wird normale Alltagskleidung sauber und spart Energie.", "Mildes Waschen schont Stoffe.", true, "Richtig! 30 bis 40 Grad reichen für T-Shirts und Hosen fast immer aus.", 1),
            TaskBuilder.seq(id, 4, "Bringe das Wäschewaschen in die richtige Reihenfolge:", "Erst sortieren, dann waschen, dann trocknen.", listOf("Wäsche sortieren und Taschen leeren", "Wäsche und Waschmittel einfüllen und Programm starten", "Nasse Wäsche nach dem Waschen aufhängen"), "Toll! So riecht deine Wäsche frisch und sauber.", 2),
            TaskBuilder.scenario(id, 5, "Draußen hat es 4 Grad und es regnet. Welche Kleidung passt gut?", "Bleibe warm und trocken.", listOf("Warme Regenjacke, feste Schuhe und Schal", "Kurze Hose und Sandalen", "Nur ein dünnes T-Shirt"), 0, "Sehr gut gewählt! So bleibst du gesund und warm.", 1),
            TaskBuilder.mc(id, 6, "Wann solltest du nasse Wäsche aus der Waschmaschine holen?", "Sonst riecht sie muffig.", listOf("Möglichst bald nach dem Ende des Programms", "Erst nach vier Tagen", "Gar nicht"), 0, "Genau! Schnell aufhängen sorgt für frischen Geruch.", 1),
            TaskBuilder.tf(id, 7, "Handtücher und Bettwäsche werden oft bei 60 Grad gewaschen.", "Höhere Temperatur macht sie hygienisch sauber.", true, "Richtig! 60 Grad reinigen Handtücher sehr gründlich.", 2),
            TaskBuilder.mc(id, 8, "Wo schaust du nach, wie heiß ein Pullover gewaschen werden darf?", "In der Kleidung gibt es ein kleines Schild.", listOf("Auf dem kleinen Pflege-Etikett innen in der Kleidung", "Auf der Schuhsohle", "Am Fenster"), 0, "Super! Das kleine Wasch-Symbol mit der Zahl zeigt die richtige Temperatur.", 1),
            TaskBuilder.scenario(id, 9, "Auf deinem T-Shirt ist ein frischer Fleck von Tomatensoße. Was hilft?", "Frische Flecken gehen leichter raus.", listOf("Bald mit kaltem Wasser ausspülen und normal waschen", "Eine Woche in den Schrank legen", "Mit einer Schere ausschneiden"), 0, "Clever! Schnelles Ausspülen hilft sehr gut bei Flecken.", 2),
            TaskBuilder.mc(id, 10, "Welche drei Wäsche-Stapel sind besonders einfach zum Sortieren?", "Drei klare Gruppen genügen.", listOf("Hell/Weiß, Bunt/Dunkel und Handtücher", "Groß, Mittel und Klein", "Montag, Dienstag und Mittwoch"), 0, "Genau! Diese drei Stapel sind leicht zu merken.", 1),
            TaskBuilder.tf(id, 11, "Reißverschlüsse an Jacken und Hosen solltest du vor dem Waschen schließen.", "Offene Zähne können andere Stoffe beschädigen.", true, "Stimmt! Geschlossene Reißverschlüsse schützen deine andere Wäsche.", 2),
            TaskBuilder.mc(id, 12, "Wie viel Waschmittel brauchst du für eine normale Ladung?", "Auf der Packung steht die Dosierung.", listOf("Die empfohlene Menge laut Messbecher", "Die halbe Flasche auf einmal", "Gar kein Wasser"), 0, "Genau! Zu viel Waschmittel schadet der Kleidung und der Umwelt.", 1),
            TaskBuilder.scenario(id, 13, "Es ist ein sehr heißer Sommertag mit 30 Grad. Was ziehst du an?", "Luftige Kleidung und Sonnenschutz.", listOf("Leichtes T-Shirt, bequeme Hose und Sonnenschutz", "Dicke Winterjacke und Wollmütze", "Gummistiefel"), 0, "Super! Leichte Kleidung hilft gegen die Hitze.", 1),
            TaskBuilder.seq(id, 14, "Nach dem Trocknen der Wäsche:", "So bleibt der Schrank ordentlich.", listOf("Prüfen, ob die Wäsche ganz trocken ist", "Kleidung einfach zusammenlegen", "In den Schrank einsortieren"), "Wunderbar! Alles ist griffbereit für die nächste Woche.", 2),
            TaskBuilder.mc(id, 15, "Warum sollte die Tür der Waschmaschine nach dem Waschen etwas offen bleiben?", "Feuchtigkeit muss raus.", listOf("Damit die Trommel innen trocknet und frisch bleibt", "Damit die Maschine schneller kaputt geht", "Aus keinem Grund"), 0, "Genau! Luft verhindert schlechte Gerüche in der Maschine.", 2),
            TaskBuilder.tf(id, 16, "Socken und Unterwäsche wechselt man jeden Tag.", "Das gehört zur guten Körperpflege.", true, "Richtig! Frische Kleidung fühlt sich angenehm an.", 1),
            TaskBuilder.mc(id, 17, "Was machst du mit feuchter Wäsche, wenn du sie in den Schrank legst?", "Nur ganz trockene Wäsche darf in den Schrank.", listOf("Sie erst vollständig trocknen lassen, nicht feucht einräumen", "Sofort tief in den Schrank drücken", "In eine Plastiktüte verschließen"), 0, "Genau! Feuchte Wäsche im Schrank würde schlecht riechen.", 1),
            TaskBuilder.scenario(id, 18, "Du hast ein Vorstellungsgespräch oder einen wichtigen Termin. Welche Kleidung passt?", "Sauber und ordentlich.", listOf("Saubere, ordentliche Kleidung, in der du dich wohlfühlst", "Kleidung mit großen Flecken", "Schlafanzug"), 0, "Sehr gut! Ordentliche Kleidung zeigt Respekt und gibt Sicherheit.", 2),
            TaskBuilder.mc(id, 19, "Woran erkennst du, dass eine Waschmaschine nicht überladen ist?", "Oben braucht die Wäsche etwas Platz.", listOf("Oben in der Trommel passt noch eine Handbreit Luft", "Du musst die Tür mit Gewalt zudrücken", "Es passt nur eine einzelne Socke hinein"), 0, "Toll gemerkt! Eine Handbreit Platz ist die perfekte Faustregel.", 2),
            TaskBuilder.tf(id, 20, "Wolle und empfindliche Pullover dürfen nicht zu heiß gewaschen werden.", "Sonst laufen sie ein.", true, "Richtig! Wollprogramm oder kaltes Waschen schützt Pullover.", 2),
            TaskBuilder.mc(id, 21, "Wo sammelst du getragene, schmutzige Wäsche am besten?", "Ein fester Platz hält das Zimmer ordentlich.", listOf("In einem Wäschekorb", "Auf dem ganzen Fußboden verteilt", "Im Kühlschrank"), 0, "Genau! Im Wäschekorb bleibt alles beisammen.", 1),
            TaskBuilder.scenario(id, 22, "Du weißt morgens nicht, wie das Wetter heute wird. Wie findest du es heraus?", "Kurz nachsehen hilft bei der Jackenwahl.", listOf("Aus dem Fenster schauen und kurz die Wetter-App prüfen", "Einfach im T-Shirt rausgehen", "Zuhause bleiben"), 0, "Sehr praktisch! So wählst du immer die passende Jacke.", 1),
            TaskBuilder.mc(id, 23, "Was bedeutet der Zwiebellook beim Anziehen?", "Mehrere Schichten sind flexibel.", listOf("Mehrere dünne Schichten, die du bei Wärme ausziehen kannst", "Nur Kleidung in grüner Farbe", "Zwei Jacken im Sommer"), 0, "Genau! So bist du bei wechselhaftem Wetter immer gut angezogen.", 2),
            TaskBuilder.tf(id, 24, "Kleidung kurz auszuschütteln, bevor man sie aufhängt, macht sie viel glatter.", "Das spart sogar Bügeln!", true, "Toller Alltagstipp! Einmal kräftig ausschütteln hilft enorm.", 1)
        )
        return LearningUnit(
            id = id, number = 3, domainId = "alltag",
            title = "Wäsche & passende Kleidung",
            subtitle = "Sortieren, waschen und nach dem Wetter anziehen",
            easyExplanation = listOf(
                "Saubere und passende Kleidung hilft dir, dich jeden Tag wohlzufühlen.",
                "Vor dem Waschen leerst du alle Taschen und trennst helle von dunkler Wäsche.",
                "Normale Kleidung wird bei 30 oder 40 Grad sauber. Handtücher wäschst du bei 60 Grad.",
                "Morgens hilft ein Blick auf das Wetter, damit du weder frierst noch schwitzt."
            ),
            ultraSimpleSummary = listOf(
                "Taschen leeren.",
                "Hell und Dunkel trennen.",
                "Nach dem Waschen schnell aufhängen.",
                "Kleidung passend zum Wetter wählen."
            ),
            keyRules = listOf(
                "Eine Handbreit Platz oben in der Waschmaschine lassen.",
                "Waschmaschinentür nach dem Waschen leicht offen lassen.",
                "Kleidung erst ganz trocken in den Schrank legen."
            ),
            everydaySituation = "Dein Wäschekorb ist voll und du möchtest deine Kleidung selbstständig waschen und für morgen bereitlegen.",
            mission = EverydayMission(
                title = "Wäsche-Sortier-Check",
                scenario = "Prüfe heute deine Wäsche und lege passende Kleidung für morgen bereit.",
                steps = listOf(
                    "Prüfe die Taschen deiner getragenen Hosen oder Jacken.",
                    "Trenne helle und dunkle Wäsche in zwei Stapel.",
                    "Schau dir das Wetter für morgen an und lege passende Kleidung bereit."
                )
            ),
            diagramType = VisualDiagramType.DAILY_TIMELINE,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit04Ordnung(): LearningUnit {
        val id = "u04_ordnung_putzen"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Warum tut eine aufgeräumte Wohnung gut?", "Du findest alles schneller.", listOf("Du fühlst dich wohler und findest deine Sachen leichter", "Es gibt keinen Grund", "Man darf dann nicht mehr darin wohnen"), 0, "Genau! Ordnung bringt Ruhe in den Kopf und spart Suchzeit.", 1),
            TaskBuilder.mc(id, 2, "Was ist der beste Trick, damit sich kein großer Berg an Unordnung bildet?", "Kleine Gewohnheiten helfen enorm.", listOf("Jeden Tag 5 bis 10 Minuten kurz aufräumen", "Ein ganzes Jahr gar nichts tun", "Alles in eine Ecke schieben"), 0, "Super! Jeden Tag ein bisschen ist viel leichter als ein großer Putztag.", 1),
            TaskBuilder.tf(id, 3, "Regelmäßiges Stoßlüften (Fenster 5–10 Minuten weit öffnen) sorgt für frische Luft und verhindert Schimmel.", "Frische Luft tut Wohnung und Gesundheit gut.", true, "Richtig! Kurz und weit öffnen ist viel besser als dauerhaft kippen.", 1),
            TaskBuilder.seq(id, 4, "Bringe das Aufräumen eines Zimmers in eine gute Reihenfolge:", "Erst grobe Dinge, dann sauber machen.", listOf("Müll wegwerfen und Geschirr in die Küche bringen", "Sachen an ihren festen Platz räumen", "Oberflächen abwischen und Boden saugen oder fegen"), "Klasse! Schritt für Schritt wird das Zimmer richtig gemütlich.", 2),
            TaskBuilder.scenario(id, 5, "Du möchtest dein Bad putzen. Wo bewahrst du Putzmittel sicher auf?", "Putzmittel sind keine Getränke.", listOf("Fest verschlossen in der Originalflasche an einem sicheren Platz", "In einer leeren Wasserflasche", "Neben dem Brot in der Küche"), 0, "Sehr wichtig! Putzmittel bleiben immer in ihrer Originalflasche.", 2),
            TaskBuilder.mc(id, 6, "Welcher Müll gehört in den Papiermüll (blaue Tonne)?", "Pappe und Zeitungen.", listOf("Kartons, Zeitungen und Papier", "Bananenschalen", "Alte Batterien"), 0, "Genau! Sauberes Papier und Pappe werden wiederverwertet.", 1),
            TaskBuilder.mc(id, 7, "Wohin gehören leere Batterien?", "Batterien enthalten besondere Stoffe.", listOf("In die Sammelbox im Supermarkt oder Wertstoffhof", "In den normalen Hausmüll", "In die Toilette"), 0, "Super! Batterien gibt man einfach im Laden in die grüne oder rote Sammelbox.", 2),
            TaskBuilder.tf(id, 8, "Es ist sinnvoll, verschiedene Reinigungsmittel wild miteinander zu mischen.", "Mischen kann gefährliche Dämpfe erzeugen!", false, "Sehr wichtig! Niemals verschiedene Putzmittel mischen. Ein mildes Mittel reicht.", 2),
            TaskBuilder.mc(id, 9, "Wohin gehören Apfelreste und Kaffeesatz?", "Organische Abfälle.", listOf("In den Biomüll", "In die Papiertonne", "In den Glascontainer"), 0, "Richtig! Essensreste aus Pflanzen gehören in den Biomüll.", 1),
            TaskBuilder.scenario(id, 10, "Du hast Besuch eingeladen und hast nur 15 Minuten Zeit zum Aufräumen. Was machst du?", "Konzentriere dich auf das Wichtigste.", listOf("Tisch freiräumen, Müll rausbringen und kurz lüften", "Alle Schränke komplett ausräumen", "In Panik geraten"), 0, "Sehr klug! Tisch frei, Müll weg und frische Luft wirken sofort einladend.", 2),
            TaskBuilder.mc(id, 11, "Was hilft dir, Schlüssel und Geldbeutel nicht mehr zu suchen?", "Ein fester Stammplatz.", listOf("Eine kleine Schale oder ein Haken direkt an der Tür", "Sie jeden Tag woanders hinlegen", "Sie in verschiedenen Jacken lassen"), 0, "Genau! Ein fester Platz spart jeden Morgen Zeit.", 1),
            TaskBuilder.tf(id, 12, "Beim Staubwischen wischt man von oben nach unten.", "Staub fällt nach unten.", true, "Clever! Erst Regale und Tisch wischen, erst danach den Boden saugen.", 2),
            TaskBuilder.mc(id, 13, "Wann solltest du deinen Müll spätestens hinausbringen?", "Bevor er überläuft oder riecht.", listOf("Wenn der Beutel voll ist oder unangenehm riecht", "Erst wenn er bis zur Decke reicht", "Nur einmal im Jahr"), 0, "Genau! Regelmäßiges Rausbringen hält die Wohnung frisch.", 1),
            TaskBuilder.scenario(id, 14, "Im Kühlschrank entdeckst du verschimmeltes Brot. Was tust du?", "Schimmel ist ungesund.", listOf("Das Brot entsorgen und das Fach kurz sauber abwischen", "Nur die kleine Stelle abschneiden und den Rest essen", "Einfach liegen lassen"), 0, "Sehr richtig! Verschimmeltes Brot kommt komplett weg.", 2),
            TaskBuilder.mc(id, 15, "Wohin kommen leere Joghurtbecher und Plastikverpackungen?", "Gelber Sack / Gelbe Tonne.", listOf("In die Gelbe Tonne oder den Gelben Sack", "In den Papiermüll", "In den Biomüll"), 0, "Super! Verpackungen werden über die Gelbe Tonne recycelt.", 1),
            TaskBuilder.tf(id, 16, "Ein Putzlappen für die Toilette wird auch für die Küchen-Arbeitsplatte benutzt.", "Hygiene trennt Bad und Küche.", false, "Klar! Küche und Bad haben immer getrennte Lappen — am besten mit verschiedenen Farben.", 1),
            TaskBuilder.seq(id, 17, "So spülst du Geschirr sauber von Hand:", "Erst das Saubere, dann das Fettige.", listOf("Essensreste in den Müll abstreifen", "Warmes Wasser mit Spülmittel einlassen", "Gläser zuerst spülen, Töpfe zum Schluss"), "Sehr gut! So bleibt das Spülwasser länger sauber.", 2),
            TaskBuilder.mc(id, 18, "Welche Farbe haben verschiedene Putzlappen oft als praktische Merkhilfe?", "Farben helfen gegen Verwechslung.", listOf("Verschiedene Farben für Küche, Bad und Toilette", "Alle genau gleich", "Man braucht keinen Lappen"), 0, "Genau! Zum Beispiel Grün für Küche, Blau für Waschbecken, Rot für Toilette.", 2),
            TaskBuilder.scenario(id, 19, "Du merkst, dass dir das Putzen der ganzen Wohnung heute zu viel auf einmal ist. Was ist gut?", "Teile die Arbeit auf.", listOf("Heute nur einen Raum oder 10 Minuten machen und morgen weiter", "Gar nicht mehr aufräumen", "Dich selbst schimpfen"), 0, "Sehr gut! Kleine Portionen halten deine Motivation hoch.", 1),
            TaskBuilder.mc(id, 20, "Was machst du beim Lüften im Winter mit der Heizung?", "Energie sparen.", listOf("Heizung kurz herunterdrehen, 5 Minuten weit lüften, dann Fenster zu", "Heizung voll aufdrehen und Fenster stundenlang offen lassen", "Gar nicht lüften"), 0, "Perfekt! So kommt frische Luft rein ohne Energie zu verschwenden.", 2),
            TaskBuilder.tf(id, 21, "Leere Glasflaschen ohne Pfand wirft man tagsüber in den Glascontainer — nicht spät nachts.", "Rücksicht auf Nachbarn.", true, "Genau! Glas einwerfen ist laut, deshalb nur zu den erlaubten Zeiten tagsüber.", 2),
            TaskBuilder.mc(id, 22, "Wie reinigst du die Arbeitsfläche in der Küche am einfachsten?", "Warmes Wasser wirkt schon gut.", listOf("Mit einem sauberen, feuchten Lappen und etwas Spülmittel", "Mit trockenem Papier", "Mit Schuhcreme"), 0, "Richtig! Einfach, mild und sauber.", 1),
            TaskBuilder.scenario(id, 23, "Dein Boden ist nass gewischt. Worauf achtest du?", "Rutschgefahr!", listOf("Vorsichtig gehen oder warten, bis der Boden trocken ist", "Schnell darüber rennen", "Mit Socken rutschen"), 0, "Sicher gedacht! Auf nassem Boden kann man leicht ausrutschen.", 1),
            TaskBuilder.tf(id, 24, "Mit Lieblingsmusik macht kurzes Aufräumen oft viel mehr Spaß.", "Gute Stimmung hilft bei Alltagsaufgaben.", true, "Absolut! Ein oder zwei Lieder lang aufräumen geht wie von selbst.", 1)
        )
        return LearningUnit(
            id = id, number = 4, domainId = "alltag",
            title = "Ordnung & Wohnung pflegen",
            subtitle = "Schritt für Schritt sauber und gemütlich",
            easyExplanation = listOf(
                "Eine ordentliche Wohnung macht den Alltag ruhiger. Du musst nicht alles an einem Tag schaffen.",
                "Jeden Tag 10 Minuten aufräumen reicht oft schon aus.",
                "Müll trennen, kurz lüften und feste Plätze für Schlüssel und wichtige Dinge helfen sehr.",
                "Benutze für Küche und Bad immer getrennte Lappen und mische niemals verschiedene Putzmittel."
            ),
            ultraSimpleSummary = listOf(
                "Jeden Tag 10 Minuten aufräumen.",
                "Fester Platz für Schlüssel.",
                "Müll richtig trennen.",
                "Jeden Tag kurz weit lüften."
            ),
            keyRules = listOf(
                "Niemals verschiedene Putzmittel mischen.",
                "Getrennte Lappen für Küche und Bad nutzen.",
                "5 bis 10 Minuten Stoßlüften statt Dauer-Kippen."
            ),
            everydaySituation = "Du möchtest dein Zimmer oder deine Wohnung gemütlich halten, ohne dich dabei zu überfordern.",
            mission = EverydayMission(
                title = "Die 10-Minuten-Ordnungsrunde",
                scenario = "Probiere heute eine entspannte 10-Minuten-Runde in deinem Zimmer aus.",
                steps = listOf(
                    "Öffne das Fenster 5 Minuten weit zum Lüften.",
                    "Räume Müll und benutztes Geschirr weg.",
                    "Lege Schlüssel, Handy oder wichtige Dinge an ihren festen Platz."
                )
            ),
            diagramType = VisualDiagramType.DAILY_TIMELINE,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit05PostTermine(): LearningUnit {
        val id = "u05_post_termine"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Wie oft solltest du deinen Briefkasten leeren?", "Wichtige Briefe haben manchmal Fristen.", listOf("Alle paar Tage oder mindestens zweimal pro Woche", "Nur einmal im Jahr", "Niemals"), 0, "Genau! So verpasst du keinen wichtigen Brief.", 1),
            TaskBuilder.mc(id, 2, "Woran erkennst du, dass ein Brief besonders wichtig sein könnte?", "Schau auf den Absender oben links.", listOf("Absender wie Amt, Krankenkasse, Vermieter oder Bank", "Bunte Werbe-Prospekte für Pizza", "Ein leeres Blatt"), 0, "Super! Briefe von Ämtern, Banken oder Ärzten schaust du dir direkt an.", 1),
            TaskBuilder.tf(id, 3, "Wenn du einen Brief von einem Amt nicht verstehst, darfst du dir immer Hilfe holen.", "Niemand muss schwierige Briefe allein verstehen.", true, "Absolut richtig! Betreuer, Familie oder Beratungsstellen helfen dir gerne.", 1),
            TaskBuilder.seq(id, 4, "So gehst du richtig mit neuer Post um:", "Öffnen, prüfen, sortieren.", listOf("Brief öffnen und Absender sowie Datum prüfen", "Bei wichtigen Fristen einen Termin notieren oder Hilfe holen", "Wichtige Briefe ordentlich in einem Ordner abheften"), "Sehr gut! So geht kein wichtiges Dokument verloren.", 2),
            TaskBuilder.scenario(id, 5, "In einem Brief steht: 'Bitte antworten Sie bis zum 15. des Monats.' Was bedeutet das?", "Das ist eine Frist.", listOf("Du musst vor dem 15. reagieren oder rechtzeitig Hilfe holen", "Du kannst bis nächstes Jahr warten", "Der Brief ist nur Werbung"), 0, "Genau erkannt! Eine Frist ist ein wichtiges Enddatum.", 2),
            TaskBuilder.mc(id, 6, "Wo bewahrst du wichtige Briefe wie Verträge, Ausweis-Kopien und Bescheide auf?", "Alles sicher an einem Ort.", listOf("In einem beschrifteten Ordner", "Lose im Rucksack", "Im Altpapier"), 0, "Super! Ein Ordner hilft dir, Papiere sofort wiederzufinden.", 1),
            TaskBuilder.tf(id, 7, "Werbung und Prospekte kannst du direkt ins Altpapier werfen, nachdem du sie angesehen hast.", "Das hält deinen Stapel klein.", true, "Genau! Dann bleiben nur die wirklich wichtigen Briefe liegen.", 1),
            TaskBuilder.mc(id, 8, "Was bedeutet der Begriff 'Absender' auf einem Brief?", "Von wem der Brief kommt.", listOf("Die Person oder Stelle, die den Brief geschickt hat", "Die Person, die den Brief bekommt", "Der Briefträger"), 0, "Richtig! Der Absender steht meist oben links oder im Briefkopf.", 1),
            TaskBuilder.scenario(id, 9, "Du bekommst eine Rechnung, aber du hast nichts bestellt. Was tust du?", "Erst prüfen, niemals blind überweisen!", listOf("Nicht sofort bezahlen und gemeinsam mit einer Vertrauensperson prüfen", "Sofort Geld überweisen", "Die Kontodaten an Fremde schicken"), 0, "Sehr sicher gehandelt! Unbekannte Rechnungen immer erst prüfen.", 3),
            TaskBuilder.mc(id, 10, "Was ist eine 'Mahnung'?", "Eine Erinnerung an eine offene Zahlung.", listOf("Eine Erinnerung, dass eine Rechnung noch nicht bezahlt wurde", "Eine Einladung zum Geburtstag", "Ein Gutschein"), 0, "Gut gewusst! Bei einer Mahnung schnell prüfen und Hilfe holen.", 2),
            TaskBuilder.tf(id, 11, "Wenn du einen Arzt- oder Behördentermin nicht schaffst, solltest du rechtzeitig absagen.", "Absagen ist höflich und vermeidet Gebühren.", true, "Richtig! Ein kurzer Anruf reicht und du kannst direkt einen neuen Termin vereinbaren.", 1),
            TaskBuilder.mc(id, 12, "Welche Infos gehören in deinen Kalender für einen Termin?", "Wann, wo und mit wem.", listOf("Datum, Uhrzeit, Ort und was du mitbringen musst", "Nur ein Ausrufezeichen", "Gar nichts"), 0, "Perfekt! Mit diesen vier Infos bist du bestens vorbereitet.", 1),
            TaskBuilder.scenario(id, 13, "Du hast morgen einen Termin beim Bürgeramt. Was packst du heute Abend ein?", "Wichtige Dokumente bereitlegen.", listOf("Personalausweis und den Brief mit der Einladung", "Nur eine Sonnenbrille", "Nichts"), 0, "Sehr gut vorbereitet! Einladung und Ausweis sind fast immer nötig.", 2),
            TaskBuilder.seq(id, 14, "Einen wichtigen Termin vorbereiten:", "Ruhig vorbereiten nimmt die Aufregung.", listOf("Termin in den Kalender schreiben", "Unterlagen in eine Mappe legen", "Weg und Fahrzeit einen Tag vorher nachschauen"), "Super! So kommst du ruhig und pünktlich an.", 2),
            TaskBuilder.mc(id, 15, "Was solltest du auf Briefen mit deiner Adresse und Kontonummer tun, bevor du sie wegwirfst?", "Schütze deine persönlichen Daten.", listOf("Sensible Daten zerreißen oder unleserlich machen", "Sie offen auf die Straße legen", "Sie an der Haustür aufhängen"), 0, "Sehr gut! So schützt du deine Privatsphäre.", 2),
            TaskBuilder.tf(id, 16, "Ein gelber Briefumschlag im Briefkasten ist meistens sehr wichtig und sollte sofort geöffnet werden.", "Gelbe Briefe kommen oft von Gerichten oder Behörden.", true, "Ganz genau! Bei einem gelben Brief sofort eine Vertrauensperson dazuholen.", 2),
            TaskBuilder.mc(id, 17, "Was machst du mit Briefen, die du noch mit jemandem besprechen möchtest?", "Eine feste Sammelmappe hilft.", listOf("In eine eigene Mappe 'Bitte besprechen' legen", "Unter das Sofa legen", "Wegwerfen"), 0, "Prima Idee! Dann hast du alle Fragen sofort griffbereit.", 1),
            TaskBuilder.scenario(id, 18, "Du bekommst eine SMS oder E-Mail: 'Ihr Paket wartet, zahlen Sie sofort 2 Euro über diesen Link!' Was machst du?", "Vorsicht vor Betrug!", listOf("Nicht auf den Link klicken und erst prüfen oder löschen", "Sofort Bankdaten eingeben", "An alle Freunde weiterleiten"), 0, "Klasse aufgepasst! Solche Nachrichten sind sehr oft Betrug.", 3),
            TaskBuilder.mc(id, 19, "Wann ist ein guter Zeitpunkt, um zu einem Termin loszugehen?", "Lieber etwas früher da sein.", listOf("So, dass du 10 Minuten vor dem Termin ankommst", "Genau zur Uhrzeit des Termins erst die Schuhe anziehen", "Eine Stunde zu spät"), 0, "Genau! 10 Minuten früher ankommen macht dich ganz entspannt.", 1),
            TaskBuilder.tf(id, 20, "Du darfst zu einem schwierigen Termin bei einer Behörde eine Vertrauensperson mitnehmen.", "Begleitung ist dein gutes Recht.", true, "Ja! Eine Begleitung gibt Sicherheit und hilft beim Verstehen.", 1),
            TaskBuilder.mc(id, 21, "Was steht im Brief oben rechts meistens ganz deutlich?", "Wichtig zum Einordnen.", listOf("Das Datum, an dem der Brief geschrieben wurde", "Das Wetter", "Ein Kochrezept"), 0, "Richtig! Das Datum hilft dir beim Sortieren im Ordner.", 1),
            TaskBuilder.scenario(id, 22, "Du merkst, dass du einen Termin vergessen hast. Was ist der beste nächste Schritt?", "Ehrlich sein und neu vereinbaren.", listOf("Anrufen, dich kurz entschuldigen und einen neuen Termin ausmachen", "Nie wieder ans Telefon gehen", "Die Post nicht mehr öffnen"), 0, "Stark gemacht! Fehler passieren jedem — kurz anrufen löst das Problem.", 2),
            TaskBuilder.mc(id, 23, "Welches Wort steht oft auf einer Rechnung für die Zahlungsnummer?", "Wichtig bei Überweisungen.", listOf("Verwendungszweck oder Kundennummer", "Lieblingsfarbe", "Postleitzahl des Nachbarn"), 0, "Genau! Der Verwendungszweck hilft dem Empfänger, deine Zahlung zuzuordnen.", 2),
            TaskBuilder.tf(id, 24, "Ein farbiger Aufkleber 'Bitte keine Werbung' am Briefkasten hilft gegen unnötige Papierberge.", "Weniger Werbung bedeutet mehr Übersicht.", true, "Super Tipp! Dann landet fast nur wichtige Post im Briefkasten.", 1)
        )
        return LearningUnit(
            id = id, number = 5, domainId = "alltag",
            title = "Post, Briefe & Termine",
            subtitle = "Wichtige Briefe erkennen und Fristen im Blick behalten",
            easyExplanation = listOf(
                "Regelmäßig in den Briefkasten zu schauen hilft dir, nichts Wichtiges zu verpassen.",
                "Trenne sofort: Werbung kommt ins Altpapier. Briefe von Ämtern, Ärzten, Bank oder Vermieter sind wichtig.",
                "Verstehst du einen Brief nicht? Lege ihn in eine Mappe 'Zum Besprechen' und hole dir Hilfe.",
                "Trage Termine mit Datum, Uhrzeit und Ort in deinen Kalender ein."
            ),
            ultraSimpleSummary = listOf(
                "Briefkasten regelmäßig leeren.",
                "Werbung und wichtige Post trennen.",
                "Bei schwierigen Briefen Hilfe holen.",
                "Wichtige Briefe im Ordner abheften."
            ),
            keyRules = listOf(
                "Gelbe Briefe immer sofort öffnen und besprechen.",
                "Auf Fristen ('bis zum ...') achten.",
                "Niemals unbekannte Rechnungen blind bezahlen."
            ),
            everydaySituation = "Du holst die Post aus dem Briefkasten und findest drei verschiedene Umschläge.",
            mission = EverydayMission(
                title = "Mein Post-Platz",
                scenario = "Richte dir heute einen festen Platz für wichtige Briefe ein.",
                steps = listOf(
                    "Bestimme eine Mappe oder ein Fach für Briefe zum Besprechen.",
                    "Prüfe deinen nächsten Termin im Kalender (Datum, Uhrzeit, Ort).",
                    "Lege eine Erinnerung für deinen nächsten Termin an."
                )
            ),
            diagramType = VisualDiagramType.FORM_AND_LIST,
            illustrationRes = img,
            tasks = tasks
        )
    }
}
