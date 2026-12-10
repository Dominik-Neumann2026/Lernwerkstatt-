package com.example.data.curriculum

import com.example.model.ReadAloudChapter
import com.example.model.ReadAloudSection
import com.example.ui.theme.DomainAlltagColor
import com.example.ui.theme.DomainKommunikationColor
import com.example.ui.theme.DomainLesenColor
import com.example.ui.theme.DomainRechnenColor
import com.example.ui.theme.DomainSicherheitColor
import com.example.ui.theme.SageTealPrimary

object ReadAloudGuidePart1 {

    val chapters: List<ReadAloudChapter> = listOf(
        // 0. Grundlagen: Gutes Vorlesen für alle Menschen
        ReadAloudChapter(
            id = "grundlagen",
            domainId = null,
            title = "Gutes Vorlesen für alle Menschen",
            shortTitle = "Vorlese-Regeln",
            subtitle = "Der Praxis-Leitfaden für ruhiges, verständliches und respektvolles Vorlesen in jeder Lebenslage.",
            audienceNote = "Für Begleitpersonen, Eltern, Lehrkräfte, Assistenz und alle Zuhörenden",
            estimatedMinutes = 5,
            iconKey = "book",
            accentColor = SageTealPrimary,
            introSpeech = "Willkommen beim Vorlese-Leitfaden. Gutes Vorlesen schafft Nähe, Sicherheit und echtes Verstehen für alle Menschen.",
            sections = listOf(
                ReadAloudSection(
                    id = "grund_1",
                    heading = "1. Eine ruhige Umgebung schaffen",
                    readAloudParagraphs = listOf(
                        "Gutes Vorlesen beginnt schon vor dem ersten Wort. Schalte störende Geräusche wie Fernseher oder Radio aus.",
                        "Setzt euch so hin, dass ihr euch gut sehen könnt. Wer hört oder mitliest, soll entspannt sitzen und das Bild oder den Text sehen können.",
                        "Sag am Anfang kurz, worum es geht und wie lange ihr ungefähr lest. So weiß dein Gegenüber genau, was kommt."
                    ),
                    keySentence = "Ruhe, gutes Licht und ein fester Platz machen das Zuhören leicht.",
                    readerTip = "Frag vor dem Start kurz: Ist es hier angenehm leise und kannst du mich gut verstehen?",
                    conversationQuestion = "Wo hörst du am liebsten zu oder lernst am liebsten in Ruhe?"
                ),
                ReadAloudSection(
                    id = "grund_2",
                    heading = "2. Langsam sprechen und klare Pausen lassen",
                    readAloudParagraphs = listOf(
                        "Lies deutlich und etwas langsamer als in einem schnellen Gespräch. Mach nach jedem Punkt eine kurze, hörbare Pause.",
                        "Nutze kurze Sätze und eine freundliche, natürliche Stimme. Sprich immer respektvoll und altersgerecht — niemals von oben herab.",
                        "Wenn ein schwieriges Wort im Text steht, halte kurz an und erkläre es mit einem einfachen Beispiel aus dem Alltag."
                    ),
                    keySentence = "Kleine Pausen schenken dem Gehirn Zeit zum Verstehen.",
                    readerTip = "Zähle nach einem wichtigen Merksatz innerlich ruhig bis zwei, bevor du weiterliest.",
                    conversationQuestion = "Soll ich lieber etwas langsamer oder in normalem Tempo vorlesen?"
                ),
                ReadAloudSection(
                    id = "grund_3",
                    heading = "3. Auf individuelle Bedürfnisse achten",
                    readAloudParagraphs = listOf(
                        "Jeder Mensch nimmt Informationen anders auf. Manche verstehen am besten über Bilder, andere über klare Worte oder Wiederholungen.",
                        "Bei einer Sehbehinderung beschreibe Bilder, Farben und Symbole kurz mit Worten. Bei einer Hörbeeinträchtigung schaue dein Gegenüber beim Sprechen direkt an.",
                        "Wenn jemand mit Kommunikations-Karten (UK) oder Gebärden kommuniziert, lass genügend Zeit für jede Antwort und beziehe die Karten aktiv ein."
                    ),
                    keySentence = "Wir passen das Vorlesen an den Menschen an — nicht umgekehrt.",
                    readerTip = "Nutze in der App bei Bedarf Großschrift, Hohen Kontrast oder die Sprach-Tafel parallel zum Vorlesen.",
                    conversationQuestion = "Was hilft dir beim Verstehen am meisten: Bilder, Wiederholen oder Beispiele?"
                ),
                ReadAloudSection(
                    id = "grund_4",
                    heading = "4. Gemeinsam sprechen — ohne Druck",
                    readAloudParagraphs = listOf(
                        "Vorlesen ist kein Test und keine Prüfung. Niemand muss alles sofort auswendig wissen.",
                        "Stelle offene, freundliche Fragen wie: Was denkst du dazu? Oder: Hast du das schon einmal erlebt?",
                        "Beende jede Vorlese-Runde mit einem positiven Rückblick und einer Pause. Ein gutes Gefühl bleibt am längsten im Gedächtnis."
                    ),
                    keySentence = "Ermutigung und echtes Interesse machen Lust auf mehr.",
                    readerTip = "Wenn die Konzentration nachlässt, beende das Kapitel freundlich nach dem aktuellen Abschnitt.",
                    conversationQuestion = "Welches Thema möchtest du als Nächstes gemeinsam anhören?"
                )
            ),
            checklistSummary = listOf(
                "Ruhige Umgebung ohne Nebengeräusche wählen.",
                "Langsam, deutlich und in kurzen Sätzen mit Pausen lesen.",
                "Schwierige Wörter sofort einfach erklären und Bilder mit einbeziehen.",
                "Offen nachfragen, Zeit für Antworten lassen und niemals drängen."
            )
        ),

        // 1. Alltag & Wohnen
        ReadAloudChapter(
            id = "alltag",
            domainId = "alltag",
            title = "Alltag & Wohnen",
            shortTitle = "Alltag",
            subtitle = "Vorlese-Leitfaden für Tagesstruktur, Küche, Haushalt, Ordnung und wichtige Post.",
            audienceNote = "Für selbstständiges Wohnen, Alltagstraining und gemeinsame Planung",
            estimatedMinutes = 4,
            iconKey = "home",
            accentColor = DomainAlltagColor,
            introSpeech = "Vorlese-Leitfaden für den Bereich Alltag und Wohnen. Hier geht es um einen ruhigen Tagesablauf und Sicherheit zu Hause.",
            sections = listOf(
                ReadAloudSection(
                    id = "alltag_1",
                    heading = "1. Gut in den Tag starten",
                    readAloudParagraphs = listOf(
                        "Ein klarer Ablauf am Morgen gibt Ruhe und Sicherheit. Wenn du immer in derselben Reihenfolge vorgehst, vergisst du nichts.",
                        "Zuerst aufstehen, waschen und Zähne putzen. Danach passende Kleidung anziehen, etwas essen und trinken.",
                        "Bevor du die Wohnung verlässt, mache den kurzen Drei-Dinge-Check: Schlüssel, Handy und Geldbörse oder Fahrkarte."
                    ),
                    keySentence = "Ein fester Morgenplan spart Stress und macht den Start leicht.",
                    readerTip = "Zeige beim Vorlesen gern auf die echten Gegenstände (Schlüssel, Kalender oder Checkliste).",
                    conversationQuestion = "Welche drei Dinge brauchst du morgens immer, bevor du aus dem Haus gehst?"
                ),
                ReadAloudSection(
                    id = "alltag_2",
                    heading = "2. Sicher und entspannt in der Küche",
                    readAloudParagraphs = listOf(
                        "Vor dem Kochen wäschst du deine Hände gründlich mit Seife. Lege alle Zutaten und Werkzeuge zuerst auf die Arbeitsfläche.",
                        "Heiße Töpfe fasst du immer mit Topflappen an. Drehe Pfannenstiele zur Seite, damit niemand dagegen stößt.",
                        "Nach dem Kochen prüfst du mit einem kurzen Blick: Sind alle Herdplatten und der Backofen wirklich auf Null?"
                    ),
                    keySentence = "Erst vorbereiten, dann kochen, am Ende den Herd prüfen.",
                    readerTip = "Sprich das Wort 'Null' beim Herd klar aus — diese einfache Routine prägt sich sehr gut ein.",
                    conversationQuestion = "Welches einfache Gericht kochst oder bereitest du besonders gern zu?"
                ),
                ReadAloudSection(
                    id = "alltag_3",
                    heading = "3. Ordnung, Wäsche und Lüften",
                    readAloudParagraphs = listOf(
                        "Jedes Ding in der Wohnung braucht einen festen Platz. So findest du deine Sachen schnell wieder.",
                        "Mach jeden Tag nur eine kleine Aufgabe statt alles auf einmal: heute Müll trennen, morgen Wäsche sortieren, übermorgen kurz saugen.",
                        "Öffne morgens und abends für fünf bis zehn Minuten die Fenster weit. Frische Luft tut dem Kopf gut und schützt vor Schimmel."
                    ),
                    keySentence = "Kleine Schritte jeden Tag halten die Wohnung mühelos schön.",
                    readerTip = "Betone, dass niemand die ganze Wohnung an einem Tag perfekt machen muss.",
                    conversationQuestion = "Welche kleine Aufgabe im Haushalt fällt dir schon richtig leicht?"
                ),
                ReadAloudSection(
                    id = "alltag_4",
                    heading = "4. Briefkasten und wichtige Post im Blick",
                    readAloudParagraphs = listOf(
                        "Schau regelmäßig in deinen Briefkasten, am besten an festen Tagen in der Woche. Lege alle wichtigen Briefe an einen festen Sammelplatz.",
                        "Werbung darf direkt ins Altpapier. Briefe von Behörden, Ärzten, Banken oder Vermietern bleiben im wichtigen Ordner.",
                        "Wenn du einen Brief nicht ganz verstehst, ist das völlig in Ordnung. Bitte frühzeitig eine vertraute Person, ihn gemeinsam mit dir zu lesen."
                    ),
                    keySentence = "Wichtige Post hat einen festen Platz und wird rechtzeitig gemeinsam angeschaut.",
                    readerTip = "Lege am besten direkt eine bunte Mappe oder Ablage als festen Post-Platz bereit.",
                    conversationQuestion = "Wen kannst du fragen, wenn ein Brief schwierig geschrieben ist?"
                )
            ),
            checklistSummary = listOf(
                "Morgens vor dem Rausgehen den Drei-Dinge-Check machen: Schlüssel, Handy, Ausweis/Geld.",
                "In der Küche Topflappen nutzen und nach dem Kochen alle Herdknöpfe auf Null prüfen.",
                "Täglich kurz stoßlüften und den Haushalt in kleine Schritte teilen.",
                "Wichtige Briefe an einem festen Ort sammeln und bei Fragen früh Hilfe holen."
            )
        ),

        // 2. Sicherheit & Notfall
        ReadAloudChapter(
            id = "sicherheit",
            domainId = "sicherheit",
            title = "Sicherheit & Notfall",
            shortTitle = "Sicherheit",
            subtitle = "Vorlese-Leitfaden für 112 & 110, Brandschutz, Erste Hilfe, Haustür und persönliche Grenzen.",
            audienceNote = "Für mehr Sicherheit zu Hause, unterwegs und im Umgang mit anderen",
            estimatedMinutes = 5,
            iconKey = "shield",
            accentColor = DomainSicherheitColor,
            introSpeech = "Vorlese-Leitfaden für Sicherheit und Notfall. Wissen gibt Ruhe — auch wenn einmal etwas Unerwartetes passiert.",
            sections = listOf(
                ReadAloudSection(
                    id = "sich_1",
                    heading = "1. Die beiden wichtigsten Nummern: 112 und 110",
                    readAloudParagraphs = listOf(
                        "Bei Feuer, einem Unfall oder wenn jemand plötzlich sehr krank ist, wählst du die 112. Dort kommen Feuerwehr und Rettungsdienst.",
                        "Wenn du dich bedroht fühlst, jemand einbricht oder die Polizei helfen muss, wählst du die 110.",
                        "Beide Nummern sind kostenlos und funktionieren auch ohne Guthaben. Bleib am Telefon, bis die Person am anderen Ende das Gespräch beendet."
                    ),
                    keySentence = "112 für Feuerwehr und Rettung — 110 für die Polizei.",
                    readerTip = "Wiederhole die beiden Zahlen langsam und schaut gemeinsam in die Notfall-Karte in der App.",
                    conversationQuestion = "Welche Nummer rufst du an, wenn jemand gestürzt ist und sich stark verletzt hat?"
                ),
                ReadAloudSection(
                    id = "sich_2",
                    heading = "2. Was du am Notruf sagst (Die 5 W-Fragen)",
                    readAloudParagraphs = listOf(
                        "Am wichtigsten ist das WO: Wo bist du gerade? Sag deine Adresse oder beschreibe ein bekanntes Gebäude in der Nähe.",
                        "Danach sagst du kurz, WAS passiert ist und WIE VIELE Menschen Hilfe brauchen.",
                        "Du musst keine Angst haben, etwas zu vergessen. Die Leitstelle stellt dir ruhige Fragen — antworte einfach Schritt für Schritt."
                    ),
                    keySentence = "Erst sagen, WO Hilfe gebraucht wird — dann einfach auf die Fragen antworten.",
                    readerTip = "Übt einmal ganz entspannt, die eigene Adresse laut und deutlich aufzusagen.",
                    conversationQuestion = "Kannst du deine eigene Adresse oder deinen aktuellen Ort laut nennen?"
                ),
                ReadAloudSection(
                    id = "sich_3",
                    heading = "3. Rauch, Feuer und Erste Hilfe",
                    readAloudParagraphs = listOf(
                        "Wenn der Rauchmelder laut piept oder du Rauch siehst: Verlasse sofort den Raum und schließe die Tür hinter dir.",
                        "Nimm bei Feuer niemals den Aufzug, sondern immer das Treppenhaus. Ruf erst draußen in Sicherheit die 112 an.",
                        "Bei kleinen Verletzungen wie einem Schnitt hilft kaltes Wasser und ein sauberes Pflaster. Bei Verbrennungen kühle mit handwarmem Wasser."
                    ),
                    keySentence = "Bei Rauch oder Feuer: Sofort raus über die Treppe, dann 112 rufen.",
                    readerTip = "Lies diesen Abschnitt ruhig und ohne Angst zu machen — betone, wie gut man vorbereitet ist.",
                    conversationQuestion = "Weißt du, wo in deiner Wohnung der Rauchmelder hängt und wo Pflaster liegen?"
                ),
                ReadAloudSection(
                    id = "sich_4",
                    heading = "4. Starke Grenzen und sichere Haustür",
                    readAloudParagraphs = listOf(
                        "Dein Körper und deine Wohnung gehören dir. Du darfst immer deutlich NEIN sagen, wenn dir etwas unangenehm ist.",
                        "Öffne die Haustür nicht einfach für Fremde. Frage erst durch die Sprechanlage oder schaue durch den Spion, wer da ist.",
                        "Niemand darf dich unter Druck setzen oder dir Geheimnisse verbieten, die dir Bauchschmerzen machen. Sprich sofort mit einer Vertrauensperson."
                    ),
                    keySentence = "Ein klares NEIN ist dein gutes Recht — und du darfst dir immer Hilfe holen.",
                    readerTip = "Bestärke die zuhörende Person ausdrücklich darin, dass Grenzen setzen mutig und richtig ist.",
                    conversationQuestion = "Wer sind die ein oder zwei Menschen, denen du wirklich alles erzählen kannst?"
                )
            ),
            checklistSummary = listOf(
                "112 für Feuerwehr und Rettung, 110 für die Polizei — kostenlos und immer erreichbar.",
                "Am Notruf zuerst das WO nennen und auf Rückfragen warten.",
                "Bei Feuer sofort über die Treppe ins Freie gehen, nie den Aufzug nutzen.",
                "Fremde nicht ungeprüft in die Wohnung lassen und immer klar NEIN sagen dürfen."
            )
        ),

        // 3. Kommunikation & Gefühle
        ReadAloudChapter(
            id = "kommunikation",
            domainId = "kommunikation",
            title = "Kommunikation & Gefühle",
            shortTitle = "Gespräch",
            subtitle = "Vorlese-Leitfaden für Gefühle, Hilfe erbitten, Streit lösen und Gespräche bei Ärzten oder im Alltag.",
            audienceNote = "Für verständnisvolles Miteinander, Gefühls-Sprache und klare Bitten",
            estimatedMinutes = 4,
            iconKey = "chat",
            accentColor = DomainKommunikationColor,
            introSpeech = "Vorlese-Leitfaden für Kommunikation und Gefühle. Deine Stimme, deine Wünsche und deine Gefühle sind wichtig.",
            sections = listOf(
                ReadAloudSection(
                    id = "komm_1",
                    heading = "1. Alle Gefühle sind erlaubt",
                    readAloudParagraphs = listOf(
                        "Freude, Stolz, Ruhe, aber auch Angst, Wut oder Traurigkeit gehören zum Menschsein dazu. Kein Gefühl ist falsch.",
                        "Wenn ein starkes Gefühl kommt, hilft es, ihm einen Namen zu geben: Ich bin gerade wütend. Oder: Ich bin gerade überfordert.",
                        "Atme dreimal tief aus, bevor du reagierst. So kannst du gut überlegen, was dir in diesem Moment wirklich hilft."
                    ),
                    keySentence = "Jedes Gefühl darf da sein — und Worte oder Karten helfen, es zu zeigen.",
                    readerTip = "Sprich warm und wertfrei über Wut und Traurigkeit. Nutze bei Bedarf die Sprach-Tafel oder den Gefühle-Check.",
                    conversationQuestion = "Wie merkst du in deinem Körper, dass du gerade gestresst oder wütend wirst?"
                ),
                ReadAloudSection(
                    id = "komm_2",
                    heading = "2. Mutig und klar um Hilfe bitten",
                    readAloudParagraphs = listOf(
                        "Um Hilfe zu bitten ist ein Zeichen von Stärke, nicht von Schwäche. Niemand muss alles allein schaffen.",
                        "Ein klarer Satz hilft beiden Seiten: Entschuldigung, können Sie mir bitte kurz helfen? Oder: Bitte sprechen Sie etwas langsamer.",
                        "Wenn du etwas nicht verstanden hast, sag ruhig: Können Sie das bitte noch einmal einfacher erklären?"
                    ),
                    keySentence = "Nachfragen macht dich sicherer — du hast ein Recht auf klare Erklärungen.",
                    readerTip = "Übt den Satz 'Bitte sprechen Sie etwas langsamer' einmal laut gemeinsam — das nimmt Hemmungen.",
                    conversationQuestion = "In welcher Situation findest du es manchmal schwer, nachzufragen?"
                ),
                ReadAloudSection(
                    id = "komm_3",
                    heading = "3. Streit ruhig und fair lösen",
                    readAloudParagraphs = listOf(
                        "Meinungsverschiedenheiten passieren überall. Wichtig ist, wie wir miteinander umgehen.",
                        "Sprich über dich selbst statt Vorwürfe zu machen. Sag zum Beispiel: Ich wünsche mir Ruhe — statt: Du nervst immer.",
                        "Wenn beide sehr laut oder wütend sind, macht zuerst eine kurze Pause von zehn Minuten. Danach redet es sich viel leichter."
                    ),
                    keySentence = "Ich-Sätze und eine kurze Pause helfen, Streit fair zu klären.",
                    readerTip = "Betone den Unterschied zwischen einem Vorwurf und einem freundlichen Ich-Wunsch.",
                    conversationQuestion = "Was hilft dir nach einem Streit am besten, dich wieder zu beruhigen?"
                ),
                ReadAloudSection(
                    id = "komm_4",
                    heading = "4. Sicher sprechen beim Arzt oder im Büro",
                    readAloudParagraphs = listOf(
                        "Schreibe oder sprich deine wichtigsten Fragen schon vor dem Termin auf einen kleinen Zettel.",
                        "Du darfst beim Termin eine Begleitperson mitnehmen oder bitten, wichtige Infos für dich aufzuschreiben.",
                        "Bevor du gehst, fasse kurz zusammen, was du verstanden hast: Also nehme ich die Tablette morgens nach dem Frühstück?"
                    ),
                    keySentence = "Ein kleiner Notizzettel macht jedes wichtige Gespräch entspannter.",
                    readerTip = "Zeige, wie man sich vor einem Termin drei kurze Stichwörter aufschreiben kann.",
                    conversationQuestion = "Was möchtest du beim nächsten Arzt- oder Beratungsgespräch unbedingt fragen?"
                )
            ),
            checklistSummary = listOf(
                "Alle Gefühle sind in Ordnung — sie zu benennen entlastet sofort.",
                "Klar und höflich um langsamere Sprache oder Hilfe bitten.",
                "Bei Streit Ich-Sätze nutzen und bei Bedarf eine kurze Pause vereinbaren.",
                "Wichtige Fragen vor Terminen notieren und am Ende kurz zusammenfassen."
            )
        ),

        // 4. Lesen, Schreiben & Verstehen
        ReadAloudChapter(
            id = "lesen",
            domainId = "lesen",
            title = "Lesen, Schreiben & Verstehen",
            shortTitle = "Verstehen",
            subtitle = "Vorlese-Leitfaden für Schilder, Symbole, Listen, kurze Nachrichten und Formulare.",
            audienceNote = "Für sicheres Verstehen von Alltagstexten, Zeichen und Formularen",
            estimatedMinutes = 4,
            iconKey = "book",
            accentColor = DomainLesenColor,
            introSpeech = "Vorlese-Leitfaden für Lesen, Schreiben und Verstehen. Symbole, Listen und klare Schritte helfen überall im Alltag.",
            sections = listOf(
                ReadAloudSection(
                    id = "lesen_1",
                    heading = "1. Farben und Formen von Schildern erkennen",
                    readAloudParagraphs = listOf(
                        "Du musst gar nicht jedes lange Wort lesen, um Schilder zu verstehen. Farben und Formen verraten schon sehr viel.",
                        "Grün bedeutet meistens Hilfe oder sicherer Weg — wie der Notausgang oder die Apotheke. Rot bedeutet Stopp, Verbot oder Feuerwehr.",
                        "Gelb warnt vor einer Gefahr, zum Beispiel vor einem rutschigen Boden. Blau zeigt ein Gebot oder einen Hinweis, wie einen Fußweg oder eine Info."
                    ),
                    keySentence = "Grün hilft, Rot stoppt, Gelb warnt, Blau informiert.",
                    readerTip = "Frage nach jeder Farbe kurz nach einem Beispiel aus der Umgebung oder von unterwegs.",
                    conversationQuestion = "Welches grüne oder rote Schild siehst du im Alltag besonders oft?"
                ),
                ReadAloudSection(
                    id = "lesen_2",
                    heading = "2. Listen machen den Kopf frei",
                    readAloudParagraphs = listOf(
                        "Eine Einkaufsliste oder Packliste muss nicht perfekt geschrieben sein. Kurze Wörter, Zahlen oder kleine Zeichnungen reichen völlig.",
                        "Sortiere deine Liste nach Gruppen, zum Beispiel Obst, Kühlregal und Drogerie. Dann findest du im Laden alles viel schneller.",
                        "Hake ab, was schon im Wagen liegt. So behältst du ruhig den Überblick."
                    ),
                    keySentence = "Wer sich Dinge notiert oder zeichnet, muss nichts im Kopf tragen.",
                    readerTip = "Ermutige auch Sprachnotizen oder Fotos auf dem Handy als gleichwertige Merkhilfe.",
                    conversationQuestion = "Schreibst du Listen lieber auf Papier oder nutzt du lieber das Handy?"
                ),
                ReadAloudSection(
                    id = "lesen_3",
                    heading = "3. Kurze Nachrichten klar verstehen und schreiben",
                    readAloudParagraphs = listOf(
                        "Eine gute Nachricht enthält drei einfache Dinge: eine kurze Begrüßung, die wichtigste Information und deinen Namen.",
                        "Beispiel: Hallo Anna, ich komme um 15 Uhr zur Haltestelle. Viele Grüße, Sam.",
                        "Lies wichtige Nachrichten vor dem Absenden noch einmal in Ruhe durch oder lass sie dir vorlesen."
                    ),
                    keySentence = "Kurz, freundlich und klar: Wer, wann und was?",
                    readerTip = "Lies das Beispiel langsam vor und frag, ob Uhrzeit und Ort klar zu erkennen sind.",
                    conversationQuestion = "Wem schreibst du im Alltag am häufigsten eine kurze Nachricht?"
                ),
                ReadAloudSection(
                    id = "lesen_4",
                    heading = "4. Formulare Schritt für Schritt ausfüllen",
                    readAloudParagraphs = listOf(
                        "Formulare sehen oft voll und kompliziert aus. Decke den unteren Teil mit einem Blatt Papier ab und bearbeite immer nur eine Zeile.",
                        "Fast jedes Formular fragt zuerst dieselben Grunddaten ab: Vorname, Nachname, Geburtsdatum und Adresse.",
                        "Unterschreibe niemals etwas, das du nicht verstanden hast. Du darfst ein Formular fast immer mit nach Hause nehmen und in Ruhe prüfen."
                    ),
                    keySentence = "Zeile für Zeile vorgehen — und nur unterschreiben, was du wirklich verstehst.",
                    readerTip = "Ein kleiner 'Spickzettel' mit den eigenen Adressdaten hilft vielen Menschen enorm bei Formularen.",
                    conversationQuestion = "Was hilft dir am meisten, wenn ein Blatt sehr viel Text hat?"
                )
            ),
            checklistSummary = listOf(
                "Schilder-Farben merken: Grün = Hilfe, Rot = Stopp, Gelb = Warnung, Blau = Hinweis.",
                "Einkaufs- und Merklisten mit Stichworten, Symbolen oder Sprachnotizen nutzen.",
                "Nachrichten klar halten: Wer schreibt, was ist wichtig, wann und wo?",
                "Formulare zeilenweise lesen und nie unter Zeitdruck unterschreiben."
            )
        ),

        // 5. Rechnen, Geld & Zeit
        ReadAloudChapter(
            id = "rechnen",
            domainId = "rechnen",
            title = "Rechnen, Geld & Zeit",
            shortTitle = "Geld & Zeit",
            subtitle = "Vorlese-Leitfaden für Euro-Münzen & Scheine, Bezahlen, Wochenbudget, Uhrzeit und Termine.",
            audienceNote = "Für sicheren Umgang mit Geld, Kasse, Uhr und Wochenplan",
            estimatedMinutes = 4,
            iconKey = "money",
            accentColor = DomainRechnenColor,
            introSpeech = "Vorlese-Leitfaden für Rechnen, Geld und Zeit. Mit klaren Tricks behältst du Geld und Termine ganz entspannt im Griff.",
            sections = listOf(
                ReadAloudSection(
                    id = "rechnen_1",
                    heading = "1. Euro-Münzen und Scheine sicher unterscheiden",
                    readAloudParagraphs = listOf(
                        "Euro-Scheine haben verschiedene Größen und Farben: Der 5-Euro-Schein ist grau und klein, 10 Euro sind rot, 20 Euro sind blau und 50 Euro sind orange.",
                        "Auch Münzen lassen sich gut fühlen und erkennen: 1 Euro und 2 Euro sind zweifarbig in Silber und Gold.",
                        "100 Cent ergeben zusammen genau 1 Euro. Wenn du dir unsicher bist, schaue einfach in Ruhe auf die große Zahl auf der Münze oder dem Schein."
                    ),
                    keySentence = "Farbe, Größe und die große Zahl zeigen dir sofort den Wert.",
                    readerTip = "Wenn möglich, legt echte Münzen oder öffnet direkt danach den Euro-Trainer im Bereich 'Alltag'.",
                    conversationQuestion = "Welcher Euro-Schein ist blau und welcher ist rot?"
                ),
                ReadAloudSection(
                    id = "rechnen_2",
                    heading = "2. Entspannt an der Kasse bezahlen",
                    readAloudParagraphs = listOf(
                        "An der Kasse darfst du dir Zeit lassen — auch wenn hinter dir jemand wartet. Der Betrag steht gut sichtbar auf der Anzeige.",
                        "Gib einen Schein, der etwas größer ist als der Preis, oder zähle zuerst die großen Euro-Beträge ab.",
                        "Stecke zuerst dein Wechselgeld und den Kassenbon sicher weg, bevor du deine Tasche packst."
                    ),
                    keySentence = "Erst in Ruhe bezahlen und Wechselgeld einstecken, dann einpacken.",
                    readerTip = "Erinnere liebevoll daran, dass niemand an der Kasse gehetzt werden darf.",
                    conversationQuestion = "Bezahlst du lieber mit Bargeld oder mit Karte?"
                ),
                ReadAloudSection(
                    id = "rechnen_3",
                    heading = "3. Dein Wochenbudget klug einteilen",
                    readAloudParagraphs = listOf(
                        "Geld reicht viel länger, wenn du es am Anfang der Woche einteilst. Trenne feste Ausgaben wie Essen und Fahrkarte von Freizeit-Wünschen.",
                        "Ein einfacher Trick: Lege für jede Woche nur das Geld in die Geldbörse, das du wirklich ausgeben möchtest.",
                        "Bei größeren Wünschen lohnt es sich, eine Nacht darüber zu schlafen und vorher Preise zu vergleichen."
                    ),
                    keySentence = "Erst das Wichtige sichern, dann bewusst für Schönes sparen.",
                    readerTip = "Lobe jedes bewusste Sparen oder Preisvergleichen als starken Schritt zur Selbstständigkeit.",
                    conversationQuestion = "Wofür möchtest du als Nächstes ein bisschen Geld ansparen?"
                ),
                ReadAloudSection(
                    id = "rechnen_4",
                    heading = "4. Uhrzeit, Pünktlichkeit und Wochenkalender",
                    readAloudParagraphs = listOf(
                        "Auf einer Uhr zeigt der kurze Zeiger die Stunde und der lange Zeiger die Minuten. Eine Stunde hat immer 60 Minuten.",
                        "Plane für wichtige Termine immer 15 Minuten Puffer ein — dann gerätst du nicht in Hektik, wenn der Bus einmal später kommt.",
                        "Trage Termine direkt in deinen Kalender ein oder stelle dir eine freundliche Erinnerung auf dem Handy."
                    ),
                    keySentence = "15 Minuten Puffer und ein Blick in den Kalender machen jeden Termin entspannt.",
                    readerTip = "Schaut gemeinsam im Bereich 'Alltag' den interaktiven Uhrzeit-Trainer an, um Zeiger live auszuprobieren.",
                    conversationQuestion = "Welche Erinnerung hilft dir am besten, an einen Termin zu denken?"
                )
            ),
            checklistSummary = listOf(
                "Scheine an Farbe und Größe erkennen: 5€ grau, 10€ rot, 20€ blau, 50€ orange.",
                "An der Kasse Ruhe bewahren und Wechselgeld immer zuerst sicher verstauen.",
                "Geld wochenweise einteilen und vor großen Käufen eine Nacht schlafen.",
                "Termine direkt eintragen und immer 15 Minuten Puffer einplanen."
            )
        )
    )
}
