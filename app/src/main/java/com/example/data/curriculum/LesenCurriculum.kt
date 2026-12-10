package com.example.data.curriculum

import com.example.R
import com.example.model.EverydayMission
import com.example.model.LearningUnit
import com.example.model.VisualDiagramType

object LesenCurriculum {
    private val img = R.drawable.img_domain_kommunikation_gesundheit_1796892599464

    val units: List<LearningUnit> = listOf(
        buildUnit16Schilder(),
        buildUnit17KurzeTexte(),
        buildUnit18Formulare(),
        buildUnit19ListenNotizen(),
        buildUnit20WoerterAlltag()
    )

    private fun buildUnit16Schilder(): LearningUnit {
        val id = "u16_schilder_symbole"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Was bedeutet das Wort 'EINGANG' an einer Tür?", "Hier kommst du hinein.", listOf("Hier gehst du in das Gebäude hinein", "Hier darf niemand rein", "Hier ist die Toilette"), 0, "Genau! Am Eingang gehst du hinein.", 1, "Schilder"),
            TaskBuilder.mc(id, 2, "Was bedeutet das Wort 'AUSGANG'?", "Der Weg nach draußen.", listOf("Hier gehst du wieder hinaus", "Hier bezahlst du", "Hier wartet der Bus"), 0, "Richtig! Ausgang führt nach draußen.", 1),
            TaskBuilder.mc(id, 3, "An einer Tür steht 'ZIEHEN'. Wie öffnest du sie?", "Zu dir her bewegen.", listOf("Den Griff zu dir heranziehen", "Fest dagegen drücken", "Klopfen und warten"), 0, "Super! Ziehen = zu dir her.", 1),
            TaskBuilder.mc(id, 4, "An einer Tür steht 'DRÜCKEN'. Wie öffnest du sie?", "Von dir weg bewegen.", listOf("Die Tür vorsichtig von dir weg aufdrücken", "Zu dir heranziehen", "Abschließen"), 0, "Genau! Drücken = nach vorne schieben.", 1),
            TaskBuilder.tf(id, 5, "Ein grünes Schild mit einer laufenden Figur und einem Pfeil zeigt den Notausgang.", "Grün steht für Sicherheit und Rettung.", true, "Richtig! Grüne Schilder weisen im Notfall sicher nach draußen.", 1),
            TaskBuilder.mc(id, 6, "Was bedeutet ein blaues Schild mit einem weißen Rollstuhl-Symbol?", "Barrierefreier Zugang.", listOf("Barrierefreier Eingang, Aufzug oder Platz für Menschen mit Behinderung", "Fahrradweg", "Spielplatz"), 0, "Genau! Dieses Symbol zeigt barrierefreie Wege, Toiletten und Plätze.", 1),
            TaskBuilder.mc(id, 7, "Was bedeutet ein gelbes Dreieck mit schwarzem Blitz?", "Warnung!", listOf("Vorsicht: Gefährliche elektrische Spannung (Strom)", "Schnelles WLAN", "Lichtschalter"), 0, "Sehr wichtig! Gelbe Dreiecke warnen immer vor Gefahren.", 1),
            TaskBuilder.mc(id, 8, "Was bedeutet ein roter Kreis mit einem schrägen Strich durch eine Zigarette?", "Roter Kreis mit Strich = Verbot.", listOf("Rauchen verboten", "Hier gibt es Zigaretten", "Raucherbereich"), 0, "Richtig! Ein roter durchgestrichener Kreis heißt immer: Das ist hier verboten.", 1),
            TaskBuilder.scenario(id, 9, "Du stehst im Einkaufszentrum und suchst die Toilette. Nach welchem kurzen Zeichen suchst du?", "Zwei bekannte Buchstaben.", listOf("WC", "LKW", "PLZ"), 0, "Genau! WC steht überall für die Toilette.", 1),
            TaskBuilder.mc(id, 10, "Was bedeutet das Schild 'GEÖFFNET' an einem Laden?", "Du kannst eintreten.", listOf("Der Laden ist offen, du kannst hineingehen", "Der Laden hat zu", "Der Laden zieht um"), 0, "Super! Bei 'Geöffnet' bist du willkommen.", 1),
            TaskBuilder.mc(id, 11, "Was bedeutet 'GESCHLOSSEN' an einer Tür?", "Jetzt ist Pause oder Feierabend.", listOf("Der Laden oder das Büro hat gerade zu", "Du musst drücken", "Alles ist kostenlos"), 0, "Richtig! Auf dem Schild darunter stehen meist die Öffnungszeiten.", 1),
            TaskBuilder.tf(id, 12, "Das Zeichen 'i' auf blauem oder grünem Grund steht für 'Information'.", "Hier bekommst du Auskunft.", true, "Genau! Am 'i' kannst du immer nach dem Weg oder Hilfe fragen.", 1),
            TaskBuilder.mc(id, 13, "Was zeigt ein rotes 'A' mit einer Schlange und einem Kelch in der Stadt?", "Dort bekommst du Medikamente.", listOf("Eine Apotheke", "Eine Bäckerei", "Eine Autowerkstatt"), 0, "Super erkannt! Das rote Apotheken-A ist von weitem sichtbar.", 1),
            TaskBuilder.mc(id, 14, "Was bedeutet das große blaue Schild mit einem weißen 'P'?", "Autos stehen hier.", listOf("Parkplatz", "Polizei", "Post"), 0, "Genau! P steht für Parkplatz.", 1),
            TaskBuilder.scenario(id, 15, "Vor dir auf dem Boden steht ein gelbes Schild: 'Vorsicht Rutschgefahr! Frisch gewischt.' Wie gehst du weiter?", "Langsam und vorsichtig.", listOf("Langsam gehen oder außen herum laufen", "Schnell darüber rennen", "Das Schild wegschieben"), 0, "Sehr sicher reagiert!", 2),
            TaskBuilder.mc(id, 16, "Was bedeutet das Zeichen mit Pfeilen nach oben und unten neben einer Tür mit Personen-Symbol?", "Zwischen den Etagen fahren.", listOf("Aufzug / Fahrstuhl", "Notausgang", "Kasse"), 0, "Richtig! Der Aufzug hilft besonders mit Gepäck, Rollstuhl oder Kinderwagen.", 1),
            TaskBuilder.tf(id, 17, "Ein grünes 'S' im Kreis steht in vielen Städten für die S-Bahn, ein blaues 'U' für die U-Bahn.", "Wichtige Orientierung unterwegs.", true, "Genau! Und ein gelbes 'H' im grünen Kreis ist die Bushaltestelle.", 1),
            TaskBuilder.mc(id, 18, "Was bedeutet 'PRIVAT — KEIN DURCHGANG'?", "Kein öffentlicher Weg.", listOf("Hier wohnen Menschen privat — bitte einen anderen Weg nehmen", "Öffentlicher Park", "Abkürzung zum Bahnhof"), 0, "Richtig! Das respektiert man und geht außen herum.", 2),
            TaskBuilder.mc(id, 19, "Was bedeutet das Schild 'KASSE' im Supermarkt?", "Hier bezahlst du.", listOf("Hier bezahlst du deinen Einkauf", "Hier findest du Obst", "Hier ist die Garderobe"), 0, "Genau! Am Schild 'Kasse' stellst du dich zum Bezahlen an.", 1),
            TaskBuilder.scenario(id, 20, "An einer Baustelle steht 'Betreten verboten'. Was machst du?", "Baustellen sind gefährlich.", listOf("Nicht hineingehen und auf dem sicheren Gehweg bleiben", "Trotzdem abkürzen", "Über den Zaun klettern"), 0, "Sehr gut! Baustellen-Zäune schützen vor Gefahren.", 1),
            TaskBuilder.mc(id, 21, "Was bedeutet ein blaues Schild mit einem weißen Briefumschlag oder Posthorn?", "Briefe und Pakete.", listOf("Post / Briefkasten", "Bäckerei", "Schwimmbad"), 0, "Richtig! Dort kannst du Briefe absenden.", 1),
            TaskBuilder.tf(id, 22, "Rote Schilder mit weißem Rand warnen oft vor Verboten oder wichtigen Stopps, gelbe Dreiecke vor Gefahren.", "Farben helfen beim schnellen Verstehen.", true, "Super gemerkt! Farben und Formen helfen auch ohne viel Text.", 2),
            TaskBuilder.mc(id, 23, "Was bedeutet das Schild 'AUSSER BETRIEB' an einem Automaten oder Aufzug?", "Gerade defekt.", listOf("Das Gerät funktioniert gerade nicht — bitte ein anderes nutzen", "Es ist heute kostenlos", "Es startet gleich"), 0, "Genau! Bei 'Außer Betrieb' suchst du einfach den nächsten Automaten oder fragst nach.", 2),
            TaskBuilder.seq(id, 24, "Ein unbekanntes Schild verstehen:", "Farbe, Bild, Wort anschauen.", listOf("Zuerst auf Farbe und Form achten (Rot = Verbot, Gelb = Warnung, Grün = Rettung)", "Das Bild oder Symbol in der Mitte anschauen", "Bei Unsicherheit kurz jemanden fragen"), "Prima Strategie! Damit verstehst du fast jedes Schild im Alltag.", 2)
        )
        return LearningUnit(
            id = id, number = 16, domainId = "lesen",
            title = "Schilder & Symbole im Alltag",
            subtitle = "Wichtige Hinweise auf einen Blick erkennen",
            easyExplanation = listOf(
                "Überall im Alltag helfen dir Schilder und Symbole, dich sicher zurechtzufinden.",
                "Farben haben feste Bedeutungen: Grün heißt Rettung und Ausgang, Gelb warnt vor Gefahr, Rot zeigt Verbote, Blau gibt Hinweise.",
                "Kurze Wörter wie EINGANG, AUSGANG, ZIEHEN, DRÜCKEN, KASSE und WC begegnen dir jeden Tag.",
                "Wenn du ein Schild nicht kennst, helfen Bild, Farbe und freundliches Nachfragen."
            ),
            ultraSimpleSummary = listOf(
                "Grün = sicherer Ausgang / Hilfe.",
                "Gelb = Vorsicht Gefahr.",
                "Rot = Verbot / Stopp.",
                "Blau = Hinweis / Info."
            ),
            keyRules = listOf(
                "WC = Toilette, i = Information, H = Haltestelle.",
                "Rotes A = Apotheke.",
                "'Außer Betrieb' bedeutet: Gerät funktioniert gerade nicht."
            ),
            everydaySituation = "Du bist im Bahnhof oder in einem Einkaufszentrum und suchst den Aufzug, die Information oder den Ausgang.",
            mission = EverydayMission(
                title = "Schilder-Entdecker unterwegs",
                scenario = "Entdecke heute bei deinem nächsten Weg draußen fünf wichtige Schilder.",
                steps = listOf(
                    "Finde ein Schild mit EINGANG oder AUSGANG.",
                    "Entdecke ein grünes Notausgangs- oder blaues Info-/Barrierefreiheits-Schild.",
                    "Achte an einer Tür darauf, ob dort ZIEHEN oder DRÜCKEN steht."
                )
            ),
            diagramType = VisualDiagramType.SIGNS_AND_SYMBOLS,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit17KurzeTexte(): LearningUnit {
        val id = "u17_kurze_texte"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Nachricht: 'Hallo! Ich komme heute um 16 Uhr zu dir. Bis gleich, Mia.' — Wann kommt Mia?", "Schau auf die Uhrzeit im Text.", listOf("Um 16 Uhr", "Um 6 Uhr morgens", "Erst morgen"), 0, "Genau gelesen! Mia kommt heute um 16 Uhr.", 1, "Text verstehen"),
            TaskBuilder.mc(id, 2, "Schild an der Bäckerei: 'Mo–Fr: 7–18 Uhr, Sa: 7–13 Uhr, So: geschlossen.' — Hat die Bäckerei am Sonntag offen?", "Schau auf 'So:'.", listOf("Nein, am Sonntag ist geschlossen", "Ja, bis 18 Uhr", "Ja, den ganzen Tag"), 0, "Super erkannt! 'So: geschlossen' heißt am Sonntag ist zu.", 1),
            TaskBuilder.mc(id, 3, "Zettel im Hausflur: 'Am Dienstag von 9 bis 11 Uhr wird das Wasser abgestellt.' — Wann gibt es kein Wasser?", "Tag und Uhrzeit genau lesen.", listOf("Dienstag von 9 bis 11 Uhr", "Montag abends", "Die ganze Woche"), 0, "Klasse! So kannst du vorher schon etwas Wasser in eine Kanne füllen.", 1),
            TaskBuilder.tf(id, 4, "Um einen kurzen Text gut zu verstehen, hilft es, die wichtigsten W-Wörter zu suchen: Wer? Wann? Wo?", "Das macht jeden Text übersichtlich.", true, "Genau! Wer, Wann und Wo sind die Schlüssel zu jeder Nachricht.", 1),
            TaskBuilder.mc(id, 5, "Arzt-Zettel: 'Nächster Termin: Donnerstag, 12. Mai, 10:30 Uhr. Bitte Impfpass mitbringen.' — Was sollst du mitnehmen?", "Lies den letzten Satz.", listOf("Den Impfpass", "Einen Regenschirm", "Einen Fußball"), 0, "Perfekt gefunden! Impfpass direkt bereitlegen.", 1),
            TaskBuilder.scenario(id, 6, "Nachricht von der Werkstatt: 'Morgen machen wir einen Ausflug. Bitte festes Schuhwerk und Regenjacke einpacken.' Was ziehst du an?", "Schau genau auf die zwei Dinge.", listOf("Feste Schuhe und eine Regenjacke", "Sandalen und Badeanzug", "Hausschuhe"), 0, "Super verstanden! So bist du bestens gerüstet.", 2),
            TaskBuilder.mc(id, 7, "Aushang: 'Der Aufzug wird heute von 13 bis 14 Uhr gewartet.' — Was bedeutet 'gewartet'?", "Ein Techniker prüft ihn.", listOf("Der Aufzug wird geprüft und fährt in dieser Stunde nicht", "Man muss dort warten", "Der Aufzug ist neu gestrichen"), 0, "Gut gewusst! 'Wartung' bedeutet Überprüfung/Reparatur.", 2),
            TaskBuilder.mc(id, 8, "Auf einer Saftflasche steht: 'Vor Gebrauch gut schütteln. Nach dem Öffnen kühl lagern.' — Wohin kommt die offene Flasche?", "Achte auf 'kühl lagern'.", listOf("In den Kühlschrank", "Auf die Heizung", "In den Backofen"), 0, "Genau! 'Kühl lagern' heißt in den Kühlschrank stellen.", 1),
            TaskBuilder.tf(id, 9, "Wenn ein Text sehr lang ist, darfst du ihn absatzweise lesen oder dir vorlesen lassen.", "Schritt für Schritt verstehen.", true, "Absolut! Vorlesen lassen und in kleine Teile gliedern hilft enorm.", 1),
            TaskBuilder.mc(id, 10, "SMS: 'Treffpunkt: Haupteingang Kino, 18:15 Uhr. Film startet 18:30 Uhr.' — Wo trefft ihr euch?", "Suche das Wort 'Treffpunkt'.", listOf("Am Haupteingang vom Kino", "Zu Hause", "Im Bus"), 0, "Richtig! Und 18:15 Uhr ist 15 Minuten vor dem Film.", 1),
            TaskBuilder.mc(id, 11, "Auf einer Medikamenten-Schachtel steht: '1 Tablette morgens nach dem Essen.' — Wann nimmst du sie?", "Genau lesen!", listOf("Morgens nach dem Frühstück", "Abends vor dem Schlafen", "Drei Stück auf einmal"), 0, "Sehr wichtig und genau richtig gelesen!", 2),
            TaskBuilder.scenario(id, 12, "In einer Einladung steht: 'Bitte sag mir bis Freitag Bescheid, ob du kommst.' Was solltest du tun?", "Auf die Bitte antworten.", listOf("Spätestens am Freitag anrufen oder schreiben, ob du kommst", "Einfach gar nicht antworten", "Erst am Sonntag schreiben"), 0, "Super! So kann der Gastgeber gut planen.", 2),
            TaskBuilder.mc(id, 13, "Zettel an der Tür: 'Paket wurde bei Nachbarin Frau Weber (2. Stock) abgegeben.' — Wo holst du dein Paket ab?", "Name und Stockwerk lesen.", listOf("Bei Frau Weber im 2. Stock", "Im Keller", "Bei der Postfiliale"), 0, "Perfekt gelesen!", 1),
            TaskBuilder.tf(id, 14, "Das Wort 'inklusive' bedeutet 'mit enthalten', 'exklusive' bedeutet 'nicht enthalten'.", "Praktisch auf Schildern und Tickets.", true, "Genau! Zum Beispiel 'Frühstück inklusive' heißt Frühstück ist dabei.", 2),
            TaskBuilder.mc(id, 15, "Hinweis im Schwimmbad: 'Einlass nur bis 19:00 Uhr. Badeschluss 20:00 Uhr.' — Kannst du um 19:30 Uhr noch neu hineingehen?", "Vergleiche 19:30 Uhr mit 19:00 Uhr.", listOf("Nein, der letzte Einlass war um 19:00 Uhr", "Ja, bis 22 Uhr", "Ja, die ganze Nacht"), 0, "Stark erkannt! Nach 19:00 Uhr kommt man nicht mehr neu rein.", 2),
            TaskBuilder.mc(id, 16, "Nachricht: 'Bitte bring 5 Euro für das gemeinsame Kochen mit.' — Wie viel Geld packst du ein?", "Schau auf den Betrag.", listOf("5 Euro", "50 Euro", "Kein Geld"), 0, "Genau! 5 Euro für das gemeinsame Kochen.", 1),
            TaskBuilder.seq(id, 17, "So verstehst du eine wichtige Nachricht sicher:", "Ruhe, Hauptinfos, Antwort.", listOf("Text langsam lesen oder vorlesen lassen", "Wichtige Infos markieren: Wer, Wann, Wo, Was?", "Termin eintragen oder kurz antworten"), "Klasse Methode! Damit geht keine Info mehr verloren.", 2),
            TaskBuilder.mc(id, 18, "Auf einem Waschmittel steht: 'Für bunte Wäsche, 20–60 °C.' — Passt dieses Mittel für bunte T-Shirts bei 40 Grad?", "40 liegt zwischen 20 und 60.", listOf("Ja, es passt genau", "Nein, nur für weiße Schuhe", "Nein, nur für Geschirr"), 0, "Genau! 40 Grad liegt sicher zwischen 20 und 60 Grad.", 2),
            TaskBuilder.scenario(id, 19, "Du bekommst eine Nachricht mit einem Wort, das du nicht kennst. Was machst du?", "Nachfragen ist schlau.", listOf("Das Wort nachschlagen oder jemanden freundlich fragen, was es bedeutet", "Die Nachricht sofort löschen", "So tun als hättest du sie verstanden"), 0, "Super! Jedes neue Wort, das du fragst, kennst du danach für immer.", 1),
            TaskBuilder.mc(id, 20, "Aushang im Bus: 'Haltestelle Marktplatz entfällt heute wegen Baustelle. Bitte am Rathaus aussteigen.' — Wo steigst du aus?", "Achte auf die Ersatz-Haltestelle.", listOf("Am Rathaus", "Am Marktplatz", "Gar nicht"), 0, "Sehr aufmerksam gelesen!", 2),
            TaskBuilder.tf(id, 21, "Ausrufezeichen (!) oder fett gedruckte Wörter zeigen oft besonders wichtige Hinweise an.", "Auf Hervorhebungen achten.", true, "Genau! Sie lenken deinen Blick auf das Wichtigste.", 1),
            TaskBuilder.mc(id, 22, "Öffnungszeiten Arztpraxis: 'Mo–Fr 8–12 Uhr, Mo & Do auch 15–18 Uhr.' — Ist die Praxis am Dienstag um 16 Uhr offen?", "Prüfe Dienstag nachmittags.", listOf("Nein, nachmittags ist nur Montag und Donnerstag offen", "Ja, jeden Nachmittag", "Ja, auch am Sonntag"), 0, "Hervorragend genau gelesen!", 3),
            TaskBuilder.mc(id, 23, "Auf einer Tiefkühl-Pizza steht: 'Backofen auf 200 °C vorheizen, 12 Minuten backen.' — Wie lange bleibt die Pizza im Ofen?", "Suche die Minuten.", listOf("12 Minuten", "200 Minuten", "2 Stunden"), 0, "Genau! 200 °C ist die Hitze, 12 Minuten ist die Backzeit.", 1),
            TaskBuilder.tf(id, 24, "Wenn du eine wichtige Nachricht verstanden hast, ist ein kurzes 'Okay, danke!' als Antwort sehr hilfreich.", "Der Absender weiß dann Bescheid.", true, "Genau! Eine kurze Rückmeldung freut jeden.", 1)
        )
        return LearningUnit(
            id = id, number = 17, domainId = "lesen",
            title = "Kurze Texte & Nachrichten verstehen",
            subtitle = "Wichtige Infos in Aushängen, SMS und Hinweisen finden",
            easyExplanation = listOf(
                "Jeden Tag begegnen uns kurze Texte: Nachrichten auf dem Handy, Zettel im Hausflur, Öffnungszeiten oder Hinweise auf Packungen.",
                "Du musst nicht jedes einzelne Wort auswendig kennen. Suche gezielt nach den wichtigsten Fragen: Wer? Wann? Wo? Was ist zu tun?",
                "Lies Zahlen wie Uhrzeiten, Daten und Euro-Beträge besonders aufmerksam.",
                "Nutze gerne die Vorlesefunktion oder frage nach, wenn ein Wort unklar ist."
            ),
            ultraSimpleSummary = listOf(
                "Langsam lesen oder vorlesen lassen.",
                "Suchen: Wann? Wo? Was?",
                "Zahlen und Uhrzeiten genau prüfen.",
                "Bei unklaren Wörtern nachfragen."
            ),
            keyRules = listOf(
                "Öffnungszeiten genau nach Wochentag prüfen.",
                "'Kühl lagern' = in den Kühlschrank stellen.",
                "Auf Einladungen kurz antworten ('Okay, ich komme!')."
            ),
            everydaySituation = "Im Hausflur hängt ein wichtiger Zettel oder du bekommst eine Nachricht zu einem Treffen.",
            mission = EverydayMission(
                title = "Info-Detektiv im Alltag",
                scenario = "Lies heute eine Verpackung, ein Öffnungszeiten-Schild oder eine Nachricht ganz genau.",
                steps = listOf(
                    "Wähle einen kurzen Text aus deinem Alltag aus.",
                    "Finde heraus: Was ist die wichtigste Zahl oder Info darin?",
                    "Erkläre in einem kurzen Satz, was der Text bedeutet."
                )
            ),
            diagramType = VisualDiagramType.FORM_AND_LIST,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit18Formulare(): LearningUnit {
        val id = "u18_formulare"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Was trägst du in das Feld 'Vorname' ein?", "Dein Rufname.", listOf("Deinen ersten Namen (z. B. Lukas oder Anna)", "Deinen Familiennamen", "Deine Straße"), 0, "Genau! Der Vorname ist dein Rufname.", 1, "Formulare"),
            TaskBuilder.mc(id, 2, "Was trägst du in das Feld 'Nachname' (oder Familienname) ein?", "Dein Familienname.", listOf("Deinen Familiennamen (z. B. Müller)", "Dein Geburtsdatum", "Deine Telefonnummer"), 0, "Richtig! Vorname und Nachname stehen genau auf deinem Ausweis.", 1),
            TaskBuilder.mc(id, 3, "Wofür steht die Abkürzung 'PLZ' auf einem Formular?", "Fünf Ziffern vor dem Ortsnamen.", listOf("Postleitzahl (5 Ziffern deines Wohnorts)", "Platznummer", "Polizeinummer"), 0, "Super! In Deutschland hat jede Postleitzahl genau 5 Ziffern.", 1),
            TaskBuilder.tf(id, 4, "Deine eigenen Daten (Name, Adresse, Geburtsdatum) auf einer kleinen Karte im Geldbeutel zu haben hilft beim Abschreiben.", "Ein genialer Alltagshelfer!", true, "Ja! So verschreibst du dich nie bei Formularen.", 1),
            TaskBuilder.mc(id, 5, "Was bedeutet das Feld 'Geburtsdatum'?", "Wann du geboren bist.", listOf("Tag, Monat und Jahr deiner Geburt (z. B. 14.03.1998)", "Das heutige Datum", "Deine Lieblingszahl"), 0, "Genau! Tag, Monat, Jahr.", 1),
            TaskBuilder.mc(id, 6, "Was gehört in die Zeile 'Ort, Datum' ganz unten über der Unterschrift?", "Wo und wann du unterschreibst.", listOf("Dein aktueller Ort und das heutige Datum", "Dein Geburtsort und Geburtsjahr", "Der Name deines Nachbarn"), 0, "Prima! Zum Beispiel: 'Berlin, 10.12.2026'.", 2),
            TaskBuilder.tf(id, 7, "Man sollte ein Formular erst unterschreiben, wenn man verstanden hat, worum es geht.", "Unterschriften sind verbindlich!", true, "Ganz wichtig! Wenn etwas unklar ist, erst in Ruhe nachfragen.", 1),
            TaskBuilder.scenario(id, 8, "Auf einem Formular steht 'Unterschrift'. Was schreibst du dort hinein?", "Dein eigener Namenszug.", listOf("Deinen eigenen Namen handschriftlich", "Ein Smiley", "Das Wort 'Unterschrift'"), 0, "Richtig! Deine persönliche Unterschrift gehört in dieses Feld.", 1),
            TaskBuilder.mc(id, 9, "Was bedeutet 'Anschrift'?", "Wo du wohnst.", listOf("Straße, Hausnummer, Postleitzahl und Wohnort", "Deine E-Mail-Adresse", "Deine Augenfarbe"), 0, "Genau! Anschrift ist ein anderes Wort für Adresse.", 2),
            TaskBuilder.mc(id, 10, "Was bedeutet ein kleines Sternchen (*) neben einem Feld im Online-Formular?", "Pflichtfeld.", listOf("Dieses Feld muss ausgefüllt werden", "Dieses Feld ist egal", "Hier kostet es Geld"), 0, "Super gewusst! Felder mit * sind Pflichtfelder.", 2),
            TaskBuilder.tf(id, 11, "Auf Formularen mit kleinen Kästchen bedeutet 'Zutreffendes ankreuzen': Du machst ein Kreuz (X) bei dem, was für dich stimmt.", "Klar und einfach.", true, "Genau! Ein deutliches Kreuz im richtigen Kästchen.", 1),
            TaskBuilder.mc(id, 12, "Was bedeutet 'IBAN' auf einem Bank- oder Vereinsformular?", "Deine Kontonummer in Europa.", listOf("Deine persönliche Kontonummer (beginnt in Deutschland mit DE...)", "Deine Handynummer", "Deine Hausnummer"), 0, "Sehr gut! Deine IBAN steht auf deiner Bankkarte — gib sie aber nur an vertrauenswürdige Stellen weiter!", 2),
            TaskBuilder.scenario(id, 13, "Eine fremde Website im Internet fragt dich bei einem Gewinnspiel nach deiner IBAN und deinem Ausweis. Was tust du?", "Schütze deine sensiblen Daten!", listOf("Die Seite schließen und keine Daten eingeben", "Alles sofort eintippen", "Die Daten eines Freundes eingeben"), 0, "Sehr sicher gehandelt! Sensible Daten gehören niemals in unseriöse Gewinnspiele.", 3),
            TaskBuilder.mc(id, 14, "Welcher Stift eignet sich am besten für offizielle Papier-Formulare?", "Gut lesbar und dokumentenecht.", listOf("Ein blauer oder schwarzer Kugelschreiber", "Ein hellgelber Textmarker", "Ein Bleistift"), 0, "Genau! Blauer oder schwarzer Kugelschreiber ist immer richtig.", 1),
            TaskBuilder.tf(id, 15, "Wenn du dich auf einem Papier-Formular verschreibst, kannst du das Wort sauber durchstreichen oder nach einem neuen Blatt fragen.", "Verschreiben passiert jedem!", true, "Genau! Ein sauberer Strich durch den Fehler ist völlig in Ordnung.", 1),
            TaskBuilder.mc(id, 16, "Was steht im Feld 'Telefonnummer' oder 'Mobil'?", "Wie man dich erreichen kann.", listOf("Deine Festnetz- oder Handynummer", "Deine Schuhgröße", "Deine Postleitzahl"), 0, "Richtig! So kann man dich bei Rückfragen erreichen.", 1),
            TaskBuilder.mc(id, 17, "Was bedeutet 'Familienstand'?", "Zum Beispiel ledig oder verheiratet.", listOf("Ob du ledig, verheiratet oder geschieden bist", "Wie viele Zimmer deine Wohnung hat", "Wie viele Geschwister du hast"), 0, "Gut gewusst! Wer nicht verheiratet ist, kreuzt 'ledig' an.", 2),
            TaskBuilder.seq(id, 18, "Ein Formular sauber ausfüllen:", "Erst lesen, dann schreiben, dann prüfen.", listOf("Formular erst einmal ruhig durchlesen (oder vorlesen lassen)", "Alle bekannten Felder ordentlich in Druckbuchstaben ausfüllen", "Vor dem Unterschreiben alles noch einmal prüfen oder prüfen lassen"), "Perfekt! So passieren kaum Fehler.", 2),
            TaskBuilder.mc(id, 19, "Warum hilft es, auf Papier-Formularen in deutlicher Druckschrift zu schreiben?", "Besser lesbar.", listOf("Damit andere deine Daten sicher und ohne Fehler lesen können", "Weil es schneller geht", "Weil Schreibschrift verboten ist"), 0, "Genau! Druckbuchstaben sind sehr klar lesbar.", 1),
            TaskBuilder.scenario(id, 20, "Du meldest dich in der Stadtbücherei oder im Sportverein an und bist bei einer Frage im Formular unsicher. Was tust du?", "Einfach vor Ort fragen.", listOf("Die Mitarbeiterin am Schalter freundlich fragen, was dort hineingehört", "Das Formular leer abgeben", "Nach Hause gehen"), 0, "Super! Mitarbeiter helfen dir beim Ausfüllen sehr gerne.", 1),
            TaskBuilder.mc(id, 21, "Was bedeutet 'Staatsangehörigkeit'?", "Welches Land im Pass steht.", listOf("Das Land, dessen Pass oder Ausweis du hast (z. B. deutsch)", "Die Stadt, in der du wohnst", "Dein Urlaubsziel"), 0, "Richtig! Das steht auch auf deinem Ausweis.", 2),
            TaskBuilder.tf(id, 22, "Es ist sinnvoll, von wichtigen ausgefüllten Anträgen vor dem Abschicken eine Kopie oder ein Foto für dich zu behalten.", "So weißt du immer, was du abgeschickt hast.", true, "Sehr klug! Eine Kopie im eigenen Ordner gibt dir Sicherheit.", 2),
            TaskBuilder.mc(id, 23, "Was bedeutet 'Anrede' auf Formularen?", "Wie man dich anspricht.", listOf("Frau, Herr oder Divers / keine Angabe", "Dein Spitzname", "Deine Telefonnummer"), 0, "Genau!", 1),
            TaskBuilder.scenario(id, 24, "Ein Amt schickt dir einen langen Antrag. Wie gehst du vor?", "Hilfe annehmen macht es leicht.", listOf("Einen Termin mit deiner Vertrauensperson, Familie oder Beratungsstelle zum gemeinsamen Ausfüllen machen", "Den Antrag ungeöffnet wegwerfen", "Blind unterschreiben"), 0, "Sehr gut und selbstständig organisiert!", 2)
        )
        return LearningUnit(
            id = id, number = 18, domainId = "lesen",
            title = "Formulare & persönliche Daten",
            subtitle = "Wichtige Felder verstehen und Daten sicher schützen",
            easyExplanation = listOf(
                "Im Alltag füllst du manchmal Formulare aus — zum Beispiel beim Arzt, im Sportverein oder auf dem Amt.",
                "Fast immer werden ähnliche Daten gefragt: Vorname, Nachname, Geburtsdatum, Anschrift (Straße, PLZ, Ort) und Telefonnummer.",
                "Schreibe deine eigenen Daten auf eine kleine Merkkarte, damit du sie immer leicht abschreiben kannst.",
                "Wichtig: Unterschreibe niemals etwas, das du nicht verstanden hast, und schütze Bankdaten wie deine IBAN."
            ),
            ultraSimpleSummary = listOf(
                "Vorname + Nachname.",
                "Anschrift = Straße, PLZ, Ort.",
                "Kugelschreiber und Druckschrift nutzen.",
                "Erst verstehen — dann unterschreiben!"
            ),
            keyRules = listOf(
                "PLZ hat in Deutschland immer 5 Ziffern.",
                "Sternchen (*) bedeutet Pflichtfeld.",
                "Bei schwierigen Formularen Hilfe holen."
            ),
            everydaySituation = "Du möchtest dich im Verein anmelden oder beim neuen Arzt den Anmeldebogen ausfüllen.",
            mission = EverydayMission(
                title = "Meine Daten-Merkkarte",
                scenario = "Prüfe heute, ob du deine wichtigsten eigenen Daten griffbereit hast.",
                steps = listOf(
                    "Überprüfe deinen vollständigen Namen und dein Geburtsdatum.",
                    "Prüfe deine genaue Straße, Hausnummer, PLZ und Wohnort.",
                    "Lege fest, wen du bei schwierigen Formularen um Hilfe bittest."
                )
            ),
            diagramType = VisualDiagramType.FORM_AND_LIST,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit19ListenNotizen(): LearningUnit {
        val id = "u19_listen_notizen"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Wobei hilft dir eine Einkaufsliste im Supermarkt?", "Du vergisst nichts und kaufst nicht zu viel.", listOf("Du vergisst nichts Wichtiges und sparst Geld", "Du brauchst länger im Laden", "Sie macht den Rucksack schwer"), 0, "Genau! Mit einer Liste kaufst du gezielt und entspannt ein.", 1, "Listen"),
            TaskBuilder.mc(id, 2, "Wie kannst du eine Einkaufsliste auch ohne viel Schreiben erstellen?", "Bilder und Sprache helfen.", listOf("Mit kleinen Zeichnungen, Fotos oder Sprachnotizen am Handy", "Gar nicht", "Durch Auswendiglernen von 30 Sachen"), 0, "Super! Ein Foto vom leeren Kühlschrank oder eine Sprachnotiz funktioniert wunderbar.", 1),
            TaskBuilder.tf(id, 3, "Auf einer Liste reichen kurze Stichworte wie 'Milch, Brot, Äpfel' — du brauchst keine langen Sätze.", "Kurz und klar ist am besten!", true, "Genau! Stichworte liest man im Laden blitzschnell.", 1),
            TaskBuilder.seq(id, 4, "So schreibst du eine gute Einkaufsliste:", "Erst nachschauen, dann aufschreiben, dann mitnehmen.", listOf("In Kühlschrank und Vorratsschrank schauen, was fehlt", "Fehlende Dinge als Stichworte aufschreiben", "Liste einstecken und im Laden jedes Teil abhaken"), "Klasse! So vergisst du nie wieder die Milch.", 2),
            TaskBuilder.mc(id, 5, "Was ist eine 'Packliste'?", "Hilft vor Ausflügen und Reisen.", listOf("Eine Liste mit allem, was du für einen Ausflug oder Urlaub einpacken willst", "Eine Speisekarte", "Ein Telefonbuch"), 0, "Genau! Vor dem Urlaub oder Sport verhindert eine Packliste Stress.", 1),
            TaskBuilder.scenario(id, 6, "Du merkst am Mittwoch, dass die Zahnpasta fast leer ist. Wann schreibst du sie auf deine Einkaufsliste?", "Sofort, bevor man es vergisst.", listOf("Direkt jetzt auf den Zettel oder ins Handy schreiben", "Warten bis sie ganz leer ist", "Hoffen, dass du Samstag daran denkst"), 0, "Sehr clever! Sofort aufschreiben entlastet deinen Kopf.", 1),
            TaskBuilder.mc(id, 7, "Welche Mengenangabe auf einer Einkaufsliste ist besonders klar?", "Zahl + Produkt.", listOf("'6 Eier, 1 Liter Milch, 4 Äpfel'", "'Etwas zu essen'", "'Viel Zeug'"), 0, "Perfekt! Mit Zahlen weißt du genau, wie viel du brauchst.", 1),
            TaskBuilder.tf(id, 8, "Wenn du eine Einkaufsliste nach Abteilungen ordnest (Obst, Kühlregal, Brot), findest du alles noch schneller.", "Profi-Trick für entspanntes Einkaufen.", true, "Stimmt! Dann musst du nicht kreuz und quer durch den Laden laufen.", 2),
            TaskBuilder.mc(id, 9, "Wofür sind kurze Notizen nach einem Telefonat oder Termin nützlich?", "Damit nichts verloren geht.", listOf("Um Datum, Uhrzeit und Namen sicher festzuhalten", "Um Papier zu verbrauchen", "Das braucht niemand"), 0, "Genau! Wer schreibt, bleibt entspannt.", 1),
            TaskBuilder.scenario(id, 10, "Du gehst zum Schwimmen. Welche 3 Dinge gehören sicher auf deine Packliste?", "Praktisch denken.", listOf("Badesachen, Handtuch und Duschgel", "Wintermantel, Kochtopf und Hammer", "Nur ein Bleistift"), 0, "Super zusammengestellt!", 1),
            TaskBuilder.mc(id, 11, "Wo liegt ein Notizblock mit Stift zu Hause am praktischsten?", "Immer griffbereit.", listOf("An einem festen Platz — z. B. in der Küche oder neben dem Telefon", "Im Keller hinter Kisten", "In einem Schuh"), 0, "Richtig! Dann kannst du Ideen sofort festhalten.", 1),
            TaskBuilder.tf(id, 12, "Auf dem Handy kannst du Aufgaben auch einfach einsprechen statt zu tippen.", "Spracheingabe ist eine super Barrierefreiheits-Hilfe.", true, "Genau! Die Mikrofon-Taste auf der Tastatur macht Notizen ganz einfach.", 1),
            TaskBuilder.mc(id, 13, "Was ist eine 'To-do-Liste'?", "Eine Aufgabenliste.", listOf("Eine Liste mit Dingen, die ich noch erledigen möchte", "Eine Liste mit Filmen", "Eine Wegbeschreibung"), 0, "Genau! Und das Schönste daran ist das Abhaken.", 1),
            TaskBuilder.scenario(id, 14, "Du willst für einen Geburtstag einkaufen, hast aber nur 15 Euro dabei. Wie hilft dir die Liste?", "Vorher grob überschlagen.", listOf("Die wichtigsten Sachen zuerst aufschreiben und ungefähr Preise dazuschreiben", "Ohne Liste losgehen", "Alles in den Wagen legen"), 0, "Sehr klug geplant! So reicht dein Geld sicher.", 2),
            TaskBuilder.mc(id, 15, "Was machst du auf deiner Einkaufsliste, sobald du ein Produkt in den Einkaufskorb gelegt hast?", "Übersicht behalten.", listOf("Durchstreichen oder abhaken", "Noch einmal neu schreiben", "Den Zettel wegwerfen"), 0, "Genau! Dann siehst du sofort, was noch fehlt.", 1),
            TaskBuilder.tf(id, 16, "Eine feste Wochen-Checkliste (z. B. Müll rausbringen, Blumen gießen) hilft, wiederkehrende Aufgaben leicht zu erledigen.", "Gute Gewohnheiten sichtbar machen.", true, "Absolut! Das spart viel Nachdenken.", 1),
            TaskBuilder.mc(id, 17, "Welche Info fehlt bei dieser Telefon-Notiz: 'Frau Klein ruft zurück'?", "Wie und wann erreicht man sie?", listOf("Die Telefonnummer und der Grund des Anrufs", "Ihre Lieblingsfarbe", "Das Wetter"), 0, "Super mitgedacht! Nummer und kurzes Stichwort sind sehr wichtig.", 2),
            TaskBuilder.mc(id, 18, "Wie viele Dinge sollten maximal auf einer Tages-Aufgabenliste stehen, damit sie dich nicht stresst?", "Überschaubar bleiben.", listOf("3 bis 5 klare, machbare Punkte", "50 Punkte", "Keine"), 0, "Genau! Eine kleine, machbare Liste macht gute Laune.", 2),
            TaskBuilder.scenario(id, 19, "Du hast deine Papier-Einkaufsliste zu Hause vergessen, aber vorher ein Foto davon gemacht. Was bringt das?", "Clevere Sicherung!", listOf("Du hast die Liste trotzdem auf dem Handy dabei", "Das Foto hilft nicht", "Du musst umdrehen"), 0, "Genialer Alltags-Trick!", 1),
            TaskBuilder.mc(id, 20, "Welches Zeichen benutzt man gern vor jedem Punkt einer Checkliste?", "Zum Abhaken.", listOf("Ein kleines Kästchen ☐ oder einen Punkt •", "Zehn Fragezeichen", "Nichts"), 0, "Genau! In das Kästchen kommt nachher ein Haken ✓.", 1),
            TaskBuilder.tf(id, 21, "Kleine farbige Haftnotizen (Post-its) am Spiegel oder an der Tür sind eine tolle Gedächtnishilfe.", "Sichtbare Erinnerung.", true, "Ja! Zum Beispiel 'Schlüssel & Fahrkarte!' an der Wohnungstür.", 1),
            TaskBuilder.seq(id, 22, "Eine Notiz für einen Arzttermin schreiben:", "Kurz und vollständig.", listOf("Überschrift 'Arzttermin' schreiben", "Datum, Uhrzeit und Name der Praxis notieren", "Kurz notieren, was mitzubringen ist (z. B. Karte)"), "Super strukturiert!", 2),
            TaskBuilder.mc(id, 23, "Wann streichst du alte, erledigte Notizen weg oder wirfst alte Zettel weg?", "Für neue Klarheit.", listOf("Sobald alles erledigt ist, damit es ordentlich bleibt", "Niemals, bis der Tisch voll ist", "Vor dem Erledigen"), 0, "Richtig! So bleiben nur aktuelle Notizen im Blick.", 1),
            TaskBuilder.tf(id, 24, "Listen und Notizen nutzen auch sehr erfolgreiche und erfahrene Menschen jeden Tag.", "Hilfsmittel sind schlau!", true, "Absolut! Kein Mensch merkt sich alles nur im Kopf.", 1)
        )
        return LearningUnit(
            id = id, number = 19, domainId = "lesen",
            title = "Listen & Notizen schreiben",
            subtitle = "Einkaufslisten, Packlisten und Merkzettel nutzen",
            easyExplanation = listOf(
                "Niemand muss sich alles im Kopf merken. Listen und kurze Notizen machen den Alltag viel leichter.",
                "Du brauchst keine langen Sätze — kurze Stichworte wie '1x Milch, 4 Äpfel, Brot' reichen völlig.",
                "Du kannst Listen schreiben, kleine Symbole malen, Fotos machen oder Sprachnotizen am Handy nutzen.",
                "Erledigte Punkte abzuhaken gibt dir ein gutes Gefühl und klare Übersicht."
            ),
            ultraSimpleSummary = listOf(
                "Kurze Stichworte reichen.",
                "Sofort aufschreiben, wenn etwas fehlt.",
                "Auch Fotos oder Spracheingabe nutzen.",
                "Erledigtes abhaken."
            ),
            keyRules = listOf(
                "Immer 3 bis 5 machbare Punkte statt endloser Listen.",
                "Mengen auf die Einkaufsliste schreiben.",
                "Erledigte Zettel regelmäßig aussortieren."
            ),
            everydaySituation = "Du möchtest morgen einkaufen gehen oder für einen Tagesausflug packen und nichts vergessen.",
            mission = EverydayMission(
                title = "Meine nächste Einkaufsliste",
                scenario = "Erstelle heute eine kleine Liste mit 4 Dingen, die du bald brauchst.",
                steps = listOf(
                    "Schau kurz in den Kühlschrank oder dein Zimmer, was fehlt.",
                    "Schreibe oder sprich 4 kurze Stichworte auf deine Liste.",
                    "Hake beim nächsten Einkauf jedes gefundene Teil ab."
                )
            ),
            diagramType = VisualDiagramType.FORM_AND_LIST,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit20WoerterAlltag(): LearningUnit {
        val id = "u20_woerter_alltag"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Was bedeutet das Wort 'QUITTUNG' oder 'KASSENBON'?", "Bekommst du an der Kasse.", listOf("Der Beleg, der zeigt, was du bezahlt hast", "Ein Gutschein für gratis Essen", "Ein Strafzettel"), 0, "Genau! Bei Kleidung oder Elektrogeräten bewahrst du den Bon für einen Umtausch auf.", 1, "Alltagswörter"),
            TaskBuilder.mc(id, 2, "Was bedeutet 'UMTAUSCH' im Geschäft?", "Wenn etwas nicht passt.", listOf("Du kannst ein unbenutztes Teil mit Kassenbon zurückgeben oder tauschen", "Du musst das doppelte bezahlen", "Der Laden schließt"), 0, "Richtig! Bewahre dafür immer den Kassenbon auf.", 1),
            TaskBuilder.mc(id, 3, "Was bedeutet das Wort 'VERTRAG'?", "Eine feste Abmachung.", listOf("Eine verbindliche schriftliche Vereinbarung mit Rechten und Pflichten", "Ein freundlicher Brief", "Eine Werbung"), 0, "Sehr wichtig! Verträge (z. B. Handy, Wohnung) immer erst genau prüfen lassen.", 2),
            TaskBuilder.tf(id, 4, "'KOSTENLOS' oder 'GRATIS' bedeutet, dass du dafür kein Geld bezahlen musst.", "Achte trotzdem auf Kleingedrucktes!", true, "Genau! Prüfe bei Online-Angeboten aber immer, ob es wirklich dauerhaft kostenlos ist.", 1),
            TaskBuilder.mc(id, 5, "Was bedeutet 'PFAND' auf einer Getränkeflasche?", "Geld, das du zurückbekommst.", listOf("Ein kleiner Betrag (z. B. 25 Cent), den du bei Rückgabe der leeren Flasche zurückbekommst", "Ein Rabatt", "Ein Verbot"), 0, "Super! Leere Pfandflaschen gibst du einfach im Supermarkt am Automaten ab.", 1),
            TaskBuilder.mc(id, 6, "Was bedeutet 'KÜNDIGUNG' bei einem Vertrag (z. B. Fitnessstudio oder Handy)?", "Den Vertrag beenden.", listOf("Du teilst schriftlich mit, dass der Vertrag enden soll", "Du bekommst ein Geschenk", "Du verlängerst um 5 Jahre"), 0, "Genau! Dabei immer auf die Kündigungsfrist achten.", 2),
            TaskBuilder.mc(id, 7, "Was bedeutet 'RABATT' oder 'SONDERANGEBOT'?", "Günstigerer Preis.", listOf("Etwas ist vorübergehend günstiger als normal", "Etwas ist doppelt so teuer", "Etwas ist ausverkauft"), 0, "Richtig! Aber kaufe trotzdem nur, was du wirklich brauchst.", 1),
            TaskBuilder.tf(id, 8, "Das Wort 'BARRIEREFREI' bedeutet, dass ein Ort oder Angebot für alle Menschen ohne Hindernisse nutzbar ist.", "Ein wichtiges Recht.", true, "Ganz genau! Zum Beispiel mit Rampen, Aufzügen oder Leichter Sprache.", 1),
            TaskBuilder.mc(id, 9, "Was bedeutet 'AUSWEISPFLICHT' oder 'Bitte Ausweis mitbringen'?", "Zeigen, wer du bist.", listOf("Du musst deinen Personalausweis oder Reisepass vorzeigen können", "Du musst ein Foto malen", "Du brauchst einen Führerschein"), 0, "Genau! Deinen Personalausweis bewahrst du sicher auf.", 1),
            TaskBuilder.mc(id, 10, "Was bedeutet 'TERMINGEBUNDEN' oder 'NUR MIT TERMIN'?", "Vorher anmelden.", listOf("Du musst vorher einen festen Termin vereinbaren", "Du kannst jederzeit einfach reinspazieren", "Es gibt keine Termine"), 0, "Richtig! Vorher kurz anrufen oder online buchen spart unnötige Wege.", 2),
            TaskBuilder.scenario(id, 11, "Auf einem Schild im Laden steht '50 % reduziert'. Ein Pullover kostete vorher 20 Euro. Was kostet er jetzt?", "50 % ist genau die Hälfte!", listOf("10 Euro", "40 Euro", "20 Euro"), 0, "Stark gerechnet! 50 % bedeutet immer genau die Hälfte.", 2),
            TaskBuilder.mc(id, 12, "Was bedeutet 'GARANTIE' beim Kauf eines Handys oder Mixers?", "Schutz bei Defekt.", listOf("Wenn das Gerät ohne deine Schuld kaputt geht, wird es repariert oder ersetzt", "Das Gerät geht nie kaputt", "Du musst es sofort zurückgeben"), 0, "Super gewusst! Dafür immer die Rechnung aufbewahren.", 2),
            TaskBuilder.tf(id, 13, "'MINDESTHALTBARKEITSDATUM' (MHD) steht auf Lebensmitteln und zeigt an, wie lange sie mindestens ihre beste Qualität behalten.", "Nachher prüfen mit Augen und Nase.", true, "Genau! Anders als bei 'zu verbrauchen bis' (bei rohem Fleisch/Fisch — das immer genau beachten!).", 2),
            TaskBuilder.mc(id, 14, "Was bedeutet 'ABONNEMENT' (kurz: Abo)?", "Regelmäßige Zahlung.", listOf("Du zahlst regelmäßig jeden Monat Geld (z. B. für Streaming oder Zeitschrift), bis du kündigst", "Ein einmaliger Einkauf", "Ein Geschenk"), 0, "Sehr wichtig! Vor dem Abschließen eines Abos immer prüfen, was es im Monat kostet.", 2),
            TaskBuilder.mc(id, 15, "Was bedeutet 'BEZAHLUNG NUR MIT KARTE' an einer Kasse?", "Kein Bargeld an dieser Kasse.", listOf("Dort kannst du mit Bankkarte oder Handy zahlen, nicht mit Münzen/Scheinen", "Dort ist alles umsonst", "Dort darf man nicht einkaufen"), 0, "Gut erkannt! Dann wählst du einfach eine andere Kasse oder nutzt deine Karte.", 1),
            TaskBuilder.scenario(id, 16, "Auf einem Brief steht das Wort 'WIDERSPRUCH' mit einer Frist von einem Monat. Was heißt das?", "Wenn du nicht einverstanden bist.", listOf("Du kannst innerhalb eines Monats sagen, dass du die Entscheidung prüfen lassen möchtest — hole dir dafür Hilfe!", "Du musst sofort umziehen", "Alles ist erledigt"), 0, "Sehr wichtiges Wort bei Ämtern! Bei Unsicherheit immer direkt Hilfe dazuholen.", 3),
            TaskBuilder.mc(id, 17, "Was bedeutet 'NEBENKOSTEN' bei einer Wohnung?", "Zusätzliche Kosten zur Miete.", listOf("Kosten für Wasser, Heizung, Müll und Hausreinigung", "Kosten für Lebensmittel", "Kosten für Urlaub"), 0, "Genau! Kaltmiete + Nebenkosten = Warmmiete.", 2),
            TaskBuilder.tf(id, 18, "'SCHWERBEHINDERTENAUSWEIS' ermöglicht oft Nachteilsausgleiche wie ermäßigten Eintritt oder freie Fahrt im Nahverkehr (mit Wertmarke).", "Ein wichtiges Dokument für Teilhabe.", true, "Genau! Es lohnt sich oft, an Kassen freundlich nach Ermäßigungen zu fragen.", 2),
            TaskBuilder.mc(id, 19, "Was bedeutet 'ERMÄSSIGT' auf einer Preisliste (z. B. Kino oder Museum)?", "Günstigerer Eintritt.", listOf("Ein günstigerer Preis für berechtigte Personen (z. B. mit Ausweis)", "Doppelter Preis", "Ausverkauft"), 0, "Super! Immer nach dem ermäßigten Preis schauen.", 1),
            TaskBuilder.mc(id, 20, "Was bedeutet 'LIEFERUNG' beim Einkaufen?", "Kommt nach Hause.", listOf("Die Ware wird dir nach Hause gebracht", "Du musst sie selbst bauen", "Sie wird zerstört"), 0, "Genau!", 1),
            TaskBuilder.scenario(id, 21, "Ein Verkäufer sagt: 'Unterschreiben Sie heute dieses Super-Abo, nur heute günstig!' Wie reagierst du klug?", "Lass dich niemals drängen!", listOf("Ruhig Nein sagen: 'Ich unterschreibe nichts unter Zeitdruck.'", "Sofort unterschreiben", "Deine Bankkarte geben"), 0, "Ganz stark! Seriöse Angebote geben dir immer Zeit zum Überlegen.", 3),
            TaskBuilder.mc(id, 22, "Was bedeutet 'ZAHLUNGSZIEL: 14 TAGE' auf einer Rechnung?", "Wann bezahlt werden soll.", listOf("Die Rechnung soll innerhalb von 14 Tagen bezahlt werden", "Du musst 14 Mal bezahlen", "Die Rechnung gilt erst in 14 Monaten"), 0, "Genau verstanden!", 2),
            TaskBuilder.tf(id, 23, "Wenn du ein schwieriges Amts- oder Vertragswort nicht kennst, darfst du es dir immer in Leichter Sprache erklären lassen.", "Verstehen kommt vor Handeln!", true, "Genau! Das schützt dich vor Fehlern und Kosten.", 1),
            TaskBuilder.mc(id, 24, "Was bedeutet 'DATENSCHUTZ'?", "Schutz deiner persönlichen Informationen.", listOf("Deine privaten Daten (Name, Gesundheit, Konto) werden sicher geschützt", "Man darf keine Fotos anschauen", "Der Computer ist kaputt"), 0, "Sehr wichtig! Deine Daten gehören dir.", 1)
        )
        return LearningUnit(
            id = id, number = 20, domainId = "lesen",
            title = "Wichtige Wörter im Alltag",
            subtitle = "Quittung, Vertrag, Abo, Pfand und Ermäßigung verstehen",
            easyExplanation = listOf(
                "Im Alltag begegnen uns Wörter aus Geschäften, Verträgen und Ämtern, die manchmal kompliziert klingen.",
                "Wenn du Wörter wie Quittung, Umtausch, Pfand, Abo, Ermäßigt und Kündigung kennst, bewegst du dich viel sicherer.",
                "Besonders wichtig bei Verträgen und Abos: Lass dich niemals drängen und prüfe immer, ob monatliche Kosten entstehen.",
                "Bei unklaren Wörtern gilt immer: Erst fragen und verstehen, dann entscheiden."
            ),
            ultraSimpleSummary = listOf(
                "Quittung = Zahlungsbeleg (aufheben!).",
                "Pfand = Geld für leere Flaschen zurück.",
                "Abo = monatliche Kosten.",
                "Niemals unter Zeitdruck unterschreiben!"
            ),
            keyRules = listOf(
                "50 % Rabatt = genau die Hälfte.",
                "Nach ermäßigten Preisen fragen lohnt sich.",
                "Bei 'Widerspruch' oder 'Mahnung' schnell Hilfe holen."
            ),
            everydaySituation = "Du kaufst neue Schuhe, gibst Pfandflaschen ab oder liest ein Angebot für einen Handy-Vertrag.",
            mission = EverydayMission(
                title = "Alltagswörter im echten Leben",
                scenario = "Entdecke heute 3 wichtige Alltagswörter beim Einkaufen oder auf einer Quittung.",
                steps = listOf(
                    "Schau auf deinen nächsten Kassenbon: Wo steht die Gesamtsumme?",
                    "Achte auf das Pfand-Zeichen auf einer Getränkeflasche.",
                    "Prüfe bei einem Angebot im Laden: Was kostet es wirklich?"
                )
            ),
            diagramType = VisualDiagramType.SIGNS_AND_SYMBOLS,
            illustrationRes = img,
            tasks = tasks
        )
    }
}
