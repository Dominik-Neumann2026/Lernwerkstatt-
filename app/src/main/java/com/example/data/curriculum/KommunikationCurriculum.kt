package com.example.data.curriculum

import com.example.R
import com.example.model.EverydayMission
import com.example.model.LearningUnit
import com.example.model.VisualDiagramType

object KommunikationCurriculum {
    private val img = R.drawable.img_domain_kommunikation_gesundheit_1796892599464

    val units: List<LearningUnit> = listOf(
        buildUnit11Gefuehle(),
        buildUnit12HilfeBitten(),
        buildUnit13Gespraeche(),
        buildUnit14Konflikte(),
        buildUnit15ArztBehoerde()
    )

    private fun buildUnit11Gefuehle(): LearningUnit {
        val id = "u11_gefuehle"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Welche Gefühle sind bei Menschen ganz normal?", "Jeder Mensch erlebt viele Gefühle.", listOf("Alle Gefühle: Freude, Trauer, Wut, Angst und Ruhe", "Nur Freude", "Gar keine Gefühle"), 0, "Genau! Jedes Gefühl hat seinen Platz und sagt dir etwas Wichtiges.", 1, "Gefühle"),
            TaskBuilder.mc(id, 2, "Woran merkst du in deinem Körper oft, dass du wütend wirst?", "Dein Körper sendet frühe Zeichen.", listOf("Das Herz schlägt schneller, die Muskeln spannen sich an", "Du wirst ganz schläfrig", "Du bekommst Hunger"), 0, "Super beobachtet! Wenn du das früh merkst, kannst du rechtzeitig durchatmen.", 1),
            TaskBuilder.tf(id, 3, "Wenn ich wütend bin, ist das Gefühl erlaubt — aber ich darf niemanden verletzen.", "Gefühl und Verhalten unterscheiden.", true, "Ganz genau! Wut ist okay, aber wir suchen friedliche Wege damit umzugehen.", 1),
            TaskBuilder.scenario(id, 4, "Dir wird es in einem vollen Raum zu laut und zu viel. Was hilft dir?", "Achte auf deine Signale.", listOf("Kurz sagen: 'Mir ist es gerade zu laut, ich mache kurz Pause' und rausgehen", "Bleiben bis du explodierst", "Nichts sagen und dich schlecht fühlen"), 0, "Sehr stark! Deine Bedürfnisse klar zu benennen schützt dich.", 2),
            TaskBuilder.mc(id, 5, "Was hilft, wenn du plötzlich Angst oder Herzklopfen spürst?", "Langsames Ausatmen beruhigt.", listOf("Langsam ein- und ausatmen und an einen sicheren Ort denken", "Noch schneller atmen", "Dir sagen, dass du schwach bist"), 0, "Richtig! Tiefes, ruhiges Ausatmen signalisiert deinem Körper: Alles ist sicher.", 1),
            TaskBuilder.seq(id, 6, "So gehst du gut mit starker Wut um:", "Stoppen, atmen, sprechen.", listOf("Kurz stoppen und Abstand nehmen", "Dreimal langsam tief ausatmen", "Danach in Ruhe sagen, was dich gestört hat"), "Klasse! Das schützt dich und deine Beziehungen.", 2),
            TaskBuilder.tf(id, 7, "Auch erwachsene Menschen dürfen weinen, wenn sie traurig sind.", "Weinen erleichtert.", true, "Absolut! Tränen helfen dem Körper, Trauer abzubauen.", 1),
            TaskBuilder.mc(id, 8, "Woran erkennst du oft, dass eine andere Person sich freut?", "Schau auf Gesicht und Stimme.", listOf("Sie lächelt und ihre Stimme klingt freundlich und lebendig", "Sie schaut wütend weg", "Sie hält sich die Ohren zu"), 0, "Genau! Mimik und Stimme geben wichtige Hinweise.", 1),
            TaskBuilder.scenario(id, 9, "Du bist traurig, weil ein geplanter Ausflug abgesagt wurde. Was tut dir gut?", "Gefühle zulassen und Trost finden.", listOf("Darüber sprechen und etwas anderes Schönes planen", "Alle anderen anschreien", "Den ganzen Tag im Dunkeln verstecken"), 0, "Sehr gut! Enttäuschung aussprechen macht es leichter.", 2),
            TaskBuilder.mc(id, 10, "Was ist eine 'Ich-Botschaft' bei Gefühlen?", "Du sprichst über dich selbst.", listOf("'Ich bin gerade gestresst und brauche 5 Minuten Ruhe.'", "'Du bist immer so nervig!'", "'Alle sind gemein!'"), 0, "Perfekt! Ich-Botschaften helfen anderen, dich sofort zu verstehen.", 2),
            TaskBuilder.tf(id, 11, "Wenn ich nicht genau weiß, wie ich mich fühle, können Gefühls-Karten oder Symbole helfen.", "Visuelle Hilfen sind super!", true, "Ja! Ein Bild oder eine Farbe zeigt oft leichter, wie es dir geht.", 1),
            TaskBuilder.mc(id, 12, "Welche Farbe oder Ampel-Stufe passt zu 'Mir geht es ruhig und gut'?", "Die Gefühls-Ampel.", listOf("Grün — alles im grünen Bereich", "Rot — Alarm", "Schwarz"), 0, "Genau! Grün = ruhig, Gelb = etwas angespannt, Rot = Pause nötig.", 1),
            TaskBuilder.scenario(id, 13, "Dein Freund sitzt still in der Ecke und schaut auf den Boden. Wie fragst du freundlich nach?", "Mitgefühl zeigen.", listOf("'Geht es dir gut? Möchtest du reden oder lieber kurz Ruhe haben?'", "'Warum schaust du so komisch?'", "Über ihn lachen"), 0, "Sehr einfühlsam! Du bietest Hilfe an und lässt ihm die Wahl.", 2),
            TaskBuilder.mc(id, 14, "Was bedeutet das Gefühl 'Stolz'?", "Freude über etwas Geschafftes.", listOf("Sich über eine eigene Leistung oder einen mutigen Schritt freuen", "Angst haben", "Langeweile haben"), 0, "Genau! Du darfst jeden Tag stolz auf deine Fortschritte sein.", 1),
            TaskBuilder.tf(id, 15, "Man kann manchmal zwei Gefühle gleichzeitig haben — zum Beispiel aufgeregt UND fröhlich vor einem Ausflug.", "Gefühle dürfen gemischt sein.", true, "Stimmt genau! Das ist völlig normal.", 2),
            TaskBuilder.mc(id, 16, "Was hilft bei Lampenfieber oder Aufregung vor einem wichtigen Gespräch?", "Vorbereitung und Ruhe.", listOf("Tief atmen, Wasser trinken und wissen: Ich darf langsam sprechen", "Gar nicht hingehen", "Ohne Pause sehr schnell reden"), 0, "Super! Langsam sprechen nimmt sofort den Druck raus.", 2),
            TaskBuilder.scenario(id, 17, "Du merkst morgens, dass deine 'Gefühls-Ampel' auf Gelb steht (etwas unruhig). Was tust du?", "Früh gegensteuern!", listOf("Einen ruhigen Start einplanen und kurz sagen, dass du heute etwas mehr Ruhe brauchst", "So tun als wäre nichts", "Extra viele stressige Aufgaben einplanen"), 0, "Sehr klug! Bei Gelb zu reagieren verhindert oft Rot.", 2),
            TaskBuilder.mc(id, 18, "Welche Aktivität hilft vielen Menschen, nach einem anstrengenden Tag runterzukommen?", "Finde deine persönliche Ruhe-Insel.", listOf("Spazieren gehen, ruhige Musik hören oder warmen Tee trinken", "Laut streiten", "Schlechte Nachrichten lesen"), 0, "Schöne Ideen! Jede Person hat ihre eigene Lieblings-Pause.", 1),
            TaskBuilder.tf(id, 19, "Gefühle verändern sich wie Wolken am Himmel — auch schwere Gefühle gehen wieder vorbei.", "Nichts Schweres bleibt für immer gleich stark.", true, "Ein tröstlicher und wahrer Gedanke!", 1),
            TaskBuilder.mc(id, 20, "Was kannst du tun, wenn du dich überfordert fühlst?", "Entlastung holen.", listOf("Pause machen und eine Aufgabe nach der anderen anschauen", "Alles hinwerfen", "Niemandem etwas sagen"), 0, "Genau! Einen Schritt nach dem anderen zu wählen bringt sofort Klarheit.", 1),
            TaskBuilder.scenario(id, 21, "Du freust dich riesig über ein Lob. Wie kannst du das annehmen?", "Lob annehmen lernen.", listOf("Lächeln und 'Danke, das freut mich sehr!' sagen", "Sagen: 'Das war gar nichts'", "Wegschauen"), 0, "Wunderbar! Du darfst Lob gerne annehmen.", 1),
            TaskBuilder.seq(id, 22, "Der tägliche Gefühls-Check:", "Kurz nach innen spüren.", listOf("Kurz innehalten und in den Körper spüren", "Das Gefühl benennen (z. B. ruhig, müde, fröhlich)", "Überlegen: Was tut mir jetzt gut?"), "Sehr achtsam! Dieser Mini-Check dauert nur eine Minute.", 2),
            TaskBuilder.mc(id, 23, "Wann ist es wichtig, über Traurigkeit oder Angst mit jemandem zu sprechen?", "Geteilte Sorgen sind leichter.", listOf("Wenn das Gefühl lange anhält oder dich belastet", "Niemals", "Erst nach einem Jahr"), 0, "Genau! Reden entlastet und bringt neue Ideen.", 1),
            TaskBuilder.tf(id, 24, "Verschiedene Menschen zeigen Gefühle unterschiedlich — man darf immer freundlich nachfragen.", "Nachfragen vermeidet Missverständnisse.", true, "Sehr richtig! Nachfragen zeigt echtes Interesse.", 1)
        )
        return LearningUnit(
            id = id, number = 11, domainId = "kommunikation",
            title = "Gefühle erkennen & benennen",
            subtitle = "Sich selbst verstehen und Gefühle klar ausdrücken",
            easyExplanation = listOf(
                "Alle Gefühle sind normal und wichtig: Freude, Trauer, Angst, Wut und Ruhe.",
                "Dein Körper zeigt dir oft zuerst, wie es dir geht — zum Beispiel durch Herzklopfen oder Müdigkeit.",
                "Mit einfachen Ich-Sätzen kannst du anderen sagen, was du gerade brauchst.",
                "Wenn ein Gefühl sehr stark wird, hilft eine kurze Pause und langsames Ausatmen."
            ),
            ultraSimpleSummary = listOf(
                "Alle Gefühle sind okay.",
                "Kurz spüren: Wie geht es mir?",
                "Klar sagen: 'Ich brauche kurz Pause.'",
                "Langsam ausatmen beruhigt."
            ),
            keyRules = listOf(
                "Gefühls-Ampel nutzen: Grün, Gelb, Rot.",
                "Wut ist erlaubt — verletzen nicht.",
                "Über schwere Gefühle mit Vertrauenspersonen sprechen."
            ),
            everydaySituation = "Es wird dir in einer Gruppe zu laut oder du merkst, dass dich etwas ärgert.",
            mission = EverydayMission(
                title = "Mein Gefühls-Check heute",
                scenario = "Prüfe heute zweimal kurz deine innere Gefühls-Ampel.",
                steps = listOf(
                    "Überlege: Steht meine Ampel gerade auf Grün, Gelb oder Rot?",
                    "Benenne dein Gefühl in einem kurzen Satz.",
                    "Tu eine kleine Sache, die dir heute richtig gut tut."
                )
            ),
            diagramType = VisualDiagramType.EMOTION_COMPASS,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit12HilfeBitten(): LearningUnit {
        val id = "u12_hilfe_bitten"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Warum ist es eine Stärke, um Hilfe zu bitten?", "Niemand weiß oder kann alles allein.", listOf("Weil du merkst, was du brauchst, und aktiv eine Lösung suchst", "Es ist peinlich", "Nur Kinder bitten um Hilfe"), 0, "Genau! Selbstständigkeit heißt auch zu wissen, wann man Hilfe holt.", 1),
            TaskBuilder.mc(id, 2, "Wie beginnst du höflich eine Frage an eine fremde Person?", "Ein freundlicher Einstieg öffnet Türen.", listOf("'Entschuldigung, könnten Sie mir bitte kurz helfen?'", "'Hey, mach mal!'", "Einfach am Arm ziehen"), 0, "Super! Mit 'Entschuldigung' und 'bitte' helfen die meisten Menschen sehr gern.", 1),
            TaskBuilder.tf(id, 3, "Wenn du eine Antwort nicht sofort verstehst, darfst du freundlich bitten, es langsamer zu wiederholen.", "Nachfragen ist völlig normal.", true, "Ja! 'Könnten Sie das bitte noch einmal langsam sagen?' funktioniert immer.", 1),
            TaskBuilder.seq(id, 4, "Bringe eine klare Bitte um Hilfe in die richtige Reihenfolge:", "Begrüßen, konkret fragen, danken.", listOf("Freundlich ansprechen ('Entschuldigung...')", "Klar sagen, wobei du Hilfe brauchst", "Am Ende 'Vielen Dank!' sagen"), "Klasse! Das wirkt sicher, höflich und verständlich.", 2),
            TaskBuilder.scenario(id, 5, "Im Supermarkt findest du die Haferflocken nicht. Wen fragst du am besten?", "Mitarbeiter kennen den Laden.", listOf("Einen Mitarbeiter oder eine Mitarbeiterin des Ladens freundlich fragen", "Ohne Einkauf nach Hause gehen", "Laut durch den Laden rufen"), 0, "Perfekt! Mitarbeiter helfen genau bei solchen Fragen gern weiter.", 1),
            TaskBuilder.mc(id, 6, "Welche Bitte ist besonders klar und leicht zu verstehen?", "Konkret sagen, was hilft.", listOf("'Können Sie mir bitte zeigen, auf welchem Gleis der Zug nach Köln fährt?'", "'Irgendwas stimmt nicht.'", "'Ich weiß nicht.'"), 0, "Super! Je genauer deine Frage, desto besser kann man dir helfen.", 2),
            TaskBuilder.tf(id, 7, "Wenn jemand gerade keine Zeit hat zu helfen, bedeutet das, dass er mich nicht mag.", "Manche Menschen sind einfach in Eile.", false, "Genau erkannt! Dann einfach lächeln, 'Kein Problem' sagen und jemand anderen fragen.", 2),
            TaskBuilder.scenario(id, 8, "Du bekommst eine Aufgabe bei der Arbeit oder in der Schule, verstehst aber Schritt 2 nicht. Was sagst du?", "Früh nachfragen spart Frust.", listOf("'Ich habe Schritt 1 verstanden. Können Sie mir Schritt 2 noch einmal zeigen?'", "Nichts sagen und eine Stunde warten", "Einfach weggehen"), 0, "Sehr professionell! Du zeigst, was schon klappt, und fragst gezielt nach.", 2),
            TaskBuilder.mc(id, 9, "Welche Hilfsmittel kannst du nutzen, wenn dir das Sprechen in einer Situation schwerfällt?", "Kommunikation hat viele Wege.", listOf("Einen kurzen Zettel, eine Handy-Notiz oder Bilder zeigen", "Einfach gar nichts tun", "Wegrennen"), 0, "Sehr praktisch! Aufgeschriebene Sätze oder Symbole sind eine tolle Unterstützung.", 1),
            TaskBuilder.tf(id, 10, "Im Bahnhof kannst du Mitarbeiter mit Uniform oder an der Information immer nach dem Weg fragen.", "Dafür sind sie da.", true, "Genau! Die Bahn-Information hilft sehr zuverlässig.", 1),
            TaskBuilder.mc(id, 11, "Was sagst du, wenn jemand dir geholfen hat?", "Dankbarkeit tut beiden gut.", listOf("'Vielen Dank für Ihre Hilfe!'", "Einfach wortlos umdrehen", "Gar nichts"), 0, "Wunderbar! Ein Danke zaubert oft ein Lächeln ins Gesicht.", 1),
            TaskBuilder.scenario(id, 12, "Du möchtest Hilfe bei einem schwierigen Brief. Was bereitest du vorher vor?", "Vorbereitung erleichtert das Gespräch.", listOf("Den Brief bereitlegen und markieren, was unklar ist", "Den Brief zu Hause vergessen", "Nichts vorbereiten"), 0, "Sehr gut mitgedacht! So kann deine Unterstützung sofort helfen.", 2),
            TaskBuilder.mc(id, 13, "Woran erkennst du auf der Straße Personen, die wahrscheinlich gerade kurz helfen können?", "Achte auf die Situation.", listOf("Menschen, die ruhig stehen, oder Mitarbeiter in einem Geschäft", "Menschen, die gerade schnell zum Zug rennen", "Autofahrer mitten auf der Straße"), 0, "Clever beobachtet! Wer ruhig steht oder im Laden arbeitet, hat eher Zeit.", 2),
            TaskBuilder.tf(id, 14, "Du darfst auch sagen, welche Art von Hilfe du NICHT möchtest — zum Beispiel wenn du es erst selbst probieren willst.", "Selbstständigkeit schützen.", true, "Ganz genau! 'Danke, ich möchte es erst selbst versuchen' ist ein toller Satz.", 2),
            TaskBuilder.mc(id, 15, "Welcher Satz hilft, wenn jemand dir etwas zu schnell erklärt?", "Tempo freundlich anpassen.", listOf("'Bitte etwas langsamer, ich möchte es mir gut merken.'", "Einfach nicken, obwohl du nichts verstehst", "Wütend werden"), 0, "Super! Die meisten Menschen freuen sich über diesen klaren Hinweis.", 1),
            TaskBuilder.scenario(id, 16, "Dein Einkauf ist zu schwer zum Tragen. Wie organisierst du Hilfe?", "Klug planen.", listOf("Einen Rucksack oder Roll-Trolley nutzen oder jemanden um Hilfe bitten", "Die schwere Tasche fallen lassen", "Nie wieder einkaufen"), 0, "Praktisch gelöst! Hilfsmittel und Unterstützung machen den Alltag leichter.", 1),
            TaskBuilder.mc(id, 17, "Was machst du, wenn du am Telefon jemanden nicht richtig verstehst?", "Offen sagen.", listOf("'Entschuldigung, die Verbindung ist leise. Können Sie das bitte wiederholen?'", "Sofort auflegen", "Einfach Ja sagen"), 0, "Richtig! Niemals einfach 'Ja' sagen, wenn du etwas nicht verstanden hast.", 2),
            TaskBuilder.tf(id, 18, "Wenn jemand dir helfen will, indem er dir einfach alles aus der Hand nimmt, darfst du freundlich sagen: 'Zeig es mir bitte, ich möchte es selbst machen.'", "So lernst du am meisten!", true, "Wunderbar! Selbst tun macht stark.", 1),
            TaskBuilder.mc(id, 19, "Wobei helfen offene Beratungsstellen (wie EUTB — Ergänzende unabhängige Teilhabeberatung)?", "Kostenlose Unterstützung für Menschen mit Behinderungen.", listOf("Sie beraten kostenlos zu Alltag, Arbeit, Wohnen und Rechten", "Sie verkaufen Kleidung", "Sie reparieren Autos"), 0, "Tolles Wissen! Die EUTB gibt es in ganz Deutschland kostenlos.", 3),
            TaskBuilder.scenario(id, 20, "Du hast dich verlaufen und dein Handy-Akku ist leer. Was tust du?", "Ruhig bleiben — Hilfe ist nah.", listOf("In eine Bäckerei, Apotheke oder ein Geschäft gehen und freundlich nach dem Weg fragen", "In Panik loslaufen", "Allein im Dunkeln warten"), 0, "Sehr sicher! Geschäfte sind immer gute, sichere Anlaufstellen.", 2),
            TaskBuilder.seq(id, 21, "Wenn du eine Erklärung nicht verstanden hast:", "Ruhig nachfragen.", listOf("Freundlich stoppen ('Moment bitte')", "Sagen: 'Können Sie es einfacher erklären?'", "Kurz in eigenen Worten wiederholen, ob es stimmt"), "Perfekt! In eigenen Worten wiederholen verhindert Missverständnisse.", 2),
            TaskBuilder.mc(id, 22, "Warum ist es gut, eine wichtige Wegbeschreibung kurz laut zu wiederholen?", "So merkst du sie dir besser.", listOf("Um sicher zu sein, dass du alles richtig verstanden hast", "Um Zeit zu verlieren", "Das bringt nichts"), 0, "Genau! 'Also erst links und dann an der Ampel rechts — stimmt das?' ist super.", 2),
            TaskBuilder.tf(id, 23, "Um Hilfe zu bitten macht dich NICHT unselbstständig — es zeigt, dass du Verantwortung übernimmst.", "Kluge Selbstständigkeit.", true, "Absolut wahr!", 1),
            TaskBuilder.scenario(id, 24, "Ein Mitarbeiter im Amt benutzt viele schwierige Fachwörter. Was darfst du sagen?", "Du hast ein Recht auf verständliche Infos.", listOf("'Bitte erklären Sie mir das in einfacher Sprache.'", "Nichts sagen und unterschreiben", "Den Raum ohne Wort verlassen"), 0, "Ganz stark! Verständliche Sprache einzufordern ist dein gutes Recht.", 2)
        )
        return LearningUnit(
            id = id, number = 12, domainId = "kommunikation",
            title = "Um Hilfe bitten",
            subtitle = "Klar, höflich und sicher nachfragen",
            easyExplanation = listOf(
                "Jeder Mensch braucht manchmal Hilfe. Danach zu fragen ist klug und mutig.",
                "Ein freundlicher Start hilft fast immer: 'Entschuldigung, können Sie mir bitte kurz helfen?'",
                "Wenn jemand zu schnell spricht, darfst du immer sagen: 'Bitte etwas langsamer.'",
                "Du darfst auch Zettel, dein Handy oder Bilder zeigen, wenn dir das Sprechen schwerfällt."
            ),
            ultraSimpleSummary = listOf(
                "Freundlich ansprechen.",
                "Kurz sagen, was ich brauche.",
                "Bei Unklarheit nachfragen.",
                "Am Ende Danke sagen."
            ),
            keyRules = listOf(
                "Niemals einfach 'Ja' sagen, wenn du etwas nicht verstanden hast.",
                "In Geschäften, Apotheken und Infos bekommst du sicher Hilfe.",
                "Du darfst auch sagen: 'Ich möchte es erst selbst probieren.'"
            ),
            everydaySituation = "Du suchst im Supermarkt ein Produkt oder brauchst am Bahnhof Hilfe beim richtigen Gleis.",
            mission = EverydayMission(
                title = "Einmal freundlich nachfragen",
                scenario = "Übe heute eine freundliche Frage im Alltag oder mit einer vertrauten Person.",
                steps = listOf(
                    "Überlege dir eine konkrete Frage (z. B. nach einem Produkt oder einer Uhrzeit).",
                    "Beginne mit 'Entschuldigung, können Sie mir bitte helfen?'",
                    "Bedanke dich am Ende freundlich."
                )
            ),
            diagramType = VisualDiagramType.COMMUNICATION_STEPS,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit13Gespraeche(): LearningUnit {
        val id = "u13_gespraeche"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Was gehört zu einem guten Gespräch?", "Sprechen und Zuhören wechseln sich ab.", listOf("Ausreden lassen und interessiert zuhören", "Immer nur selbst reden", "Auf das Handy schauen"), 0, "Genau! Ein Gespräch ist wie ein Ballspiel — jeder ist mal dran.", 1),
            TaskBuilder.mc(id, 2, "Wie begrüßt du jemanden freundlich am Morgen?", "Eine einfache Begrüßung schafft gute Stimmung.", listOf("'Guten Morgen!' oder 'Hallo, schön dich zu sehen!'", "Wortlos vorbeigehen", "Wegschauen"), 0, "Super! Ein freundlicher Gruß macht sofort eine angenehme Atmosphäre.", 1),
            TaskBuilder.tf(id, 3, "Wenn ich jemandem nicht direkt in die Augen schauen kann, kann ich trotzdem gut zuhören (z. B. durch Nicken).", "Jeder kommuniziert anders.", true, "Absolut richtig! Nicken oder ein kurzes 'Mhm' zeigt genauso gut, dass du zuhörst.", 1),
            TaskBuilder.scenario(id, 4, "Zwei Personen unterhalten sich gerade und du hast eine kurze Frage. Was tust du?", "Kurz abwarten oder höflich anklopfen.", listOf("Kurz warten bis eine Pause ist und 'Entschuldigung, darf ich kurz etwas fragen?' sagen", "Sofort laut dazwischenrufen", "Stundenlang weggehen"), 0, "Sehr höflich und respektvoll gelöst!", 2),
            TaskBuilder.mc(id, 5, "Woran merkst du, dass dein Gesprächspartner gerade etwas Wichtiges erzählt?", "Achte auf Stimme und Stimmung.", listOf("Er spricht ernst oder emotional — dann hörst du ruhig zu", "Du fängst an zu singen", "Du schaust auf die Uhr und gehst"), 0, "Genau! Ruhig zuhören ist das schönste Geschenk in einem Gespräch.", 1),
            TaskBuilder.seq(id, 6, "Ein gutes Gespräch führen:", "Begrüßen, austauschen, verabschieden.", listOf("Freundlich begrüßen ('Hallo, wie geht es dir?')", "Zuhören und selbst etwas erzählen", "Freundlich verabschieden ('Bis bald!')"), "Klasse! So gelingt fast jedes Gespräch.", 2),
            TaskBuilder.tf(id, 7, "In einem Gespräch darf man auch mal kurz nachdenken, bevor man antwortet.", "Niemand muss sofort antworten.", true, "Genau! Kurze Pausen beim Nachdenken sind völlig normal.", 1),
            TaskBuilder.mc(id, 8, "Welche Frage bringt ein Gespräch leicht ins Rollen?", "Offene, freundliche Themen.", listOf("'Wie war dein Wochenende?' oder 'Was machst du gerne in deiner Freizeit?'", "'Wie viel Geld hast du auf der Bank?'", "'Warum bist du so?'"), 0, "Tolle Gesprächsstarter! Über Freizeit, Wetter oder Hobbys reden viele gern.", 1),
            TaskBuilder.scenario(id, 9, "Du möchtest ein Gespräch freundlich beenden, weil du weiter musst. Was sagst du?", "Klar und nett verabschieden.", listOf("'Es war schön mit dir zu reden. Ich muss jetzt los — bis bald!'", "Einfach mitten im Satz weglaufen", "Nichts sagen"), 0, "Sehr freundlich und klar!", 2),
            TaskBuilder.mc(id, 10, "Wann sagt man meistens 'Sie' statt 'Du'?", "Höfliche Anrede.", listOf("Bei fremden Erwachsenen, Ärzten, Behörden oder Verkäufern", "Bei guten Freunden", "Bei Haustieren"), 0, "Richtig! Bei Fremden und Ämtern ist 'Sie' ein Zeichen von Respekt.", 1),
            TaskBuilder.tf(id, 11, "Es ist höflich, das Handy während eines wichtigen Gesprächs leise zu stellen und wegzulegen.", "Aufmerksamkeit zeigt Wertschätzung.", true, "Genau! So merkt dein Gegenüber, dass es dir wichtig ist.", 1),
            TaskBuilder.mc(id, 12, "Was machst du, wenn du ein Thema im Gespräch nicht magst?", "Du darfst das Thema wechseln.", listOf("Freundlich sagen: 'Darüber möchte ich nicht so gern reden. Lass uns über etwas anderes sprechen.'", "Wütend werden", "Alles mitmachen, obwohl es unangenehm ist"), 0, "Sehr gut! Du darfst immer mitbestimmen, worüber du sprichst.", 2),
            TaskBuilder.scenario(id, 13, "Dein Kollege erzählt begeistert von seinem neuen Fahrrad. Wie zeigst du Interesse?", "Eine kleine Rückfrage freut ihn.", listOf("'Toll! Welche Farbe hat es denn? Wo fährst du gerne?'", "'Das interessiert mich nicht.'", "Gähnen"), 0, "Super! Eine kleine Frage zeigt echtes Interesse.", 1),
            TaskBuilder.mc(id, 14, "Wie laut sprichst du in einer ruhigen Umgebung (z. B. Wartezimmer oder Bus)?", "Stimme an den Raum anpassen.", listOf("In normaler, ruhiger Zimmerlautstärke", "So laut wie auf einem Sportplatz", "Gar nicht mehr atmen"), 0, "Genau! Ruhige Lautstärke ist angenehm für alle.", 1),
            TaskBuilder.tf(id, 15, "Verschiedene Meinungen zu haben bedeutet, dass man nicht mehr befreundet sein kann.", "Man darf unterschiedlich denken.", false, "Gut gewusst! Freunde dürfen verschiedene Lieblingsfarben, Musik oder Meinungen haben.", 1),
            TaskBuilder.mc(id, 16, "Wie reagierst du respektvoll auf eine andere Meinung?", "Zuhören ohne abzuwerten.", listOf("'Ich sehe das anders, aber ich verstehe deinen Punkt.'", "'Du hast überhaupt keine Ahnung!'", "Lachen"), 0, "Sehr reif und respektvoll!", 2),
            TaskBuilder.scenario(id, 17, "Am Telefon meldet sich jemand. Wie stellst du dich am Anfang klar vor?", "Name und Anliegen nennen.", listOf("'Guten Tag, hier ist [dein Name]. Ich rufe an wegen...'", "'Hallo, wer ist da?'", "Nichts sagen"), 0, "Perfekt! So weiß die andere Person sofort, wer dran ist.", 2),
            TaskBuilder.mc(id, 18, "Was bedeutet 'ausreden lassen'?", "Warten, bis der Satz zu Ende ist.", listOf("Die andere Person ihren Gedanken zu Ende erzählen lassen", "Sofort reinreden", "Das Zimmer verlassen"), 0, "Genau! Dann hören dir andere auch lieber zu.", 1),
            TaskBuilder.tf(id, 19, "Wenn du eine Sprach- oder Kommunikationshilfe (z. B. Talker oder Bilder) nutzt, hast du genau dasselbe Recht auf geduldiges Zuhören.", "Jede Stimme zählt!", true, "Absolut! Kommunikation auf jedem Weg verdient Respekt und Zeit.", 1),
            TaskBuilder.mc(id, 20, "Wie zeigst du jemandem Wertschätzung im Alltag?", "Kleine nette Worte wirken groß.", listOf("Ein ehrliches Kompliment oder Danke sagen", "Immer nur meckern", "Ignorieren"), 0, "Wunderbar! Freundliche Worte machen den Tag heller.", 1),
            TaskBuilder.scenario(id, 21, "Du hast aus Versehen jemanden unterbrochen. Was kannst du tun?", "Kurz korrigieren ist ganz einfach.", listOf("'Entschuldigung, bitte sprich erst zu Ende!'", "Einfach lauter weiterreden", "Weggehen"), 0, "Super reagiert! Das wirkt sehr sympathisch.", 2),
            TaskBuilder.seq(id, 22, "Ein kurzes Telefonat führen:", "Vorbereiten hilft gegen Aufregung.", listOf("Stichpunkte vorher aufschreiben", "Freundlich grüßen und eigenen Namen nennen", "Antwort kurz notieren und verabschieden"), "Klasse! Mit Stichpunkten wird Telefonieren viel leichter.", 2),
            TaskBuilder.mc(id, 23, "Welcher Abstand beim Stehen ist im Gespräch mit Bekannten meistens angenehm?", "Etwa eine Armlänge.", listOf("Etwa eine Armlänge Abstand", "Nase an Nase", "Zehn Meter weit weg"), 0, "Genau! Eine Armlänge fühlt sich für die meisten Menschen wohl an.", 1),
            TaskBuilder.tf(id, 24, "Ein freundliches Lächeln wird auf der ganzen Welt verstanden.", "Körpersprache verbindet.", true, "Ja! Ein Lächeln öffnet viele Türen.", 1)
        )
        return LearningUnit(
            id = id, number = 13, domainId = "kommunikation",
            title = "Gespräche führen & zuhören",
            subtitle = "Respektvoll sprechen und gut im Kontakt bleiben",
            easyExplanation = listOf(
                "In einem guten Gespräch sprechen und hören beide Seiten abwechselnd zu.",
                "Ein freundlicher Gruß am Anfang und ein netter Abschied am Ende machen Gespräche angenehm.",
                "Du darfst dir beim Antworten Zeit lassen und auch andere Meinungen respektieren.",
                "Am Telefon hilft es sehr, dir vorher 2 bis 3 Stichpunkte aufzuschreiben."
            ),
            ultraSimpleSummary = listOf(
                "Freundlich grüßen.",
                "Ausreden lassen.",
                "Zeit zum Antworten nehmen.",
                "Freundlich verabschieden."
            ),
            keyRules = listOf(
                "Handy im Gespräch beiseitelegen.",
                "Etwa eine Armlänge Abstand halten.",
                "Bei Fremden und Ämtern 'Sie' sagen."
            ),
            everydaySituation = "Du triffst einen Nachbarn oder telefonierst, um einen Termin zu vereinbaren.",
            mission = EverydayMission(
                title = "Freundlicher Gesprächs-Start",
                scenario = "Starte heute ein kleines, freundliches Gespräch mit jemandem in deinem Umfeld.",
                steps = listOf(
                    "Begrüße die Person freundlich mit Namen oder 'Hallo'.",
                    "Stelle eine nette Frage (z. B. 'Wie geht es dir heute?').",
                    "Höre aufmerksam zu und verabschiede dich freundlich."
                )
            ),
            diagramType = VisualDiagramType.COMMUNICATION_STEPS,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit14Konflikte(): LearningUnit {
        val id = "u14_konflikte"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Kommt es manchmal vor, dass Menschen verschiedener Meinung sind oder streiten?", "Konflikte gehören zum Leben.", listOf("Ja — wichtig ist, wie wir sie friedlich lösen", "Nein, das passiert nie", "Nur böse Menschen streiten"), 0, "Genau! Streit kann passieren, und man kann lernen, ihn gut zu klären.", 1),
            TaskBuilder.mc(id, 2, "Was hilft sofort, wenn ein Streit sehr laut und hitzig wird?", "Erst abkühlen, dann reden.", listOf("Eine kurze Pause vorschlagen: 'Lass uns in 10 Minuten ruhig weiterreden'", "Noch lauter schreien", "Sachen werfen"), 0, "Super! Nach einer kurzen Pause findet man viel bessere Lösungen.", 1),
            TaskBuilder.tf(id, 3, "Beleidigungen und Schimpfwörter helfen dabei, ein Problem schneller zu lösen.", "Beleidigungen verletzen nur.", false, "Genau erkannt! Beleidigungen machen Streit schlimmer — ruhige Ich-Sätze helfen.", 1),
            TaskBuilder.seq(id, 4, "Bringe die Schritte einer friedlichen Streit-Lösung in die richtige Reihenfolge:", "Beruhigen, erklären, gemeinsam lösen.", listOf("Durchatmen und ruhig bleiben", "Sagen, was dich stört, und der anderen Person zuhören", "Gemeinsam eine faire Lösung suchen"), "Wunderbar! So fühlen sich am Ende beide ernst genommen.", 2),
            TaskBuilder.scenario(id, 5, "Dein Mitbewohner hat laute Musik an, während du schlafen möchtest. Wie sprichst du es gut an?", "Freundlich und konkret bitten.", listOf("'Ich möchte gerne schlafen. Kannst du die Musik bitte leiser machen oder Kopfhörer nutzen?'", "'Du bist so rücksichtslos!'", "Die Sicherung rausdrehen"), 0, "Sehr klar, fair und lösungsorientiert!", 2),
            TaskBuilder.mc(id, 6, "Was ist ein 'Kompromiss'?", "Beide kommen einander entgegen.", listOf("Eine Lösung, mit der beide Seiten gut leben können", "Einer gewinnt alles und der andere verliert", "Nie wieder miteinander reden"), 0, "Genau! Ein Kompromiss ist fair für alle.", 1),
            TaskBuilder.tf(id, 7, "Wenn ich einen Fehler gemacht habe, ist 'Es tut mir leid' ein starkes und mutiges Wort.", "Sich entschuldigen zeigt Größe.", true, "Absolut! Eine ehrliche Entschuldigung entspannt viele Situationen sofort.", 1),
            TaskBuilder.scenario(id, 8, "Jemand beschuldigt dich zu Unrecht, etwas kaputt gemacht zu haben. Wie bleibst du ruhig?", "Sachlich bleiben.", listOf("Ruhig sagen: 'Ich war das nicht. Lass uns gemeinsam schauen, was passiert ist.'", "Die Person schubsen", "Weglaufen und Tür knallen"), 0, "Stark und ruhig geblieben!", 2),
            TaskBuilder.mc(id, 9, "Wer kann helfen, wenn zwei Personen einen Streit allein nicht lösen können?", "Eine neutrale Person vermittelt.", listOf("Eine Vertrauensperson, Betreuerin oder ein neutraler Vermittler", "Niemand", "Immer weiterstreiten"), 0, "Genau! Eine ruhige dritte Person hilft oft, wieder miteinander zu reden.", 1),
            TaskBuilder.tf(id, 10, "Im Streit darf man die andere Person niemals schlagen, festhalten oder bedrohen.", "Gewalt ist nie eine Lösung.", true, "Ganz klar: Gewaltfreiheit gilt immer.", 1),
            TaskBuilder.mc(id, 11, "Welcher Satz startet ein klärendes Gespräch am besten?", "Ich-Botschaft statt Vorwurf.", listOf("'Ich war traurig, als du zu spät kamst. Können wir nächstes Mal kurz schreiben?'", "'Du kommst IMMER zu spät!'", "'Mir egal!'"), 0, "Perfekt! Ohne 'immer' und 'nie' hört dein Gegenüber viel besser zu.", 2),
            TaskBuilder.scenario(id, 12, "In einer Gruppe wollen drei Personen ins Kino und drei lieber bowlen. Was ist ein fairer Kompromiss?", "Abwechseln oder abstimmen.", listOf("Heute das eine machen und beim nächsten Treffen das andere", "Den Ausflug komplett absagen", "Streiten bis alle gehen"), 0, "Super gelöst! Abwechseln ist eine tolle faire Lösung.", 2),
            TaskBuilder.mc(id, 13, "Warum ist es schlecht, einen Ärger wochenlang herunterzuschlucken?", "Kleiner Ärger wird sonst riesig.", listOf("Weil er immer größer wird — früh und ruhig ansprechen ist leichter", "Herunterschlucken ist am gesündesten", "Das merkt niemand"), 0, "Genau! Früh und ruhig reden klärt Missverständnisse schnell.", 2),
            TaskBuilder.tf(id, 14, "Nach einer Versöhnung ist es gut, das alte Thema ruhen zu lassen und nach vorne zu schauen.", "Frieden pflegen.", true, "Richtig! Ein Neuanfang tut beiden gut.", 1),
            TaskBuilder.mc(id, 15, "Was bedeutet 'Zuhören im Streit'?", "Erst verstehen, dann antworten.", listOf("Herausfinden, warum die andere Person gerade verärgert ist", "Schon überlegen, wie man zurückschimpft", "Die Ohren zuhalten"), 0, "Sehr gut! Oft steckt hinter Ärger ein einfaches Missverständnis.", 2),
            TaskBuilder.scenario(id, 16, "Jemand entschuldigt sich ehrlich bei dir. Wie kannst du reagieren?", "Versöhnung annehmen (wenn du bereit bist).", listOf("'Danke für deine Entschuldigung. Es ist wieder gut.'", "Die Person auslachen", "Es ihr noch monatelang vorhalten"), 0, "Sehr fair und großzügig!", 1),
            TaskBuilder.mc(id, 17, "Was machst du, wenn jemand dich provoziert und ärgern will?", "Nicht auf die Falle hereinfallen.", listOf("Ruhig bleiben, nicht mitmachen und dich entfernen", "Sofort zurückschimpfen", "Zuschlagen"), 0, "Stark! Wer ruhig weggeht, behält die Kontrolle.", 2),
            TaskBuilder.tf(id, 18, "Manchmal braucht man nach einem Streit eine Nacht zum Drüberschlafen, bevor man wieder redet.", "Zeit hilft beim Sortieren.", true, "Genau! Am nächsten Tag sieht man vieles viel klarer.", 1),
            TaskBuilder.mc(id, 19, "Woran erkennst du ein Missverständnis?", "Zwei meinen etwas Unterschiedliches.", listOf("Beide haben etwas anderes gedacht, ohne böse Absicht", "Jemand will absichtlich streiten", "Man hat keine Uhr"), 0, "Richtig! Ein kurzes 'Wie hast du das gemeint?' löst viele Missverständnisse sofort.", 2),
            TaskBuilder.scenario(id, 20, "Du hast im Ärger etwas Unfreundliches gesagt und merkst es kurz danach. Was tust du?", "Schnell geradebiegen.", listOf("Zu der Person gehen und sagen: 'Es tut mir leid, ich war wütend und wollte das nicht so sagen.'", "So tun als wäre nichts passiert", "Die Person meiden"), 0, "Ganz stark! Ehrlich Verantwortung zu übernehmen baut Vertrauen auf.", 2),
            TaskBuilder.seq(id, 21, "Ein Missverständnis klären:", "Ruhig nachfragen.", listOf("Sagen: 'Ich bin mir unsicher, wie du das gemeint hast'", "Die Erklärung ruhig anhören", "Gemeinsam klären, was ab jetzt gilt"), "Klasse gemacht!", 2),
            TaskBuilder.mc(id, 22, "Was hilft in einer WG oder Familie, damit weniger Streit über Aufgaben entsteht?", "Klare Absprachen.", listOf("Ein gemeinsamer, sichtbarer Aufgabenplan", "Niemand macht etwas", "Jeden Tag raten, wer dran ist"), 0, "Super! Klare Regeln entlasten alle.", 1),
            TaskBuilder.tf(id, 23, "Jeder Mensch darf im Streit sagen: 'Ich brauche 5 Minuten Ruhe, dann komme ich wieder.'", "Auszeit schützt vor bösen Worten.", true, "Absolut richtig! Und wichtig: Danach auch wirklich ruhig zurückkommen.", 1),
            TaskBuilder.mc(id, 24, "Was ist das Ziel nach einem guten Klärungsgespräch?", "Wieder gut miteinander umgehen.", listOf("Beide wissen, was sie brauchen, und gehen wieder respektvoll miteinander um", "Einer muss sich schämen", "Keiner redet mehr"), 0, "Genau! Friedliche Lösungen machen Beziehungen stärker.", 1)
        )
        return LearningUnit(
            id = id, number = 14, domainId = "kommunikation",
            title = "Streit friedlich lösen",
            subtitle = "Ruhig bleiben, fair sprechen und Lösungen finden",
            easyExplanation = listOf(
                "Auch gute Freunde oder Familien sind sich manchmal uneinig. Das ist ganz normal.",
                "Wird es laut, hilft zuerst eine kurze Pause zum Durchatmen.",
                "Sprich mit Ich-Sätzen ('Ich fühle mich...', 'Ich wünsche mir...') statt mit Vorwürfen.",
                "Sucht gemeinsam einen fairen Kompromiss — oder holt eine neutrale Person zur Hilfe."
            ),
            ultraSimpleSummary = listOf(
                "Bei Ärger kurz Pause machen.",
                "Keine Schimpfwörter, keine Gewalt.",
                "Ruhig sagen, was ich brauche.",
                "Faire Lösung für beide suchen."
            ),
            keyRules = listOf(
                "Auszeit nehmen ist immer erlaubt.",
                "Nachfragen hilft gegen Missverständnisse.",
                "'Es tut mir leid' zeigt Stärke."
            ),
            everydaySituation = "Du bist mit einem Freund oder Mitbewohner uneinig und möchtest das Problem ohne Streit klären.",
            mission = EverydayMission(
                title = "Mein ruhiger Satz",
                scenario = "Übe heute einen freundlichen Ich-Satz für schwierige Momente.",
                steps = listOf(
                    "Lies den Satz laut: 'Ich brauche kurz 5 Minuten Pause, dann reden wir ruhig weiter.'",
                    "Überlege dir eine Sache, die dich manchmal stört.",
                    "Formuliere deinen Wunsch freundlich als Bitte."
                )
            ),
            diagramType = VisualDiagramType.COMMUNICATION_STEPS,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit15ArztBehoerde(): LearningUnit {
        val id = "u15_arzt_behoerde"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Welche Karte brauchst du bei jedem Arztbesuch?", "Ganz wichtig für die Anmeldung.", listOf("Die elektronische Gesundheitskarte (Krankenkassenkarte)", "Die Büchereikarte", "Eine Fahrkarte"), 0, "Genau! Die Gesundheitskarte gehört bei jedem Arzttermin in die Tasche.", 1),
            TaskBuilder.mc(id, 2, "Was hilft dir, beim Arzt keine wichtige Frage zu vergessen?", "Aufschreiben gibt Sicherheit.", listOf("Vorher deine Beschwerden und Fragen auf einen Zettel schreiben", "Alles erst im Sprechzimmer überlegen", "Gar nichts sagen"), 0, "Super! Ein kleiner Spickzettel ist bei Ärzten sehr willkommen.", 1),
            TaskBuilder.tf(id, 3, "Du darfst den Arzt oder die Ärztin bitten, alles langsam und ohne schwierige Fachwörter zu erklären.", "Du hast ein Recht darauf, alles zu verstehen.", true, "Absolut! Gute Ärzte erklären gerne einfach und verständlich.", 1),
            TaskBuilder.seq(id, 4, "Bringe den Ablauf eines Arztbesuchs in die richtige Reihenfolge:", "Anmelden, warten, sprechen.", listOf("Am Empfang anmelden und Gesundheitskarte zeigen", "Im Wartezimmer warten, bis dein Name aufgerufen wird", "Mit der Ärztin sprechen und Fragen stellen"), "Klasse! Du kennst den ganzen Ablauf sicher.", 2),
            TaskBuilder.scenario(id, 5, "Die Ärztin verschreibt dir ein Medikament. Welche Frage ist besonders wichtig?", "Sicher einnehmen.", listOf("'Wie oft am Tag und wie lange muss ich das Medikament nehmen?'", "'Welche Farbe hat die Packung?'", "Keine Frage stellen"), 0, "Sehr wichtig! Lass dir die Einnahme am besten kurz aufschreiben.", 2),
            TaskBuilder.mc(id, 6, "Was bringst du zu einem Termin beim Bürgeramt oder Jobcenter meistens mit?", "Ausweis und Einladung.", listOf("Personalausweis und den Brief mit dem Termin", "Nur eine Einkaufstüte", "Keine Papiere"), 0, "Richtig! Ausweis und Terminbrief brauchst du fast immer.", 1),
            TaskBuilder.tf(id, 7, "Du darfst zu wichtigen Terminen bei Arzt oder Amt eine Vertrauensperson zur Unterstützung mitbringen.", "Begleitung ist erlaubt und oft sehr hilfreich.", true, "Genau! Vier Ohren hören mehr als zwei.", 1),
            TaskBuilder.mc(id, 8, "Was bedeutet 'Schweigepflicht' beim Arzt?", "Deine Gesundheit ist privat.", listOf("Der Arzt darf deine Gesundheitsdaten nicht einfach an andere weitergeben", "Du darfst beim Arzt nicht sprechen", "Das Wartezimmer muss still sein"), 0, "Super gewusst! Du kannst beim Arzt offen über alles sprechen.", 2),
            TaskBuilder.scenario(id, 9, "Im Wartezimmer sitzt du schon länger und bist unsicher, ob du vergessen wurdest. Was tust du?", "Kurz freundlich nachfragen.", listOf("Freundlich am Empfang fragen: 'Entschuldigung, wie lange dauert es ungefähr noch?'", "Wortlos nach Hause gehen", "Laut schimpfen"), 0, "Sehr gut gelöst! Kurz nachfragen klärt das sofort.", 2),
            TaskBuilder.mc(id, 10, "Was ist ein 'Rezept' vom Arzt?", "Damit bekommst du Medizin.", listOf("Die Verordnung für dein Medikament in der Apotheke (oft auf deiner Gesundheitskarte)", "Ein Kochbuch", "Eine Quittung aus dem Supermarkt"), 0, "Genau! Mit der Gesundheitskarte (E-Rezept) gehst du einfach in die Apotheke.", 1),
            TaskBuilder.tf(id, 11, "Wenn du einen Termin absagen musst, rufst du möglichst einen Tag vorher an.", "Fair und zuverlässig.", true, "Richtig! Dann kann jemand anderes den Termin bekommen.", 1),
            TaskBuilder.mc(id, 12, "Welche Angaben helfen der Ärztin, dir schnell zu helfen?", "Wo, seit wann, wie stark.", listOf("Wo es wehtut, seit wann und welche Medikamente du schon nimmst", "Was du letzte Woche im Fernsehen gesehen hast", "Nur 'Mir geht es schlecht'"), 0, "Perfekt! Diese drei Angaben helfen enorm.", 2),
            TaskBuilder.scenario(id, 13, "Auf dem Amt bekommst du ein Formular mit vielen komplizierten Wörtern. Was machst du?", "Ruhe bewahren und Hilfe nutzen.", listOf("'Können Sie mir beim Ausfüllen helfen, oder darf ich es mitnehmen und mit meiner Unterstützung ausfüllen?'", "Irgendetwas ankreuzen", "Das Formular wegwerfen"), 0, "Sehr klug! Ämter müssen dir Auskunft geben und du darfst es in Ruhe ausfüllen.", 2),
            TaskBuilder.mc(id, 14, "Was ist eine 'Überweisung' beim Arzt?", "Weiterleitung an einen Facharzt.", listOf("Ein Schein vom Hausarzt für einen Besuch bei einem Facharzt", "Eine Bankzahlung", "Ein Zugticket"), 0, "Genau! Die Überweisung gibst du beim Facharzt ab.", 2),
            TaskBuilder.tf(id, 15, "Wenn du eine Kopie von einem wichtigen Bescheid oder Befund brauchst, darfst du danach fragen.", "Für deinen eigenen Ordner.", true, "Ja! So hast du alle wichtigen Unterlagen immer selbst zu Hause.", 1),
            TaskBuilder.mc(id, 16, "Was sagst du am Telefon, wenn du einen Arzttermin machen möchtest?", "Klar und kurz.", listOf("'Guten Tag, mein Name ist... Ich hätte gerne einen Termin wegen...'", "'Ich komme gleich vorbei!'", "'Hallo!' und warten"), 0, "Super! Name, Grund und mögliche Zeiten reichen völlig aus.", 1),
            TaskBuilder.scenario(id, 17, "Du hast Angst vor einer Untersuchung oder Impfung. Was hilft dir?", "Offen sagen!", listOf("Es der Ärztin oder Helferin ruhig vorher sagen: 'Ich bin etwas nervös.'", "Verstecken und nichts sagen", "Wegrennen"), 0, "Sehr mutig! Das Praxis-Team nimmt dann besonders viel Rücksicht auf dich.", 2),
            TaskBuilder.mc(id, 18, "Was bedeutet eine 'Krankschreibung' (Arbeitsunfähigkeitsbescheinigung)?", "Nachweis bei Krankheit.", listOf("Der Nachweis vom Arzt, dass du krank bist und dich erholen musst", "Eine Rechnung", "Ein Urlaubsantrag"), 0, "Genau! Informiere außerdem morgens deinen Arbeitgeber oder deine Werkstatt.", 2),
            TaskBuilder.tf(id, 19, "Auf dem Amt solltest du dir immer notieren oder mitnehmen, was genau vereinbart wurde.", "Schriftliches schützt vor Vergessen.", true, "Sehr praktisch! Eine kurze Bestätigung gibt Sicherheit.", 2),
            TaskBuilder.seq(id, 20, "Nach dem Arztbesuch:", "Alles in Ruhe umsetzen.", listOf("Rezept oder Infos sicher einstecken", "In der Apotheke das Medikament abholen", "Einnahmeplan zu Hause gut sichtbar hinlegen"), "Perfekt! So vergisst du nichts Wichtiges.", 2),
            TaskBuilder.mc(id, 21, "Was gehört in deine 'Arzt-Mappe' für wichtige Termine?", "Alles an einem Platz.", listOf("Gesundheitskarte, Impfpass, Medikamentenplan und Fragen-Zettel", "Schuhe", "Einkaufsprospekte"), 0, "Super organisiert! Mit der Arzt-Mappe bist du jederzeit bereit.", 2),
            TaskBuilder.scenario(id, 22, "Die Mitarbeiterin auf dem Amt spricht sehr schnell und du verstehst den nächsten Schritt nicht. Was tust du?", "Klar nachfragen.", listOf("'Bitte schreiben Sie mir die nächsten Schritte kurz auf.'", "Einfach gehen", "Hoffen, dass es klappt"), 0, "Großartig! Aufgeschriebene Schritte kannst du zu Hause in Ruhe lesen.", 2),
            TaskBuilder.mc(id, 23, "Wann solltest du am besten einen neuen Termin beim Arzt vereinbaren?", "Rechtzeitig planen.", listOf("Frühzeitig — bei Kontrollterminen oft schon einige Wochen vorher", "Erst wenn die Praxis schon geschlossen ist", "Gar nicht"), 0, "Genau! Früh planen spart lange Wartezeiten.", 1),
            TaskBuilder.tf(id, 24, "Du hast bei Arzt und Behörde immer das Recht, respektvoll und auf Augenhöhe behandelt zu werden.", "Selbstverständlich!", true, "Ganz genau! Respekt und Barrierefreiheit stehen dir zu.", 1)
        )
        return LearningUnit(
            id = id, number = 15, domainId = "kommunikation",
            title = "Bei Arzt & Amt sprechen",
            subtitle = "Gut vorbereitet zu wichtigen Terminen gehen",
            easyExplanation = listOf(
                "Termine beim Arzt oder beim Amt können aufregend sein. Gute Vorbereitung gibt dir Ruhe.",
                "Packe immer deine Gesundheitskarte oder deinen Ausweis und einen kleinen Fragen-Zettel ein.",
                "Du darfst jederzeit um einfache Sprache bitten und eine Vertrauensperson mitnehmen.",
                "Lass dir wichtige Schritte oder Einnahmepläne kurz aufschreiben."
            ),
            ultraSimpleSummary = listOf(
                "Karte und Ausweis einpacken.",
                "Fragen vorher aufschreiben.",
                "Um einfache Sprache bitten.",
                "Gerne eine Begleitung mitnehmen."
            ),
            keyRules = listOf(
                "Beim Arzt gilt Schweigepflicht.",
                "Offen sagen, wenn man nervös ist.",
                "Termine rechtzeitig absagen, falls etwas dazwischenkommt."
            ),
            everydaySituation = "Du hast nächste Woche einen Termin bei der Hausärztin oder beim Bürgeramt.",
            mission = EverydayMission(
                title = "Meine Termin-Mappe packen",
                scenario = "Bereite heute eine kleine Mappe für deinen nächsten Arzt- oder Behördentermin vor.",
                steps = listOf(
                    "Prüfe, wo deine Gesundheitskarte und dein Ausweis liegen.",
                    "Schreibe eine Frage auf, die du beim nächsten Termin stellen möchtest.",
                    "Überlege, ob du alleine gehen oder jemanden mitnehmen möchtest."
                )
            ),
            diagramType = VisualDiagramType.COMMUNICATION_STEPS,
            illustrationRes = img,
            tasks = tasks
        )
    }
}
