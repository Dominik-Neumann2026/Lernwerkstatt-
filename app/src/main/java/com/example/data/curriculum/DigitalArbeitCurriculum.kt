package com.example.data.curriculum

import com.example.R
import com.example.model.EverydayMission
import com.example.model.LearningUnit
import com.example.model.VisualDiagramType

object DigitalArbeitCurriculum {
    private val img = R.drawable.img_hero_welcome_1796892595418

    val units: List<LearningUnit> = listOf(
        buildUnit36Smartphone(),
        buildUnit37InternetSicherheit(),
        buildUnit38ArbeitWerkstatt(),
        buildUnit39FreizeitFreunde(),
        buildUnit40RechteTeilhabe()
    )

    private fun buildUnit36Smartphone(): LearningUnit {
        val id = "u36_smartphone"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Wofür ist eine Bildschirmsperre (PIN, Muster oder Fingerabdruck) am Smartphone wichtig?", "Schützt deine Daten bei Verlust.", listOf("Damit niemand Fremdes deine Nachrichten, Fotos oder Daten öffnen kann", "Damit das Handy langsamer wird", "Sie ist unnötig"), 0, "Genau! Eine Bildschirmsperre ist wie ein Haustürschlüssel für dein Handy.", 1, "Smartphone"),
            TaskBuilder.mc(id, 2, "Wann solltest du dein Smartphone am besten aufladen?", "Bevor es ganz ausgeht.", listOf("Spätestens bei etwa 20 % Akku — am besten abends auf einer festen Fläche", "Erst wenn es eine Woche aus ist", "Unter dem Kopfkissen"), 0, "Super! So bist du unterwegs immer erreichbar.", 1),
            TaskBuilder.tf(id, 3, "Im WLAN zu Hause verbrauchst du dein mobiles Datenvolumen NICHT.", "WLAN spart dein Datenvolumen.", true, "Genau! Besonders Videos schaust du am besten im WLAN.", 1),
            TaskBuilder.mc(id, 4, "Welche eingebaute Funktion am Smartphone hilft, wenn dir Tippen schwerfällt?", "Sprechen statt tippen!", listOf("Die Sprachnachricht oder Spracheingabe über das Mikrofon-Symbol", "Der Flugmodus", "Die Taschenlampe"), 0, "Genial! Mit der Mikrofon-Taste kannst du Texte einfach diktieren.", 1),
            TaskBuilder.scenario(id, 5, "Du bist im Kino, beim Arzt oder in einer wichtigen Besprechung. Wie stellst du dein Handy ein?", "Rücksicht auf andere.", listOf("Auf 'Lautlos' oder 'Nicht stören' stellen", "Auf maximale Lautstärke stellen", "Währenddessen laut telefonieren"), 0, "Sehr höflich und aufmerksam!", 1),
            TaskBuilder.mc(id, 6, "Was bedeutet das Flugzeug-Symbol ('Flugmodus') auf dem Smartphone?", "Alle Funkverbindungen pausieren.", listOf("Anrufe, WLAN und mobiles Netz werden vorübergehend ausgeschaltet", "Das Handy kann fliegen", "Alle Fotos werden gelöscht"), 0, "Richtig! Wenn du wieder erreichbar sein willst, schaltest du den Flugmodus einfach wieder aus.", 1),
            TaskBuilder.tf(id, 7, "In den Bedienungshilfen (Barrierefreiheit) jedes Smartphones kann man Schrift größer stellen, Texte vorlesen lassen und Kontraste erhöhen.", "Dein Handy passt sich dir an!", true, "Genau! Diese tollen Hilfen sind auf jedem Smartphone kostenlos eingebaut.", 1),
            TaskBuilder.mc(id, 8, "Wo lädst du neue Apps sicher herunter?", "Nur aus offiziellen Quellen.", listOf("Aus dem offiziellen Google Play Store (oder App Store)", "Von irgendwelchen blinkenden Werbe-Links", "Aus fremden SMS-Nachrichten"), 0, "Sehr sicher! Offizielle Stores prüfen Apps auf Viren.", 2),
            TaskBuilder.scenario(id, 9, "Dein Handy reagiert plötzlich nicht mehr oder eine App hängt fest. Was hilft fast immer?", "Ganz einfach und sicher.", listOf("Das Handy einmal ruhig neu starten", "Das Handy auf den Boden werfen", "Sofort ein neues Handy kaufen"), 0, "Klassischer Profi-Tipp! Ein Neustart löst die meisten kleinen Hänger sofort.", 1),
            TaskBuilder.mc(id, 10, "Warum solltest du wichtige Telefonnummern mit klaren Namen im Adressbuch speichern?", "Schnell wiederfinden.", listOf("Damit du direkt siehst, wer anruft, und wichtige Kontakte schnell findest", "Damit das Handy bunter wird", "Ohne Grund"), 0, "Genau! Du kannst sogar ein Foto zum Kontakt speichern.", 1),
            TaskBuilder.tf(id, 11, "Auf dem Smartphone eine Notfall-Info (ICE-Kontakt) einzutragen hilft Rettern, im Notfall deine Angehörigen zu erreichen.", "Funktioniert sogar bei gesperrtem Bildschirm!", true, "Sehr praktisch und sicher!", 2),
            TaskBuilder.mc(id, 12, "Was machst du, wenn eine unbekannte Nummer anruft und dir etwas verkaufen will oder Druck macht?", "Du musst mit niemandem sprechen!", listOf("Freundlich 'Nein danke' sagen und einfach auflegen", "Alles kaufen", "Deine Adresse und Kontonummer nennen"), 0, "Sehr stark! Auflegen ist bei Werbeanrufen immer erlaubt.", 2),
            TaskBuilder.seq(id, 13, "Eine neue App sicher prüfen und installieren:", "Erst prüfen, dann laden.", listOf("App im offiziellen Play Store suchen", "Prüfen, ob sie kostenlos ist oder Geld/Abo kostet", "Installieren und nur sinnvolle Berechtigungen erlauben"), "Klasse gemacht!", 2),
            TaskBuilder.mc(id, 14, "Wofür sind regelmäßige Software-Updates wichtig?", "Schutz vor Sicherheitslücken.", listOf("Sie schützen dein Handy vor Viren und beheben Fehler", "Sie löschen deine Kontakte", "Sie verbrauchen dein Geld"), 0, "Richtig! Updates im WLAN einfach installieren.", 2),
            TaskBuilder.scenario(id, 15, "Dein Handy-Speicher ist fast voll. Was kannst du sicher löschen, um Platz zu schaffen?", "Aufräumen schafft Luft.", listOf("Doppelte verwackelte Fotos, alte Videos oder ungenutzte Apps", "Alle wichtigen Telefonnummern", "Den Wecker"), 0, "Super! Regelmäßig kurz Fotos ausmisten hält dein Handy schnell.", 1),
            TaskBuilder.tf(id, 16, "Das Smartphone gehört beim Laufen über die Straße in die Tasche — nicht vor das Gesicht.", "Sicherheit im Verkehr!", true, "Absolut richtig!", 1),
            TaskBuilder.mc(id, 17, "Was machst du, wenn eine Sprachnachricht sehr lang oder schwer verständlich ist?", "Klar rückmelden.", listOf("Kurz antworten: 'Bitte schick lieber kurze Nachrichten oder ruf kurz an.'", "Sie gar nicht anhören und ärgern", "Das Handy ausschalten"), 0, "Sehr klar kommuniziert!", 1),
            TaskBuilder.mc(id, 18, "Wie schützt du dein Handy vor Regen und Stürzen?", "Lange Freude am Gerät.", listOf("Mit einer stabilen Schutzhülle und Schutzfolie — und bei Regen in die Tasche stecken", "Es im Regen liegen lassen", "Es ohne Hülle auf Steine werfen"), 0, "Genau! Eine Hülle spart teure Reparaturen.", 1),
            TaskBuilder.scenario(id, 19, "Du möchtest jemandem ein Foto von einer anderen Person weiterleiten. Was tust du vorher?", "Respekt vor Privatsphäre!", listOf("Die Person auf dem Foto kurz fragen, ob das für sie in Ordnung ist", "Es einfach an 50 Leute schicken", "Es sofort öffentlich posten"), 0, "Sehr respektvoll! Jeder bestimmt über Fotos von sich selbst.", 2),
            TaskBuilder.mc(id, 20, "Was ist eine 'Powerbank'?", "Energie für unterwegs.", listOf("Ein tragbarer Zusatz-Akku zum Aufladen unterwegs", "Eine Bank zum Sitzen", "Ein Musikplayer"), 0, "Praktisch auf langen Ausflügen!", 1),
            TaskBuilder.tf(id, 21, "Spät abends nach 22 Uhr schickt man Bekannten oder Kollegen normalerweise keine Nachrichten mehr, außer im Notfall.", "Höfliche Handy-Regel.", true, "Genau! Das respektiert den Feierabend und Schlaf anderer.", 1),
            TaskBuilder.mc(id, 22, "Wie findest du die Einstellungen auf fast jedem Smartphone?", "Bekanntes Symbol.", listOf("Am Zahnrad-Symbol ⚙", "Am Musik-Symbol", "Am Kamera-Symbol"), 0, "Genau! Das Zahnrad führt immer zu den Einstellungen.", 1),
            TaskBuilder.scenario(id, 23, "Dein Smartphone ist verloren gegangen oder gestohlen worden. Was tust du?", "Schnell sperren lassen.", listOf("Sofort einer Vertrauensperson Bescheid sagen und die SIM-Karte beim Anbieter sperren lassen", "Monatelang warten", "Niemandem etwas sagen"), 0, "Sehr richtig! Sperren schützt vor Missbrauch und Kosten.", 2),
            TaskBuilder.tf(id, 24, "Ein Smartphone ist ein großartiges Werkzeug für Selbstständigkeit — solange DU bestimmst, wann du es nutzt.", "Bewusster Umgang!", true, "Genau! Du bist der Chef über dein Handy.", 1)
        )
        return LearningUnit(
            id = id, number = 36, domainId = "digital",
            title = "Smartphone sicher bedienen",
            subtitle = "Anrufen, Nachrichten, Akku und hilfreiche Funktionen",
            easyExplanation = listOf(
                "Dein Smartphone hilft dir jeden Tag: beim Anrufen, bei Erinnerungen, beim Weg finden und beim Lernen.",
                "Schütze dein Gerät immer mit einer Bildschirmsperre und lade Apps nur aus dem offiziellen Store.",
                "Nutze eingebaute Hilfen wie Vorlesen, große Schrift und Spracheingabe — sie sind genau dafür da!",
                "Bleibe unterwegs aufmerksam: Beim Überqueren der Straße bleibt das Handy in der Tasche."
            ),
            ultraSimpleSummary = listOf(
                "Bildschirmsperre nutzen.",
                "Akku rechtzeitig laden.",
                "Mikrofon-Taste hilft beim Schreiben.",
                "Apps nur aus dem Play Store laden."
            ),
            keyRules = listOf(
                "Im Kino und beim Arzt auf Lautlos stellen.",
                "Unbekannte Werbeanrufe einfach beenden.",
                "Fotos von anderen nur mit Erlaubnis teilen."
            ),
            everydaySituation = "Du möchtest dein Smartphone so einrichten, dass es dir im Alltag optimal und sicher hilft.",
            mission = EverydayMission(
                title = "Mein Handy-Sicherheitscheck",
                scenario = "Prüfe heute 3 nützliche Einstellungen auf deinem Smartphone.",
                steps = listOf(
                    "Prüfe, ob dein Handy eine sichere Bildschirmsperre hat.",
                    "Prüfe, ob deine wichtigsten Vertrauenspersonen mit Namen gespeichert sind.",
                    "Teste einmal die Lautlos-Taste oder Spracheingabe."
                )
            ),
            diagramType = VisualDiagramType.DIGITAL_SHIELD,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit37InternetSicherheit(): LearningUnit {
        val id = "u37_internet_sicherheit"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Welche Daten gibst du im Internet NIEMALS öffentlich an Fremde weiter?", "Schütze deine Privatsphäre!", listOf("Passwörter, Bankdaten (PIN/IBAN), Wohnadresse und Ausweisfotos", "Dein Lieblingswetter", "Ein freundliches Hallo"), 0, "Genau! Private Daten bleiben streng privat.", 1, "Datenschutz"),
            TaskBuilder.mc(id, 2, "Welches Passwort ist am sichersten?", "Lang und nicht leicht zu erraten!", listOf("Ein langer Merksatz mit Zahlen und Zeichen (z. B. Sonne!Fährt#7Busse)", "123456", "Dein eigener Vorname"), 0, "Super! Lange Passwörter mit Großbuchstaben, Zahlen und Zeichen sind super sicher.", 1),
            TaskBuilder.tf(id, 3, "Wenn im Internet plötzlich ein Fenster blinkt: 'Herzlichen Glückwunsch! Sie haben 1000 € gewonnen! Sofort klicken!' — ist das fast immer Betrug.", "Zu schön um wahr zu sein!", true, "Ganz genau! Solche Gewinn-Popups sofort schließen und niemals anklicken.", 1),
            TaskBuilder.scenario(id, 4, "Eine fremde Person im Chat sagt: 'Ich mag dich sehr, bitte schick mir sofort 50 € als Gutscheinkarte!' Was tust du?", "Klassischer Online-Betrug!", listOf("Kein Geld schicken, die Person blockieren und einer Vertrauensperson davon erzählen", "Sofort Gutscheinkarten kaufen", "Deine Kontodaten schicken"), 0, "Hervorragend geschützt! Echte Freunde verlangen im Chat niemals Gutscheinkarten oder Geld.", 3),
            TaskBuilder.mc(id, 5, "Was bedeutet 'Phishing'?", "Daten-Angeln durch Betrüger.", listOf("Gefälschte E-Mails oder SMS (z. B. angeblich von Bank oder Paketdienst), die deine Passwörter stehlen wollen", "Ein Angel-Spiel", "Eine normale Nachricht"), 0, "Sehr gut gewusst! Niemals Links in verdächtigen Bank- oder Paket-SMS anklicken.", 2),
            TaskBuilder.tf(id, 6, "Du solltest für verschiedene wichtige Konten (z. B. E-Mail und Bank) nicht überall dasselbe einfache Passwort benutzen.", "Sicherheit pro Konto.", true, "Genau! Und schreib dir wichtige Passwörter nur sicher zu Hause auf — niemals öffentlich.", 2),
            TaskBuilder.scenario(id, 7, "Jemand, den du nur aus dem Internet kennst, will dich allein an einem einsamen Ort treffen. Was machst du?", "Sicherheit geht immer vor!", listOf("Nicht allein treffen — immer erst mit einer Vertrauensperson sprechen und nur in Begleitung an öffentlichen Orten", "Heimlich allein hingehen", "Deine Wohnadresse schicken"), 0, "Lebenswichtige Sicherheitsregel — perfekt gelöst!", 3),
            TaskBuilder.mc(id, 8, "Was ist 'Cybermobbing'?", "Gemeines Verhalten im Internet.", listOf("Wenn Menschen andere im Chat oder Internet beleidigen, ausgrenzen oder bloßstellen", "Ein lustiges Spiel", "Ein Computer-Update"), 0, "Genau! Cybermobbing ist falsch und oft sogar strafbar.", 1),
            TaskBuilder.seq(id, 9, "Wenn dich jemand im Internet beleidigt oder bedroht:", "Beweise sichern, blockieren, Hilfe holen.", listOf("Nicht zurückbeleidigen — ein Bildschirmfoto (Screenshot) als Beweis machen", "Die Person blockieren und melden", "Sofort einer Vertrauensperson zeigen"), "Stark und sicher reagiert!", 2),
            TaskBuilder.mc(id, 10, "Woran erkennst du oft eine vertrauenswürdige Website (z. B. von Behörden oder bekannten Shops)?", "Auf die Adresse achten.", listOf("Sie beginnt mit https:// (Schloss-Symbol), hat ein Impressum und keine komischen Schreibfehler", "Sie hat 20 blinkende Gewinn-Banner", "Sie fragt sofort nach deiner Bank-PIN"), 0, "Sehr aufmerksam!", 2),
            TaskBuilder.tf(id, 11, "Alles, was du öffentlich im Internet postest (Fotos, Kommentare), kann von anderen gespeichert und sehr lange gefunden werden.", "Erst kurz nachdenken, dann posten!", true, "Genau! Das Internet vergisst kaum etwas.", 1),
            TaskBuilder.mc(id, 12, "Was bedeutet 'Fake News'?", "Absichtliche Falschmeldungen.", listOf("Erfundene oder absichtlich falsche Nachrichten im Internet, die Angst oder Wut machen sollen", "Echte Tagesschau-Nachrichten", "Wetterberichte"), 0, "Gut erkannt! Prüfe unglaubliche Meldungen immer auf seriösen Nachrichten-Seiten (z. B. Tagesschau in Einfacher Sprache).", 2),
            TaskBuilder.scenario(id, 13, "Du bekommst eine E-Mail: 'Ihr Konto wird in 2 Stunden gesperrt! Klicken Sie HIER!' Warum machen Betrüger so viel Zeitdruck?", "Angst und Hektik sind ein Warnsignal!", listOf("Damit du aus Angst nicht nachdenkst — genau deshalb Ruhe bewahren, nichts anklicken und erst prüfen", "Weil es wirklich in 2 Minuten explodiert", "Weil die Bank freundlich ist"), 0, "Ganz stark durchschaut! Zeitdruck ist fast immer ein Betrugs-Merkmal.", 3),
            TaskBuilder.mc(id, 14, "Wen fragst du bei einem seltsamen Online-Angebot oder einer komischen SMS um Rat?", "Vier Augen sehen mehr!", listOf("Eine Vertrauensperson (Familie, Betreuer, gute Freunde)", "Den Absender der verdächtigen SMS", "Niemanden"), 0, "Perfekt! Lieber einmal kurz nachfragen als Geld verlieren.", 1),
            TaskBuilder.tf(id, 15, "Niemand im Internet ist immer genau die Person, die auf dem Profilbild zu sehen ist.", "Profilbilder können erfunden sein!", true, "Sehr wichtiges Wissen für sichere Chats.", 1),
            TaskBuilder.mc(id, 16, "Wie gehst du mit intimen oder peinlichen Fotos im Chat um?", "Niemals verschicken!", listOf("Solche Fotos niemals verschicken — auch wenn jemand drängt", "Sie jedem schicken, der lieb fragt", "Sie öffentlich posten"), 0, "Ganz wichtig! Wer dich drängt, respektiert deine Grenzen nicht.", 2),
            TaskBuilder.scenario(id, 17, "Auf einer kostenlosen Seite für ein Quiz sollst du plötzlich auf 'Kostenpflichtig bestellen' klicken. Was tust du?", "Genau auf den Button-Text achten!", listOf("Nicht klicken und die Seite sofort schließen", "Trotzdem draufklicken", "Deine Kontodaten eingeben"), 0, "Super aufgepasst! 'Kostenpflichtig bestellen' kostet immer echtes Geld.", 2),
            TaskBuilder.mc(id, 18, "Was bedeutet der Button 'Blockieren' in WhatsApp, Instagram oder anderen Apps?", "Schutz vor nervigen Kontakten.", listOf("Die Person kann dir keine Nachrichten mehr schreiben und dich nicht anrufen", "Dein Handy geht aus", "Du wirst ihr bester Freund"), 0, "Genau! Blockieren ist ein super Schutzwerkzeug.", 1),
            TaskBuilder.tf(id, 19, "Gute Umgangsformen ('Netiquette') gelten im Internet genauso wie im echten Leben: freundlich und respektvoll bleiben.", "Hinter jedem Bildschirm sitzt ein echter Mensch.", true, "Absolut richtig!", 1),
            TaskBuilder.mc(id, 20, "Was ist 'Zwei-Faktor-Anmeldung' (z. B. Passwort + Code per SMS)?", "Doppelter Schutz.", listOf("Ein extra Sicherheitscode zusätzlich zum Passwort — schützt Konten doppelt gut", "Zweimal das gleiche Wort tippen", "Doppelter Preis"), 0, "Super gewusst! Den Code per SMS darfst du aber auch niemandem weitersagen.", 3),
            TaskBuilder.scenario(id, 21, "Eine echte Bank oder Polizei ruft dich an und verlangt am Telefon deine geheime PIN. Stimmt das?", "Banken fragen NIEMALS nach deiner PIN!", listOf("Nein, das ist Betrug! Sofort auflegen", "Ja, sofort alles sagen", "Die Karte vor die Tür legen"), 0, "Lebenswichtiger Schutz vor Telefon-Betrug!", 3),
            TaskBuilder.mc(id, 22, "Wo findest du verständliche, seriöse Nachrichten im Internet?", "Verlässliche Quellen.", listOf("Zum Beispiel bei 'nachrichtenleicht.de' oder 'Tagesschau in Einfacher Sprache'", "In kettenbriefartigen Chat-Nachrichten", "Auf unbekannten Werbeseiten"), 0, "Toller Tipp! Nachrichtenleicht und Tagesschau in Einfacher Sprache sind super seriös.", 2),
            TaskBuilder.tf(id, 23, "Wenn du aus Versehen auf einen komischen Link geklickt hast, brauchst du dich nicht zu schämen — sag sofort einer Vertrauensperson Bescheid.", "Schnell handeln hilft immer!", true, "Genau! Gemeinsam kann man Passwörter ändern und alles absichern.", 1),
            TaskBuilder.mc(id, 24, "Welche kurze Regel schützt dich im Internet am allerbesten?", "Die 3-Wort-Regel.", listOf("Erst denken — dann klicken!", "Immer sofort klicken!", "Alles teilen!"), 0, "Perfekt gemerkt!", 1)
        )
        return LearningUnit(
            id = id, number = 37, domainId = "digital",
            title = "Sicher im Internet",
            subtitle = "Passwörter, Datenschutz und Betrug sicher erkennen",
            easyExplanation = listOf(
                "Das Internet macht Spaß und ist nützlich — mit ein paar einfachen Schutzregeln bleibst du dabei sicher.",
                "Deine persönlichen Daten (Passwörter, PIN, Bankdaten, Adresse) gehören nur dir. Teile sie niemals öffentlich oder mit Fremden.",
                "Vorsicht bei Zeitdruck ('Sofort klicken!'), riesigen Gewinnversprechen und Geldforderungen im Chat: Das ist fast immer Betrug.",
                "Bei Unsicherheit oder unangenehmen Nachrichten gilt: Erst stoppen, nicht klicken, blockieren und eine Vertrauensperson fragen."
            ),
            ultraSimpleSummary = listOf(
                "Erst denken — dann klicken!",
                "Keine Passwörter oder PIN teilen.",
                "Bei Gewinn-Links & Geld-Bitten: Stopp!",
                "Bei komischen Chats: Blockieren & Hilfe holen."
            ),
            keyRules = listOf(
                "Echte Banken fragen niemals nach deiner PIN.",
                "Keine Fremden aus dem Internet allein treffen.",
                "Seriöse Infos gibt es bei nachrichtenleicht.de."
            ),
            everydaySituation = "Du bekommst eine seltsame SMS über ein Paket oder eine Freundschaftsanfrage von einer fremden Person.",
            mission = EverydayMission(
                title = "Mein Internet-Schutzschild",
                scenario = "Prüfe heute dein persönliches Sicherheitswissen im Netz.",
                steps = listOf(
                    "Überlege, ob dein wichtigstes Passwort lang und sicher ist.",
                    "Merke dir: Auf keinen Link klicken, wenn eine SMS Druck macht.",
                    "Benenne die Person, der du verdächtige Nachrichten sofort zeigen kannst."
                )
            ),
            diagramType = VisualDiagramType.DIGITAL_SHIELD,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit38ArbeitWerkstatt(): LearningUnit {
        val id = "u38_arbeit_werkstatt"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Was bedeutet 'Zuverlässigkeit' am Arbeitsplatz oder in der Werkstatt?", "Auf dich ist Verlass!", listOf("Pünktlich erscheinen, Absprachen einhalten und Bescheid sagen, wenn etwas nicht klappt", "Kommen wann man will", "Niemandem Bescheid sagen"), 0, "Genau! Zuverlässigkeit ist eine der wichtigsten Stärken im Beruf.", 1, "Arbeit"),
            TaskBuilder.mc(id, 2, "Du wachst morgens mit starkem Fieber auf und kannst nicht zur Arbeit gehen. Was tust du als Erstes?", "Rechtzeitig krankmelden!", listOf("Vor Arbeitsbeginn bei der Arbeit anrufen (oder Bescheid geben lassen) und zum Arzt gehen", "Einfach weiterschlafen ohne Nachricht", "Trotz Fieber schwer arbeiten"), 0, "Sehr wichtig und zuverlässig! Vor Arbeitsbeginn Bescheid sagen gehört immer dazu.", 1),
            TaskBuilder.tf(id, 3, "Wenn du eine neue Arbeitsaufgabe noch nicht ganz verstanden hast, ist Nachfragen viel besser als einfach raten.", "Nachfragen verhindert Fehler.", true, "Genau! Kollegen und Gruppenleiter erklären gerne noch einmal.", 1),
            TaskBuilder.seq(id, 4, "Dein guter Start in den Arbeitstag:", "Ankommen, grüßen, loslegen.", listOf("Pünktlich ankommen und freundlich 'Guten Morgen' sagen", "Arbeitsplatz vorbereiten und schauen, was heute dran ist", "Schritt für Schritt arbeiten und bei Fragen kurz nachfragen"), "Klasse! So gelingt ein angenehmer Arbeitstag.", 2),
            TaskBuilder.scenario(id, 5, "Dir passiert bei der Arbeit ein Missgeschick und ein Werkstück geht kaputt. Was tust du?", "Ehrlichkeit schafft Vertrauen.", listOf("Sofort offen der Gruppenleitung oder Chefin Bescheid sagen", "Es heimlich verstecken", "Die Schuld einem Kollegen geben"), 0, "Ganz stark! Fehler passieren jedem — Ehrlichkeit wird sehr geschätzt.", 2),
            TaskBuilder.mc(id, 6, "Wofür sind geregelte Pausen am Arbeitsplatz wichtig?", "Kraft und Sicherheit.", listOf("Zum Essen, Trinken, Ausruhen — danach arbeitest du wieder sicherer", "Um heimlich nach Hause zu gehen", "Pausen sind verboten"), 0, "Genau! Gute Pausen sind sogar gesetzlich geschützt.", 1),
            TaskBuilder.tf(id, 7, "Am Arbeitsplatz schützt passende Arbeitskleidung (z. B. Sicherheitsschuhe, Handschuhe oder Schürze) deine Gesundheit.", "Arbeitsschutz ist Pflicht und Schutz.", true, "Richtig! Schutzkleidung verhindert Verletzungen.", 1),
            TaskBuilder.mc(id, 8, "Was gehört zu guter Teamarbeit?", "Gemeinsam geht es leichter.", listOf("Freundlich bleiben, einander helfen und Aufgaben fair aufteilen", "Alles allein bestimmen", "Über Kollegen lästern"), 0, "Super! In einem guten Team unterstützt man sich gegenseitig.", 1),
            TaskBuilder.scenario(id, 9, "Du bist mit deiner Aufgabe früher fertig als gedacht. Was ist ein guter nächster Schritt?", "Eigeninitiative zeigen!", listOf("Arbeitsplatz kurz ordentlich machen und fragen: 'Ich bin fertig — womit kann ich weitermachen?'", "Sofort heimgehen", "Spiele auf dem Handy spielen"), 0, "Sehr professionell! Das macht einen tollen Eindruck.", 2),
            TaskBuilder.mc(id, 10, "Wofür gibt es in vielen Betrieben einen Betriebsrat oder in Werkstätten einen Werkstattrat?", "Deine Interessenvertretung!", listOf("Sie vertreten die Rechte und Wünsche der Beschäftigten und helfen bei Problemen", "Sie verkaufen Essen", "Sie putzen Fenster"), 0, "Sehr wichtig zu wissen! Der Werkstattrat oder Betriebsrat setzt sich für dich ein.", 2),
            TaskBuilder.tf(id, 11, "Wenn du Urlaub nehmen möchtest, sprichst du das rechtzeitig vorher mit deiner Leitung ab und stellst einen Urlaubsantrag.", "Planung für das ganze Team.", true, "Genau! So weiß das Team frühzeitig Bescheid.", 1),
            TaskBuilder.mc(id, 12, "Was machst du am Ende deines Arbeitstages an deinem Arbeitsplatz?", "Ordnung für morgen.", listOf("Werkzeug wegräumen, Platz sauber hinterlassen und dich freundlich verabschieden", "Alles liegen lassen", "Maschinen eingeschaltet lassen"), 0, "Perfekt! Morgen früh startest du dann an einem sauberen Platz.", 1),
            TaskBuilder.scenario(id, 13, "Es ist an deinem Arbeitsplatz sehr laut und du kannst dich kaum konzentrieren. Was kannst du ansprechen?", "Arbeitsbedingungen anpassen!", listOf("Mit deiner Leitung oder der Schwerbehindertenvertretung über Lärmschutz oder einen ruhigeren Platz sprechen", "Einfach kündigen", "Alles still aushalten bis du krank wirst"), 0, "Sehr klug! Du hast das Recht auf passende Unterstützung am Arbeitsplatz.", 3),
            TaskBuilder.mc(id, 14, "Was bedeutet 'Probezeit' oder 'Praktikum'?", "Ausprobieren und kennenlernen.", listOf("Eine Zeit zum gegenseitigen Kennenlernen, ob der Beruf und das Team zu dir passen", "Eine Prüfung ohne Hilfe", "Unbezahlte Strafe"), 0, "Genau! Ein Praktikum ist super, um herauszufinden, was dir Spaß macht.", 2),
            TaskBuilder.tf(id, 15, "Menschen mit Behinderung haben das Recht auf Arbeit — in Betrieben, inklusiven Unternehmen, auf Außenarbeitsplätzen oder in Werkstätten.", "Du hast Wahlmöglichkeiten!", true, "Absolut! Integrationsfachdienste (IFD) helfen sogar beim Weg in den allgemeinen Arbeitsmarkt.", 2),
            TaskBuilder.mc(id, 16, "Wie gehst du mit freundlicher Kritik (Verbesserungsvorschlägen) bei der Arbeit um?", "Kritik hilft beim Lernen.", listOf("Ruhig zuhören und schauen, wie du es beim nächsten Mal noch besser machen kannst", "Sofort wütend weglaufen", "Dich wertlos fühlen"), 0, "Stark! Ein Tipp zur Arbeit meint die Aufgabe — nicht dich als Mensch.", 2),
            TaskBuilder.mc(id, 17, "Was ist bei Werkzeugen und Maschinen besonders wichtig?", "Erst einweisen lassen!", listOf("Nur Maschinen bedienen, für die du genau eingewiesen wurdest", "Einfach alle Knöpfe ausprobieren", "Schutzabdeckungen abbauen"), 0, "Lebenswichtiger Arbeitsschutz!", 1),
            TaskBuilder.scenario(id, 18, "Ein Kollege braucht kurz Hilfe beim Tragen einer leichten Kiste. Was tust du?", "Hilfsbereitschaft stärkt das Team.", listOf("Wenn es für dich sicher passt, kurz mit anpacken", "Lachen und zuschauen", "Wegrennen"), 0, "Sehr kollegial! Gegenseitige Hilfe macht die Arbeit viel schöner.", 1),
            TaskBuilder.mc(id, 19, "Wann darfst du dein privates Handy bei der Arbeit normalerweise nutzen?", "Fokus bei der Arbeit.", listOf("In den Pausen — während der Arbeit nur nach Absprache oder im Notfall", "Dauerhaft beim Arbeiten", "Niemals, nicht einmal zu Hause"), 0, "Genau! In der Pause kannst du in Ruhe Nachrichten lesen.", 1),
            TaskBuilder.tf(id, 20, "Du darfst auf deine Arbeit und deine eigenen Stärken stolz sein.", "Jede gute Arbeit zählt!", true, "Ganz genau!", 1),
            TaskBuilder.mc(id, 21, "Was machst du, wenn du merkst, dass deine Pause gleich vorbei ist?", "Pünktlich zurück.", listOf("Kurz vor Ende der Pause wieder ruhig an deinen Arbeitsplatz gehen", "Noch 20 Minuten länger sitzen bleiben", "Vergessen wiederzukommen"), 0, "Sehr zuverlässig!", 1),
            TaskBuilder.scenario(id, 22, "Du möchtest im Beruf etwas Neues lernen oder einen anderen Bereich kennenlernen. Was tust du?", "Wünsche äußern!", listOf("In einem ruhigen Gespräch mit deiner Leitung oder dem Berufsbegleiter über deine Wünsche sprechen", "Niemals etwas sagen", "Sofort alles hinschmeißen"), 0, "Sehr mutig und selbstbestimmt!", 2),
            TaskBuilder.mc(id, 23, "Woran erkennst du deine eigenen beruflichen Stärken?", "Was kannst du gut und machst du gern?", listOf("An Tätigkeiten, die dir Spaß machen und bei denen du gutes Feedback bekommst", "Nur an Schulnoten", "Gar nicht"), 0, "Genau! Jeder Mensch hat wertvolle Talente.", 1),
            TaskBuilder.tf(id, 24, "Ein freundliches 'Guten Morgen' und 'Schönen Feierabend' sorgt für ein richtig gutes Arbeitsklima.", "Kleine Gesten, große Wirkung!", true, "Absolut!", 1)
        )
        return LearningUnit(
            id = id, number = 38, domainId = "digital",
            title = "Arbeitsplatz & Zuverlässigkeit",
            subtitle = "Pünktlich, sicher und respektvoll im Team arbeiten",
            easyExplanation = listOf(
                "Arbeit, Ausbildung, Praktikum oder Werkstatt geben Struktur, Gemeinschaft und Stolz auf das eigene Können.",
                "Wichtige Grundlagen sind Pünktlichkeit, freundliches Grüßen, rechtzeitiges Krankmelden und Arbeitsschutz.",
                "Wenn etwas unklar ist oder ein Fehler passiert: Offen nachfragen und ehrlich Bescheid sagen schafft Vertrauen.",
                "Du hast Rechte am Arbeitsplatz — der Werkstattrat, Betriebsrat oder Integrationsfachdienst unterstützt dich dabei."
            ),
            ultraSimpleSummary = listOf(
                "Pünktlich sein & freundlich grüßen.",
                "Bei Krankheit vor Arbeitsbeginn anrufen.",
                "Bei Fragen nachfragen, Fehler ehrlich melden.",
                "Pausen nutzen & sicher arbeiten."
            ),
            keyRules = listOf(
                "Nur Maschinen nutzen, die dir erklärt wurden.",
                "Privates Handy in die Pause legen.",
                "Urlaub rechtzeitig absprechen."
            ),
            everydaySituation = "Du startest in deinen Arbeitstag oder möchtest ein Praktikum gut meistern.",
            mission = EverydayMission(
                title = "Meine 3 Stärken",
                scenario = "Überlege dir heute, was du besonders gut kannst und gerne tust.",
                steps = listOf(
                    "Nenne 2 Dinge, die dir bei Aufgaben leichtfallen (z. B. ordentlich arbeiten, freundlich sein, genau schauen).",
                    "Prüfe, ob die Telefonnummer deiner Arbeitsstelle/Schule gespeichert ist.",
                    "Überlege dir ein kleines Ziel für deinen nächsten Arbeitstag."
                )
            ),
            diagramType = VisualDiagramType.DAILY_TIMELINE,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit39FreizeitFreunde(): LearningUnit {
        val id = "u39_freizeit_freunde"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Warum sind Hobbys und schöne Freizeit wichtig für jeden Menschen?", "Freude und Ausgleich!", listOf("Sie schenken Freude, Entspannung und Kontakt zu anderen Menschen", "Sie sind nur für Kinder", "Sie sind Zeitverschwendung"), 0, "Genau! Freizeit füllt deine Kraft-Batterie wieder auf.", 1, "Freizeit"),
            TaskBuilder.mc(id, 2, "Wie findest du neue Freunde oder Menschen mit ähnlichen Interessen?", "Gemeinsame Hobbys verbinden!", listOf("In Vereinen, inklusiven Freizeitgruppen, Kursen (VHS), Musik- oder Sportgruppen", "Nur allein zu Hause warten", "Gar nicht"), 0, "Super! Über gemeinsame Interessen kommt man ganz leicht ins Gespräch.", 1),
            TaskBuilder.tf(id, 3, "Wenn du eine Verabredung mit Freunden hast, aber plötzlich krank bist, sagst du rechtzeitig ab.", "Das zeigt Wertschätzung.", true, "Genau! Und du kannst direkt sagen: 'Lass uns es nachholen, wenn ich wieder fit bin!'", 1),
            TaskBuilder.seq(id, 4, "Ein schönes Treffen mit einem Freund planen:", "Wann, wo, was.", listOf("Tag und Uhrzeit vereinbaren, an dem beide Zeit haben", "Einen klaren Treffpunkt und eine Aktivität aussuchen", "Rechtzeitig losgehen und eine schöne Zeit haben"), "Wunderbar geplant!", 2),
            TaskBuilder.scenario(id, 5, "Du möchtest einen netten Bekannten fragen, ob ihr zusammen etwas unternehmen wollt. Was sagst du?", "Einfach und unverbindlich fragen.", listOf("'Hast du nächste Woche Lust, mal zusammen einen Kaffee zu trinken oder spazieren zu gehen?'", "'Du musst morgen mit mir kommen!'", "Nichts sagen"), 0, "Sehr sympathisch und locker gefragt!", 2),
            TaskBuilder.mc(id, 6, "Was gehört zu einer guten Freundschaft?", "Gegenseitigkeit!", listOf("Vertrauen, Ehrlichkeit, Zuhören und gemeinsam lachen", "Immer alles bezahlen müssen", "Nie eine eigene Meinung haben"), 0, "Genau! Echte Freundschaft fühlt sich sicher und gut an.", 1),
            TaskBuilder.tf(id, 7, "Wenn jemand zu einem Treffen einmal keine Zeit hat, bedeutet das nicht automatisch, dass er dich nicht mag.", "Jeder hat manchmal viel zu tun.", true, "Sehr wichtig! Einfach locker bleiben und nach einem anderen Tag fragen.", 1),
            TaskBuilder.mc(id, 8, "Welche tollen Freizeit-Angebote kosten kaum oder gar kein Geld?", "Schön und günstig!", listOf("Stadtbücherei, Park-Spaziergang, Spieleabend, kostenloser Museums-Tag oder Musik hören", "Teures Luxus-Hotel", "Glücksspiel"), 0, "Tolle Ideen für jedes Budget!", 1),
            TaskBuilder.scenario(id, 9, "Du bist bei Freunden zu Besuch. Was ist eine nette Geste beim Ankommen?", "Freundliche Gast-Regeln.", listOf("Freundlich grüßen, fragen ob du die Schuhe ausziehen sollst und beim Gehen Danke sagen", "Sofort alle Schränke durchsuchen", "Müll auf dem Sofa liegen lassen"), 0, "Sehr aufmerksam und willkommen!", 1),
            TaskBuilder.mc(id, 10, "Was kannst du tun, wenn du dich manchmal einsam fühlst?", "Aktiv kleine Schritte machen.", listOf("Einen lieben Menschen anrufen, spazieren gehen oder nach einer offenen Freizeitgruppe in deiner Stadt schauen", "Dich komplett zurückziehen", "Nichts tun"), 0, "Super! Schon ein kurzes Telefonat oder ein Besuch im Stadtteil-Treff tut gut.", 2),
            TaskBuilder.tf(id, 11, "Auch allein etwas Schönes zu machen (z. B. malen, puzzeln, kochen, Hörbuch hören) ist eine wunderbare Freizeit-Fähigkeit.", "Gut mit sich selbst sein!", true, "Absolut! Gute Zeit mit dir selbst ist genauso wertvoll.", 1),
            TaskBuilder.mc(id, 12, "Du möchtest ein neues Hobby ausprobieren (z. B. Chor, Schwimmen oder Fotografieren), bist aber unsicher. Was hilft?", "Schnuppern ohne Druck!", listOf("Nach einer kostenlosen Schnupperstunde fragen — dann kannst du erst testen, ob es dir gefällt", "Sofort einen 2-Jahres-Vertrag unterschreiben", "Es nie versuchen"), 0, "Genial! Fast jeder Verein bietet unverbindliche Schnupperstunden an.", 2),
            TaskBuilder.scenario(id, 13, "Dein Freund hat heute Geburtstag. Was freut ihn besonders?", "Kleine Aufmerksamkeit zählt.", listOf("Eine herzliche Nachricht, ein Anruf oder eine kleine selbst geschriebene Karte", "Den Geburtstag ignorieren", "Ein viel zu teures Geschenk kaufen, für das du kein Geld hast"), 0, "Von Herzen kommende Glückwünsche sind am schönsten!", 1),
            TaskBuilder.mc(id, 14, "Woran erkennst du, dass eine 'Freundschaft' dir nicht gut tut?", "Achte auf dein Gefühl!", listOf("Wenn die Person dich dauernd auslacht, ausnutzt oder zu Dingen drängt, die du nicht willst", "Wenn ihr verschiedene Musik mögt", "Wenn sie einmal keine Zeit hat"), 0, "Sehr wichtig erkannt! Du verdienst Freunde, die dich respektieren.", 2),
            TaskBuilder.tf(id, 15, "Bei einem Gesellschaftsspiel gehört Verlieren genauso dazu wie Gewinnen — Hauptsache man hat gemeinsam Spaß.", "Fair spielen!", true, "Genau! Fairness macht Spieleabende für alle toll.", 1),
            TaskBuilder.mc(id, 16, "Was ist eine 'Volkshochschule' (VHS)?", "Offenes Lernen und Freizeit für alle.", listOf("Eine öffentliche Einrichtung mit günstigen Kursen wie Kochen, Kunst, Sprachen, Sport und Computer — oft inklusiv", "Ein Supermarkt", "Ein Krankenhaus"), 0, "Toller Tipp! Mit Ermäßigung sind VHS-Kurse oft sehr günstig.", 2),
            TaskBuilder.scenario(id, 17, "Ihr plant einen Ausflug in einer Gruppe und du merkst, dass der Weg nicht barrierefrei ist. Was tust du?", "Offen ansprechen!", listOf("Das rechtzeitig in der Gruppe ansprechen, damit ihr einen Ort wählt, an dem alle mitkommen können", "Zuhause bleiben und nichts sagen", "Es erst vor Ort verschweigen"), 0, "Ganz stark! Echte Gemeinschaft sucht Wege für alle.", 2),
            TaskBuilder.mc(id, 18, "Wie hältst du Kontakt zu Freunden, die weiter weg wohnen?", "Kleinigkeiten verbinden.", listOf("Ab und zu eine nette Nachricht, Sprachnachricht oder ein kurzes Telefonat", "Sich Jahre lang nie melden", "Die Nummer löschen"), 0, "Schön! Schon ein kurzes 'Ich denk an dich, wie geht es dir?' freut riesig.", 1),
            TaskBuilder.tf(id, 19, "Wenn du eine Verabredung hast, planst du auch den sicheren Heimweg schon vorher ein (z. B. letzter Bus).", "Sicher hin und sicher zurück!", true, "Sehr klug und selbstständig!", 1),
            TaskBuilder.mc(id, 20, "Was macht einen guten Gastgeber aus, wenn Freunde dich besuchen?", "Wohlfühl-Atmosphäre.", listOf("Etwas zu trinken anbieten und gemeinsam überlegen, worauf ihr Lust habt", "Die ganze Zeit aufs Handy starren", "Nichts vorbereiten"), 0, "Sehr gastfreundlich!", 1),
            TaskBuilder.mc(id, 21, "Welche kreative Freizeit-Idee kannst du sofort ohne viel Material starten?", "Kreativität entspannt!", listOf("Zeichnen, Fotografieren beim Spaziergang, Schreiben oder Musik-Playlist erstellen", "Eine Rakete bauen", "Gar nichts"), 0, "Tolle kreative Ideen!", 1),
            TaskBuilder.scenario(id, 22, "Deine Freunde wollen spät abends noch weiterziehen, aber du bist sehr müde. Was machst du?", "Auf dich achten!", listOf("Freundlich sagen: 'Es war super schön, ich bin müde und fahre jetzt nach Hause. Bis bald!'", "Bleiben, obwohl es dir schlecht geht", "Wortlos verschwinden"), 0, "Sehr souverän und gut für dich gesorgt!", 2),
            TaskBuilder.mc(id, 23, "Wann ist ein guter Zeitpunkt für eine kurze Pause von Social Media in der Freizeit?", "Echte Erlebnisse genießen.", listOf("Wenn du merkst, dass ständiges Scrollen dich müde oder unzufrieden macht", "Niemals", "Nur nachts um 3 Uhr"), 0, "Sehr achtsam!", 1),
            TaskBuilder.tf(id, 24, "Jeder Mensch hat das Recht auf Freizeit, Kultur, Sport, Freundschaft und Lebensfreude.", "Teilhabe am Leben!", true, "Absolut wahr!", 1)
        )
        return LearningUnit(
            id = id, number = 39, domainId = "digital",
            title = "Freizeit & Freundschaften pflegen",
            subtitle = "Hobbys entdecken, Verabredungen planen und Gemeinschaft genießen",
            easyExplanation = listOf(
                "Freizeit, Hobbys und gute Freundschaften machen das Leben bunt und schenken neue Kraft.",
                "Gemeinsame Interessen — wie Musik, Sport, Kochen, Kreatives oder Vereine — helfen, nette Menschen kennenzulernen.",
                "Zu guten Freundschaften gehören Respekt, Zuhören, Verlässlichkeit und das Einhalten eigener Grenzen.",
                "Plane bei Verabredungen immer klar: Wann treffen wir uns? Wo? Und wie komme ich sicher wieder nach Hause?"
            ),
            ultraSimpleSummary = listOf(
                "Hobbys suchen, die Freude machen.",
                "Verabredungen klar absprechen.",
                "Echte Freunde respektieren dich.",
                "Auch Zeit allein darf schön sein."
            ),
            keyRules = listOf(
                "Bei Vereinen erst eine Schnupperstunde testen.",
                "Bei Krankheit rechtzeitig absagen.",
                "Heimweg vorher kurz prüfen."
            ),
            everydaySituation = "Du möchtest am Wochenende etwas Schönes unternehmen oder eine Freundin zu einem Treffen einladen.",
            mission = EverydayMission(
                title = "Mein nächster schöner Moment",
                scenario = "Plane heute eine kleine Freude für deine Freizeit diese Woche.",
                steps = listOf(
                    "Überlege dir eine Sache, die dir richtig Spaß macht.",
                    "Schreibe einer lieben Person einen kurzen Gruß oder plane ein Treffen.",
                    "Trage dir deinen schönen Freizeit-Moment fest in den Kalender ein."
                )
            ),
            diagramType = VisualDiagramType.EMOTION_COMPASS,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit40RechteTeilhabe(): LearningUnit {
        val id = "u40_rechte_teilhabe"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Was besagt die UN-Behindertenrechtskonvention (UN-BRK) im Kern?", "Weltweit anerkannte Menschenrechte.", listOf("Menschen mit Behinderungen haben genau dieselben Rechte auf Freiheit, Bildung, Arbeit und Teilhabe wie alle Menschen", "Menschen mit Behinderungen dürfen nicht mitbestimmen", "Sie gilt nur im Urlaub"), 0, "Ganz genau! Menschenrechte gelten für jeden Menschen ohne Ausnahme.", 1, "Rechte"),
            TaskBuilder.mc(id, 2, "Was bedeutet 'Selbstbestimmung'?", "Dein Leben, deine Entscheidungen!", listOf("Du darfst bei wichtigen Fragen deines Lebens mitreden und eigene Entscheidungen treffen", "Andere entscheiden immer alles ohne dich", "Du musst alles ohne Hilfe machen"), 0, "Wunderbar! Selbstbestimmung heißt auch, dir genau die Unterstützung zu wählen, die du möchtest.", 1),
            TaskBuilder.tf(id, 3, "In Deutschland dürfen Menschen mit Behinderungen — auch wenn sie eine rechtliche Betreuung haben — bei Wahlen wählen gehen.", "Jede Stimme zählt!", true, "Absolut richtig! Das Wahlrecht gilt für alle volljährigen Bürgerinnen und Bürger — und es gibt Wahl-Hilfen in Leichter Sprache.", 1),
            TaskBuilder.mc(id, 4, "Was bedeutet 'Inklusion'?", "Mittendrin statt nur dabei!", listOf("Alle Menschen leben, lernen, arbeiten und feiern selbstverständlich zusammen — die Umwelt passt sich an", "Menschen werden ausgeschlossen", "Alle müssen genau gleich sein"), 0, "Genau! Vielfalt ist normal und bereichert unsere Gesellschaft.", 1),
            TaskBuilder.scenario(id, 5, "Eine Behörde schickt dir einen schwierigen Bescheid und du möchtest ihn verstehen. Welches Recht hast du?", "Recht auf Verständlichkeit.", listOf("Du darfst um eine verständliche Erklärung bitten und dir kostenlose Beratung (z. B. EUTB) holen", "Du hast kein Recht zu fragen", "Du musst alles sofort akzeptieren"), 0, "Sehr gut gewusst! Verstehen und beraten lassen ist dein Recht.", 2),
            TaskBuilder.mc(id, 6, "Was ist das 'Bundesteilhabegesetz' (BTHG)?", "Stärkt deine Teilhabe in Deutschland.", listOf("Ein Gesetz, das die Selbstbestimmung und individuelle Unterstützung für Menschen mit Behinderungen stärkt", "Ein Verkehrsgesetz", "Ein Mietvertrag"), 0, "Klasse! Es stellt deine persönlichen Wünsche in den Mittelpunkt (Teilhabekonferenz / Gesamtplan).", 2),
            TaskBuilder.tf(id, 7, "Eine rechtliche Betreuerin oder ein Betreuer muss deine Wünsche achten und darf nicht einfach über deinen Kopf hinweg bestimmen.", "Unterstützte Entscheidungsfindung!", true, "Ganz genau! Rechtliche Betreuung ist Unterstützung — keine Entmündigung.", 2),
            TaskBuilder.mc(id, 8, "Was bedeutet 'Barrierefreiheit' im Alltag?", "Zugang für alle.", listOf("Orte, Verkehrsmittel, Apps und Informationen sind ohne Hindernisse nutzbar (z. B. Rampen, Vorlesefunktion, Leichte Sprache)", "Türen sind immer abgeschlossen", "Es gibt nur Treppen"), 0, "Genau! Barrierefreiheit hilft nicht nur einzelnen, sondern allen Menschen.", 1),
            TaskBuilder.scenario(id, 9, "Du wirst in einem Geschäft oder Verein unfair behandelt oder ausgeschlossen, nur weil du eine Behinderung hast. Was ist das?", "Diskriminierung ist verboten!", listOf("Das ist Benachteiligung (Diskriminierung) — du darfst dich wehren und Unterstützung holen (z. B. Antidiskriminierungsstelle oder EUTB)", "Das musst du hinnehmen", "Das ist deine Schuld"), 0, "Ganz stark! Das Grundgesetz sagt klar: Niemand darf wegen seiner Behinderung benachteiligt werden.", 3),
            TaskBuilder.mc(id, 10, "Was ist das 'Persönliche Budget'?", "Selbstbestimmte Hilfe.", listOf("Eine Möglichkeit, Geld für notwendige Assistenz oder Unterstützung selbst zu verwalten und eigene Helfer auszuwählen", "Ein Kredit von der Bank", "Ein Geschenk im Laden"), 0, "Tolles Wissen! Das Persönliche Budget ermöglicht vielen Menschen mehr Freiheit.", 3),
            TaskBuilder.tf(id, 11, "Du hast das Recht auf Datenschutz — niemand darf deine medizinischen oder persönlichen Daten ohne Erlaubnis weitergeben.", "Deine Daten gehören dir!", true, "Genau!", 1),
            TaskBuilder.mc(id, 12, "Was bedeutet 'Nachteilsausgleich' in Schule, Ausbildung oder Prüfung?", "Faire Bedingungen!", listOf("Hilfen wie mehr Zeit, größere Schrift, ein ruhiger Raum oder technische Hilfsmittel, damit alle faire Chancen haben", "Man bekommt einfach die Lösungen geschenkt", "Man darf nicht mitmachen"), 0, "Perfekt erklärt! Nachteilsausgleich schafft echte Fairness.", 2),
            TaskBuilder.scenario(id, 13, "In deiner Wohngruppe oder Werkstatt wird eine neue Regel geplant, die dich betrifft. Was darfst du tun?", "Mitreden!", listOf("Deine Meinung respektvoll einbringen — z. B. im Bewohnerbeirat, Werkstattrat oder Gruppengespräch", "Nichts sagen dürfen", "Wütend Gegenstände zerstören"), 0, "Sehr gut! 'Nichts über uns ohne uns' ist ein starker Grundsatz.", 2),
            TaskBuilder.mc(id, 14, "Welche Rolle spielt der 'Schwerbehindertenausweis'?", "Zeigt Anspruch auf Nachteilsausgleiche.", listOf("Er ermöglicht Nachteilsausgleiche wie Ermäßigungen, Begleitperson (B) oder Freifahrt im Nahverkehr (mit Wertmarke)", "Er schränkt deine Rechte ein", "Er ist ein Führerschein"), 0, "Genau! Er soll Barrieren im Alltag ausgleichen.", 2),
            TaskBuilder.tf(id, 15, "Lebenslanges Lernen gilt für alle Menschen — man ist nie zu alt und jeder darf in seinem eigenen Tempo Neues entdecken.", "Lernen macht frei!", true, "Genau das ist auch das Herz von LernWeg!", 1),
            TaskBuilder.mc(id, 16, "Was bedeutet das Merkzeichen 'B' auf einem Schwerbehindertenausweis?", "Unterstützung unterwegs.", listOf("Eine Begleitperson darf bei Bus, Bahn und vielen Veranstaltungen kostenlos mitfahren", "Nur für Berlin", "Busverbot"), 0, "Super gewusst! Das erleichtert gemeinsame Ausflüge enorm.", 2),
            TaskBuilder.scenario(id, 17, "Du möchtest irgendwann in einer eigenen Wohnung oder inklusiven WG mit ambulanter Unterstützung leben. Darfst du diesen Wunsch äußern?", "Freie Wahl der Wohnform!", listOf("Ja! Du hast das Recht, deine Wohnform mitzugestalten und dich dazu beraten zu lassen", "Nein, man darf das nicht wünschen", "Das ist unmöglich"), 0, "Genau! Ambulant betreutes Wohnen und inklusive WGs sind für viele Menschen tolle Wege.", 2),
            TaskBuilder.mc(id, 18, "Was bedeutet 'Leichte Sprache'?", "Verständlichkeit für alle.", listOf("Klare, kurze Sätze, einfache Wörter und gute Struktur, damit jeder wichtige Informationen leicht verstehen kann", "Babysprache", "Fremdsprache"), 0, "Genau! Leichte Sprache ist respektvolle, barrierefreie Sprache für Kinder, Jugendliche und Erwachsene.", 1),
            TaskBuilder.tf(id, 19, "Du hast das Recht auf Liebe, Partnerschaft, Privatsphäre und ein selbstbestimmtes Privatleben.", "Ein selbstverständliches Menschenrecht.", true, "Absolut richtig!", 1),
            TaskBuilder.mc(id, 20, "Wo bekommst du kostenlose, unabhängige Beratung zu allen Fragen rund um Teilhabe und Rechte?", "Auf Augenhöhe von Betroffenen für Betroffene.", listOf("Bei der EUTB (Ergänzende unabhängige Teilhabeberatung) in deiner Nähe", "Nur bei teuren Anwälten", "Nirgendwo"), 0, "Sehr wertvoller Kontakt! Die EUTB berät kostenlos und unabhängig.", 2),
            TaskBuilder.seq(id, 21, "Für deine eigenen Rechte einstehen — Schritt für Schritt:", "Wissen, sagen, Unterstützung holen.", listOf("Überlegen, was du dir wünschst oder was nicht fair ist", "Deinen Wunsch ruhig und klar aussprechen (oder aufschreiben)", "Bei Bedarf Unterstützung (z. B. Beirat, Vertrauensperson, EUTB) dazuholen"), "Stark und selbstbewusst!", 2),
            TaskBuilder.mc(id, 22, "Was bedeutet der berühmte Satz 'Nichts über uns ohne uns'?", "Echte Mitbestimmung!", listOf("Über Themen, die Menschen mit Behinderungen betreffen, sollen sie immer selbst mitentscheiden", "Niemand darf miteinander reden", "Alles bleibt geheim"), 0, "Wunderbar verstanden!", 2),
            TaskBuilder.scenario(id, 23, "Du hast in dieser App schon viele Einheiten geübt und merkst, dass du mehr allein schaffst. Was bedeutet das?", "Dein eigener Weg!", listOf("Du darfst richtig stolz auf dich sein — jeder Schritt stärkt deine Selbstständigkeit!", "Es zählt nicht", "Du musst sofort alles perfekt können"), 0, "Wunderbar! Jeder einzelne Schritt zählt.", 1),
            TaskBuilder.tf(id, 24, "Jeder Mensch ist wertvoll, einzigartig und hat das Recht auf ein gutes, selbstbestimmtes Leben.", "Die wichtigste Grundwahrheit.", true, "Ja! Genau dafür steht LernWeg jeden Tag an deiner Seite.", 1)
        )
        return LearningUnit(
            id = id, number = 40, domainId = "digital",
            title = "Meine Rechte & Selbstbestimmung",
            subtitle = "Mitreden, Teilhabe, Barrierefreiheit und Stolz auf sich selbst",
            easyExplanation = listOf(
                "Jeder Mensch hat dieselbe Würde und dieselben Rechte — auf Bildung, Arbeit, Freizeit, Freundschaft, Wohnen und Mitbestimmung.",
                "Niemand darf wegen einer Behinderung benachteiligt werden. Das steht im Grundgesetz und in der UN-Behindertenrechtskonvention.",
                "Selbstbestimmung bedeutet: Du redest mit, du wählst deine Ziele und du entscheidest mit, welche Unterstützung dir gut tut.",
                "Kostenlose, unabhängige Beratung zu deinen Rechten findest du überall in Deutschland bei der EUTB."
            ),
            ultraSimpleSummary = listOf(
                "Ich habe die gleichen Rechte wie alle.",
                "Ich darf mitreden und mitentscheiden.",
                "Barrierefreiheit und Leichte Sprache stehen mir zu.",
                "Bei Fragen hilft die kostenlose EUTB-Beratung."
            ),
            keyRules = listOf(
                "'Nichts über uns ohne uns.'",
                "Nachteilsausgleiche schaffen faire Chancen.",
                "Jeder Mensch lernt in seinem eigenen Tempo — und das ist gut so."
            ),
            everydaySituation = "Du möchtest bei einer Entscheidung über deinen Alltag, deine Arbeit oder dein Wohnen deine Meinung klar vertreten.",
            mission = EverydayMission(
                title = "Mein nächster selbstbestimmter Schritt",
                scenario = "Feiere heute deine eigene Stärke und überlege dir einen Wunsch für deine Zukunft.",
                steps = listOf(
                    "Nenne 1 Sache, die du heute schon gut allein schaffst.",
                    "Überlege dir 1 Wunsch, bei dem du künftig noch mehr mitbestimmen möchtest.",
                    "Teile deinen Wunsch mit einer Vertrauensperson."
                )
            ),
            diagramType = VisualDiagramType.EMOTION_COMPASS,
            illustrationRes = img,
            tasks = tasks
        )
    }
}
