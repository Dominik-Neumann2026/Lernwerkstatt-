package com.example.data.curriculum

import com.example.R
import com.example.model.EverydayMission
import com.example.model.LearningUnit
import com.example.model.VisualDiagramType

object SicherheitCurriculum {
    private val img = R.drawable.img_domain_alltag_sicherheit_1796892597218

    val units: List<LearningUnit> = listOf(
        buildUnit06Notruf(),
        buildUnit07Brandschutz(),
        buildUnit08ErsteHilfe(),
        buildUnit09GrenzenNein(),
        buildUnit10GefahrenHaus()
    )

    private fun buildUnit06Notruf(): LearningUnit {
        val id = "u06_notruf"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Welche Nummer rufst du bei Feuer oder einem medizinischen Notfall an?", "Feuerwehr und Rettungsdienst.", listOf("112", "11880", "123"), 0, "Genau! Die 112 gilt für Feuerwehr und Krankenwagen in ganz Europa.", 1, "Notruf"),
            TaskBuilder.mc(id, 2, "Welche Nummer rufst du an, wenn du dringend die Polizei brauchst?", "Bei Gefahr, Einbruch oder Überfall.", listOf("110", "1120", "999"), 0, "Richtig! Die 110 verbindet dich direkt mit der Polizei.", 1, "Notruf"),
            TaskBuilder.tf(id, 3, "Ein Notruf unter 112 und 110 ist immer kostenlos — auch ohne Guthaben auf dem Handy.", "Hilfe kostet kein Geld.", true, "Genau! Notrufe sind immer kostenlos.", 1),
            TaskBuilder.mc(id, 4, "Welche Frage ist am Telefon beim Notruf am ALLERWICHTIGSTEN?", "Die Helfer müssen wissen, wohin sie fahren sollen.", listOf("WO ist der Notfall passiert?", "Welches Wetter ist morgen?", "Was ist dein Lieblingsessen?"), 0, "Super! Der Ort (WO) ist am wichtigsten, damit sofort Hilfe losfahren kann.", 1),
            TaskBuilder.seq(id, 5, "Bringe die Schritte bei einem Notruf in die richtige Reihenfolge:", "Wählen, erklären, dranbleiben.", listOf("112 oder 110 wählen", "Ruhig sagen: WO es ist und WAS passiert ist", "Am Telefon warten, bis die Leitstelle auflegt"), "Wunderbar! Du weißt genau, wie ein sicherer Notruf abläuft.", 2),
            TaskBuilder.tf(id, 6, "Beim Notruf darfst du sofort wieder auflegen, sobald du deinen Namen gesagt hast.", "Die Leitstelle hat vielleicht noch Rückfragen.", false, "Sehr gut gemerkt! Immer auf Rückfragen warten und erst auflegen, wenn die Person es sagt.", 1),
            TaskBuilder.scenario(id, 7, "Jemand stürzt auf der Straße, blutet stark und steht nicht wieder auf. Wen rufst du an?", "Medizinischer Notfall!", listOf("112 anrufen und bei der Person bleiben", "Einfach weitergehen", "Nur ein Foto machen"), 0, "Stark gehandelt! 112 rufen und ruhig bei der Person bleiben rettet Leben.", 2),
            TaskBuilder.mc(id, 8, "Welche 5 W-Fragen helfen beim Notruf?", "Wo, Was, Wie viele, Welche Verletzungen, Warten.", listOf("Wo, Was, Wie viele, Welche Verletzung, Warten", "Wann, Wohin, Wieso, Weshalb, Warum", "Werbung, Wetter, Woche, Wunsch, Weg"), 0, "Genau! Und keine Sorge: Die Person am Telefon stellt dir alle Fragen Schritt für Schritt.", 2),
            TaskBuilder.scenario(id, 9, "Du siehst, wie jemand nachts versucht, eine fremde Tür aufzubrechen. Wen rufst du an?", "Gehe an einen sicheren Ort und rufe Hilfe.", listOf("Abstand halten und 110 (Polizei) anrufen", "Allein gegen die Person kämpfen", "Nichts tun"), 0, "Sehr sicher! Deine eigene Sicherheit geht vor — Abstand halten und 110 wählen.", 2),
            TaskBuilder.tf(id, 10, "Wenn du vor Aufregung stotterst oder langsam sprichst, hilft dir die Notruf-Leitstelle trotzdem geduldig.", "Die Mitarbeiter sind genau dafür geschult.", true, "Ja! Du musst keine Angst haben — sie fragen ruhig nach.", 1),
            TaskBuilder.mc(id, 11, "Wo kannst du deine eigene Adresse bereitlegen, damit du sie im Notfall sofort ablesen kannst?", "Ein gut sichtbarer Zettel.", listOf("Auf einem Notfall-Zettel neben dem Telefon oder im Handy", "Versteckt im Keller", "Nirgendwo"), 0, "Tolle Idee! Im Stress vergisst man leicht die Hausnummer — ein Zettel hilft sofort.", 1),
            TaskBuilder.scenario(id, 12, "Du hast leichte Schnupfen-Beschwerden am Wochenende, aber keine Lebensgefahr. Rufst du 112 an?", "Für normale Krankheiten gibt es eine andere Nummer.", listOf("Nein, dafür gibt es den ärztlichen Bereitschaftsdienst 116 117", "Ja, sofort 112 mit Blaulicht", "110 anrufen"), 0, "Super gewusst! 112 ist für echte Notfälle, 116 117 für den ärztlichen Bereitschaftsdienst.", 3),
            TaskBuilder.mc(id, 13, "Was tust du, wenn du unterwegs bist und die genaue Straße nicht kennst?", "Schau dich nach Hinweisen um.", listOf("Straßenschilder, Hausnummern oder bekannte Läden in der Nähe nennen", "Sofort auflegen", "Irgendeinen Namen erfinden"), 0, "Sehr gut! Läden, Bushaltestellen oder Straßenschilder helfen den Rettern enorm.", 2),
            TaskBuilder.tf(id, 14, "Aus Spaß bei 112 oder 110 anzurufen ist verboten und gefährlich.", "Die Leitung muss für echte Notfälle frei bleiben.", true, "Genau! Scherzanrufe blockieren Hilfe für Menschen in Gefahr.", 1),
            TaskBuilder.mc(id, 15, "Was ist die Nora-Notruf-App?", "Eine offizielle barrierefreie Hilfe.", listOf("Eine offizielle Notruf-App, mit der man auch ohne Sprechen Hilfe rufen kann", "Ein Musikspiel", "Eine Wetter-App"), 0, "Sehr gut zu wissen! Sie hilft besonders Menschen, die nicht oder schwer sprechen können.", 2),
            TaskBuilder.scenario(id, 16, "In deiner Wohnung riecht es plötzlich stark nach Gas oder Rauch. Was machst du?", "Erst sicher raus!", listOf("Sofort die Wohnung verlassen und von draußen 112 anrufen", "Ein Streichholz anzünden zum Schauen", "Das Fenster schließen und schlafen gehen"), 0, "Lebenswichtig und genau richtig! Sofort raus und von draußen 112 rufen.", 3),
            TaskBuilder.mc(id, 17, "Wen kannst du im Notfall außerdem auf der Straße um Hilfe bitten?", "Andere Menschen können mithelfen.", listOf("Passanten deutlich ansprechen: 'Bitte helfen Sie mir, rufen Sie 112!'", "Leise vor dich hin flüstern", "Wegrennen"), 0, "Sehr gut! Eine Person direkt anzusprechen wirkt am besten.", 2),
            TaskBuilder.tf(id, 18, "Wenn du aus Versehen die 112 gewählt hast, solltest du einfach still auflegen.", "Besser kurz Bescheid sagen.", false, "Genau! Bleib kurz dran und sag freundlich: 'Entschuldigung, ich habe mich verwählt, alles ist in Ordnung.'", 2),
            TaskBuilder.mc(id, 19, "Was hilft dem Rettungswagen, dein Haus schnell zu finden?", "Mach es sichtbar.", listOf("Licht anmachen oder jemanden vor der Tür winken lassen", "Alle Lichter ausmachen", "Die Klingel abkleben"), 0, "Toller Tipp! Ein kurzes Zeichen an der Tür spart wertvolle Minuten.", 2),
            TaskBuilder.scenario(id, 20, "Ein Familienmitglied bekommt plötzlich starke Brustschmerzen und Atemnot. Was tust du?", "Keine Zeit verlieren!", listOf("Sofort 112 anrufen und ruhig bleiben", "Bis morgen warten", "Erst eine Stunde spazieren gehen"), 0, "Genau richtig! Bei Brustschmerzen oder Atemnot immer sofort 112.", 2),
            TaskBuilder.seq(id, 21, "Ein Unfall auf der Straße — deine ersten Schritte:", "Erst schützen, dann helfen.", listOf("Auf eigene Sicherheit achten (Verkehr prüfen)", "Verletzte Person ansprechen", "112 anrufen und Hilfe holen"), "Sehr sicher und umsichtig gelöst!", 2),
            TaskBuilder.mc(id, 22, "Welche Nummer gilt auch im Urlaub in anderen EU-Ländern?", "Einheitlicher Europa-Notruf.", listOf("112", "000", "555"), 0, "Genau! Die 112 funktioniert in der ganzen Europäischen Union.", 2),
            TaskBuilder.tf(id, 23, "Im Handy kann man wichtige Notfallkontakte (ICE) einspeichern.", "Das hilft Rettern im Notfall.", true, "Sehr praktisch! So wissen Helfer, wen sie informieren können.", 1),
            TaskBuilder.scenario(id, 24, "Du weißt im Schreck nicht mehr, ob 110 oder 112 richtig ist. Was machst du?", "Beide Stellen arbeiten zusammen.", listOf("Trotzdem anrufen — die Leitstelle leitet dich sofort richtig weiter", "Gar nicht anrufen", "Eine Stunde überlegen"), 0, "Wichtig zu wissen! Hauptsache du rufst Hilfe — 110 und 112 helfen sich gegenseitig.", 1)
        )
        return LearningUnit(
            id = id, number = 6, domainId = "sicherheit",
            title = "Notruf 112 & 110",
            subtitle = "Schnell und ruhig Hilfe rufen",
            easyExplanation = listOf(
                "Bei einem Notfall musst du nicht allein bleiben. Ein kostenloser Anruf bringt sofort Hilfe.",
                "112 ruft Feuerwehr und Krankenwagen — bei Feuer, Unfall oder schwerer Krankheit.",
                "110 ruft die Polizei — bei Gefahr, Einbruch oder wenn dich jemand bedroht.",
                "Am wichtigsten ist: Sage zuerst WO du bist. Lege erst auf, wenn die Person am Telefon es sagt."
            ),
            ultraSimpleSummary = listOf(
                "112 = Feuerwehr & Krankenwagen.",
                "110 = Polizei.",
                "Immer kostenlos.",
                "Erst sagen: WO bist du? Dann warten."
            ),
            keyRules = listOf(
                "WO ist es passiert? WAS ist passiert? WARTEN auf Rückfragen.",
                "Eigene Adresse gut sichtbar notieren.",
                "116 117 für normale Arzt-Hilfe am Wochenende."
            ),
            everydaySituation = "Du beobachtest einen Unfall oder merkst Rauch im Flur und möchtest schnell Hilfe holen.",
            mission = EverydayMission(
                title = "Meine Notfall-Karte",
                scenario = "Schreibe heute deine Adresse und die Nummern 112 & 110 gut sichtbar auf eine Karte.",
                steps = listOf(
                    "Notiere 112 (Feuerwehr/Arzt) und 110 (Polizei).",
                    "Schreibe deine vollständige Adresse und Etage darunter.",
                    "Speichere eine Vertrauensperson als Notfallkontakt im Handy."
                )
            ),
            diagramType = VisualDiagramType.EMERGENCY_NUMBERS,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit07Brandschutz(): LearningUnit {
        val id = "u07_brandschutz"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Wovor warnt ein Rauchmelder an der Zimmerdecke?", "Sein lauter Piepton rettet Leben.", listOf("Vor Rauch und Feuer — auch im Schlaf", "Vor Regen draußen", "Vor leerem Kühlschrank"), 0, "Genau! Im Schlaf riechen Menschen keinen Rauch — der Rauchmelder weckt dich sofort.", 1),
            TaskBuilder.mc(id, 2, "Wenn es brennt und du das Haus verlässt: Nimmst du den Aufzug oder die Treppe?", "Aufzüge können stecken bleiben.", listOf("Immer die Treppe", "Immer den Aufzug", "Aus dem hohen Fenster springen"), 0, "Richtig! Bei Feuer niemals den Aufzug benutzen — immer die Treppe nehmen.", 1),
            TaskBuilder.tf(id, 3, "Bei Feuer gilt: Menschenleben gehen IMMER vor — lasse Sachen einfach zurück.", "Deine Sicherheit ist das Wichtigste.", true, "Absolut richtig! Taschen, Handy oder Geld sind ersetzbar — du nicht.", 1),
            TaskBuilder.seq(id, 4, "Es riecht nach Rauch in der Wohnung. Bringe die Schritte in die richtige Reihenfolge:", "Warnen, rausgehen, 112 rufen.", listOf("Alle Personen in der Wohnung warnen", "Wohnung sofort verlassen und Tür hinter dir schließen", "Draußen in Sicherheit die 112 anrufen"), "Perfekt! Geschlossene Türen bremsen Rauch und Feuer.", 2),
            TaskBuilder.scenario(id, 5, "Im Treppenhaus ist dichter Rauch. Was machst du?", "Gehe niemals in dichten Rauch hinein!", listOf("In der Wohnung bleiben, Tür schließen, am Fenster bemerkbar machen und 112 rufen", "Durch den dichten Rauch rennen", "Sich unter dem Bett verstecken"), 0, "Sehr wichtig! Nicht verstecken — am Fenster winken und 112 sagen, in welchem Raum du bist.", 3),
            TaskBuilder.mc(id, 6, "Was machst du mit brennenden Kerzen, wenn du das Zimmer verlässt?", "Offenes Feuer nie allein lassen.", listOf("Kerzen immer auspusten", "Sie einfach weiterbrennen lassen", "Ein Tuch darüber legen"), 0, "Genau! Kerzen brennen nur, wenn du im Zimmer bist.", 1),
            TaskBuilder.tf(id, 7, "Rauch steigt nach oben. Wenn Rauch im Raum ist, ist die Luft nahe am Boden etwas besser.", "Geduckt bewegen hilft.", true, "Gut gewusst! Tief bleiben schützt vor giftigem Rauch.", 2),
            TaskBuilder.mc(id, 8, "Warum schließt man beim Rausgehen die Tür hinter sich (ohne abzuschließen)?", "Feuer braucht Luft.", listOf("Damit sich Rauch und Feuer langsamer ausbreiten", "Damit die Feuerwehr nicht rein kann", "Aus Langeweile"), 0, "Super! Eine geschlossene Tür hält Rauch viele Minuten zurück.", 2),
            TaskBuilder.scenario(id, 9, "Dein Rauchmelder piept einmal alle paar Minuten ganz kurz, aber es gibt keinen Rauch. Was bedeutet das oft?", "Er braucht neue Energie.", listOf("Die Batterie ist fast leer und muss gewechselt werden", "Er ist kaputt und kommt in den Müll", "Einfach abdecken"), 0, "Gut erkannt! Batterie wechseln oder Vermieter/Betreuer Bescheid sagen.", 2),
            TaskBuilder.mc(id, 10, "Was darf NICHT auf einer elektrischen Heizung oder einem Toaster liegen?", "Hitze entzündet Stoffe.", listOf("Handtücher, Kleidung oder Papier", "Gar nichts", "Luft"), 0, "Genau! Abstand zu heißen Geräten verhindert Brände.", 1),
            TaskBuilder.tf(id, 11, "Fluchtwege und Haustüren müssen immer frei bleiben — keine Kisten oder Fahrräder davor stellen.", "Im Notfall muss man schnell raus.", true, "Richtig! Freie Wege können Leben retten.", 1),
            TaskBuilder.mc(id, 12, "Welches grüne Schild zeigt dir in Gebäuden den sicheren Weg nach draußen?", "Grünes Schild mit laufender Figur.", listOf("Das grüne Notausgangs-Schild", "Ein rotes Stoppschild", "Ein blaues Park-Schild"), 0, "Super! Folge im Notfall immer den grünen Notausgangs-Pfeilen.", 1),
            TaskBuilder.scenario(id, 13, "Eine Mehrfachsteckdose wird warm oder knistert seltsam. Was machst du?", "Defekte Kabel können Feuer auslösen.", listOf("Geräte abschalten, Stecker ziehen und nicht mehr benutzen", "Noch mehr Geräte einstecken", "Mit einer Decke zudecken"), 0, "Sehr aufmerksam! Defekte Steckdosen sofort aussortieren.", 2),
            TaskBuilder.mc(id, 14, "Warum steckt man nicht mehrere Mehrfachsteckdosen hintereinander?", "Zu viel Strom auf einer Leitung.", listOf("Weil die Leitung überhitzen und brennen kann", "Weil der Strom dann langsamer fließt", "Weil es nicht schön aussieht"), 0, "Genau! Immer nur eine Mehrfachsteckdose direkt in die Wand.", 2),
            TaskBuilder.tf(id, 15, "LED-Teelichter sind eine sehr sichere Alternative zu echten Kerzen.", "Kein offenes Feuer, gemütliches Licht.", true, "Tolle Idee! LED-Kerzen sehen schön aus und können nichts anzünden.", 1),
            TaskBuilder.mc(id, 16, "Was machst du, wenn du draußen in Sicherheit bist und die Feuerwehr kommt?", "Zeige dich klar.", listOf("Dich melden und sagen, ob noch jemand im Haus ist", "Wieder ins brennende Haus laufen", "Wegfahren"), 0, "Sehr wichtig! Niemals wieder ins brennende Haus zurücklaufen.", 2),
            TaskBuilder.scenario(id, 17, "Ein kleines Feuer in der Wohnung ist schon größer als ein Papierkorb. Was tust du?", "Nicht selbst riskieren!", listOf("Sofort rausgehen, Tür zu und 112 rufen", "Lange nach einem Eimer suchen", "Fenster weit aufreißen"), 0, "Genau! Nur winzige Anfangsbrände ohne Risiko — sonst sofort raus und 112.", 2),
            TaskBuilder.mc(id, 18, "In welchen Räumen hängen Rauchmelder besonders wichtig?", "Dort, wo du schläfst und rausgehst.", listOf("Schlafzimmer und Flur", "Im Kühlschrank", "Im Briefkasten"), 0, "Richtig! Schlafzimmer und Fluchtweg (Flur) sind Pflicht.", 1),
            TaskBuilder.tf(id, 19, "Feuerzeuge und Streichhölzer gehören sicher weggelegt und niemals in die Nähe von Kindern.", "Sichere Aufbewahrung verhindert Unfälle.", true, "Stimmt genau!", 1),
            TaskBuilder.seq(id, 20, "Wenn das Treppenhaus verraucht ist und du nicht raus kannst:", "Ruhe bewahren und sichtbar bleiben.", listOf("Wohnungstür fest schließen und Ritzen mit feuchtem Tuch abdichten", "Zum Fenster gehen und öffnen", "112 anrufen und durch Rufen/Winken auf dich aufmerksam machen"), "Wunderbar gemerkt! So findet die Feuerwehr dich schnell.", 3),
            TaskBuilder.mc(id, 21, "Warum sollte das Ladegerät vom Handy nicht unter dem Kopfkissen liegen?", "Es entsteht Wärme.", listOf("Weil sich Hitze stauen und ein Brand entstehen kann", "Weil der Akku dann schneller voll wird", "Weil das Handy dann lauter klingelt"), 0, "Sehr guter Alltagstipp! Handy immer auf einer festen, freien Fläche laden.", 2),
            TaskBuilder.scenario(id, 22, "Du besuchst ein neues Gebäude oder eine Werkstatt. Worauf kannst du kurz achten?", "Orientierung gibt Ruhe.", listOf("Wo der nächste grüne Notausgang ist", "Wo die teuersten Lampen hängen", "Wie viele Fenster es gibt"), 0, "Sehr umsichtig! Ein kurzer Blick auf den Notausgang gibt Sicherheit.", 1),
            TaskBuilder.mc(id, 23, "Wie prüfst du einmal im Jahr, ob dein Rauchmelder funktioniert?", "Es gibt einen Knopf in der Mitte.", listOf("Kurz auf den Prüf-Knopf drücken, bis es piept", "Feuer darunter machen", "Ihn mit Wasser besprühen"), 0, "Genau! Einmal kurz drücken genügt — niemals echtes Feuer dafür benutzen.", 2),
            TaskBuilder.tf(id, 24, "Nach dem Verlassen des Hauses triffst du dich mit Mitbewohnern an einem festen Sammelplatz draußen.", "So sieht man sofort, dass alle sicher sind.", true, "Perfekt! Ein bekannter Treffpunkt draußen gibt allen Ruhe.", 1)
        )
        return LearningUnit(
            id = id, number = 7, domainId = "sicherheit",
            title = "Brandschutz & Rauchmelder",
            subtitle = "Gefahren vermeiden und sicher handeln",
            easyExplanation = listOf(
                "Rauchmelder warnen dich mit einem lauten Ton, sobald Rauch entsteht.",
                "Brennt es, verlässt du sofort die Wohnung über die Treppe — niemals mit dem Aufzug!",
                "Schließe Türen hinter dir, nimm keine Gegenstände mit und rufe draußen die 112.",
                "Ist der Flur voller Rauch, bleibe im Zimmer, schließe die Tür, gehe ans Fenster und rufe 112."
            ),
            ultraSimpleSummary = listOf(
                "Bei Rauchmelder: Sofort raus!",
                "Immer Treppe, kein Aufzug.",
                "Tür hinter dir schließen.",
                "Draußen 112 anrufen."
            ),
            keyRules = listOf(
                "Kerzen beim Verlassen des Raums immer auspusten.",
                "Keine Mehrfachsteckdosen ineinander stecken.",
                "Fluchtwege immer frei halten."
            ),
            everydaySituation = "Der Rauchmelder schlägt Alarm oder du möchtest deine Wohnung sicher vor Brandgefahren machen.",
            mission = EverydayMission(
                title = "Mein Brandschutz-Rundgang",
                scenario = "Schau dich heute 3 Minuten lang in deiner Wohnung um.",
                steps = listOf(
                    "Prüfe, ob deine Fluchtwege (Flur & Haustür) frei sind.",
                    "Schau, wo dein Rauchmelder hängt.",
                    "Lege fest, wo dein sicherer Treffpunkt draußen vor dem Haus ist."
                )
            ),
            diagramType = VisualDiagramType.FIRE_AND_HOME_SAFETY,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit08ErsteHilfe(): LearningUnit {
        val id = "u08_erste_hilfe"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Was ist bei jeder Ersten Hilfe der ALLERERSTE Gedanke?", "Nur wer selbst sicher ist, kann helfen.", listOf("Auf die eigene Sicherheit achten", "Sofort losrennen ohne zu schauen", "Wegschauen"), 0, "Genau! Prüfe erst kurz, ob du selbst sicher bist.", 1),
            TaskBuilder.mc(id, 2, "Du hast dich leicht am Finger geschnitten und es blutet etwas. Was hilft?", "Sauber machen und schützen.", listOf("Mit sauberem Wasser abspülen und ein Pflaster aufkleben", "Erde darauf reiben", "Mit schmutzigem Tuch verbinden"), 0, "Super! Sauberes Wasser und ein Pflaster schützen kleine Wunden.", 1),
            TaskBuilder.tf(id, 3, "Niemand kann bei Erster Hilfe etwas falsch machen — außer gar nichts zu tun.", "Schon Trösten und 112 rufen ist tolle Hilfe.", true, "Genau! Ruhig ansprechen und Hilfe holen ist oft der wichtigste Schritt.", 1),
            TaskBuilder.seq(id, 4, "Eine Person liegt auf dem Boden. Bringe die Schritte in die richtige Reihenfolge:", "Ansprechen, Atmung prüfen, Hilfe holen.", listOf("Person laut ansprechen und vorsichtig an der Schulter berühren", "Prüfen, ob die Person normal atmet", "112 anrufen und bei der Person bleiben"), "Stark gemacht! Das ist die sichere Grundregel der Ersten Hilfe.", 2),
            TaskBuilder.scenario(id, 5, "Du hast Nasenbluten. Wie hältst du deinen Kopf am besten?", "Das Blut soll nach vorne abfließen.", listOf("Kopf leicht nach vorne beugen und ein kühles Tuch in den Nacken legen", "Kopf weit in den Nacken legen", "Auf den Rücken legen"), 0, "Sehr gut gewusst! Kopf nach vorne verhindert, dass Blut in den Hals läuft.", 2),
            TaskBuilder.mc(id, 6, "Was gehört in eine kleine Haus-Apotheke?", "Grundausstattung für kleine Missgeschicke.", listOf("Pflaster, Mullbinden, Desinfektionsspray und Kühlpack", "Alte Zeitungen", "Süßigkeiten"), 0, "Perfekt! Damit bist du für kleine Verletzungen gut ausgerüstet.", 1),
            TaskBuilder.tf(id, 7, "Wenn jemand bewusstlos ist, aber noch normal atmet, hilft die stabile Seitenlage.", "So bleiben die Atemwege frei.", true, "Richtig! Die stabile Seitenlage hält Mund und Hals frei.", 2),
            TaskBuilder.mc(id, 8, "Was machst du bei einer kleinen Beule oder Prellung am Knie?", "Kühlen lindert Schwellungen.", listOf("Mit einem in ein Tuch gewickelten Kühlpack vorsichtig kühlen", "Ganz heiß baden", "Fest darauf drücken"), 0, "Genau! Immer ein Tuch zwischen Kühlpack und Haut legen.", 1),
            TaskBuilder.scenario(id, 9, "Einer Freundin wird an einem heißen Tag plötzlich schwindelig. Was hilft ihr sofort?", "Schatten, hinlegen und trinken.", listOf("In den Schatten bringen, hinsetzen oder Beine hochlegen und Wasser geben", "In der prallen Sonne stehen lassen", "Schnell rennen lassen"), 0, "Super reagiert! Schatten, Ruhe und Wasser helfen dem Kreislauf.", 2),
            TaskBuilder.mc(id, 10, "Wofür sind die dünnen Einmal-Handschuhe im Verbandskasten?", "Schutz für Helfer und Verletzte.", listOf("Sie schützen dich und die verletzte Person vor Keimen und Blut", "Sie sind zum Kochen", "Sie halten im Winter warm"), 0, "Richtig! Handschuhe schützen beide Seiten.", 1),
            TaskBuilder.tf(id, 11, "Bei einer starken Blutung drückst du eine saubere Kompresse fest auf die Wunde und rufst 112.", "Druck stoppt Blutverlust.", true, "Sehr wichtig und genau richtig!", 2),
            TaskBuilder.mc(id, 12, "Was machst du, wenn eine Person nach einem Sturz sagt, dass ihr der Rücken sehr wehtut?", "Nicht unnötig bewegen.", listOf("Die Person ruhig liegen lassen, zudecken und 112 anrufen", "Sie sofort hochziehen", "Sie laufen lassen"), 0, "Sehr umsichtig! Bei Rückenschmerzen nicht unnötig bewegen.", 2),
            TaskBuilder.scenario(id, 13, "Eine Zecke hat sich nach einem Spaziergang auf deinem Arm festgebissen. Was tust du?", "Vorsichtig entfernen, nicht quetschen.", listOf("Mit einer Zeckenkarte gerade herausziehen oder jemanden um Hilfe bitten", "Öl oder Klebstoff darauf tropfen", "Einfach warten, bis sie abfällt"), 0, "Genau! Kein Öl verwenden, Stelle merken und bei rotem Kreis zum Arzt gehen.", 3),
            TaskBuilder.mc(id, 14, "Warum ist eine gold-silberne Rettungsdecke im Verbandskasten?", "Wärme schützt Verletzte.", listOf("Sie schützt verletzte Menschen vor Kälte oder starker Sonne", "Sie ist ein Tischtuch", "Sie ist Geschenkpapier"), 0, "Prima! Verletzte frieren schnell — Zudecken tut gut.", 2),
            TaskBuilder.tf(id, 15, "Wenn eine verletzte Person Angst hat, hilft es sehr, ruhig mit ihr zu sprechen und ihre Hand zu halten.", "Menschliche Nähe beruhigt.", true, "Absolut! Deine ruhige Stimme ist wertvolle Erste Hilfe.", 1),
            TaskBuilder.mc(id, 16, "Wann solltest du bei einer Wunde lieber zum Arzt gehen?", "Wenn sie tief oder stark verschmutzt ist.", listOf("Wenn die Wunde tief ist, nicht aufhört zu bluten oder sich entzündet", "Bei jedem winzigen Kratzer", "Niemals"), 0, "Richtig eingeschätzt! Bei Unsicherheit immer ärztlichen Rat holen.", 2),
            TaskBuilder.scenario(id, 17, "Dir kommt Putzmittel ins Auge. Was tust du sofort?", "Sofort ausspülen!", listOf("Das Auge sofort lange mit viel klarem Wasser ausspülen und Hilfe/112 holen", "Fest am Auge reiben", "Einfach abwarten"), 0, "Lebenswichtig! Viel klares Wasser spült die Flüssigkeit heraus.", 3),
            TaskBuilder.mc(id, 18, "Was bedeutet das Zeichen mit dem weißen Kreuz auf grünem Grund?", "Internationales Symbol für Hilfe.", listOf("Erste Hilfe / Verbandskasten", "Bushaltestelle", "Eingang zum Kino"), 0, "Genau! Dort findest du Erste-Hilfe-Material.", 1),
            TaskBuilder.tf(id, 19, "Auf dem Pflaster fasst man die weiße Wundauflage in der Mitte möglichst nicht mit den Fingern an.", "Sie soll sauber bleiben.", true, "Genau! Nur an den Klebestreifen außen anfassen.", 1),
            TaskBuilder.seq(id, 20, "Ein Pflaster sauber aufkleben:", "Sauber, trocken, geschützt.", listOf("Hände waschen und kleine Wunde kurz abspülen", "Haut um die Wunde vorsichtig trocknen", "Pflaster aufkleben, ohne die Mitte zu berühren"), "Klasse! So hält das Pflaster gut und die Wunde heilt sauber.", 2),
            TaskBuilder.mc(id, 21, "Warum sollte eine Person nach einem Wespenstich im Mund oder Hals sofort 112 rufen?", "Schwellungen im Hals können gefährlich sein.", listOf("Weil der Hals anschwellen und das Atmen erschweren kann", "Weil es nur kurz kitzelt", "Das ist egal"), 0, "Sehr wichtig! Bei Stichen im Mund/Hals sofort 112 und vorsichtig Eis lutschen.", 3),
            TaskBuilder.scenario(id, 22, "Du bist allein und fühlst dich sehr unsicher beim Helfen. Was kannst du tun?", "Hol dir Unterstützung!", listOf("Laut andere Menschen ansprechen und 112 anrufen — die Leitstelle leitet dich an", "Weglaufen", "Die Augen schließen"), 0, "Genau! Die Leitstelle bleibt am Telefon und erklärt dir jeden Schritt.", 1),
            TaskBuilder.mc(id, 23, "Woran erkennst du, ob ein Verbandskasten aktuell ist?", "Auf der Packung steht ein Datum.", listOf("Am Haltbarkeitsdatum auf der Verpackung", "An der Farbe der Tasche", "Am Gewicht"), 0, "Richtig! Sterile Verbände haben ein Ablaufdatum.", 2),
            TaskBuilder.tf(id, 24, "Regelmäßig genug Wasser zu trinken hilft an heißen Tagen gegen Kreislaufprobleme.", "Vorbeugen ist die beste Hilfe.", true, "Genau! Besonders im Sommer immer eine Wasserflasche mitnehmen.", 1)
        )
        return LearningUnit(
            id = id, number = 8, domainId = "sicherheit",
            title = "Erste Hilfe im Alltag",
            subtitle = "Ruhig helfen bei kleinen und großen Verletzungen",
            easyExplanation = listOf(
                "Erste Hilfe beginnt schon mit kleinen Dingen: ruhig bleiben, trösten und Hilfe holen.",
                "Achte immer zuerst auf deine eigene Sicherheit.",
                "Kleine Kratzer spülst du mit klarem Wasser ab und klebst ein sauberes Pflaster auf.",
                "Bei starken Schmerzen, Atemnot, starker Blutung oder Bewusstlosigkeit rufst du sofort 112."
            ),
            ultraSimpleSummary = listOf(
                "Erst auf eigene Sicherheit achten.",
                "Person ansprechen und beruhigen.",
                "Kleine Wunde = Wasser + Pflaster.",
                "Großer Notfall = Sofort 112!"
            ),
            keyRules = listOf(
                "Kühlpack immer in ein Tuch wickeln.",
                "Bei Nasenbluten Kopf leicht nach vorne beugen.",
                "Im Zweifel immer 112 anrufen — sie helfen dir am Telefon."
            ),
            everydaySituation = "Du schneidest dich leicht in den Finger oder jemand in deiner Nähe stürzt und braucht Hilfe.",
            mission = EverydayMission(
                title = "Wo sind unsere Pflaster?",
                scenario = "Prüfe heute, wo bei dir zu Hause Pflaster und Erste-Hilfe-Sachen liegen.",
                steps = listOf(
                    "Finde den Platz deiner Haus-Apotheke oder Pflasterbox.",
                    "Prüfe, ob saubere Pflaster vorhanden sind.",
                    "Übe einmal im Kopf: Ansprechen — Prüfen — 112 rufen."
                )
            ),
            diagramType = VisualDiagramType.EMERGENCY_NUMBERS,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit09GrenzenNein(): LearningUnit {
        val id = "u09_grenzen_nein"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Wer entscheidet darüber, wer dich umarmen oder berühren darf?", "Dein Körper gehört dir.", listOf("Immer du selbst", "Jeder, der es möchte", "Nur fremde Menschen"), 0, "Genau! Dein Körper gehört dir. Du darfst immer Nein sagen.", 1, "Grenzen"),
            TaskBuilder.tf(id, 2, "Du darfst 'Nein' sagen — auch zu Erwachsenen oder bekannten Personen, wenn sich etwas unangenehm anfühlt.", "Dein Gefühl zählt!", true, "Ganz genau! Ein klares Nein ist dein gutes Recht.", 1),
            TaskBuilder.mc(id, 3, "Wie klingt ein deutliches und respektvolles Nein?", "Klar, ruhig und bestimmt.", listOf("'Nein, das möchte ich nicht. Bitte hör auf.'", "Leise lachen und nichts sagen", "Sich entschuldigen, dass man Nein sagt"), 0, "Stark formuliert! Kurz, klar und ohne Schuldgefühle.", 1),
            TaskBuilder.scenario(id, 4, "Eine fremde Person bietet dir an der Haltestelle an, dich mit dem Auto mitzunehmen. Was tust du?", "Bleib sicher und halte Abstand.", listOf("Klar Nein sagen, Abstand halten und bei anderen Menschen bleiben", "Einfach einsteigen", "Deine Adresse aufschreiben"), 0, "Sehr sicher gehandelt! Niemals bei Fremden ins Auto steigen.", 2),
            TaskBuilder.mc(id, 5, "Was ist der Unterschied zwischen einem guten und einem schlechten Geheimnis?", "Gute Geheimnisse machen Freude, schlechte machen Angst.", listOf("Schlechte Geheimnisse machen ein ungutes Gefühl — die darfst du IMMER erzählen!", "Alle Geheimnisse müssen für immer geheim bleiben", "Es gibt keinen Unterschied"), 0, "Sehr wichtig! Über unangenehme Geheimnisse darfst und sollst du mit einer Vertrauensperson sprechen.", 2),
            TaskBuilder.tf(id, 6, "Wenn jemand deine Grenze nicht akzeptiert, darfst du weggehen und Hilfe holen.", "Du musst unangenehme Situationen nicht aushalten.", true, "Richtig! Weggehen und eine Vertrauensperson informieren schützt dich.", 1),
            TaskBuilder.scenario(id, 7, "Jemand drängt dich, ihm Geld zu leihen, obwohl du es nicht möchtest. Was sagst du?", "Dein Geld gehört dir.", listOf("'Nein, ich möchte mein Geld behalten.'", "Das ganze Geld abgeben, damit Ruhe ist", "Die Bankkarte und PIN geben"), 0, "Sehr gut! Echte Freunde akzeptieren dein Nein.", 2),
            TaskBuilder.mc(id, 8, "Wer kann eine gute Vertrauensperson für dich sein?", "Jemand, bei dem du dich sicher fühlst.", listOf("Familie, Betreuer, Lehrer, Sozialarbeiter oder gute Freunde", "Ein völlig Fremder im Internet", "Niemand"), 0, "Genau! Es ist super, 2 oder 3 feste Vertrauenspersonen zu kennen.", 1),
            TaskBuilder.seq(id, 9, "Wenn jemand dich bedrängt — deine 3 Schutz-Schritte:", "Stopp sagen, Abstand gewinnen, Hilfe holen.", listOf("Laut und deutlich 'Stopp! Lassen Sie mich in Ruhe!' sagen", "Einen Schritt zurückgehen oder den Ort verlassen", "Einer Vertrauensperson erzählen oder Hilfe holen"), "Sehr stark! Diese drei Schritte geben dir Sicherheit.", 2),
            TaskBuilder.tf(id, 10, "Wenn jemand zu dir sagt 'Lass mich bitte kurz allein', respektierst du auch seine Grenze.", "Grenzen gelten für alle Menschen.", true, "Genau! Gegenseitiger Respekt macht das Miteinander angenehm.", 1),
            TaskBuilder.mc(id, 11, "Was sagt dir dein Bauchgefühl, wenn etwas nicht stimmt?", "Höre auf dein inneres Warnsignal.", listOf("Es fühlt sich eng, unwohl oder unsicher an — nimm das ernst!", "Es ist unwichtig", "Man soll es ignorieren"), 0, "Richtig! Dein Bauchgefühl ist ein wichtiger Beschützer.", 1),
            TaskBuilder.scenario(id, 12, "Jemand macht ohne deine Erlaubnis ein Foto von dir und will es ins Internet stellen. Was darfst du sagen?", "Du hast das Recht am eigenen Bild.", listOf("'Ich möchte nicht fotografiert werden. Bitte lösch das Foto.'", "Du musst das erlauben", "Du darfst nichts sagen"), 0, "Super gewusst! Niemand darf ohne dein Einverständnis Fotos von dir veröffentlichen.", 2),
            TaskBuilder.mc(id, 13, "Wen kannst du anrufen, wenn du dich bedroht fühlst und sofort Schutz brauchst?", "Die Polizei schützt dich.", listOf("110 (Polizei) oder Menschen in einem offenen Laden ansprechen", "Niemanden", "Nur warten"), 0, "Genau! Offene Geschäfte, Busfahrer oder 110 helfen dir sofort.", 2),
            TaskBuilder.tf(id, 14, "Wenn du einmal 'Ja' gesagt hast, darfst du später deine Meinung ändern und 'Nein' sagen.", "Du darfst jederzeit Stopp sagen.", true, "Absolut richtig! Ein Stopp gilt immer und sofort.", 1),
            TaskBuilder.mc(id, 15, "Was bedeutet 'Abstand halten', wenn jemand dir zu nahe kommt?", "Jeder hat einen persönlichen Wohlfühlbereich.", listOf("Einen Schritt zurücktreten und sagen: 'Bitte etwas mehr Abstand.'", "Ganz still stehen bleiben", "Die Person schubsen"), 0, "Sehr klar und friedlich gelöst!", 1),
            TaskBuilder.scenario(id, 16, "An der Haustür klingelt eine fremde Person und will in deine Wohnung kommen, um etwas zu verkaufen. Was tust du?", "Deine Wohnung ist dein sicherer Raum.", listOf("Niemanden Fremden einfach hereinlassen und freundlich 'Nein danke' sagen", "Sofort alle Türen öffnen", "Deine Ausweisdaten geben"), 0, "Sehr sicher! Du musst niemanden unangemeldet in deine Wohnung lassen.", 2),
            TaskBuilder.mc(id, 17, "Warum ist eine klare Körperhaltung beim Nein-Sagen hilfreich?", "Dein Körper unterstreicht deine Worte.", listOf("Aufrecht stehen und klar sprechen zeigt, dass du es ernst meinst", "Auf den Boden schauen hilft mehr", "Flüstern ist am besten"), 0, "Genau! Eine aufrechte Haltung stärkt deine Stimme.", 2),
            TaskBuilder.tf(id, 18, "Wenn jemand dich auslacht oder beleidigt, bist DU schuld daran.", "Niemand hat das Recht, dich zu beleidigen.", false, "Ganz wichtig! Du bist niemals schuld, wenn andere respektlos sind. Hol dir Unterstützung.", 1),
            TaskBuilder.mc(id, 19, "Was kannst du tun, wenn du dich im Bus unwohl fühlst, weil jemand dich anstarrt oder anspricht?", "Wechsle an einen sicheren Platz.", listOf("Aufstehen und dich nach vorne in die Nähe des Busfahrers setzen", "Ganz hinten allein sitzen bleiben", "Aus dem fahrenden Bus springen"), 0, "Sehr clever! Vorne beim Fahrer oder bei anderen Fahrgästen bist du sicherer.", 2),
            TaskBuilder.scenario(id, 20, "Du hast jemandem ein Problem anvertraut, aber die Person hat dir nicht richtig zugehört. Was tust du?", "Such dir eine zweite Person.", listOf("Es einer anderen Vertrauensperson erzählen, bis du Hilfe bekommst", "Für immer schweigen", "Aufgeben"), 0, "Sehr mutig und genau richtig! Gib nicht auf, bis dir geholfen wird.", 2),
            TaskBuilder.mc(id, 21, "Welche kostenlose Beratungsnummer hilft Kindern und Jugendlichen in Not?", "Nummer gegen Kummer.", listOf("116 111 (Nummer gegen Kummer) — oder 0800 111 0 111 für Erwachsene", "123 456", "900 900"), 0, "Gut zu kennen! Dort hören Menschen kostenlos, vertraulich und freundlich zu.", 2),
            TaskBuilder.tf(id, 22, "Es ist stark und mutig, sich Hilfe zu holen, wenn etwas zu schwer ist.", "Hilfe holen ist eine Stärke.", true, "Absolut! Niemand muss alles allein tragen.", 1),
            TaskBuilder.mc(id, 23, "Woran erkennst du echte, gute Freundschaft?", "Respekt und Vertrauen.", listOf("Ihr geht respektvoll miteinander um und akzeptiert ein Nein", "Einer bestimmt immer alles allein", "Man darf nie seine Meinung sagen"), 0, "Genau! Gute Freunde achten auf deine Grenzen.", 1),
            TaskBuilder.scenario(id, 24, "Ein Bekannter möchte, dass du etwas unterschreibst, das du nicht verstehst. Was machst du?", "Niemals blind unterschreiben!", listOf("Sagen: 'Ich nehme das erst mit und lese es in Ruhe mit meiner Unterstützung.'", "Sofort unterschreiben", "Deinen Ausweis abgeben"), 0, "Hervorragend geschützt! Du darfst Verträge immer erst in Ruhe prüfen lassen.", 3)
        )
        return LearningUnit(
            id = id, number = 9, domainId = "sicherheit",
            title = "Grenzen & Nein sagen",
            subtitle = "Selbstbestimmt bleiben und sich schützen",
            easyExplanation = listOf(
                "Du bist wichtig und dein Körper gehört nur dir. Du entscheidest, was für dich in Ordnung ist.",
                "Wenn sich etwas unangenehm anfühlt, darfst du laut und klar 'Nein' oder 'Stopp' sagen.",
                "Unangenehme Geheimnisse musst du niemals für dich behalten. Sprich mit einer Vertrauensperson.",
                "Unterschreibe nichts, was du nicht verstehst, und lasse keine Fremden einfach in deine Wohnung."
            ),
            ultraSimpleSummary = listOf(
                "Mein Körper gehört mir.",
                "Ich darf immer 'Nein' sagen.",
                "Schlechte Geheimnisse weitersagen.",
                "Vertrauenspersonen helfen mir."
            ),
            keyRules = listOf(
                "Stopp sagen — Abstand gewinnen — Hilfe holen.",
                "Niemals bei Fremden ins Auto steigen.",
                "Nichts unterschreiben, was du nicht verstehst."
            ),
            everydaySituation = "Jemand kommt dir zu nahe oder drängt dich zu etwas, das du nicht möchtest.",
            mission = EverydayMission(
                title = "Meine 3 Vertrauenspersonen",
                scenario = "Überlege dir heute, welche Menschen dir helfen, wenn dir etwas unangenehm ist.",
                steps = listOf(
                    "Nenne 2 bis 3 Vertrauenspersonen aus deinem Alltag.",
                    "Übe einmal laut und ruhig den Satz: 'Nein, das möchte ich nicht.'",
                    "Prüfe, ob die Telefonnummer deiner wichtigsten Vertrauensperson gespeichert ist."
                )
            ),
            diagramType = VisualDiagramType.EMOTION_COMPASS,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit10GefahrenHaus(): LearningUnit {
        val id = "u10_gefahren_haus"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Welche Gefahr besteht, wenn ein Föhn oder Handy-Ladekabel ins Badewasser fällt?", "Strom und Wasser sind lebensgefährlich!", listOf("Lebensgefährlicher Stromschlag", "Das Wasser wird wärmer", "Keine Gefahr"), 0, "Genau! Elektrogeräte bleiben immer weit weg von Badewanne und Waschbecken.", 1),
            TaskBuilder.mc(id, 2, "Woran erkennst du ein kaputtes Stromkabel?", "Schau genau hin.", listOf("Die Isolierung ist aufgerissen oder Drähte sind sichtbar", "Das Kabel ist sauber und glatt", "Der Stecker sitzt fest"), 0, "Super aufgepasst! Ein beschädigtes Kabel sofort ausstecken (am Stecker, nicht an der offenen Stelle) und nicht mehr benutzen.", 1),
            TaskBuilder.tf(id, 3, "Wenn du einen Stecker aus der Steckdose ziehst, ziehst du am festen Stecker — nicht am Kabel.", "Am Kabel zu ziehen macht das Kabel kaputt.", true, "Richtig! So bleibt das Kabel lange sicher.", 1),
            TaskBuilder.scenario(id, 4, "Auf dem Boden im Flur liegt ein loses Kabel quer über den Weg. Was ist die Gefahr?", "Stolpergefahr!", listOf("Man kann darüber stolpern und schwer stürzen", "Das Kabel wird kalt", "Es passiert nichts"), 0, "Genau! Kabel immer an der Wand entlang verlegen.", 1),
            TaskBuilder.mc(id, 5, "Was bedeutet das rote Warndreieck mit einem Ausrufezeichen oder einer Flamme auf einer Reiniger-Flasche?", "Achtung: Vorsichtiger Umgang!", listOf("Achtung Gefahr: Nicht trinken, Haut und Augen schützen", "Das ist ein leckeres Getränk", "Man soll die ganze Flasche auskippen"), 0, "Sehr wichtig! Gefahrensymbole ernst nehmen und nach dem Putzen Hände waschen.", 1),
            TaskBuilder.tf(id, 6, "Putzmittel, Medikamente und Werkzeug dürfen offen neben Lebensmitteln stehen.", "Verwechslungsgefahr!", false, "Klar erkannt! Alles Gefährliche bleibt streng getrennt von Essen und Trinken.", 1),
            TaskBuilder.seq(id, 7, "Du möchtest eine Glühbirne wechseln (oder wechseln lassen). Was ist die sichere Reihenfolge?", "Erst Strom aus!", listOf("Lichtschalter ausschalten und Lampe abkühlen lassen", "Auf einen sicheren Stand achten (keinen wackeligen Drehstuhl)", "Neue passende Birne vorsichtig eindrehen"), "Sehr sicher gedacht!", 2),
            TaskBuilder.mc(id, 8, "Worauf steigst du, wenn du oben aus einem hohen Schrank etwas holen möchtest?", "Standfestigkeit verhindert Stürze.", listOf("Auf eine stabile Trittleiter — oder jemanden um Hilfe bitten", "Auf einen rollenden Bürostuhl", "Auf einen Stapel Bücher"), 0, "Perfekt! Wackelige Stühle sind eine häufige Unfallursache zu Hause.", 1),
            TaskBuilder.scenario(id, 9, "Aus deiner Waschmaschine läuft plötzlich Wasser auf den Boden. Was tust du?", "Wasser abstellen und Strom sichern.", listOf("Wasserhahn zudrehen, nicht barfuß ins Wasser bei Kabeln treten und Hilfe rufen", "Einfach die Tür zumachen", "Einen Föhn holen"), 0, "Sehr klug! Wasserhahn zu, vorsichtig bleiben und Vermieter/Betreuer informieren.", 3),
            TaskBuilder.mc(id, 10, "Wie schützt du dich im Bad vor dem Ausrutschen in der Dusche oder Wanne?", "Fester Halt.", listOf("Mit einer rutschfesten Matte und Haltegriff", "Mit viel Seife auf dem Boden", "Durch schnelles Herausspringen"), 0, "Genau! Eine Anti-Rutsch-Matte gibt sicheren Stand.", 1),
            TaskBuilder.tf(id, 11, "Auf einem Balkon lehnt man sich nicht weit über das Geländer und stellt keine Stühle direkt ans Geländer.", "Absturzgefahr vermeiden.", true, "Richtig! Immer sicheren Abstand wahren.", 1),
            TaskBuilder.mc(id, 12, "Was machst du nachts im dunklen Flur, wenn du aufstehen musst?", "Licht schützt vor Stürzen.", listOf("Ein kleines Nachtlicht nutzen oder das Licht einschalten", "Im Stockdunkeln schnell laufen", "Schuhe mitten in den Weg stellen"), 0, "Super! Ein kleines Nachtlicht verhindert viele Unfälle.", 1),
            TaskBuilder.scenario(id, 13, "Dein Bügeleisen ist noch heiß, und es klingelt an der Tür. Was machst du zuerst?", "Sichere Ablage!", listOf("Bügeleisen sicher abstellen und ausstecken, bevor du zur Tür gehst", "Es mit der heißen Fläche auf die Wäsche legen", "Das Kabel quer durch den Flur spannen"), 0, "Sehr verantwortungsbewusst! So brennt nichts an.", 2),
            TaskBuilder.mc(id, 14, "Wann solltest du Haustür und Fenster schließen?", "Schutz vor Einbruch und Wetter.", listOf("Wenn du die Wohnung verlässt oder schlafen gehst", "Niemals", "Nur im Sommer"), 0, "Genau! Gekippte Fenster im Erdgeschoss sind ein Risiko, wenn niemand da ist.", 1),
            TaskBuilder.tf(id, 15, "Heißes Wasser aus dem Wasserhahn testet man kurz vorsichtig mit der Hand, bevor man duscht.", "Schutz vor Verbrühung.", true, "Genau! So erschrickst du dich nicht und verbrennst dich nicht.", 1),
            TaskBuilder.mc(id, 16, "Was passiert, wenn lose Teppiche ohne Rutschschutz auf glattem Boden liegen?", "Versteckte Stolperfalle.", listOf("Sie können wegrutschen und zu Stürzen führen", "Sie wärmen besser", "Gar nichts"), 0, "Richtig! Teppich-Stopper darunter machen sie sofort sicher.", 2),
            TaskBuilder.scenario(id, 17, "Im Haus fällt plötzlich der Strom aus. Was ist eine sichere Lichtquelle?", "Besser als offene Kerzen.", listOf("Eine Taschenlampe oder die Handy-Lampe", "Zehn Kerzen auf dem Teppich", "Ein Streichholz in der Hand behalten"), 0, "Sehr gut! Eine Taschenlampe an einem festen Platz ist immer sicher.", 2),
            TaskBuilder.mc(id, 18, "Warum schließt man die Haustür abends ab, lässt den Schlüssel aber so, dass man im Notfall schnell rauskommt?", "Sicherheit und Fluchtweg.", listOf("Damit niemand Fremdes reinkommt, du aber bei Gefahr sofort öffnen kannst", "Damit man den Schlüssel verliert", "Ohne Grund"), 0, "Genau! Ein Drehknauf innen oder fester Platz direkt an der Tür ist ideal.", 2),
            TaskBuilder.tf(id, 19, "Wenn es nach Gas riecht, darf man KEINE Lichtschalter betätigen — sofort Fenster auf, rausgehen und 112 rufen.", "Ein Funke am Schalter kann gefährlich sein!", true, "Lebenswichtiges Wissen! Sofort raus und von draußen 112 rufen.", 3),
            TaskBuilder.mc(id, 20, "Wo bewahrst du Scheren, scharfe Messer und Werkzeug am besten auf?", "Geordnet und geschützt.", listOf("In einer festen Schublade oder Werkzeugbox", "Lose auf dem Sofa", "Auf dem Fußboden"), 0, "Genau! So verletzt sich niemand beim Hinsetzen.", 1),
            TaskBuilder.scenario(id, 21, "Du benutzt ein starkes Bad-Reinigungsspray. Worauf achtest du?", "Frische Luft schützt die Lunge.", listOf("Fenster öffnen oder Lüftung anmachen und nicht tief einatmen", "Fenster fest schließen und viel sprühen", "In die Luft sprühen"), 0, "Sehr klug! Frische Luft beim Putzen schützt deine Atemwege.", 2),
            TaskBuilder.seq(id, 22, "Bevor du die Wohnung für längere Zeit verlässt:", "Dein sicherer Wohnungs-Check.", listOf("Herd, Ofen und Bügeleisen prüfen", "Alle Fenster schließen", "Haustür sicher schließen und Schlüssel mitnehmen"), "Perfekt! Mit diesem kurzen Check gehst du ganz beruhigt raus.", 2),
            TaskBuilder.mc(id, 23, "Woran erkennst du, dass eine Tür- oder Treppenstufe gut gesichert ist?", "Klar sehen und festhalten.", listOf("Gutes Licht, freier Weg und Geländer zum Festhalten", "Kisten auf den Stufen", "Kein Licht"), 0, "Richtig! Das Geländer gibt sicheren Halt.", 1),
            TaskBuilder.tf(id, 24, "Regelmäßig kurz auf Stolperfallen zu achten schützt jeden Menschen in jedem Alter.", "Vorbeugen ist ganz einfach.", true, "Genau! Ein kleiner Blick hält dein Zuhause sicher.", 1)
        )
        return LearningUnit(
            id = id, number = 10, domainId = "sicherheit",
            title = "Gefahren zu Hause",
            subtitle = "Strom, Wasser, Stolperfallen und Putzmittel sicher nutzen",
            easyExplanation = listOf(
                "Zuhause sollst du dich sicher fühlen. Viele Unfälle lassen sich mit einfachen Regeln verhindern.",
                "Halte Strom und Wasser immer getrennt. Ziehe Stecker immer am Griff, nicht am Kabel.",
                "Halte Wege frei von losen Kabeln und benutze im Bad eine rutschfeste Matte.",
                "Putzmittel bleiben immer in ihrer Originalflasche und getrennt von Essen."
            ),
            ultraSimpleSummary = listOf(
                "Kein Strom am Wasser.",
                "Keine Stolperfallen auf dem Boden.",
                "Putzmittel sicher aufbewahren.",
                "Beim Gehen: Herd & Fenster prüfen."
            ),
            keyRules = listOf(
                "Defekte Kabel sofort nicht mehr benutzen.",
                "Nie auf wackelige Stühle steigen.",
                "Eine Taschenlampe für Stromausfall bereitlegen."
            ),
            everydaySituation = "Du möchtest deine Wohnung sicher machen und beim Putzen, Baden und Verlassen der Wohnung an alles denken.",
            mission = EverydayMission(
                title = "Stolper- und Strom-Check",
                scenario = "Prüfe heute drei Sicherheits-Punkte in deinem Zimmer.",
                steps = listOf(
                    "Schau auf den Boden: Liegen lose Kabel oder Dinge im Weg?",
                    "Prüfe im Bad: Sind Elektrogeräte weit weg vom Wasser?",
                    "Lege eine Taschenlampe oder dein Handy an einen festen Nacht-Platz."
                )
            ),
            diagramType = VisualDiagramType.FIRE_AND_HOME_SAFETY,
            illustrationRes = img,
            tasks = tasks
        )
    }
}
