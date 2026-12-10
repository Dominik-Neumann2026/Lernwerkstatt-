package com.example.data.curriculum

import com.example.model.ReadAloudChapter
import com.example.model.ReadAloudSection
import com.example.ui.theme.DomainDigitalColor
import com.example.ui.theme.DomainFreizeitColor
import com.example.ui.theme.DomainGesundheitColor
import com.example.ui.theme.DomainMobilitaetColor
import com.example.ui.theme.DomainSelbstbestimmungColor

object ReadAloudGuidePart2 {

    val chapters: List<ReadAloudChapter> = listOf(
        // 6. Mobilität & Einkaufen
        ReadAloudChapter(
            id = "mobilitaet",
            domainId = "mobilitaet",
            title = "Mobilität & Einkaufen",
            shortTitle = "Unterwegs",
            subtitle = "Vorlese-Leitfaden für Straßenverkehr, Bus & Bahn, Orientierung, Supermarkt und Café.",
            audienceNote = "Für sicheres Unterwegssein und selbstständiges Einkaufen",
            estimatedMinutes = 4,
            iconKey = "bus",
            accentColor = DomainMobilitaetColor,
            introSpeech = "Vorlese-Leitfaden für Mobilität und Einkaufen. Schritt für Schritt sicher ans Ziel kommen.",
            sections = listOf(
                ReadAloudSection(
                    id = "mob_1",
                    heading = "1. Sicher über die Straße gehen",
                    readAloudParagraphs = listOf(
                        "Nutze zum Überqueren immer eine Ampel oder einen Zebrastreifen. Bleibe am Bordstein stehen, auch wenn es grün wird.",
                        "Schaue zuerst nach links, dann nach rechts und noch einmal nach links. Gehe erst los, wenn alle Autos wirklich anhalten.",
                        "Stecke beim Überqueren das Handy weg und nimm Kopfhörer kurz ab oder schalte sie leise — so hörst du auch Fahrräder und Sirenen."
                    ),
                    keySentence = "Stehen bleiben, links-rechts-links schauen und Blickkontakt suchen.",
                    readerTip = "Macht beim Vorlesen gern gemeinsam die Kopfbewegung nach links, rechts und wieder links.",
                    conversationQuestion = "Warum ist es wichtig, bei Grün trotzdem kurz nach den Autos zu schauen?"
                ),
                ReadAloudSection(
                    id = "mob_2",
                    heading = "2. Entspannt mit Bus und Bahn fahren",
                    readAloudParagraphs = listOf(
                        "Prüfe an der Haltestelle zwei Dinge: die Linien-Nummer und die Endhaltestelle. So fährst du sicher in die richtige Richtung.",
                        "Lass beim Einsteigen zuerst die anderen Menschen aussteigen. Halte dich während der Fahrt gut an einer Stange fest oder setze dich hin.",
                        "Drücke rechtzeitig vor deiner Haltestelle den Stopp-Knopf. Wenn du dich einmal verfahren hast, bleib ganz ruhig: einfach an der nächsten Haltestelle aussteigen und zurückfahren."
                    ),
                    keySentence = "Nummer und Richtung prüfen — und bei einem Fehler einfach in Ruhe umsteigen.",
                    readerTip = "Nimm die Angst vorm Verfahren: Das passiert jedem Menschen einmal und lässt sich immer lösen.",
                    conversationQuestion = "Welche Bus- oder Bahnlinie nutzt du am häufigsten?"
                ),
                ReadAloudSection(
                    id = "mob_3",
                    heading = "3. Strukturierter Einkauf im Supermarkt",
                    readAloudParagraphs = listOf(
                        "Nimm dir am Eingang einen Korb oder Wagen und halte deine Einkaufsliste griffbereit. Wenn es im Laden voll ist, nimm dir dein eigenes Tempo.",
                        "Schaue auf das Preisschild direkt unter dem Produkt und prüfe bei frischen Lebensmitteln kurz das Mindesthaltbarkeitsdatum.",
                        "Wenn du etwas nicht findest, sprich eine Mitarbeiterin oder einen Mitarbeiter an: Entschuldigung, wo finde ich bitte die Haferflocken?"
                    ),
                    keySentence = "Mit Einkaufsliste und freundlichem Fragen findest du im Laden alles leicht.",
                    readerTip = "Verweise bei Bedarf auf die Einkaufs-Routine im Bereich 'Alltag' als praktische Checkliste.",
                    conversationQuestion = "Was kaufst du im Supermarkt besonders gern selbst ein?"
                ),
                ReadAloudSection(
                    id = "mob_4",
                    heading = "4. Selbstsicher im Café oder Bäcker bestellen",
                    readAloudParagraphs = listOf(
                        "Überlege dir in Ruhe, was du essen oder trinken möchtest. Du darfst dir die Karte oder Auslage genau anschauen.",
                        "Bestelle freundlich und klar: Ich hätte gern ein Käsebrötchen und ein stilles Wasser, bitte.",
                        "Wenn du Allergien hast oder etwas nicht verträgst, sag es direkt bei der Bestellung dazu."
                    ),
                    keySentence = "Freundlich, klar und in deinem Tempo — so macht das Bestellen Freude.",
                    readerTip = "Spielt einmal kurz eine kleine Bestellung mit vertauschten Rollen durch.",
                    conversationQuestion = "Was bestellst du am liebsten beim Bäcker oder im Café?"
                )
            ),
            checklistSummary = listOf(
                "An Ampel und Zebrastreifen immer stehen bleiben und links-rechts-links schauen.",
                "Bei Bus und Bahn Linien-Nummer und Fahrtrichtung prüfen.",
                "Im Supermarkt mit Liste einkaufen und bei Bedarf freundlich nachfragen.",
                "Bei Verunsicherung unterwegs ruhig bleiben und die Notfall-Karte oder Hilfe nutzen."
            )
        ),

        // 7. Gesundheit & Selbstfürsorge
        ReadAloudChapter(
            id = "gesundheit",
            domainId = "gesundheit",
            title = "Gesundheit & Selbstfürsorge",
            shortTitle = "Gesundheit",
            subtitle = "Vorlese-Leitfaden für Körperpflege, Ernährung, Schlaf, Medikamente und Entspannung.",
            audienceNote = "Für Wohlbefinden, gesunde Gewohnheiten und innere Ruhe",
            estimatedMinutes = 4,
            iconKey = "heart",
            accentColor = DomainGesundheitColor,
            introSpeech = "Vorlese-Leitfaden für Gesundheit und Selbstfürsorge. Gut auf sich selbst zu achten gibt Kraft für jeden Tag.",
            sections = listOf(
                ReadAloudSection(
                    id = "ges_1",
                    heading = "1. Tägliche Körperpflege tut gut",
                    readAloudParagraphs = listOf(
                        "Gründliches Händewaschen mit Seife — besonders nach der Toilette, vor dem Essen und nach dem Heimkommen — schützt vor Krankheiten.",
                        "Putze deine Zähne morgens und abends zwei Minuten lang. Frische Kleidung und regelmäßiges Duschen oder Waschen geben ein gutes Gefühl.",
                        "Creme trockene Haut ein und vergiss im Sommer den Sonnenschutz nicht."
                    ),
                    keySentence = "Kleine tägliche Pflege-Rituale halten Körper und Haut gesund.",
                    readerTip = "Verbinde Pflege-Themen immer mit Wohlbefinden statt mit strengen Vorschriften.",
                    conversationQuestion = "Welches Pflege-Ritual am Morgen oder Abend tut dir besonders gut?"
                ),
                ReadAloudSection(
                    id = "ges_2",
                    heading = "2. Bunt essen und genug trinken",
                    readAloudParagraphs = listOf(
                        "Dein Körper braucht über den Tag verteilt regelmäßig Wasser oder ungesüßten Tee — am besten steht immer ein Glas in Sichtweite.",
                        "Ein bunter Teller mit Gemüse, Obst, Vollkorn und ausreichend Eiweiß gibt dir gleichmäßige Energie ohne Müdigkeit.",
                        "Süßigkeiten und Snacks sind in kleinen Mengen völlig in Ordnung — genieße sie bewusst und ohne schlechtes Gewissen."
                    ),
                    keySentence = "Regelmäßig Wasser trinken und bunt essen schenkt Energie.",
                    readerTip = "Macht nach diesem Abschnitt gern gemeinsam eine kurze Trinkpause mit einem Glas Wasser.",
                    conversationQuestion = "Welches Obst oder Gemüse isst du besonders gern?"
                ),
                ReadAloudSection(
                    id = "ges_3",
                    heading = "3. Sicherer Umgang mit Medikamenten",
                    readAloudParagraphs = listOf(
                        "Nimm Medikamente immer genau so ein, wie die Ärztin, der Arzt oder die Apotheke es erklärt hat.",
                        "Eine Wochen-Tablettenbox oder eine feste Erinnerung am Handy verhindert, dass du eine Einnahme vergisst oder doppelt nimmst.",
                        "Nimm niemals fremde Tabletten ein. Wenn du Nebenwirkungen merkst oder dir unsicher bist, frage sofort in der Arztpraxis oder Apotheke nach."
                    ),
                    keySentence = "Medikamente nur nach Plan einnehmen — und bei Unsicherheit immer nachfragen.",
                    readerTip = "Betone klar, dass Apotheken kostenlos und geduldig jede Frage zu Medikamenten erklären.",
                    conversationQuestion = "Was hilft dir, regelmäßig an wichtige Dinge wie Trinken oder Pausen zu denken?"
                ),
                ReadAloudSection(
                    id = "ges_4",
                    heading = "4. Schlaf, Pausen und ruhiges Atmen",
                    readAloudParagraphs = listOf(
                        "Guter Schlaf beginnt mit einer ruhigen Stunde vor dem Zubettgehen. Lege helle Bildschirme rechtzeitig weg und dimme das Licht.",
                        "Wenn dir am Tag alles zu laut oder zu viel wird, hast du das Recht auf eine kurze Auszeit.",
                        "Atme ruhig 4 Sekunden durch die Nase ein und 6 Sekunden langsam durch den Mund aus. Schon drei Atemzüge beruhigen dein Nervensystem."
                    ),
                    keySentence = "Pausen und langsames Ausatmen sind dein eingebauter Ruhe-Knopf.",
                    readerTip = "Atmet direkt nach dem letzten Satz einmal gemeinsam 4 Sekunden ein und 6 Sekunden aus.",
                    conversationQuestion = "Was entspannt dich abends am besten vor dem Einschlafen?"
                )
            ),
            checklistSummary = listOf(
                "Hände regelmäßig mit Seife waschen und Zähne morgens & abends putzen.",
                "Über den Tag genug Wasser trinken und bunt, ausgewogen essen.",
                "Medikamente strikt nach Plan einnehmen und bei Fragen die Apotheke fragen.",
                "Bei Stress eine Pause machen und mit der 4-6 Atem-Übung zur Ruhe kommen."
            )
        ),

        // 8. Digitales, Arbeit & Rechte
        ReadAloudChapter(
            id = "digital",
            domainId = "digital",
            title = "Digitales, Arbeit & Rechte",
            shortTitle = "Teilhabe",
            subtitle = "Vorlese-Leitfaden für Smartphone-Sicherheit, Betrugsschutz, Arbeitsplatz und Selbstbestimmung.",
            audienceNote = "Für sicheres digitales Leben, Arbeit und starke eigene Rechte",
            estimatedMinutes = 5,
            iconKey = "spark",
            accentColor = DomainDigitalColor,
            introSpeech = "Vorlese-Leitfaden für Digitales, Arbeit und Rechte. Du darfst sicher mitbestimmen — online, bei der Arbeit und im ganzen Leben.",
            sections = listOf(
                ReadAloudSection(
                    id = "dig_1",
                    heading = "1. Sicher mit Smartphone und Internet",
                    readAloudParagraphs = listOf(
                        "Schütze dein Handy immer mit einer PIN, einem Muster oder deinem Fingerabdruck. Deine Passwörter gehören nur dir.",
                        "Gib im Internet niemals leichtfertig deine Adresse, Bankdaten, Ausweisfotos oder geheime Codes weiter.",
                        "Teile Fotos von anderen Menschen nur dann, wenn sie vorher ausdrücklich Ja gesagt haben."
                    ),
                    keySentence = "Passwörter und persönliche Daten bleiben geheim — wie dein Haustürschlüssel.",
                    readerTip = "Vergleiche ein Passwort mit einem Schlüssel — dieses Bild verstehen Menschen jeden Alters sofort.",
                    conversationQuestion = "Welche Daten solltest du im Internet niemals an Fremde schicken?"
                ),
                ReadAloudSection(
                    id = "dig_2",
                    heading = "2. Betrug und falsche Nachrichten erkennen",
                    readAloudParagraphs = listOf(
                        "Vorsicht bei Nachrichten, die großen Zeitdruck machen: Sofort klicken! Konto gesperrt! Oder: Du hast gewonnen!",
                        "Klicke auf keinen verdächtigen Link und überweise niemals Geld an Menschen, die du nur aus dem Internet kennst.",
                        "Wenn dir eine Nachricht komisch vorkommt, stoppe kurz, mache einen Screenshot und zeige sie einer Vertrauensperson."
                    ),
                    keySentence = "Bei Druck, Gewinnen oder komischen Links: Stopp — erst prüfen, nie sofort klicken.",
                    readerTip = "Erkläre, dass auch echte Banken oder Behörden niemals per SMS nach Passwörtern fragen.",
                    conversationQuestion = "Hast du schon einmal eine komische Werbe- oder Gewinn-Nachricht bekommen?"
                ),
                ReadAloudSection(
                    id = "dig_3",
                    heading = "3. Miteinander am Arbeitsplatz oder in der Werkstatt",
                    readAloudParagraphs = listOf(
                        "Bei der Arbeit zählen Zuverlässigkeit, Freundlichkeit und rechtzeitiges Bescheidsagen. Wenn du krank bist, melde dich morgens direkt ab.",
                        "Du hast das Recht auf klare Arbeitsanweisungen, regelmäßige Pausen und einen sicheren Arbeitsplatz.",
                        "Wenn dir eine Aufgabe unklar ist oder dich etwas belastet, sprich deine Gruppenleitung, den Betriebsrat oder den Werkstattrat an."
                    ),
                    keySentence = "Gute Arbeit gelingt im Team — mit klaren Aufgaben und respektvollem Umgang.",
                    readerTip = "Betone, dass Nachfragen bei der Arbeit professionell ist und Fehler verhindert.",
                    conversationQuestion = "Was macht dir an einer Arbeit oder Tätigkeit besonders viel Freude?"
                ),
                ReadAloudSection(
                    id = "dig_4",
                    heading = "4. Deine Rechte und Selbstbestimmung",
                    readAloudParagraphs = listOf(
                        "Jeder Mensch mit oder ohne Behinderung hat dieselbe Würde und das Recht auf Teilhabe, Bildung und eigene Entscheidungen.",
                        "Nichts über dich ohne dich: Bei wichtigen Entscheidungen über dein Wohnen, deine Arbeit oder dein Geld hast du das Recht mitzureden.",
                        "Es gibt Beratungsstellen wie die EUTB, die dich kostenlos, unabhängig und auf Augenhöhe unterstützen."
                    ),
                    keySentence = "Deine Meinung zählt — du hast das Recht auf Mitbestimmung und Barrierefreiheit.",
                    readerTip = "Lies den Satz 'Nichts über dich ohne dich' bewusst kraftvoll und ermutigend vor.",
                    conversationQuestion = "Wo möchtest du in deinem Alltag noch mehr selbst entscheiden?"
                )
            ),
            checklistSummary = listOf(
                "Passwörter, PINs und Bankdaten niemals weitergeben.",
                "Bei Drohungen, Zeitdruck oder Gewinn-Nachrichten nicht klicken, sondern Hilfe fragen.",
                "Am Arbeitsplatz rechtzeitig krankmelden und bei Unklarheiten nachfragen.",
                "Eigene Rechte kennen: Mitbestimmung, Barrierefreiheit und kostenlose Beratung nutzen."
            )
        ),

        // 9. Freizeit, Natur & Kultur
        ReadAloudChapter(
            id = "freizeit",
            domainId = "freizeit",
            title = "Freizeit, Natur & Kultur",
            shortTitle = "Freizeit",
            subtitle = "Vorlese-Leitfaden für Hobbys, Wetter & Kleidung, Bibliothek, Verein, Sport und Ausflüge.",
            audienceNote = "Für Lebensfreude, Gemeinschaft, Bewegung und sichere Ausflüge",
            estimatedMinutes = 4,
            iconKey = "park",
            accentColor = DomainFreizeitColor,
            introSpeech = "Vorlese-Leitfaden für Freizeit, Natur und Kultur. Schöne Erlebnisse geben Kraft und verbinden Menschen.",
            sections = listOf(
                ReadAloudSection(
                    id = "frei_1",
                    heading = "1. Freizeit genießen und Hobbys entdecken",
                    readAloudParagraphs = listOf(
                        "Freizeit ist deine wertvolle Zeit zum Auftanken. Du darfst ausprobieren, was dir Freude macht — Musik, Malen, Sport, Kochen, Natur oder Spiele.",
                        "Nicht jedes Hobby muss Geld kosten. Ein Spaziergang im Park, die Stadtbibliothek oder kostenlose Konzerte bieten viele schöne Erlebnisse.",
                        "Auch Ausruhen und einfach einmal nichts tun ist eine wichtige und gesunde Freizeit-Aktivität."
                    ),
                    keySentence = "Deine Freizeit gehört dir — probiere Neues aus und gönn dir Ruhe.",
                    readerTip = "Sammelt nach dem Vorlesen gemeinsam zwei bis drei kostenlose Freizeit-Ideen in eurer Nähe.",
                    conversationQuestion = "Welches Hobby möchtest du gern einmal neu ausprobieren?"
                ),
                ReadAloudSection(
                    id = "frei_2",
                    heading = "2. Bei jedem Wetter richtig angezogen",
                    readAloudParagraphs = listOf(
                        "Ein kurzer Blick auf den Wetterbericht am Morgen erspart unangenehme Überraschungen.",
                        "Bei Hitze helfen Kopfbedeckung, Sonnencreme, Schatten und viel Wasser. Bei Regen schützen Jacke und feste Schuhe.",
                        "Zieh dich im Zwiebel-Look an: Mehrere dünne Schichten kannst du einfach ausziehen, wenn es wärmer wird."
                    ),
                    keySentence = "Passende Kleidung und Trinken machen jedes Wetter angenehm.",
                    readerTip = "Erkläre den 'Zwiebel-Look' kurz: T-Shirt, Pullover und Jacke übereinander.",
                    conversationQuestion = "Bei welchem Wetter bist du am liebsten draußen unterwegs?"
                ),
                ReadAloudSection(
                    id = "frei_3",
                    heading = "3. Bibliothek, Verein und Kultur erleben",
                    readAloudParagraphs = listOf(
                        "In der Bibliothek kannst du Bücher, Hörbücher, Filme und Spiele günstig ausleihen — oft auch in Leichter Sprache.",
                        "In einem Sport-, Musik- oder Freizeitverein triffst du Menschen mit ähnlichen Interessen. Frag einfach nach einer kostenlosen Schnupperstunde.",
                        "Viele Museen, Schwimmbäder und Kinos bieten Ermäßigungen mit dem Schwerbehindertenausweis oder barrierefreie Führungen an."
                    ),
                    keySentence = "Kultur und Vereine stehen allen offen — nachfragen lohnt sich immer.",
                    readerTip = "Weise auf Ermäßigungen und das Merkzeichen 'B' (kostenlose Begleitperson) hin, falls relevant.",
                    conversationQuestion = "Welchen Ort würdest du gern bald einmal besuchen: Bibliothek, Museum, Park oder Verein?"
                ),
                ReadAloudSection(
                    id = "frei_4",
                    heading = "4. Ausflüge gut planen",
                    readAloudParagraphs = listOf(
                        "Überlege vor einem Ausflug drei Dinge: Wie komme ich hin und wieder zurück? Was nehme ich zu trinken und essen mit? Wann bin ich wieder zu Hause?",
                        "Lade dein Handy vorher voll auf und sag einer vertrauten Person kurz Bescheid, wohin du fährst.",
                        "Plane genug Pausen ein — ein guter Ausflug ist kein Wettrennen."
                    ),
                    keySentence = "Gute Vorbereitung macht jeden Ausflug entspannt und sicher.",
                    readerTip = "Macht aus dem nächsten Ausflug ein kleines gemeinsames Projekt mit eigener Packliste.",
                    conversationQuestion = "Wohin würde dein nächster Wunsch-Ausflug gehen?"
                )
            ),
            checklistSummary = listOf(
                "Hobbys und Ruhezeiten bewusst in die Woche einplanen.",
                "Morgens das Wetter prüfen und im Zwiebel-Look anziehen.",
                "Bibliotheken, Vereine und Ermäßigungen für Kultur nutzen.",
                "Bei Ausflügen Rückweg, Wasser, volles Handy und Pausen einplanen."
            )
        ),

        // 10. Behörden, Wohnen & Zukunft
        ReadAloudChapter(
            id = "selbstbestimmung",
            domainId = "selbstbestimmung",
            title = "Behörden, Wohnen & Zukunft",
            shortTitle = "Zukunft",
            subtitle = "Vorlese-Leitfaden für Briefe & Fristen, Verträge, Nachbarschaft, Bewerbung und Zukunftsziele.",
            audienceNote = "Für Erwachsene, Jugendliche und alle auf dem Weg zu mehr Eigenständigkeit",
            estimatedMinutes = 5,
            iconKey = "balance",
            accentColor = DomainSelbstbestimmungColor,
            introSpeech = "Vorlese-Leitfaden für Behörden, Wohnen und Zukunft. Auch große Themen werden leicht, wenn wir sie Schritt für Schritt angehen.",
            sections = listOf(
                ReadAloudSection(
                    id = "selbst_1",
                    heading = "1. Behördenbriefe und Fristen ohne Angst verstehen",
                    readAloudParagraphs = listOf(
                        "Ein Brief vom Amt oder einer Behörde sieht oft sehr streng aus. Atme erst einmal ruhig durch — fast alles lässt sich gut klären.",
                        "Suche im Brief zuerst nach drei Angaben: Wer schreibt? Was wird gebraucht? Und bis zu welchem Datum (Frist)?",
                        "Hefte wichtige Briefe in einem Ordner ab und mach dir ein Foto von Unterlagen, die du wegschickst. Bei Fragen hole dir früh Unterstützung."
                    ),
                    keySentence = "Wer schreibt, was wird gebraucht, bis wann? Diese drei Fragen ordnen jeden Brief.",
                    readerTip = "Markiert auf Beispielbriefen gern die Frist mit einem gelben Textmarker — das schafft sofort Klarheit.",
                    conversationQuestion = "Wie bewahrst du deine wichtigsten Dokumente und Briefe aktuell auf?"
                ),
                ReadAloudSection(
                    id = "selbst_2",
                    heading = "2. Verträge in Ruhe prüfen",
                    readAloudParagraphs = listOf(
                        "Ein Vertrag — zum Beispiel fürs Handy, Fitnessstudio oder eine Wohnung — bindet dich oft für viele Monate.",
                        "Prüfe vor jeder Unterschrift: Was kostet es jeden Monat? Wie lange läuft der Vertrag? Und wann kann ich wieder kündigen?",
                        "Lass dich niemals an der Haustür oder am Telefon zu einem sofortigen Ja überreden. Ein seriöses Angebot wartet immer bis morgen."
                    ),
                    keySentence = "Niemals unter Zeitdruck unterschreiben — erst Kosten und Laufzeit in Ruhe prüfen.",
                    readerTip = "Übt den hilfreichen Satz: 'Ich unterschreibe heute nichts, ich nehme die Unterlagen erst zum Prüfen mit.'",
                    conversationQuestion = "Warum ist es so schlau, vor einem Vertrag eine Nacht darüber zu schlafen?"
                ),
                ReadAloudSection(
                    id = "selbst_3",
                    heading = "3. Gute Nachbarschaft und eigenes Wohnen",
                    readAloudParagraphs = listOf(
                        "Ein freundliches Hallo im Treppenhaus schafft sofort eine gute Atmosphäre. Gegenseitige Rücksicht macht das Zusammenleben angenehm.",
                        "Ab 22 Uhr gilt meistens Nachtruhe: Dann bleiben Musik und Fernseher auf Zimmerlautstärke.",
                        "Wenn es einmal ein Problem gibt, sprich es ruhig und höflich an — oder bitte deine Wohnbegleitung um Unterstützung."
                    ),
                    keySentence = "Freundlichkeit und Rücksicht machen das Zuhause für alle schön.",
                    readerTip = "Sprich auch über Rechte als Mieterin oder Mieter: Niemand muss sich unhöflich behandeln lassen.",
                    conversationQuestion = "Was gehört für dich zu einem richtig guten Zuhause?"
                ),
                ReadAloudSection(
                    id = "selbst_4",
                    heading = "4. Stärken erkennen und eigene Zukunft planen",
                    readAloudParagraphs = listOf(
                        "Jeder Mensch hat besondere Stärken — zum Beispiel Geduld, Ordnungssinn, Hilfsbereitschaft, Kreativität oder technisches Geschick.",
                        "Bei einem Praktikum oder einer Bewerbung darfst du stolz zeigen, was du gut kannst und welche Unterstützung dir hilft, dein Bestes zu geben.",
                        "Große Zukunftsziele werden machbar, wenn du sie in kleine Wochen-Schritte teilst. Jeder kleine Schritt zählt."
                    ),
                    keySentence = "Deine Stärken sind wertvoll — und jeder kleine Schritt bringt dich deinem Ziel näher.",
                    readerTip = "Nennt am Ende gemeinsam mindestens zwei echte Stärken der zuhörenden Person!",
                    conversationQuestion = "Worauf bist du bei dir selbst besonders stolz — und was ist ein Wunsch für deine Zukunft?"
                )
            ),
            checklistSummary = listOf(
                "Bei Behördenbriefen zuerst Absender, Aufgabe und Frist markieren.",
                "Verträge immer auf monatliche Kosten, Laufzeit und Kündigungsfrist prüfen.",
                "In der Nachbarschaft freundlich grüßen und Ruhezeiten beachten.",
                "Eigene Stärken kennen und Zukunftsziele in kleine, machbare Schritte teilen."
            )
        )
    )
}

object ReadAloudGuideRegistry {
    val allChapters: List<ReadAloudChapter> = ReadAloudGuidePart1.chapters + ReadAloudGuidePart2.chapters

    private val chapterById: Map<String, ReadAloudChapter> = allChapters.associateBy { it.id }

    fun getChapter(id: String?): ReadAloudChapter? = id?.let { chapterById[it] }
}
