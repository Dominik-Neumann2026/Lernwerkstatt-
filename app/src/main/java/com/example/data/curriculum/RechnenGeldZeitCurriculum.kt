package com.example.data.curriculum

import com.example.R
import com.example.model.EverydayMission
import com.example.model.LearningUnit
import com.example.model.VisualDiagramType

object RechnenGeldZeitCurriculum {
    private val img = R.drawable.img_domain_geld_mobilitaet_1796892597784

    val units: List<LearningUnit> = listOf(
        buildUnit21MuenzenScheine(),
        buildUnit22BezahlenWechselgeld(),
        buildUnit23Budget(),
        buildUnit24Uhrzeit(),
        buildUnit25KalenderZeiten()
    )

    private fun buildUnit21MuenzenScheine(): LearningUnit {
        val id = "u21_muenzen_scheine"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Wie viele Cent sind genau 1 Euro?", "Denke an 100 kleine Schritte.", listOf("100 Cent", "10 Cent", "50 Cent"), 0, "Genau! 100 Cent ergeben zusammen 1 Euro.", 1, "Euro"),
            TaskBuilder.mc(id, 2, "Welche Farbe hat der 5-Euro-Schein?", "Der kleinste Geldschein.", listOf("Grau", "Rot", "Blau"), 0, "Super! Der 5-Euro-Schein ist grau und am kleinsten.", 1),
            TaskBuilder.mc(id, 3, "Welche Farbe hat der 10-Euro-Schein?", "Leicht zu merken!", listOf("Rot", "Grün", "Gelb"), 0, "Genau! Der 10-Euro-Schein ist rot.", 1),
            TaskBuilder.mc(id, 4, "Welche Farbe hat der 20-Euro-Schein?", "Wie der Himmel.", listOf("Blau", "Grau", "Braun"), 0, "Richtig! Der 20-Euro-Schein ist blau.", 1),
            TaskBuilder.mc(id, 5, "Welche Farbe hat der 50-Euro-Schein?", "Warmes Orange-Braun.", listOf("Orange-Braun", "Lila", "Blau"), 0, "Prima! 5 = Grau, 10 = Rot, 20 = Blau, 50 = Orange.", 1),
            TaskBuilder.tf(id, 6, "Euro-Scheine haben verschiedene Größen und fühlbare Rillen am Rand, damit auch blinde und sehbehinderte Menschen sie sicher unterscheiden können.", "Ein tolles Barrierefreiheits-Merkmal!", true, "Genau! Je größer der Wert, desto größer ist auch der Schein.", 1),
            TaskBuilder.mc(id, 7, "Was ist mehr wert: eine 2-Euro-Münze oder eine 50-Cent-Münze?", "2 Euro sind 200 Cent.", listOf("Die 2-Euro-Münze", "Die 50-Cent-Münze", "Beide sind gleich viel wert"), 0, "Genau! Die 2-Euro-Münze ist viermal so viel wert wie 50 Cent.", 1),
            TaskBuilder.mc(id, 8, "Wie viele 50-Cent-Münzen brauchst du für 1 Euro?", "50 + 50 = 100 Cent.", listOf("2 Münzen", "5 Münzen", "10 Münzen"), 0, "Super gerechnet! Zwei 50-Cent-Münzen sind 1 Euro.", 1),
            TaskBuilder.mc(id, 9, "Wie viel Geld hast du zusammen mit einer 2-Euro-Münze und einer 1-Euro-Münze?", "2 + 1 rechnen.", listOf("3 Euro", "2 Euro", "4 Euro"), 0, "Richtig! 2 Euro + 1 Euro = 3 Euro.", 1),
            TaskBuilder.mc(id, 10, "Wie viel Geld sind zwei 5-Euro-Scheine zusammen?", "5 + 5 rechnen.", listOf("10 Euro", "15 Euro", "7 Euro"), 0, "Genau! Zwei 5-Euro-Scheine sind genauso viel wert wie ein 10-Euro-Schein.", 1),
            TaskBuilder.tf(id, 11, "Die 1-Euro- und 2-Euro-Münzen sind zweifarbig (silber und goldfarben).", "Leicht zu erkennen!", true, "Richtig! Daran erkennst du Euro-Münzen sofort.", 1),
            TaskBuilder.mc(id, 12, "Welche Münze hat den größten Wert?", "Schau genau auf Euro vs. Cent.", listOf("2 Euro", "50 Cent", "20 Cent"), 0, "Genau! 2 Euro ist die wertvollste Euro-Münze.", 1),
            TaskBuilder.mc(id, 13, "Wie viele 10-Cent-Münzen ergeben 1 Euro?", "10 mal 10 Cent = 100 Cent.", listOf("10 Münzen", "2 Münzen", "5 Münzen"), 0, "Stark! Zehn 10-Cent-Münzen sind 1 Euro.", 2),
            TaskBuilder.mc(id, 14, "Du hast einen 10-Euro-Schein und einen 5-Euro-Schein. Wie viel Geld ist das?", "10 + 5 rechnen.", listOf("15 Euro", "12 Euro", "20 Euro"), 0, "Genau! 10 + 5 = 15 Euro.", 1),
            TaskBuilder.mc(id, 15, "Du hast einen 20-Euro-Schein und zwei 2-Euro-Münzen. Wie viel ist das?", "20 + 2 + 2.", listOf("24 Euro", "22 Euro", "26 Euro"), 0, "Super zusammengezählt! 24 Euro.", 2),
            TaskBuilder.mc(id, 16, "Wie viel sind fünf 20-Cent-Münzen zusammen?", "20, 40, 60, 80, 100 Cent.", listOf("1 Euro", "2 Euro", "50 Cent"), 0, "Klasse! 5 × 20 Cent = 100 Cent = 1 Euro.", 2),
            TaskBuilder.seq(id, 17, "Ordne die Geldscheine vom kleinsten zum größten Wert:", "Grau, Rot, Blau, Orange.", listOf("5 Euro (Grau)", "10 Euro (Rot)", "20 Euro (Blau)", "50 Euro (Orange)"), "Perfekt sortiert! Du kennst alle Alltag-Scheine sicher.", 2),
            TaskBuilder.mc(id, 18, "Welche Farbe haben die kleinen 1-, 2- und 5-Cent-Münzen?", "Kupferfarben.", listOf("Kupfer-Rotbraun", "Blau", "Silber"), 0, "Genau! Kupfermünzen sind die kleinsten Cent-Werte.", 1),
            TaskBuilder.mc(id, 19, "Wie viel sind 50 Cent + 20 Cent + 10 Cent?", "Zähle schrittweise zusammen.", listOf("80 Cent", "70 Cent", "90 Cent"), 0, "Super! 50 + 20 = 70, plus 10 = 80 Cent.", 2),
            TaskBuilder.tf(id, 20, "Ein 20-Euro-Schein ist genauso viel wert wie zwei 10-Euro-Scheine.", "10 + 10 = 20.", true, "Richtig! 10 + 10 = 20 Euro.", 1),
            TaskBuilder.scenario(id, 21, "Du möchtest einen Kaffee für 2,50 Euro bar bezahlen. Welche Münzen passen genau?", "2 Euro und 50 Cent.", listOf("Eine 2-Euro-Münze und eine 50-Cent-Münze", "Zwei 1-Euro-Münzen", "Eine 50-Cent-Münze"), 0, "Genau passend abgezählt!", 2),
            TaskBuilder.mc(id, 22, "Du hast 1 Euro + 50 Cent + 50 Cent. Wie viel Euro sind das?", "50 + 50 Cent = 1 Euro extra.", listOf("2 Euro", "1,50 Euro", "3 Euro"), 0, "Genau! 1 Euro + 1 Euro = 2 Euro.", 2),
            TaskBuilder.mc(id, 23, "Wo bewahrst du dein Bargeld und deine Bankkarte am sichersten auf?", "Gut verschlossen am Körper.", listOf("In einem geschlossenen Geldbeutel in der Innentasche oder sicher im Rucksack", "Lose in der hinteren Hosentasche", "Offen in der Hand"), 0, "Sehr sicher! So geht kein Geld verloren.", 1),
            TaskBuilder.scenario(id, 24, "Du willst 10 Euro in kleineres Geld wechseln, um Münzen für einen Automaten zu haben. Was ist gleich viel wert?", "Zähle nach, was 10 Euro ergibt.", listOf("Ein 5-Euro-Schein, zwei 2-Euro-Münzen und eine 1-Euro-Münze", "Ein 5-Euro-Schein und eine 2-Euro-Münze", "Vier 1-Euro-Münzen"), 0, "Perfekt geprüft! 5 + 2 + 2 + 1 = 10 Euro.", 3)
        )
        return LearningUnit(
            id = id, number = 21, domainId = "rechnen",
            title = "Euro-Münzen & Scheine erkennen",
            subtitle = "Geldwerte sicher unterscheiden und zusammenzählen",
            easyExplanation = listOf(
                "In Deutschland und vielen Nachbarländern bezahlen wir mit Euro (€) und Cent (ct).",
                "100 Cent sind genau 1 Euro. Die 1- und 2-Euro-Münzen sind zweifarbig (gold und silber).",
                "Die häufigsten Scheine erkennst du leicht an Farbe und Größe: 5 € Grau, 10 € Rot, 20 € Blau, 50 € Orange.",
                "Wenn du Geld zusammenzählst, beginne immer mit dem größten Schein oder der größten Münze."
            ),
            ultraSimpleSummary = listOf(
                "100 Cent = 1 Euro.",
                "5 € Grau, 10 € Rot, 20 € Blau, 50 € Orange.",
                "Beim Zählen mit dem größten Wert starten.",
                "Geldbeutel sicher verschließen."
            ),
            keyRules = listOf(
                "Zwei 50-Cent-Münzen = 1 Euro.",
                "Zwei 5-Euro-Scheine = 10 Euro.",
                "Münzen und Scheine in Ruhe zählen — niemand darf dich hetzen."
            ),
            everydaySituation = "Du schaust vor dem Einkaufen in deinen Geldbeutel und zählst in Ruhe nach, wie viel Geld du dabei hast.",
            mission = EverydayMission(
                title = "Mein Geldbeutel-Check",
                scenario = "Übe heute einmal in Ruhe zu Hause mit echten Münzen oder Scheinen.",
                steps = listOf(
                    "Sortiere die Münzen in deinem Geldbeutel kurz nach Größe.",
                    "Zähle von groß nach klein, wie viel Euro du hast.",
                    "Lege 2 Euro aus verschiedenen Münzen zusammen (z. B. 1 € + 50 ct + 50 ct)."
                )
            ),
            diagramType = VisualDiagramType.EURO_MONEY,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit22BezahlenWechselgeld(): LearningUnit {
        val id = "u22_bezahlen_wechselgeld"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Ein Brötchen kostet 1 Euro. Du gibst 2 Euro. Wie viel Wechselgeld bekommst du zurück?", "2 minus 1.", listOf("1 Euro", "2 Euro", "50 Cent"), 0, "Genau! 2 € − 1 € = 1 € Wechselgeld.", 1, "Bezahlen"),
            TaskBuilder.mc(id, 2, "Ein Saft kostet 3 Euro. Du bezahlst mit einem 5-Euro-Schein. Wie viel bekommst du zurück?", "5 minus 3.", listOf("2 Euro", "3 Euro", "1 Euro"), 0, "Super! 5 € − 3 € = 2 € zurück.", 1),
            TaskBuilder.mc(id, 3, "Ein Buch kostet 7 Euro. Du bezahlst mit einem 10-Euro-Schein. Wie viel Wechselgeld stimmt?", "7 plus wie viel ist 10?", listOf("3 Euro", "4 Euro", "2 Euro"), 0, "Richtig! 7 + 3 = 10, also 3 Euro zurück.", 1),
            TaskBuilder.mc(id, 4, "Dein Einkauf kostet 12 Euro. Du gibst einen 20-Euro-Schein. Wie viel bekommst du zurück?", "Von 12 bis 20 hochzählen.", listOf("8 Euro", "6 Euro", "10 Euro"), 0, "Sehr gut gerechnet! 12 + 8 = 20 Euro.", 2),
            TaskBuilder.tf(id, 5, "An der Kasse darfst du dir ruhig Zeit nehmen, dein Geld und dein Wechselgeld zu prüfen.", "Du musst dich nicht hetzen lassen.", true, "Genau! Freundlich bleiben und ruhig verstauen ist dein gutes Recht.", 1),
            TaskBuilder.mc(id, 6, "Ein Apfel kostet 0,80 Euro und eine Banane 0,70 Euro. Wie viel kosten beide zusammen?", "80 Cent + 70 Cent = 150 Cent.", listOf("1,50 Euro", "1,20 Euro", "2,00 Euro"), 0, "Klasse! 150 Cent sind 1 Euro und 50 Cent.", 2),
            TaskBuilder.mc(id, 7, "Du hast 5 Euro dabei. Ein Eis kostet 2,50 Euro und ein Wasser 2,00 Euro. Reicht dein Geld?", "2,50 + 2,00 = 4,50 Euro.", listOf("Ja, es kostet 4,50 Euro — du hast 50 Cent übrig", "Nein, es fehlen 2 Euro", "Es kostet genau 6 Euro"), 0, "Perfekt überschlagen! Dein Geld reicht sicher.", 2),
            TaskBuilder.scenario(id, 8, "Dein Einkauf kostet 4,60 Euro. Du hast nur einen 10-Euro-Schein. Wie viel bekommst du ungefähr zurück?", "Fast 5 Euro kostet es, also etwas mehr als 5 Euro zurück.", listOf("5,40 Euro", "2,40 Euro", "8,40 Euro"), 0, "Stark gerechnet! 4,60 + 0,40 = 5,00, plus 5,00 = 10,00.", 3),
            TaskBuilder.mc(id, 9, "Wie bezahlst du mit deiner Bankkarte (EC/Debitkarte) kontaktlos?", "Karte kurz an das Lesegerät halten.", listOf("Karte kurz an das Funk-Symbol halten und bei Bedarf Geheimzahl (PIN) verdeckt eingeben", "Die PIN laut vorlesen", "Die Karte jemand Fremdem mitgeben"), 0, "Sehr sicher! Beim Eingeben der PIN immer mit der anderen Hand verdecken.", 1),
            TaskBuilder.tf(id, 10, "Deine Geheimzahl (PIN) für die Bankkarte solltest du niemals auf die Karte schreiben oder Fremden verraten.", "Deine PIN bleibt geheim!", true, "Ganz wichtig! So ist dein Konto immer geschützt.", 1),
            TaskBuilder.mc(id, 11, "Ein Ticket kostet 3,50 Euro. Du gibst 5 Euro. Wie viel Wechselgeld bekommst du?", "Von 3,50 auf 4,00 (50 ct) und dann auf 5,00 (1 €).", listOf("1,50 Euro", "2,50 Euro", "0,50 Euro"), 0, "Super! 1 Euro und 50 Cent zurück.", 2),
            TaskBuilder.mc(id, 12, "Du kaufst 3 Brötchen. Jedes Brötchen kostet 0,50 Euro. Wie viel bezahlst du?", "50 + 50 + 50 Cent.", listOf("1,50 Euro", "3,00 Euro", "1,00 Euro"), 0, "Richtig! 3 × 0,50 € = 1,50 €.", 1),
            TaskBuilder.mc(id, 13, "Auf dem Preisschild steht 2,99 Euro. Mit welchem runden Betrag rechnest du im Kopf am einfachsten?", "Aufrunden macht Überschlagen leicht!", listOf("Mit 3 Euro", "Mit 2 Euro", "Mit 10 Euro"), 0, "Genialer Trick! Wenn du immer leicht aufrundest, reicht dein Geld an der Kasse garantiert.", 1),
            TaskBuilder.scenario(id, 14, "Die Kassiererin gibt dir aus Versehen 2 Euro zu wenig Wechselgeld zurück. Was tust du?", "Höflich und ruhig ansprechen.", listOf("Freundlich sagen: 'Entschuldigung, ich glaube, es fehlen noch 2 Euro.'", "Wütend schreien", "Nichts sagen und traurig gehen"), 0, "Sehr gut! Fehler passieren jedem — höflich nachfragen klärt das sofort.", 2),
            TaskBuilder.mc(id, 15, "Dein Einkauf kostet 8,50 Euro. Du gibst einen 10-Euro-Schein. Wie viel bekommst du zurück?", "8,50 + 1,50 = 10,00.", listOf("1,50 Euro", "2,50 Euro", "0,50 Euro"), 0, "Genau! 1,50 Euro Wechselgeld.", 2),
            TaskBuilder.mc(id, 16, "Zwei Flaschen Wasser kosten je 1,20 Euro. Wie viel kosten beide zusammen?", "1,20 + 1,20.", listOf("2,40 Euro", "2,20 Euro", "3,40 Euro"), 0, "Super gerechnet! 2,40 Euro.", 2),
            TaskBuilder.seq(id, 17, "Sicher und ruhig an der Kasse bezahlen:", "Auflegen, Preis sehen, bezahlen, einpacken.", listOf("Waren auf das Band legen und auf die Anzeige schauen", "Mit passendem Geld oder Karte bezahlen", "Wechselgeld und Kassenbon prüfen und ruhig einstecken"), "Wunderbar! Schritt für Schritt ohne Hektik.", 2),
            TaskBuilder.mc(id, 18, "Du hast 10 Euro dabei. Deine Sachen kosten 3,90 €, 2,90 € und 1,90 €. Reicht dein Geld?", "Runde auf: 4 + 3 + 2 = 9 Euro!", listOf("Ja, es sind weniger als 9 Euro — 10 Euro reichen sicher", "Nein, das sind 15 Euro", "Man kann es nicht wissen"), 0, "Klasse überschlagen! Aufrunden ist der beste Einkaufs-Trick.", 2),
            TaskBuilder.tf(id, 19, "Wenn du mit dem Handy-Taschenrechner im Laden zusammenrechnest, ist das völlig normal und klug.", "Hilfsmittel nutzen ist schlau!", true, "Absolut! Sehr viele Menschen nutzen beim Einkaufen ihren Taschenrechner.", 1),
            TaskBuilder.mc(id, 20, "Ein Kaffee kostet 3,20 Euro. Du gibst 4 Euro. Wie viel bekommst du zurück?", "Von 3,20 bis 4,00.", listOf("0,80 Euro (80 Cent)", "1,80 Euro", "0,20 Euro"), 0, "Genau! 80 Cent Wechselgeld.", 2),
            TaskBuilder.mc(id, 21, "Ein T-Shirt kostet 15 Euro. Du bezahlst mit einem 20-Euro-Schein. Wie viel Wechselgeld bekommst du?", "20 minus 15.", listOf("5 Euro", "10 Euro", "3 Euro"), 0, "Richtig! Ein 5-Euro-Schein zurück.", 1),
            TaskBuilder.scenario(id, 22, "Du stehst an der Kasse und merkst, dass dein Geld um 1 Euro nicht reicht. Was tust du?", "Das passiert jedem mal!", listOf("Ruhig und freundlich sagen: 'Entschuldigung, ich nehme dieses eine Teil doch nicht mit.'", "Wegrennen", "Schämen und weinen"), 0, "Ganz souverän! Kassierer erleben das jeden Tag — überhaupt kein Problem.", 2),
            TaskBuilder.mc(id, 23, "Dein Einkauf kostet 6,00 Euro. Du gibst 10 Euro. Wie viel bekommst du zurück?", "10 minus 6.", listOf("4 Euro", "3 Euro", "5 Euro"), 0, "Genau! 4 Euro Wechselgeld.", 1),
            TaskBuilder.tf(id, 24, "Den Kassenbon kurz anzusehen hilft dir zu prüfen, ob alle Preise richtig berechnet wurden.", "Kurz prüfen lohnt sich.", true, "Richtig! Besonders bei Sonderangeboten lohnt ein kurzer Blick.", 1)
        )
        return LearningUnit(
            id = id, number = 22, domainId = "rechnen",
            title = "Bezahlen & Wechselgeld prüfen",
            subtitle = "Sicher überschlagen, bezahlen und Rückgeld zählen",
            easyExplanation = listOf(
                "Beim Bezahlen hilft ein einfacher Trick: Runde jeden Preis im Kopf auf den nächsten vollen Euro auf (aus 2,99 € wird 3 €).",
                "So merkst du schon vor der Kasse, ob dein Geld sicher reicht.",
                "Wechselgeld prüfst du leicht durch Hochzählen: Wenn etwas 7 € kostet und du 10 € gibst, zählst du von 7 bis 10 = 3 €.",
                "Beim Zahlen mit Karte deckst du deine geheime PIN immer mit der freien Hand ab."
            ),
            ultraSimpleSummary = listOf(
                "Preise leicht aufrunden (2,99 € -> 3 €).",
                "Du darfst den Taschenrechner nutzen.",
                "Wechselgeld durch Hochzählen prüfen.",
                "Karten-PIN immer verdeckt eingeben."
            ),
            keyRules = listOf(
                "Niemals an der Kasse hetzen lassen.",
                "Bei zu wenig Geld darf man ruhig ein Teil zurückgeben.",
                "PIN niemals auf die Karte schreiben."
            ),
            everydaySituation = "Du kaufst beim Bäcker oder im Supermarkt ein und möchtest dein Wechselgeld sicher überprüfen.",
            mission = EverydayMission(
                title = "Mein Aufrunden-Test",
                scenario = "Probiere beim nächsten kleinen Einkauf den Aufrunden-Trick aus.",
                steps = listOf(
                    "Runde die Preise von 2 oder 3 Produkten im Kopf auf volle Euro auf.",
                    "Überlege vor der Kasse, mit welchem Schein du bezahlst.",
                    "Prüfe nach dem Bezahlen kurz dein Wechselgeld und den Bon."
                )
            ),
            diagramType = VisualDiagramType.EURO_MONEY,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit23Budget(): LearningUnit {
        val id = "u23_budget"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Was bedeutet 'Budget' oder 'Geld einteilen'?", "Planen, wofür dein Geld reicht.", listOf("Vorher planen, wie viel Geld du für Essen, Freizeit und Sparen hast", "Alles am ersten Tag ausgeben", "Gar kein Geld benutzen"), 0, "Genau! Wer sein Geld einteilt, kommt entspannt durch den ganzen Monat.", 1, "Budget"),
            TaskBuilder.mc(id, 2, "Was ist der Unterschied zwischen 'Brauchen' und 'Wünschen'?", "Notwendiges zuerst.", listOf("Essen und Miete braucht man unbedingt — ein neues Spiel ist ein Wunsch", "Es gibt keinen Unterschied", "Wünsche sind immer wichtiger als Essen"), 0, "Super verstanden! Erst das Wichtige sichern, dann Wünsche erfüllen.", 1),
            TaskBuilder.tf(id, 3, "Wenn du jeden Monat einen kleinen festen Betrag sparst (z. B. in einer Spardose), kannst du dir später größere Wünsche erfüllen.", "Kleinvieh macht auch Mist!", true, "Genau! Schon 5 Euro pro Woche sind in 10 Wochen 50 Euro.", 1),
            TaskBuilder.mc(id, 4, "Du bekommst 40 Euro Taschengeld für 4 Wochen. Wie viel Geld hast du ungefähr pro Woche?", "40 geteilt durch 4.", listOf("10 Euro pro Woche", "40 Euro pro Woche", "2 Euro pro Woche"), 0, "Perfekt geteilt! 4 × 10 Euro = 40 Euro.", 1),
            TaskBuilder.scenario(id, 5, "Du siehst im Laden eine tolle Jacke für 45 Euro, hast aber nur 50 Euro für Essen die ganze Woche dabei. Was ist klug?", "Wichtige Ausgaben schützen!", listOf("Die Jacke heute nicht kaufen, sondern dafür in Ruhe sparen", "Die Jacke sofort kaufen und die Woche hungern", "Geld von Fremden leihen"), 0, "Sehr vernünftig und stark entschieden!", 2),
            TaskBuilder.mc(id, 6, "Welche Ausgaben sind 'feste monatliche Kosten' (Fixkosten)?", "Kommen jeden Monat sicher wieder.", listOf("Miete, Strom, Handy-Tarif und Monatskarte", "Einmaliges Eisessen", "Ein Kinobesuch"), 0, "Genau! Fixkosten müssen zuerst auf dem Konto bleiben.", 2),
            TaskBuilder.tf(id, 7, "Der Umschlag-Trick (Geld pro Woche in einen eigenen Umschlag legen) hilft vielen Menschen, nicht zu viel auf einmal auszugeben.", "Einfach und super wirksam!", true, "Richtig! So siehst du auf einen Blick, wie viel für diese Woche noch da ist.", 1),
            TaskBuilder.mc(id, 8, "Du sparst jede Woche 5 Euro für neue Kopfhörer, die 30 Euro kosten. Wie viele Wochen sparst du?", "5, 10, 15, 20, 25, 30.", listOf("6 Wochen", "3 Wochen", "10 Wochen"), 0, "Super ausgerechnet! 6 × 5 Euro = 30 Euro.", 2),
            TaskBuilder.scenario(id, 9, "Im Internet blinkt eine Werbung: 'Jetzt kaufen, erst später in Raten zahlen!' Worauf achtest du?", "Vorsicht vor Schulden!", listOf("Lieber nur kaufen, wenn ich das Geld wirklich habe — Raten führen oft zu Schulden", "Sofort zehn Sachen auf Raten bestellen", "Das ist kostenloses Geld"), 0, "Ganz stark aufgepasst! Ratenkäufe sind oft teurer und machen schnell Schulden.", 3),
            TaskBuilder.mc(id, 10, "Wie kannst du beim Einkaufen im Alltag leicht Geld sparen?", "Kleine Tricks helfen viel.", listOf("Mit Einkaufsliste einkaufen, nicht hungrig gehen und Preise vergleichen", "Immer das Teuerste nehmen", "Ohne Plan einkaufen"), 0, "Super Tipps! Besonders 'nicht hungrig einkaufen' spart erstaunlich viel.", 1),
            TaskBuilder.mc(id, 11, "Du hast 25 Euro Freizeit-Budget. Kino kostet 10 Euro, Popcorn 5 Euro. Wie viel bleibt noch übrig?", "25 minus 15.", listOf("10 Euro", "15 Euro", "5 Euro"), 0, "Genau! 10 + 5 = 15 €, 25 − 15 = 10 € übrig.", 1),
            TaskBuilder.tf(id, 12, "Kostenlose Freizeit-Ideen (Spaziergang, Bücherei, Freunde treffen) machen oft genauso viel Spaß wie teure Ausflüge.", "Freude muss nicht teuer sein.", true, "Absolut! Die Bücherei hat sogar Filme, Bücher und Spiele fast umsonst.", 1),
            TaskBuilder.mc(id, 13, "Was bedeutet 'Kontoauszug' oder Kontostand prüfen?", "Sehen, wie viel Geld auf dem Konto ist.", listOf("Kontrollieren, wie viel Geld drauf ist und ob alle Abbuchungen stimmen", "Geld verschenken", "Die Bank anrufen"), 0, "Genau! Einmal pro Woche kurz prüfen gibt volle Kontrolle.", 2),
            TaskBuilder.scenario(id, 14, "In einem Handy-Spiel sollst du 9,99 Euro für digitale Münzen bezahlen. Was überlegst du zuerst?", "Echtes Geld für Spiel-Punkte!", listOf("Das ist echtes Geld — ich überlege gut oder lasse In-App-Käufe sperren", "Das kostet kein echtes Geld", "Immer sofort kaufen"), 0, "Sehr klug! In-App-Käufe summieren sich sonst unbemerkt.", 2),
            TaskBuilder.mc(id, 15, "Du möchtest dir eine Musikbox für 40 Euro kaufen und hast schon 25 Euro gespart. Wie viel fehlt noch?", "Von 25 bis 40.", listOf("15 Euro", "20 Euro", "10 Euro"), 0, "Genau! 25 + 15 = 40 Euro.", 2),
            TaskBuilder.seq(id, 16, "So planst du dein Geld für den Monat:", "Einnahmen, Fixkosten, Einteilen.", listOf("Schauen, wie viel Geld am Monatsanfang da ist", "Feste Kosten (Miete, Fahrkarte, Handy) zuerst abziehen", "Restliches Geld auf die 4 Wochen und ein kleines Sparziel verteilen"), "Perfekt geplant! So gibt es am Monatsende keine böse Überraschung.", 2),
            TaskBuilder.mc(id, 17, "Was machst du, wenn du merkst, dass dein Geld am Monatsende knapp wird?", "Früh reagieren statt verstecken.", listOf("Einfach kochen, nichts Unnötiges kaufen und bei Bedarf früh mit deiner Vertrauensperson sprechen", "Teure Sachen auf Rechnung bestellen", "Briefe nicht mehr öffnen"), 0, "Sehr verantwortungsbewusst gehandelt!", 2),
            TaskBuilder.tf(id, 18, "Eigenmarken im Supermarkt (oft in den unteren Regalen) sind meistens genauso gut, aber viel günstiger als teure Marken.", "Ein toller Spar-Trick!", true, "Genau! Unten im Regal stehen oft die günstigsten Produkte.", 1),
            TaskBuilder.mc(id, 19, "Du gibst jeden Tag 3 Euro für einen Kaffee unterwegs aus. Wie viel ist das in 5 Werktagen?", "5 mal 3 Euro.", listOf("15 Euro", "8 Euro", "10 Euro"), 0, "Genau! Kaffee von zu Hause im Thermobecher spart 15 Euro pro Woche!", 2),
            TaskBuilder.scenario(id, 20, "Du findest ein tolles Angebot im Laden, aber weißt nicht, ob du es wirklich brauchst. Welcher Trick hilft?", "Eine Nacht drüber schlafen!", listOf("Erst eine Nacht darüber schlafen — wenn du es morgen noch brauchst, überlegst du neu", "Sofort kaufen ohne nachzudenken", "Gleich drei Stück kaufen"), 0, "Die 24-Stunden-Regel ist einer der besten Geld-Tricks überhaupt!", 2),
            TaskBuilder.mc(id, 21, "Wofür hilft ein einfaches Haushaltsbuch oder eine Geld-Notiz?", "Überblick behalten.", listOf("Du siehst ehrlich, wofür dein Geld im Monat ausgegeben wurde", "Es kostet extra Geld", "Niemand nutzt das"), 0, "Richtig! Schon grob aufschreiben zeigt schnell, wo Geld verschwindet.", 2),
            TaskBuilder.tf(id, 22, "Leitungswasser in Deutschland hat sehr gute Qualität und spart viel Geld und Schlepperei.", "Gesund und günstig!", true, "Stimmt! Eine wiederbefüllbare Trinkflasche spart viel Geld.", 1),
            TaskBuilder.mc(id, 23, "Du hast 12 Euro gespart und bekommst 8 Euro zum Geburtstag dazu. Wie viel ist jetzt in deiner Spardose?", "12 + 8.", listOf("20 Euro", "18 Euro", "22 Euro"), 0, "Super! Schon 20 Euro gespart!", 1),
            TaskBuilder.scenario(id, 24, "Ein Freund bittet dich, für ihn einen Handy-Vertrag auf DEINEN Namen abzuschließen. Was tust du?", "Großes Risiko!", listOf("Klar Nein sagen — jeder schließt Verträge nur auf den eigenen Namen ab", "Sofort unterschreiben", "Deine Bankkarte verleihen"), 0, "Lebenswichtiger Schutz! Wenn der andere nicht zahlt, müsstest du alle Schulden zahlen.", 3)
        )
        return LearningUnit(
            id = id, number = 23, domainId = "rechnen",
            title = "Taschengeld & Monatsbudget",
            subtitle = "Geld klug einteilen, sparen und Schulden vermeiden",
            easyExplanation = listOf(
                "Geld gut einzuteilen gibt dir Freiheit und Ruhe. Du entscheidest selbst, wofür du dein Geld nutzt.",
                "Wichtige Dinge wie Essen, Miete und Fahrkarte kommen immer zuerst. Danach kommen Wünsche und Freizeit.",
                "Teile dein Monatsgeld am besten in 4 Wochen-Portionen auf — zum Beispiel mit dem einfachen Umschlag-Trick.",
                "Für größere Wünsche hilft regelmäßiges Sparen und die Regel: Erst eine Nacht darüber schlafen!"
            ),
            ultraSimpleSummary = listOf(
                "Erst das Wichtige (Essen, Miete).",
                "Geld auf 4 Wochen aufteilen.",
                "Für Wünsche regelmäßig sparen.",
                "Keine Verträge für andere unterschreiben!"
            ),
            keyRules = listOf(
                "Bei großen Wünschen eine Nacht darüber schlafen.",
                "Ratenkäufe und In-App-Käufe gut prüfen.",
                "Eigenmarken und Einkaufsliste sparen viel Geld."
            ),
            everydaySituation = "Du möchtest dir einen besonderen Wunsch erfüllen und gleichzeitig sicher durch den Monat kommen.",
            mission = EverydayMission(
                title = "Mein kleines Sparziel",
                scenario = "Überlege dir heute ein kleines, realistisches Sparziel.",
                steps = listOf(
                    "Wähle einen Wunsch aus, auf den du dich freust.",
                    "Überlege, wie viel Euro du jede Woche zur Seite legen kannst.",
                    "Suche dir eine Spardose oder einen eigenen Umschlag dafür."
                )
            ),
            diagramType = VisualDiagramType.EURO_MONEY,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit24Uhrzeit(): LearningUnit {
        val id = "u24_uhrzeit"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Wie viele Minuten hat genau eine Stunde?", "Einmal rund um die Uhr.", listOf("60 Minuten", "100 Minuten", "30 Minuten"), 0, "Genau! 1 Stunde = 60 Minuten.", 1, "Uhrzeit"),
            TaskBuilder.mc(id, 2, "Wie viele Minuten sind eine halbe Stunde?", "Die Hälfte von 60.", listOf("30 Minuten", "15 Minuten", "45 Minuten"), 0, "Super! Eine halbe Stunde = 30 Minuten.", 1),
            TaskBuilder.mc(id, 3, "Wie viele Minuten sind eine Viertelstunde?", "Ein Viertel von 60.", listOf("15 Minuten", "20 Minuten", "10 Minuten"), 0, "Richtig! Eine Viertelstunde = 15 Minuten.", 1),
            TaskBuilder.mc(id, 4, "Welche Uhrzeit zeigt die Digitaluhr an, wenn es 'halb vier' am Nachmittag ist?", "Halb vier = 30 Minuten vor 4 Uhr (16 Uhr).", listOf("15:30 Uhr", "16:30 Uhr", "14:30 Uhr"), 0, "Ganz stark! 'Halb vier' bedeutet immer eine halbe Stunde VOR vier = 15:30 Uhr (oder 03:30 Uhr).", 2),
            TaskBuilder.mc(id, 5, "Auf der Analoguhr zeigt der kurze Zeiger auf die 9 und der lange Zeiger auf die 12. Wie spät ist es?", "Volle Stunde!", listOf("9:00 Uhr (oder 21:00 Uhr)", "12:09 Uhr", "9:30 Uhr"), 0, "Genau! Langer Zeiger auf 12 heißt immer volle Stunde.", 1),
            TaskBuilder.tf(id, 6, "Auf einer Analoguhr zeigt der KURZE Zeiger die Stunden und der LANGE Zeiger die Minuten.", "Kurz = Stunde, Lang = Minute.", true, "Super gemerkt!", 1),
            TaskBuilder.mc(id, 7, "Es ist 14:00 Uhr. Welche Tageszeit ist das?", "Nach dem Mittagessen.", listOf("Nachmittag (2 Uhr nachmittags)", "Früher Morgen", "Mitten in der Nacht"), 0, "Genau! 14:00 Uhr = 2 Uhr nachmittags (14 − 12 = 2).", 1),
            TaskBuilder.mc(id, 8, "Es ist 18:00 Uhr. Wie sagt man dazu im Alltag oft?", "18 minus 12 = 6.", listOf("6 Uhr abends", "8 Uhr morgens", "4 Uhr nachmittags"), 0, "Prima! 18:00 Uhr = 6 Uhr abends.", 1),
            TaskBuilder.mc(id, 9, "Dein Bus fährt um 10:15 Uhr. Wie sagt man dazu?", "15 Minuten nach 10.", listOf("Viertel nach zehn", "Viertel vor zehn", "Halb zehn"), 0, "Richtig! 10:15 Uhr = Viertel nach zehn.", 1),
            TaskBuilder.mc(id, 10, "Es ist 10:45 Uhr. Wie sagt man dazu im Alltag?", "Noch 15 Minuten bis 11.", listOf("Viertel vor elf", "Viertel nach elf", "Halb elf"), 0, "Sehr gut! 10:45 Uhr = Viertel vor elf.", 2),
            TaskBuilder.scenario(id, 11, "Dein Termin ist um 11:00 Uhr. Der Weg dauert 20 Minuten. Wann solltest du spätestens losgehen?", "Lieber noch 5–10 Minuten Puffer!", listOf("Um 10:30 Uhr (so hast du 10 Minuten Puffer)", "Um 10:55 Uhr", "Um 11:10 Uhr"), 0, "Sehr klug gerechnet! Um 10:30 Uhr kommst du ganz entspannt an.", 2),
            TaskBuilder.mc(id, 12, "Wie viele Stunden hat ein ganzer Tag (Tag und Nacht zusammen)?", "Zweimal 12 Stunden.", listOf("24 Stunden", "12 Stunden", "48 Stunden"), 0, "Genau! Ein Tag hat 24 Stunden.", 1),
            TaskBuilder.mc(id, 13, "Dein Film beginnt um 20:15 Uhr und dauert 2 Stunden. Wann ist er ungefähr zu Ende?", "20 + 2 Stunden.", listOf("Um 22:15 Uhr", "Um 21:15 Uhr", "Um 18:15 Uhr"), 0, "Super gerechnet! 20:15 + 2 Stunden = 22:15 Uhr.", 2),
            TaskBuilder.tf(id, 14, "Eine Digitaluhr (z. B. 14:30) ist oft besonders einfach und klar abzulesen.", "Du darfst nutzen, was dir am besten hilft!", true, "Genau! Viele Menschen nutzen im Alltag am liebsten die Digitaluhr.", 1),
            TaskBuilder.mc(id, 15, "Wann ist 'Mitternacht'?", "Wechsel zum neuen Tag.", listOf("Um 0:00 Uhr (24:00 Uhr)", "Um 12:00 Uhr mittags", "Um 18:00 Uhr"), 0, "Richtig! 0:00 Uhr ist Mitternacht, 12:00 Uhr ist Mittag.", 1),
            TaskBuilder.mc(id, 16, "Es ist 8:20 Uhr. Dein Zug fährt um 8:35 Uhr. Wie viele Minuten hast du noch Zeit?", "Von 20 bis 35.", listOf("15 Minuten", "5 Minuten", "25 Minuten"), 0, "Genau! 35 − 20 = 15 Minuten.", 2),
            TaskBuilder.mc(id, 17, "Was bedeutet '15:00 Uhr'?", "15 minus 12 = 3.", listOf("3 Uhr nachmittags", "5 Uhr morgens", "1 Uhr mittags"), 0, "Super! 15:00 Uhr ist 3 Uhr nachmittags.", 1),
            TaskBuilder.seq(id, 18, "Ordne diese Uhrzeiten von morgens nach abends:", "Vom kleinsten zum größten Wert.", listOf("07:30 Uhr (Frühstück)", "12:30 Uhr (Mittagessen)", "16:00 Uhr (Nachmittag)", "21:30 Uhr (Schlafenszeit)"), "Wunderbar sortiert!", 1),
            TaskBuilder.scenario(id, 19, "Du kochst Nudeln. Es ist 12:10 Uhr und sie müssen 10 Minuten kochen. Wann sind sie fertig?", "10 + 10 Minuten.", listOf("Um 12:20 Uhr", "Um 12:30 Uhr", "Um 13:10 Uhr"), 0, "Perfekt! Um 12:20 Uhr kannst du den Herd ausschalten.", 1),
            TaskBuilder.mc(id, 20, "Was bedeutet '20:00 Uhr'?", "20 minus 12 = 8.", listOf("8 Uhr abends", "2 Uhr nachmittags", "10 Uhr abends"), 0, "Genau! 20:00 Uhr = 8 Uhr abends.", 1),
            TaskBuilder.tf(id, 21, "Zwischen 09:30 Uhr und 10:00 Uhr liegt genau eine halbe Stunde (30 Minuten).", "30 + 30 = 60 Minuten.", true, "Richtig!", 1),
            TaskBuilder.mc(id, 22, "Es ist 13:45 Uhr. In wie vielen Minuten ist es 14:00 Uhr?", "Von 45 bis 60.", listOf("In 15 Minuten", "In 45 Minuten", "In 30 Minuten"), 0, "Super! Eine Viertelstunde bis 14 Uhr.", 2),
            TaskBuilder.scenario(id, 23, "Du möchtest um 07:00 Uhr aufstehen. Welche Uhrzeit stellst du am Wecker ein?", "Morgens ist 07:00, abends ist 19:00.", listOf("07:00 Uhr", "19:00 Uhr", "17:00 Uhr"), 0, "Genau! 07:00 Uhr morgens — gut geprüft!", 1),
            TaskBuilder.mc(id, 24, "Welche Hilfe am Handy unterstützt dich, wenn du ein Zeitgefühl trainieren willst?", "Sichtbare Zeit.", listOf("Ein Timer (Countdown) oder Wecker mit Erinnerung", "Die Taschenlampe", "Die Kamera"), 0, "Sehr hilfreich! Ein Timer zeigt dir genau, wie viele Minuten noch bleiben.", 1)
        )
        return LearningUnit(
            id = id, number = 24, domainId = "rechnen",
            title = "Uhrzeit lesen & verstehen",
            subtitle = "Analog, digital und Zeitspannen sicher einschätzen",
            easyExplanation = listOf(
                "Die Uhrzeit hilft dir, pünktlich zu sein, Busse zu erwischen und deinen Tag entspannt zu planen.",
                "Eine Stunde hat 60 Minuten, eine halbe Stunde 30 Minuten und eine Viertelstunde 15 Minuten.",
                "Bei digitalen Uhrzeiten nach 12 Uhr ziehst du einfach 12 ab: 14:00 Uhr = 2 Uhr nachmittags, 18:00 Uhr = 6 Uhr abends.",
                "Ein Timer oder Wecker am Handy hilft dir zuverlässig, keine Uhrzeit zu verpassen."
            ),
            ultraSimpleSummary = listOf(
                "1 Stunde = 60 Minuten.",
                "Halbe Stunde = 30 Minuten.",
                "Viertelstunde = 15 Minuten.",
                "Nach 12 Uhr: 14 Uhr = 2 Uhr, 18 Uhr = 6 Uhr."
            ),
            keyRules = listOf(
                "Kurzer Zeiger = Stunde, langer Zeiger = Minute.",
                "Halb vier = 15:30 Uhr (vor 4 Uhr!).",
                "Für Wege immer 10 Minuten Puffer einplanen."
            ),
            everydaySituation = "Du schaust auf die Abfahrtszeit deines Busses und rechnest aus, wann du losgehen musst.",
            mission = EverydayMission(
                title = "Mein Zeit-Gefühl-Test",
                scenario = "Nutze heute einmal bewusst die Uhrzeit und einen Timer.",
                steps = listOf(
                    "Lies jetzt die aktuelle Uhrzeit ab und sage sie laut in Worten.",
                    "Stelle für eine kleine Aufgabe (z. B. 5 Minuten aufräumen) einen Timer.",
                    "Berechne, wie spät es in genau 30 Minuten sein wird."
                )
            ),
            diagramType = VisualDiagramType.CLOCK_TIME,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit25KalenderZeiten(): LearningUnit {
        val id = "u25_kalender_zeiten"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Wie viele Tage hat eine Woche?", "Montag bis Sonntag.", listOf("7 Tage", "5 Tage", "10 Tage"), 0, "Genau! Eine Woche hat 7 Tage.", 1, "Kalender"),
            TaskBuilder.mc(id, 2, "Welche beiden Tage gehören zum Wochenende?", "Samstag und Sonntag.", listOf("Samstag und Sonntag", "Montag und Dienstag", "Mittwoch und Donnerstag"), 0, "Richtig! Samstag und Sonntag bilden das Wochenende.", 1),
            TaskBuilder.mc(id, 3, "Welcher Tag kommt direkt nach dem Mittwoch?", "Mo, Di, Mi, ...", listOf("Donnerstag", "Dienstag", "Freitag"), 0, "Super! Nach Mittwoch kommt Donnerstag.", 1),
            TaskBuilder.mc(id, 4, "Welcher Tag war gestern, wenn heute Montag ist?", "Einen Tag zurück.", listOf("Sonntag", "Dienstag", "Samstag"), 0, "Genau! Vor Montag war Sonntag.", 1),
            TaskBuilder.seq(id, 5, "Bringe die Wochentage ab Montag in die richtige Reihenfolge:", "Der Start der Arbeitswoche.", listOf("Montag", "Dienstag", "Mittwoch", "Donnerstag"), "Prima! Montag, Dienstag, Mittwoch, Donnerstag — danach Freitag, Samstag, Sonntag.", 1),
            TaskBuilder.mc(id, 6, "Wie viele Monate hat ein ganzes Jahr?", "Januar bis Dezember.", listOf("12 Monate", "7 Monate", "24 Monate"), 0, "Genau! Ein Jahr hat 12 Monate.", 1),
            TaskBuilder.mc(id, 7, "Welcher Monat ist der erste Monat im Jahr?", "Direkt nach Silvester.", listOf("Januar", "Dezember", "März"), 0, "Richtig! Der Januar ist Monat Nummer 1.", 1),
            TaskBuilder.mc(id, 8, "Welcher Monat ist der letzte Monat im Jahr?", "Monat Nummer 12.", listOf("Dezember", "November", "Oktober"), 0, "Genau! Im Dezember endet das Jahr.", 1),
            TaskBuilder.mc(id, 9, "Auf einer Einladung steht das Datum '15.04.'. Welcher Monat ist die 04?", "Januar(1), Februar(2), März(3), April(4).", listOf("April", "Mai", "Februar"), 0, "Super gezählt! 04 ist der April.", 2),
            TaskBuilder.mc(id, 10, "Welcher Monat ist die Nummer 10 im Datum '03.10.'?", "Zähle von 1 bis 10.", listOf("Oktober", "Dezember", "August"), 0, "Klasse! 10 ist der Oktober.", 2),
            TaskBuilder.tf(id, 11, "Am 1. Januar, an Weihnachten und an Ostern sind gesetzliche Feiertage — dann haben normale Supermärkte geschlossen.", "Vor Feiertagen rechtzeitig einkaufen!", true, "Sehr wichtig für den Alltag! Vor Feiertagen immer einen Tag vorher einkaufen.", 1),
            TaskBuilder.scenario(id, 12, "Morgen ist ein Feiertag und alle Supermärkte sind zu. Was machst du heute?", "Vorausplanen hilft.", listOf("Heute schon genug Essen für morgen mit einkaufen", "Morgen vor verschlossener Tür stehen", "Gar nichts essen"), 0, "Super mitgedacht!", 1),
            TaskBuilder.mc(id, 13, "Was bedeutet 'übermorgen', wenn heute Dienstag ist?", "Zwei Tage weiter.", listOf("Donnerstag", "Mittwoch", "Montag"), 0, "Genau! Morgen = Mittwoch, übermorgen = Donnerstag.", 1),
            TaskBuilder.mc(id, 14, "Welche vier Jahreszeiten gibt es bei uns?", "Frühling, Sommer, Herbst, Winter.", listOf("Frühling, Sommer, Herbst und Winter", "Morgen, Mittag, Abend, Nacht", "Montag, Mittwoch, Freitag, Sonntag"), 0, "Richtig! Und zu jeder Jahreszeit passt andere Kleidung.", 1),
            TaskBuilder.tf(id, 15, "Wenn du Geburtstage von Familie und Freunden in deinen Kalender einträgst, vergisst du sie nicht.", "Das freut liebe Menschen sehr!", true, "Genau! Ein kurzer Gruß zum Geburtstag macht viel Freude.", 1),
            TaskBuilder.mc(id, 16, "Was bedeutet 'in zwei Wochen'?", "2 × 7 Tage.", listOf("In 14 Tagen", "In 2 Tagen", "In 20 Tagen"), 0, "Super gerechnet! 2 Wochen = 14 Tage.", 2),
            TaskBuilder.scenario(id, 17, "Du möchtest einen Termin beim Zahnarzt vereinbaren. Du hast nur am Dienstagnachmittag Zeit. Was sagst du?", "Dein Kalender hilft.", listOf("'Ich kann gerne an einem Dienstag ab 14 Uhr kommen. Haben Sie da etwas frei?'", "'Mir egal, ich komme irgendwann.'", "'Dienstags kann ich nie.'"), 0, "Perfekt vorbereitet!", 2),
            TaskBuilder.mc(id, 18, "Welche Abkürzung steht auf Kalendern oft für 'Donnerstag'?", "Die ersten zwei Buchstaben.", listOf("Do", "Di", "De"), 0, "Genau! Mo, Di, Mi, Do, Fr, Sa, So.", 1),
            TaskBuilder.mc(id, 19, "Was bedeutet 'pünktlich sein' bei einem Treffen um 15:00 Uhr?", "Lieber kurz vorher da sein.", listOf("Etwa 5 Minuten vor 15:00 Uhr da sein — oder genau um 15:00 Uhr", "Um 15:30 Uhr kommen", "Gar nicht kommen"), 0, "Richtig! Pünktlichkeit zeigt Respekt und Verlässlichkeit.", 1),
            TaskBuilder.tf(id, 20, "Ein großer Wandkalender mit farbigen Stiften oder ein Handy-Kalender mit Erinnerung hilft sehr beim Überblick.", "Wähle das System, das dir am besten gefällt.", true, "Genau! Manche nutzen sogar beides zusammen.", 1),
            TaskBuilder.mc(id, 21, "Heute ist Freitag. In 3 Tagen hast du einen wichtigen Termin. Welcher Wochentag ist das?", "Samstag (1), Sonntag (2), Montag (3).", listOf("Montag", "Sonntag", "Dienstag"), 0, "Klasse gezählt! In 3 Tagen ist Montag.", 2),
            TaskBuilder.seq(id, 22, "Ordne die Jahreszeiten im Lauf eines Jahres ab dem Frühling:", "Von warm über bunt nach kalt.", listOf("Frühling", "Sommer", "Herbst", "Winter"), "Wunderbar!", 1),
            TaskBuilder.scenario(id, 23, "Du schaust am Sonntagabend in deinen Wochenkalender. Warum ist das eine tolle Gewohnheit?", "Entspannt in die neue Woche starten.", listOf("Du siehst alle Termine der Woche frühzeitig und hast keinen Stress", "Es macht keinen Sinn", "Sonntags darf man keinen Kalender anschauen"), 0, "Genau! Ein kurzer Wochenblick am Sonntag gibt ganz viel Ruhe.", 2),
            TaskBuilder.tf(id, 24, "Ein Monat hat meistens 30 oder 31 Tage — nur der Februar hat 28 (oder im Schaltjahr 29) Tage.", "Gut zu wissen!", true, "Super gewusst!", 2)
        )
        return LearningUnit(
            id = id, number = 25, domainId = "rechnen",
            title = "Kalender, Wochentage & Pünktlichkeit",
            subtitle = "Wochen, Monate, Daten und Feiertage sicher im Blick",
            easyExplanation = listOf(
                "Ein Kalender zeigt dir Tage, Wochen und Monate. So verpasst du keine Termine, Feiertage oder Geburtstage.",
                "Eine Woche hat 7 Tage: Montag bis Freitag sind die Werktage, Samstag und Sonntag das Wochenende.",
                "Ein Jahr hat 12 Monate. In Daten wie '15.04.' steht die erste Zahl für den Tag und die zweite für den Monat (04 = April).",
                "Ein kurzer Blick in den Kalender am Sonntagabend hilft dir, entspannt in die neue Woche zu starten."
            ),
            ultraSimpleSummary = listOf(
                "7 Tage = 1 Woche.",
                "12 Monate = 1 Jahr.",
                "Datum lesen: Tag . Monat . Jahr.",
                "Vor Feiertagen rechtzeitig einkaufen."
            ),
            keyRules = listOf(
                "Mo, Di, Mi, Do, Fr, Sa, So.",
                "Sonntags kurz die nächste Woche anschauen.",
                "Wichtige Termine mit Erinnerung speichern."
            ),
            everydaySituation = "Du möchtest einen Termin in deinen Kalender eintragen und wissen, wann der nächste Feiertag ist.",
            mission = EverydayMission(
                title = "Mein Wochenblick",
                scenario = "Schau heute 2 Minuten lang in deinen Kalender für diese Woche.",
                steps = listOf(
                    "Nenne das heutige Datum und den Wochentag.",
                    "Trage einen kommenden Termin oder Geburtstag ein.",
                    "Prüfe, ob diese Woche ein Feiertag oder besonderer Tag ist."
                )
            ),
            diagramType = VisualDiagramType.CALENDAR_WEEK,
            illustrationRes = img,
            tasks = tasks
        )
    }
}
