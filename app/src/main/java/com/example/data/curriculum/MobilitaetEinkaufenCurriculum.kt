package com.example.data.curriculum

import com.example.R
import com.example.model.EverydayMission
import com.example.model.LearningUnit
import com.example.model.VisualDiagramType

object MobilitaetEinkaufenCurriculum {
    private val img = R.drawable.img_domain_geld_mobilitaet_1796892597784

    val units: List<LearningUnit> = listOf(
        buildUnit26Strassenverkehr(),
        buildUnit27BusBahn(),
        buildUnit28Orientierung(),
        buildUnit29Supermarkt(),
        buildUnit30RestaurantCafe()
    )

    private fun buildUnit26Strassenverkehr(): LearningUnit {
        val id = "u26_strassenverkehr"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Die Fußgängerampel zeigt ROT. Was machst du?", "Rot = Stehen bleiben!", listOf("Am Bordstein stehen bleiben und auf Grün warten", "Schnell noch rüberrennen", "Auf die Straße treten"), 0, "Genau! Bei Rot bleibst du sicher auf dem Gehweg stehen.", 1, "Verkehr"),
            TaskBuilder.mc(id, 2, "Die Fußgängerampel schaltet auf GRÜN. Worauf achtest du trotzdem kurz?", "Abbiegende Autos könnten spät bremsen.", listOf("Kurz nach links und rechts schauen, ob alle Autos wirklich stehen", "Mit geschlossenen Augen losgehen", "Auf das Handy schauen"), 0, "Sehr sicher! Ein kurzer Blick nach links und rechts schützt dich immer.", 1),
            TaskBuilder.tf(id, 3, "Am Zebrastreifen müssen Autos anhalten — du schaust aber trotzdem erst, ob der Fahrer dich gesehen hat und bremst.", "Blickkontakt rettet Leben.", true, "Absolut richtig! Erst gehen, wenn das Auto wirklich langsamer wird oder steht.", 1),
            TaskBuilder.seq(id, 4, "Eine Straße ohne Ampel sicher überqueren:", "Anhalten, schauen, gehen.", listOf("Am Bordstein anhalten (nicht zwischen parkenden Autos)", "Links, rechts und noch einmal links schauen", "Zügig und gerade über die Straße gehen, wenn alles frei ist"), "Klasse! Das ist die sicherste Regel im Straßenverkehr.", 2),
            TaskBuilder.scenario(id, 5, "Du stehst mitten auf der Straße und die Ampel springt plötzlich auf Rot. Was tust du?", "Immer weiter bis zur anderen Seite!", listOf("Ruhig und zügig bis zur anderen Straßenseite weitergehen", "Mitten auf der Straße stehen bleiben", "Umdrehen und zurückrennen"), 0, "Genau! Du hast Schutzzeit — gehe ruhig bis zum sicheren Gehweg weiter.", 2),
            TaskBuilder.mc(id, 6, "Was hilft dir im Dunkeln oder bei Regen, damit Autofahrer dich früh sehen?", "Sichtbar sein schützt!", listOf("Helle Kleidung oder Reflektoren an Jacke und Tasche", "Ganz dunkle Kleidung ohne Licht", "Ohne zu schauen gehen"), 0, "Super! Mit Reflektoren sieht man dich schon aus über 100 Metern Entfernung.", 1),
            TaskBuilder.tf(id, 7, "Beim Überqueren der Straße solltest du das Handy wegstecken und Kopfhörer leiser machen.", "Augen und Ohren brauchen freie Sicht.", true, "Genau! So hörst du auch Fahrradklingeln, Sirenen oder E-Autos.", 1),
            TaskBuilder.mc(id, 8, "Auf welchem Teil des Weges gehst du als Fußgänger?", "Sichere Trennung vom Verkehr.", listOf("Auf dem Gehweg (Bürgersteig), nicht auf dem markierten Radweg", "Mitten auf der Fahrbahn", "Auf den Schienen"), 0, "Richtig! Auf dem Gehweg bist du vor Autos und schnellen Fahrrädern geschützt.", 1),
            TaskBuilder.scenario(id, 9, "Du hörst lautes Martinshorn (Blaulicht von Feuerwehr oder Krankenwagen) in der Nähe. Was machst du?", "Rettungsfahrzeuge haben immer Vorfahrt!", listOf("Auf dem Gehweg stehen bleiben und abwarten, bis das Einsatzfahrzeug vorbei ist", "Schnell noch vor dem Blaulicht über die Straße rennen", "Winken und auf die Straße treten"), 0, "Sehr sicher gehandelt! Einsatzfahrzeuge fahren schnell und brauchen freie Bahn.", 2),
            TaskBuilder.mc(id, 10, "Wofür ist der gelbe Knopf an vielen Fußgängerampeln?", "Anforderung und akustische Hilfe.", listOf("Zum Drücken, damit die Ampel auf Grün schaltet (unten oft auch ein Tast-Signal für blinde Menschen)", "Zum Klingeln beim Nachbarn", "Zur Dekoration"), 0, "Genau! Einmal kurz drücken genügt.", 1),
            TaskBuilder.tf(id, 11, "Elektroautos und E-Bikes sind oft sehr leise — man hört sie kaum herannahen.", "Immer gut schauen!", true, "Sehr wichtig zu wissen! Deshalb verlassen wir uns immer auf Augen UND Ohren.", 2),
            TaskBuilder.mc(id, 12, "Warum ist es gefährlich, direkt vor oder hinter einem haltenden Bus über die Straße zu laufen?", "Toter Winkel!", listOf("Weil andere Autofahrer dich hinter dem großen Bus nicht sehen können", "Weil der Bus zu langsam ist", "Weil die Straße dort sauberer ist"), 0, "Sehr wichtig! Immer erst warten, bis der Bus abgefahren ist, und dann sicher schauen.", 2),
            TaskBuilder.mc(id, 13, "Worauf achtest du beim Fahrradfahren besonders für deine Sicherheit?", "Kopf schützen und sichtbar sein.", listOf("Fahrradhelm tragen, Licht prüfen und Handzeichen beim Abbiegen geben", "Ohne Licht im Dunkeln fahren", "Auf der falschen Straßenseite fahren"), 0, "Perfekt! Ein Helm schützt deinen Kopf zuverlässig.", 1),
            TaskBuilder.scenario(id, 14, "An einer Baustelle ist der Gehweg gesperrt. Ein Schild zeigt einen Fußgänger-Pfeil zur anderen Straßenseite. Was tust du?", "Sicher wechseln.", listOf("An der nächsten sicheren Stelle auf die andere Straßenseite wechseln", "Auf der stark befahrenen Fahrbahn direkt an den Autos entlanglaufen", "Durch die Baustelle klettern"), 0, "Sehr gut reagiert!", 2),
            TaskBuilder.mc(id, 15, "Was bedeutet das rote achteckige Schild 'STOP'?", "Vollständig anhalten.", listOf("Autos und Fahrräder müssen komplett anhalten und Vorfahrt gewähren", "Schneller fahren", "Hier ist ein Parkplatz"), 0, "Genau! Die achteckige Form erkennt man sogar von hinten.", 1),
            TaskBuilder.tf(id, 16, "Auf einer Landstraße ohne Gehweg gehst du ganz links am Rand, damit du entgegenkommende Autos rechtzeitig siehst.", "Wichtige Regel außerhalb der Stadt.", true, "Super gewusst! Links gehen — Gefahr sehen.", 2),
            TaskBuilder.mc(id, 17, "Was bedeutet ein blaues rundes Schild mit einem weißen Fahrrad darauf?", "Hier fahren Fahrräder.", listOf("Radweg — als Fußgänger bitte daneben auf dem Gehweg bleiben", "Auto-Parkplatz", "Spielstraße"), 0, "Genau! Das verhindert Zusammenstöße mit schnellen Rädern.", 1),
            TaskBuilder.scenario(id, 18, "Vor einer großen Kreuzung fühlst du dich unsicher. Was hilft dir?", "Sichere Wege wählen.", listOf("Einen kleinen Umweg über eine Fußgängerampel oder Unterführung nehmen", "Einfach losrennen", "Stehen bleiben und weinen"), 0, "Sehr klug! Ein sicherer Umweg ist immer die beste Entscheidung.", 2),
            TaskBuilder.mc(id, 19, "Was sind die weißen gerillten Platten (Bodenindikatoren) vor Ampeln und Bahnsteigen?", "Barrierefreie Orientierung.", listOf("Tastbare Leitstreifen für blinde und sehbehinderte Menschen — bitte immer freihalten!", "Dekoration", "Abstellplatz für E-Scooter"), 0, "Sehr rücksichtsvoll! Keine Taschen oder Roller auf Leitstreifen abstellen.", 2),
            TaskBuilder.tf(id, 20, "An einem Bahnübergang darfst du niemals über die Gleise gehen, wenn das rote Licht blinkt oder die Schranke sich senkt.", "Züge können nicht schnell bremsen!", true, "Lebenswichtig! Hinter der Schranke warten, bis sie ganz oben und das rote Licht aus ist.", 1),
            TaskBuilder.mc(id, 21, "Was bedeutet ein blaues Schild mit spielenden Menschen, einem Haus und einem Auto?", "Verkehrsberuhigter Bereich.", listOf("Spielstraße — Autos dürfen hier nur Schrittgeschwindigkeit fahren", "Autobahn", "Haltestelle"), 0, "Genau! Trotzdem immer aufmerksam bleiben.", 2),
            TaskBuilder.scenario(id, 22, "Es ist Winter und auf dem Gehweg liegt glattes Eis. Wie gehst du sicher?", "Vorsichtig bewegen.", listOf("Schuhe mit gutem Profil tragen, kleine Schritte machen und mehr Zeit einplanen", "Schnell rennen", "Mit glatten Sommerschuhen gehen"), 0, "Super! Kleine Schritte wie ein Pinguin geben sicheren Halt.", 1),
            TaskBuilder.mc(id, 23, "Warum hält man an einer Ausfahrt oder Garage kurz Ausschau?", "Autos fahren rückwärts raus.", listOf("Weil ein Auto aus der Einfahrt kommen könnte", "Weil dort Geld liegt", "Ohne Grund"), 0, "Sehr aufmerksam!", 1),
            TaskBuilder.tf(id, 24, "Ein kleiner Moment Geduld an der Ampel schützt deine Gesundheit viel mehr als 10 Sekunden gesparte Zeit.", "Sicherheit geht immer vor Eile.", true, "Absolut wahr!", 1)
        )
        return LearningUnit(
            id = id, number = 26, domainId = "mobilitaet",
            title = "Sicher im Straßenverkehr",
            subtitle = "Ampel, Zebrastreifen, Gehweg und Sichtbarkeit",
            easyExplanation = listOf(
                "Im Straßenverkehr schützt dich Ruhe und Aufmerksamkeit. Sicherheit geht immer vor Schnelligkeit.",
                "Nutze möglichst immer Ampeln, Zebrastreifen oder sichere Überwege.",
                "Stecke beim Überqueren der Straße das Handy weg und schaue links, rechts und noch einmal links.",
                "Im Dunkeln helfen helle Kleidung oder Reflektoren, damit dich alle rechtzeitig sehen."
            ),
            ultraSimpleSummary = listOf(
                "Bei Rot stehen bleiben.",
                "Auch bei Grün kurz links & rechts schauen.",
                "Handy beim Überqueren wegstecken.",
                "Im Dunkeln hell und sichtbar sein."
            ),
            keyRules = listOf(
                "Niemals direkt vor oder hinter einem Bus über die Straße gehen.",
                "Am Zebrastreifen erst gehen, wenn Autos wirklich bremsen.",
                "Tastbare Boden-Leitstreifen immer freihalten."
            ),
            everydaySituation = "Du gehst morgens zur Arbeit, zum Einkaufen oder zum Bus und überquerst eine belebte Straße.",
            mission = EverydayMission(
                title = "Mein sicherer Weg-Check",
                scenario = "Achte heute auf deinem nächsten Weg draußen bewusst auf deine Sicherheit.",
                steps = listOf(
                    "Stecke dein Handy vor jeder Straße in die Tasche.",
                    "Schaue auch bei grüner Ampel kurz nach abbiegenden Autos.",
                    "Prüfe, ob deine Jacke oder Tasche einen Reflektor für die Dunkelheit hat."
                )
            ),
            diagramType = VisualDiagramType.TRAFFIC_CROSSING,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit27BusBahn(): LearningUnit {
        val id = "u27_bus_bahn"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Woran erkennst du eine Bushaltestelle in Deutschland?", "Gelbes Schild mit grünem Rand.", listOf("Ein rundes gelbes Schild mit einem grünen 'H'", "Ein rotes Stoppschild", "Ein weißes Kreuz"), 0, "Genau! Das 'H' steht für Haltestelle.", 1, "Bus & Bahn"),
            TaskBuilder.mc(id, 2, "Woran erkennst du, ob der ankommende Bus in DEINE richtige Richtung fährt?", "Liniennummer UND Endhaltestelle prüfen!", listOf("An der Liniennummer UND dem Zielnamen vorne am Bus", "Nur an der Farbe des Busses", "Gar nicht"), 0, "Super wichtig! Dieselbe Busnummer fährt in zwei Richtungen — prüfe immer das Ziel vorne.", 1),
            TaskBuilder.tf(id, 3, "Beim Einsteigen in Bus oder Bahn lässt man immer zuerst die anderen Fahrgäste aussteigen.", "So klappt es für alle viel schneller!", true, "Genau! Erst aussteigen lassen, dann entspannt einsteigen.", 1),
            TaskBuilder.seq(id, 4, "Bringe eine Busfahrt in die richtige Reihenfolge:", "Ticket, einsteigen, Stopp drücken.", listOf("Gültige Fahrkarte oder Ausweis bereithalten", "Liniennummer und Richtung prüfen und einsteigen", "Vor deiner Haltestelle rechtzeitig den 'Stopp'-Knopf drücken"), "Klasse! Du fährst sicher und selbstständig Bus.", 2),
            TaskBuilder.mc(id, 5, "Wann drückst du im Bus den roten oder blauen 'Stopp'-Knopf?", "Rechtzeitig vor deinem Halt.", listOf("Sobald deine Haltestelle als nächste angesagt oder angezeigt wird", "Erst wenn der Bus schon vorbeigefahren ist", "Die ganze Fahrt über"), 0, "Genau! Dann weiß der Fahrer, dass du aussteigen möchtest.", 1),
            TaskBuilder.scenario(id, 6, "Du bist eine Haltestelle zu weit gefahren. Was machst du?", "Kein Grund zur Panik!", listOf("Ruhig an der nächsten Haltestelle aussteigen und auf der anderen Straßenseite eine Station zurückfahren oder laufen", "Laut weinen und im Bus bleiben bis abends", "An der Notbremse ziehen"), 0, "Sehr ruhig und souverän gelöst! Die Notbremse ist nur für echte Gefahren.", 2),
            TaskBuilder.mc(id, 7, "Wo wartest du am Bahnsteig sicher auf deinen Zug?", "Abstand zu den Gleisen!", listOf("Immer deutlich hinter der weißen Sicherheitslinie", "Direkt an der Kante der Gleise", "Auf den Schienen"), 0, "Lebenswichtig! Hinter der weißen Linie bist du vor dem Fahrtwind der Züge geschützt.", 1),
            TaskBuilder.tf(id, 8, "In Bus und Bahn gibt es vorne besonders gekennzeichnete Sitzplätze für Menschen mit Behinderung, ältere oder schwangere Fahrgäste.", "Jeder darf diese Plätze respektvoll nutzen oder freimachen.", true, "Genau! Und mit Rollstuhl oder Rollator steigst du an der Tür mit dem Rollstuhl-Symbol ein.", 1),
            TaskBuilder.mc(id, 9, "Was brauchst du für jede Fahrt mit Bus oder Bahn?", "Gültige Fahrberechtigung.", listOf("Ein gültiges Ticket (z. B. Deutschlandticket, Einzelfahrschein oder Schwerbehindertenausweis mit Wertmarke)", "Nur ein Lächeln", "Gar nichts"), 0, "Richtig! Ohne gültiges Ticket gibt es ein hohes erhöhtes Beförderungsentgelt.", 1),
            TaskBuilder.scenario(id, 10, "Im Bus gibt es keinen freien Sitzplatz mehr. Was tust du für deine Sicherheit?", "Fester Halt beim Bremsen!", listOf("Dich sofort an einer Haltestange oder Schlaufe gut festhalten", "Freihändig mitten im Gang stehen", "Auf den Boden setzen"), 0, "Sehr sicher! Ein Bus muss manchmal plötzlich bremsen.", 1),
            TaskBuilder.mc(id, 11, "Was machst du mit einem Papier-Einzelticket, auf dem ein Pfeil zum 'Entwerten' ist?", "Vor oder beim Einsteigen abstempeln.", listOf("Es in den kleinen Entwerter-Automaten stecken, damit Datum und Uhrzeit gestempelt werden", "Es zerreißen", "Es ungestempelt in die Tasche legen"), 0, "Sehr wichtig! Nicht entwertete Streifen- oder Einzeltickets sind ungültig.", 2),
            TaskBuilder.tf(id, 12, "Auf den Bildschirmen im Bus oder Zug siehst du meistens, wie die nächste Haltestelle heißt.", "Zusätzlich zur Ansage eine tolle Orientierung.", true, "Genau! So weißt du immer genau, wo du gerade bist.", 1),
            TaskBuilder.mc(id, 13, "Wann gehst du am besten zur Haltestelle los?", "Puffer vermeidet Rennen.", listOf("Mindestens 5 bis 10 Minuten vor der Abfahrt", "Genau in der Minute der Abfahrt", "Erst wenn der Bus weg ist"), 0, "Super! Ohne Hetze kommst du sicher an der Haltestelle an.", 1),
            TaskBuilder.scenario(id, 14, "Du möchtest mit Rollstuhl oder Rollator in den Bus einsteigen. Was hilft dir?", "Der Fahrer unterstützt dich.", listOf("An der mittleren Tür mit dem blauen Rollstuhl-Symbol warten und ggf. den blauen Knopf drücken — der Fahrer klappt die Rampe aus", "Versuchen, über hohe Stufen zu klettern", "Nicht mitfahren"), 0, "Perfekt gewusst! Busfahrer helfen beim Ausklappen der Rampe.", 2),
            TaskBuilder.mc(id, 15, "Was bedeutet 'Gleiswechsel' am Bahnhof?", "Dein Zug fährt woanders ab.", listOf("Dein Zug fährt heute von einem anderen Gleis — schau auf die Anzeigetafel oder frag nach", "Der Zug fährt rückwärts", "Der Bahnhof schließt"), 0, "Gut erkannt! Kurz auf die Tafel schauen oder einen Bahn-Mitarbeiter fragen.", 2),
            TaskBuilder.tf(id, 16, "In Bus und Bahn hört man Musik oder Videos immer mit Kopfhörern, damit andere Fahrgäste ihre Ruhe haben.", "Rücksicht macht die Fahrt für alle schön.", true, "Genau! Und Rucksäcke nimmt man ab, wenn es voll ist.", 1),
            TaskBuilder.mc(id, 17, "Was machst du, wenn dein Bus oder Zug mehr als 10 Minuten Verspätung hat und jemand auf dich wartet?", "Kurz Bescheid geben.", listOf("Kurz anrufen oder eine Nachricht schreiben, dass du etwas später kommst", "Einfach warten ohne Bescheid zu sagen", "Sofort nach Hause laufen"), 0, "Sehr zuverlässig!", 1),
            TaskBuilder.scenario(id, 18, "Am Fahrkarten-Automat kommst du nicht weiter. Was kannst du tun?", "Hilfe ist oft ganz nah.", listOf("Am Schalter/Info fragen, eine App nutzen oder freundlich eine andere Person um Hilfe bitten", "Einfach ohne Ticket fahren", "Gegen den Automaten schlagen"), 0, "Sehr klug gelöst!", 2),
            TaskBuilder.mc(id, 19, "Was zeigt die Uhrzeit auf einem gedruckten Fahrplan an der Haltestelle?", "Achte auf den richtigen Wochentag!", listOf("Wann der Bus abfährt — getrennt nach Montag–Freitag, Samstag und Sonn-/Feiertag", "Wie viele Sitze frei sind", "Das Wetter"), 0, "Sehr wichtig! Am Sonntag fahren Busse oft seltener als montags.", 2),
            TaskBuilder.tf(id, 20, "Wenn eine Zug- oder Bustür schon piept und schließt, darfst du nicht mehr hineinspringen.", "Einklemmgefahr!", true, "Richtig! Lieber kurz auf den nächsten Bus oder Zug warten.", 1),
            TaskBuilder.mc(id, 21, "Worauf achtest du kurz, bevor du aus Bus oder Bahn aussteigst?", "Nichts vergessen!", listOf("Ob du Tasche, Handy, Jacke und Schirm bei dir hast", "Ob die Fenster sauber sind", "Nichts"), 0, "Der kurze Sitz-Check rettet viele vergessene Taschen!", 1),
            TaskBuilder.scenario(id, 22, "Ein Kontrolleur bittet dich um deine Fahrkarte. Wie reagierst du?", "Ganz entspannt bleiben.", listOf("Ruhig deine Fahrkarte (oder deinen Ausweis) vorzeigen", "Weglaufen", "Schimpfen"), 0, "Genau! Fahrkartenkontrollen sind ganz normal.", 1),
            TaskBuilder.mc(id, 23, "Welches Zeichen im Bus markiert den speziellen blauen Haltewunsch-Knopf für längere Türöffnungszeit?", "Mehr Zeit beim Aussteigen.", listOf("Ein Rollstuhl- oder Kinderwagen-Symbol", "Ein Musiksymbol", "Ein Stern"), 0, "Toller Tipp! Der blaue Knopf gibt dir mehr Zeit zum sicheren Aussteigen.", 2),
            TaskBuilder.tf(id, 24, "Eine neue Bus- oder Bahnstrecke vorher einmal gemeinsam mit jemandem zu üben gibt enorm viel Sicherheit.", "Üben macht selbstständig!", true, "Absolut! Beim zweiten Mal kennst du den Weg schon viel besser.", 1)
        )
        return LearningUnit(
            id = id, number = 27, domainId = "mobilitaet",
            title = "Bus & Bahn nutzen",
            subtitle = "Fahrplan, Richtung, Ticket und entspanntes Umsteigen",
            easyExplanation = listOf(
                "Mit Bus und Bahn kommst du selbstständig zu Arbeit, Freunden, Arzt und Freizeit.",
                "Prüfe vor dem Einsteigen immer zwei Dinge: die richtige Liniennummer UND die richtige Richtung (Endhaltestelle).",
                "Halte dein gültiges Ticket bereit, lass erst alle aussteigen und halte dich während der Fahrt gut fest.",
                "Drücke rechtzeitig den Stopp-Knopf und bleibe ruhig, falls du mal eine Haltestelle verpasst — einfach an der nächsten aussteigen."
            ),
            ultraSimpleSummary = listOf(
                "Ticket oder Ausweis einpacken.",
                "Nummer UND Richtung prüfen.",
                "Erst aussteigen lassen, dann einsteigen.",
                "Rechtzeitig Stopp drücken."
            ),
            keyRules = listOf(
                "Am Bahnsteig immer hinter der weißen Linie warten.",
                "Am Wochenende gelten oft andere Fahrzeiten.",
                "Beim Aussteigen kurz prüfen: Habe ich Tasche & Handy?"
            ),
            everydaySituation = "Du möchtest selbstständig mit dem Bus in die Stadt oder zur Arbeit fahren.",
            mission = EverydayMission(
                title = "Mein Fahrplan-Check",
                scenario = "Prüfe heute eine Bus- oder Bahnverbindung, die du oft nutzt.",
                steps = listOf(
                    "Finde heraus, welche Liniennummer und Endhaltestelle dein Bus hat.",
                    "Prüfe, wo dein gültiges Ticket oder Ausweis liegt.",
                    "Merke dir den Namen der Haltestelle direkt VOR deinem Ziel."
                )
            ),
            diagramType = VisualDiagramType.BUS_AND_SHOPPING,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit28Orientierung(): LearningUnit {
        val id = "u28_orientierung"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Was hilft dir besonders gut, dir einen neuen Weg zu merken?", "Auffällige Punkte am Wegesrand.", listOf("Markante Orientierungspunkte wie eine Bäckerei, Kirche, Park oder bunte Häuser", "Nur auf die eigenen Schuhe schauen", "Nichts anschauen"), 0, "Genau! Markante Gebäude sind viel leichter zu merken als lange Straßennamen.", 1, "Orientierung"),
            TaskBuilder.mc(id, 2, "Was steht auf den weißen oder blauen Schildern an jeder Straßenecke?", "Hilft bei der Orientierung.", listOf("Der Straßenname (und oft die Hausnummern in diese Richtung)", "Die Uhrzeit", "Der Preis für Brot"), 0, "Richtig! Straßenschilder zeigen dir sofort, wo du bist.", 1),
            TaskBuilder.tf(id, 3, "Wenn du dich mal verlaufen hast, bleibst du kurz ruhig stehen, atmest durch und orientierst dich neu.", "Ruhe hilft sofort.", true, "Genau! Einfach planlos weiterlaufen macht es schwieriger — kurz anhalten hilft.", 1),
            TaskBuilder.scenario(id, 4, "Du findest eine neue Arztpraxis nicht. Wen kannst du unterwegs sicher nach dem Weg fragen?", "Sichere Anlaufstellen.", listOf("Mitarbeiter in einer Bäckerei, Apotheke oder einem Geschäft freundlich fragen", "In ein fremdes Auto steigen", "Allein im Dunkeln in eine Seitenstraße gehen"), 0, "Sehr sicher und schlau! Menschen in Geschäften kennen die Nachbarschaft sehr gut.", 1),
            TaskBuilder.mc(id, 5, "Welche App-Funktion auf dem Smartphone hilft dir mit Sprachansagen zu Fuß zum Ziel?", "Karten-Navigation für Fußgänger.", listOf("Eine Karten-App im Fußgänger-Modus (mit dem laufenden Männchen)", "Der Taschenrechner", "Die Galerie"), 0, "Super! Achte darauf, wirklich den Fußgänger-Modus (nicht Auto) zu wählen.", 1),
            TaskBuilder.tf(id, 6, "Bei einem wichtigen neuen Weg lohnt es sich, die Adresse schon zu Hause aufzuschreiben oder im Handy zu speichern.", "Gute Vorbereitung gibt Ruhe.", true, "Genau! Dann kannst du die Adresse notfalls einfach jemandem zeigen.", 1),
            TaskBuilder.mc(id, 7, "Was bedeutet 'geradeaus', 'links' und 'rechts'?", "Die drei Grundrichtungen.", listOf("Vorwärts weitergehen, zur linken Hand abbiegen, zur rechten Hand abbiegen", "Stehen bleiben", "Zurücklaufen"), 0, "Richtig! Wenn dir links/rechts schwerfällt, hilft eine kleine Merkhilfe (z. B. Uhr am linken Handgelenk).", 1),
            TaskBuilder.seq(id, 8, "Wenn du dich verlaufen hast — deine 3 ruhigen Schritte:", "Stoppen, orientieren, Hilfe holen.", listOf("Kurz stehen bleiben und ruhig durchatmen", "Straßenschild oder Karten-App prüfen (oder zurück zum letzten bekannten Punkt gehen)", "In einem offenen Laden fragen oder eine Vertrauensperson anrufen"), "Stark! Mit diesem Plan bist du draußen immer sicher.", 2),
            TaskBuilder.mc(id, 9, "Welche Nummer hilft dir, das richtige Haus in einer langen Straße zu finden?", "Steht neben jeder Haustür.", listOf("Die Hausnummer neben der Tür", "Das Autokennzeichen", "Die Anzahl der Fenster"), 0, "Genau! Oft sind gerade Zahlen (2, 4, 6) auf der einen Straßenseite und ungerade (1, 3, 5) auf der anderen.", 2),
            TaskBuilder.scenario(id, 10, "Du gehst abends im Dunkeln nach Hause. Welchen Weg wählst du?", "Sicherheit geht vor Abkürzung!", listOf("Den hell beleuchteten Hauptweg mit anderen Menschen", "Die dunkle Abkürzung durch einen leeren Park", "Quer über Gleise"), 0, "Sehr sicher entschieden! Helle, belebte Wege sind immer besser.", 2),
            TaskBuilder.mc(id, 11, "Warum sollte dein Handy-Akku vor einem längeren Ausflug gut geladen sein?", "Sicherheit unterwegs.", listOf("Damit du bei Bedarf navigieren oder jemanden anrufen kannst", "Damit das Handy schwerer ist", "Das ist egal"), 0, "Genau! Vor dem Losgehen kurz den Akkustand prüfen.", 1),
            TaskBuilder.tf(id, 12, "Auf dem Rückweg sehen dieselben Straßen manchmal anders aus — weil alles, was vorher rechts war, jetzt links liegt.", "Ein wichtiger Aha-Moment!", true, "Genau! Deshalb drehe dich beim ersten Üben ab und zu kurz um und schaue, wie der Rückweg aussieht.", 2),
            TaskBuilder.mc(id, 13, "Was machst du mit deiner eigenen Heimat-Adresse, wenn du unterwegs bist?", "Immer sicher abrufbar.", listOf("Du weißt sie auswendig oder hast sie sicher auf einer Karte / im Handy gespeichert", "Du verrätst sie jedem Fremden im Internet", "Du vergisst sie"), 0, "Super! So findest du immer wieder sicher nach Hause.", 1),
            TaskBuilder.scenario(id, 14, "Jemand erklärt dir den Weg mit zehn komplizierten Straßen auf einmal. Was sagst du freundlich?", "Nur die ersten zwei Schritte reichen!", listOf("'Danke! Welches ist der erste wichtige Punkt, bis wohin ich erst einmal gehen soll?'", "Einfach nicken und losirren", "Gar nichts sagen"), 0, "Genial! Du fragst dich einfach Stück für Stück weiter.", 2),
            TaskBuilder.mc(id, 15, "Was zeigt dir eine Wegweiser-Tafel in der Stadt oder im Bahnhof?", "Pfeile und Namen.", listOf("In welche Richtung wichtige Orte liegen (z. B. Zentrum, Bahnhof, Ausgang)", "Das Fernsehprogramm", "Die Hausordnung"), 0, "Genau! Pfeile zeigen dir direkt die richtige Richtung.", 1),
            TaskBuilder.tf(id, 16, "Einen neuen Weg (z. B. zur neuen Arbeit) einmal am Wochenende in Ruhe zu üben nimmt am ersten Tag viel Aufregung.", "Generalprobe macht sicher!", true, "Absolut! Dann weißt du genau, wie lange der Weg dauert.", 1),
            TaskBuilder.mc(id, 17, "Was bedeutet 'gegenüber' bei einer Wegbeschreibung?", "Auf der anderen Straßenseite.", listOf("Direkt auf der anderen Seite der Straße", "Zwei Kilometer weiter", "Hinter dem Haus"), 0, "Genau! 'Gegenüber von der Apotheke' heißt auf der anderen Straßenseite.", 1),
            TaskBuilder.mc(id, 18, "Was bedeutet 'an der nächsten Kreuzung rechts'?", "Wo zwei Straßen sich treffen.", listOf("Dort, wo eine andere Straße kreuzt, nach rechts abbiegen", "Sofort umdrehen", "Immer geradeaus"), 0, "Richtig!", 1),
            TaskBuilder.scenario(id, 19, "Du sollst jemanden am großen Hauptbahnhof treffen. Welcher Treffpunkt ist am besten?", "Eindeutig und leicht zu finden.", listOf("Ein klarer Ort wie 'Vor der Bäckerei am Haupteingang'", "'Irgendwo im Bahnhof'", "'In irgendeinem Zug'"), 0, "Super vereinbart! So findet ihr euch sofort.", 2),
            TaskBuilder.mc(id, 20, "Welche kleine Merkhilfe hilft, wenn du Fotos von einem neuen Weg machen möchtest?", "Visuelle Weg-Karte.", listOf("Fotos von wichtigen Abzweigungen und der Ziel-Haustür machen", "Fotos vom Himmel machen", "Fotos von fremden Menschen machen"), 0, "Sehr kreative und praktische Hilfe!", 2),
            TaskBuilder.tf(id, 21, "In Einkaufszentren und großen Krankenhäusern helfen farbige Linien am Boden oder an der Wand bei der Orientierung.", "Farben leiten dich sicher ans Ziel.", true, "Genau! Einfach der richtigen Farbe folgen.", 1),
            TaskBuilder.mc(id, 22, "Was machst du, wenn du unterwegs bemerkst, dass du dich nicht wohlfühlst?", "Früh Hilfe holen.", listOf("Dich kurz hinsetzen, Wasser trinken und bei Bedarf eine Vertrauensperson anrufen", "Weiterhetzen", "Nichts tun"), 0, "Sehr achtsam!", 1),
            TaskBuilder.mc(id, 23, "Woran erkennst du auf einer Hausnummern-Seite, in welche Richtung die Zahlen größer werden?", "Zwei Häuser vergleichen.", listOf("Zwei Hausnummern nebeneinander ansehen (z. B. 12 -> 14 wird größer)", "Raten", "Immer links gehen"), 0, "Toller Trick! Wenn du Nummer 20 suchst und bei 12 -> 14 bist, gehst du genau richtig.", 2),
            TaskBuilder.tf(id, 24, "Mit jedem selbstständig gegangenen Weg wächst deine Sicherheit draußen.", "Übung stärkt dich!", true, "Ganz genau!", 1)
        )
        return LearningUnit(
            id = id, number = 28, domainId = "mobilitaet",
            title = "Wege merken & nach dem Weg fragen",
            subtitle = "Sicher orientieren und entspannt ankommen",
            easyExplanation = listOf(
                "Neue Wege werden viel leichter, wenn du dir auffällige Punkte merkst — wie eine Bäckerei, einen Park oder eine Apotheke.",
                "Straßenschilder, Hausnummern und Wegweiser zeigen dir überall, wo du bist.",
                "Wenn du dich einmal unsicher fühlst: Bleib kurz stehen, atme durch und frage in einem offenen Geschäft freundlich nach.",
                "Speichere wichtige Adressen vorher im Handy oder auf einem Zettel."
            ),
            ultraSimpleSummary = listOf(
                "Auffällige Gebäude merken.",
                "Adresse vorher aufschreiben.",
                "Bei Unsicherheit: Kurz anhalten.",
                "In Geschäften freundlich fragen."
            ),
            keyRules = listOf(
                "Im Dunkeln immer helle Hauptwege wählen.",
                "Handy vor längeren Wegen aufladen.",
                "Bei Wegbeschreibungen nur nach den nächsten 1–2 Schritten fragen."
            ),
            everydaySituation = "Du möchtest einen neuen Ort besuchen — zum Beispiel eine neue Praxis, ein Café oder einen Verein.",
            mission = EverydayMission(
                title = "Meine 3 Weg-Markierungen",
                scenario = "Merke dir auf deinem nächsten Weg draußen drei klare Orientierungspunkte.",
                steps = listOf(
                    "Suche dir 3 auffällige Orte auf deinem Weg (z. B. Laden, Park, Haltestelle).",
                    "Prüfe, ob deine eigene Adresse im Handy oder Geldbeutel steht.",
                    "Teste einmal den Fußgänger-Modus in deiner Karten-App für einen bekannten Weg."
                )
            ),
            diagramType = VisualDiagramType.TRAFFIC_CROSSING,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit29Supermarkt(): LearningUnit {
        val id = "u29_supermarkt"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Was nimmst du am besten schon von zu Hause mit zum Einkaufen?", "Praktisch und umweltfreundlich.", listOf("Einkaufsliste, Stofftasche/Rucksack, Geld und evtl. 1-Euro-Chip für den Wagen", "Einen großen Koffer", "Nichts"), 0, "Perfekt vorbereitet! Eine eigene Tasche spart Geld und Plastik.", 1, "Einkaufen"),
            TaskBuilder.mc(id, 2, "Wo findest du den genauen Preis eines Produkts im Supermarkt?", "Direkt unter oder über der Ware.", listOf("Auf dem kleinen Preisschild am Regal unter dem Produkt", "An der Decke", "Auf dem Fußboden"), 0, "Genau! Achte darauf, dass der Produktname auf dem Schild zu deinem Artikel passt.", 1),
            TaskBuilder.tf(id, 3, "Tiefkühl-Sachen (wie Eis oder Tiefkühlgemüse) holt man erst ganz zum Schluss, damit sie nicht auftauen.", "Clevere Reihenfolge im Laden.", true, "Genau! Und eine Kühltasche hält sie auf dem Heimweg kalt.", 1),
            TaskBuilder.seq(id, 4, "Bringe den Einkauf im Supermarkt in eine gute Reihenfolge:", "Tasche, sammeln, Kasse, einpacken.", listOf("Einkaufskorb oder Wagen nehmen und Liste anschauen", "Produkte nach der Liste einsammeln und abhaken", "An der Kasse bezahlen und ruhig einpacken"), "Super! So wird Einkaufen ganz entspannt.", 2),
            TaskBuilder.scenario(id, 5, "Du legst deine Einkäufe auf das Kassenband. Wofür ist der kleine Balken ('Warentrenner')?", "Trennt deinen Einkauf vom nächsten Kunden.", listOf("Du legst ihn hinter deine Sachen, damit der nächste Einkauf getrennt bleibt", "Du nimmst ihn mit nach Hause", "Er ist zum Bezahlen"), 0, "Genau! Hinter deine Einkäufe legen ist eine super Alltagsregel.", 1),
            TaskBuilder.mc(id, 6, "Worauf achtest du beim Kauf von frischem Obst und Gemüse?", "Qualität kurz prüfen.", listOf("Ob es frisch aussieht und keine faulen Stellen hat", "Nur ob es groß ist", "Man schaut gar nicht hin"), 0, "Richtig! Und vorsichtig anfassen, damit nichts zerdrückt wird.", 1),
            TaskBuilder.tf(id, 7, "Schwere Sachen (Milch, Getränke, Dosen) packt man unten in die Tasche — weiche Sachen (Brot, Obst, Eier) oben drauf.", "Nichts wird zerdrückt!", true, "Genau! So kommen Tomaten und Brötchen heil zu Hause an.", 1),
            TaskBuilder.mc(id, 8, "Was machst du mit leeren Pfandflaschen, wenn du in den Supermarkt kommst?", "Zuerst abgeben!", listOf("Am Pfandautomaten abgeben, Pfandbon ausdrucken und an der Kasse einlösen", "Im Regal stehen lassen", "In den Papierkorb werfen"), 0, "Super! Der Pfandbon wird direkt von deinem Einkauf abgezogen.", 1),
            TaskBuilder.scenario(id, 9, "Im Supermarkt ist es sehr voll und laut. Wann ist es oft ruhiger zum Einkaufen?", "Kluge Zeiten wählen.", listOf("Vormittags unter der Woche statt Samstagmittag oder kurz vor Ladenschluss", "Genau Samstag um 12 Uhr", "Kurz vor Weihnachten"), 0, "Sehr guter Tipp! Vormittags ist es in vielen Läden angenehm ruhig.", 2),
            TaskBuilder.mc(id, 10, "Woran erkennst du, welche Kasse geöffnet ist?", "Licht über der Kasse.", listOf("Über der offenen Kasse leuchtet die Kassennummer grün oder hell", "Die Kasse ist abgesperrt", "Dort sitzt niemand"), 0, "Genau! Und freie Kassen sind nicht mit einer Kette gesperrt.", 1),
            TaskBuilder.tf(id, 11, "Du darfst im Supermarkt Lebensmittel erst öffnen und essen, nachdem du sie an der Kasse bezahlt hast.", "Erst bezahlen, dann genießen.", true, "Richtig! Alles im Laden gehört bis zur Kasse noch dem Geschäft.", 1),
            TaskBuilder.mc(id, 12, "Wo findest du das Haltbarkeitsdatum auf Joghurt, Milch oder Brot?", "Auf Deckel, Rand oder Verschluss-Clip.", listOf("Auf dem Deckel, der Seite oder dem kleinen Clip der Tüte", "Auf dem Kassenband", "An der Eingangstür"), 0, "Genau! Ein kurzer Blick stellt sicher, dass alles lange genug frisch bleibt.", 1),
            TaskBuilder.scenario(id, 13, "Du stehst an einer Selbstbedienungs-Kasse (SB-Kasse) und möchtest lieber bei einer Person bezahlen. Was tust du?", "Du hast die Wahl!", listOf("Einfach an eine normale Kasse mit Mitarbeiter gehen", "Trotzdem die komplizierte Kasse nutzen müssen", "Alles stehen lassen"), 0, "Genau! Wähle immer die Kasse, an der du dich am wohlsten fühlst.", 1),
            TaskBuilder.mc(id, 14, "Was bedeutet der kleine Preis 'pro kg' oder 'pro 100 g' auf dem Preisschild?", "Grundpreis zum Vergleichen.", listOf("Damit kannst du vergleichen, welche Packung wirklich günstiger ist", "Das ist das Gewicht des Regals", "Das musst du extra zahlen"), 0, "Clever gewusst! So merkst du sofort echte Schnäppchen.", 3),
            TaskBuilder.tf(id, 15, "Nach dem Bezahlen kannst du deine Sachen auch erst in den Wagen legen und in Ruhe am Packtisch in deine Tasche räumen.", "Kein Stress an der Kasse!", true, "Toller Trick! Am Packtisch hinter der Kasse hast du alle Zeit der Welt.", 1),
            TaskBuilder.mc(id, 16, "Was machst du mit dem Einkaufswagen nach dem Einkaufen?", "Zurückbringen und Chip mitnehmen.", listOf("Den Wagen zurück zur Sammelstelle schieben, anketten und deinen Euro/Chip rausziehen", "Mitten auf dem Parkplatz stehen lassen", "Mit nach Hause nehmen"), 0, "Genau! Und deinen Euro nicht vergessen.", 1),
            TaskBuilder.scenario(id, 17, "Ein Joghurtbecher fällt dir aus Versehen aus der Hand und geht kaputt. Was machst du?", "Ehrlich Bescheid sagen.", listOf("Einem Mitarbeiter kurz Bescheid sagen, damit es weggemacht wird und niemand ausrutscht", "Schnell weglaufen", "Darüber steigen"), 0, "Sehr verantwortungsbewusst! Missgeschicke passieren — Mitarbeiter sind dafür dankbar.", 2),
            TaskBuilder.mc(id, 18, "Was prüfst du beim Kauf von Eiern kurz im Karton?", "Einmal kurz aufklappen.", listOf("Ob alle Eier ganz sind und keines zerbrochen ist", "Welche Farbe die Hühner hatten", "Gar nichts"), 0, "Prima Gewohnheit! Ein kurzer Blick schützt vor klebrigen Taschen.", 1),
            TaskBuilder.tf(id, 19, "Wenn du eine Allergie oder Unverträglichkeit hast, sind Allergene auf der Zutatenliste meistens FETT gedruckt.", "Wichtige Barrierefreiheits-Hilfe auf Verpackungen.", true, "Genau! Zum Beispiel **Milch**, **Weizen** oder **Nüsse** sind hervorgehoben.", 2),
            TaskBuilder.mc(id, 20, "Wo gehören gekühlte Einkäufe hin, sobald du wieder zu Hause bist?", "Sofort versorgen!", listOf("Zuerst in den Kühlschrank und das Gefrierfach einräumen", "Erst abends auspacken", "Auf dem Balkon stehen lassen"), 0, "Richtig! Kühl-Sachen immer zuerst wegräumen.", 1),
            TaskBuilder.scenario(id, 21, "Du findest ein Produkt von deiner Liste nicht. Was tust du?", "Mitarbeiter fragen hilft sofort.", listOf("Einen Mitarbeiter fragen: 'Entschuldigung, wo finde ich bitte den Reis?'", "Eine Stunde suchen", "Das Produkt nie wieder kaufen"), 0, "Super! Das spart viel Zeit und Kraft.", 1),
            TaskBuilder.mc(id, 22, "Warum ist ein Rucksack beim Einkaufen zu Fuß oft besser als eine Plastiktüte?", "Schonend für Rücken und Hände.", listOf("Das Gewicht verteilt sich bequem auf beide Schultern und die Hände bleiben frei", "Er reißt schneller", "Man darf keinen Rucksack mitnehmen"), 0, "Genau! Rucksack oder Roll-Trolley schonen deine Arme.", 1),
            TaskBuilder.mc(id, 23, "Was steht an der Waage in der Obst-Abteilung?", "Manchmal selbst wiegen, manchmal an der Kasse.", listOf("Ob du das Obst selbst wiegen musst oder ob an der Kasse gewogen wird", "Dein eigenes Körpergewicht", "Die Uhrzeit"), 0, "Richtig! Wenn es Nummern an den Schildern gibt, wiegst du kurz selbst — sonst macht es die Kasse.", 2),
            TaskBuilder.tf(id, 24, "Regelmäßig eine kleine Menge einzukaufen ist oft leichter zu tragen als ein riesiger Großeinkauf.", "Kleine Einkäufe sind stressfrei.", true, "Absolut! Lieber zweimal entspannt als einmal viel zu schwer.", 1)
        )
        return LearningUnit(
            id = id, number = 29, domainId = "mobilitaet",
            title = "Einkaufen im Supermarkt",
            subtitle = "Von der Liste über Pfand und Kasse bis zum Einräumen",
            easyExplanation = listOf(
                "Einkaufen klappt am entspanntesten mit einer kurzen Einkaufsliste und einer eigenen Tasche oder einem Rucksack.",
                "Am Eingang gibst du zuerst Pfandflaschen ab und nimmst einen Korb oder Wagen.",
                "Schwere Dinge kommen beim Einpacken nach unten, weiche Sachen wie Brot und Obst nach oben.",
                "An der Kasse darfst du dir Zeit lassen — am Packtisch dahinter kannst du ganz in Ruhe einräumen."
            ),
            ultraSimpleSummary = listOf(
                "Liste, Tasche & Geld mitnehmen.",
                "Erst Pfand abgeben.",
                "Schweres unten, Weiches oben.",
                "In Ruhe bezahlen & einpacken."
            ),
            keyRules = listOf(
                "Warentrenner hinter die eigenen Sachen legen.",
                "Tiefkühl-Sachen erst am Schluss holen.",
                "Zuhause Kühlsachen zuerst wegräumen."
            ),
            everydaySituation = "Du gehst selbstständig in den Supermarkt, um deine Lebensmittel für die nächsten Tage zu besorgen.",
            mission = EverydayMission(
                title = "Mein entspannter Einkauf",
                scenario = "Nutze beim nächsten Supermarkt-Besuch diese drei Profi-Schritte.",
                steps = listOf(
                    "Nimm eine kleine Liste und eine eigene Tasche oder einen Rucksack mit.",
                    "Lege an der Kasse den Warentrenner hinter deine Einkäufe.",
                    "Packe schwere Dinge nach unten und empfindliche Sachen nach oben."
                )
            ),
            diagramType = VisualDiagramType.BUS_AND_SHOPPING,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit30RestaurantCafe(): LearningUnit {
        val id = "u30_restaurant_cafe"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Wie bestellst du freundlich beim Bäcker?", "Klar und höflich.", listOf("'Guten Tag, ich hätte gerne zwei Brötchen, bitte.'", "'Gib mir Brot!'", "Nur mit dem Finger zeigen ohne ein Wort"), 0, "Super! Freundlich grüßen und 'bitte' sagen klappt beim Bäcker immer.", 1, "Bestellen"),
            TaskBuilder.mc(id, 2, "Was machst du im Café oder Restaurant zuerst, bevor du bestellst?", "In Ruhe auswählen.", listOf("Die Speisekarte oder Tafel ansehen und auf die Preise schauen", "Sofort rufen ohne zu schauen", "In die Küche gehen"), 0, "Genau! So weißt du, was dir schmeckt und wie viel es kostet.", 1),
            TaskBuilder.tf(id, 3, "Wenn du eine Speisekarte schwer lesen kannst, darfst du die Bedienung freundlich fragen, was es gibt oder was sie empfiehlt.", "Das Personal hilft dir gerne!", true, "Absolut! Nachfragen ist im Restaurant völlig normal.", 1),
            TaskBuilder.seq(id, 4, "Bringe einen Besuch im Café in die richtige Reihenfolge:", "Platz nehmen, bestellen, genießen, zahlen.", listOf("Einen freien Platz suchen und die Karte anschauen", "Freundlich bestellen ('Ich hätte gerne einen Kakao, bitte')", "In Ruhe genießen und am Ende um die Rechnung bitten"), "Wunderbar! Du kennst den ganzen Ablauf sicher.", 2),
            TaskBuilder.mc(id, 5, "Was sagst du am Ende im Restaurant, wenn du bezahlen möchtest?", "Kurz Bescheid geben.", listOf("'Entschuldigung, wir möchten gerne zahlen, bitte.'", "Einfach aufstehen und gehen", "Laut auf den Tisch klopfen"), 0, "Sehr höflich und klar!", 1),
            TaskBuilder.scenario(id, 6, "Du sitzt mit einer Freundin im Café. Die Bedienung fragt: 'Zusammen oder getrennt?' Was bedeutet 'getrennt'?", "Jeder zahlt sein eigenes.", listOf("Jede Person bezahlt nur das, was sie selbst bestellt hat", "Ihr müsst an verschiedenen Tischen sitzen", "Niemand zahlt"), 0, "Genau! 'Getrennt bitte' heißt jeder zahlt für sich.", 2),
            TaskBuilder.mc(id, 7, "Was bedeutet 'zum Hieressen' oder 'zum Mitnehmen' beim Bäcker oder Imbiss?", "Wo du essen möchtest.", listOf("Ob du es im Laden isst oder eingepackt mitnimmst", "Ob es warm oder kalt ist", "Ob du bar zahlst"), 0, "Richtig! Beim Mitnehmen bekommst du meistens eine Tüte.", 1),
            TaskBuilder.tf(id, 8, "Trinkgeld ist ein freiwilliges Dankeschön bei gutem Service — du bist aber niemals verpflichtet, viel zu geben.", "Freiwillig und nach eigenem Budget.", true, "Genau! Bei einem Kaffee für 3,70 € sagen viele zum Beispiel 'Machen Sie 4 Euro' — wenn das Budget passt.", 2),
            TaskBuilder.mc(id, 9, "Du magst keine Zwiebeln auf deinem Gericht. Darfst du das beim Bestellen sagen?", "Wünsche freundlich nennen.", listOf("Ja: 'Bitte ohne Zwiebeln, wenn das geht.'", "Nein, man muss alles essen", "Erst hinterher schimpfen"), 0, "Genau! Kurz vorher Bescheid sagen ist sehr einfach.", 1),
            TaskBuilder.scenario(id, 10, "Die Bedienung bringt dir aus Versehen eine Apfelschorle statt Wasser. Was tust du?", "Freundlich klären.", listOf("'Entschuldigung, ich hatte ein stilles Wasser bestellt.'", "Das Falsche trinken und ärgern", "Wütend aufstehen"), 0, "Super reagiert! Das wird in Sekunden freundlich getauscht.", 2),
            TaskBuilder.mc(id, 11, "Was bedeutet das Schild 'RESERVIERT' auf einem Tisch im Restaurant?", "Schon vergeben.", listOf("Dieser Tisch ist für andere Gäste freigehalten — bitte einen anderen freien Tisch wählen", "Dieser Tisch ist besonders günstig", "Dieser Tisch ist kaputt"), 0, "Gut erkannt! Suche einfach einen freien Tisch ohne Schild.", 1),
            TaskBuilder.tf(id, 12, "Wenn du Allergien hast (z. B. Nüsse oder Laktose), solltest du das vor der Bestellung unbedingt der Bedienung sagen.", "Deine Gesundheit geht vor!", true, "Sehr wichtig! Restaurants haben dafür eine Allergen-Liste.", 1),
            TaskBuilder.mc(id, 13, "Woran erkennst du in einem Selbstbedienungs-Café (z. B. Bäckerei-Café), dass du vorne an der Theke bestellen musst?", "Kein Kellner am Tisch.", listOf("Alle Gäste bestellen und bezahlen vorne an der Theke und nehmen ihr Tablett selbst mit", "Jeder ruft vom Tisch", "Es gibt keine Theke"), 0, "Genau! Nach dem Essen stellst du das Tablett oft wieder in den Rückgabe-Wagen.", 2),
            TaskBuilder.scenario(id, 14, "Du möchtest wissen, ob es im Café eine barrierefreie Toilette gibt. Wie fragst du?", "Klar und selbstverständlich.", listOf("'Entschuldigung, wo sind bitte die Toiletten — gibt es eine barrierefreie Toilette?'", "Nichts fragen", "Sofort wieder gehen"), 0, "Sehr souverän!", 1),
            TaskBuilder.mc(id, 15, "Was bedeutet 'stilles Wasser' im Vergleich zu 'Sprudel'?", "Mit oder ohne Kohlensäure.", listOf("Stilles Wasser hat keine Kohlensäure, Sprudel hat Bläschen", "Stilles Wasser ist heiß", "Beides ist Saft"), 0, "Genau! So bekommst du genau das Wasser, das du magst.", 1),
            TaskBuilder.tf(id, 16, "Vor dem Essen die Hände zu waschen ist im Restaurant genauso sinnvoll wie zu Hause.", "Sauber und angenehm.", true, "Richtig!", 1),
            TaskBuilder.mc(id, 17, "Was machst du, wenn dein Essen zu viel war und noch die Hälfte auf dem Teller liegt?", "Kein Essen verschwenden!", listOf("Freundlich fragen: 'Könnten Sie mir den Rest bitte zum Mitnehmen einpacken?'", "Es heimlich in die Handtasche schütten", "Sich zwingen, bis der Bauch wehtut"), 0, "Super! Einpacken lassen ist heute total üblich und nachhaltig.", 2),
            TaskBuilder.scenario(id, 18, "Du möchtest im Restaurant nur mit Karte zahlen, bist aber unsicher, ob das dort geht. Wann fragst du?", "Am besten vor dem Bestellen!", listOf("Vor dem Bestellen kurz fragen: 'Kann ich hier mit Karte bezahlen?'", "Erst wenn du schon gegessen hast und kein Bargeld dabei hast", "Gar nicht"), 0, "Sehr vorausschauend! Manche kleine Cafés nehmen nur Bargeld.", 2),
            TaskBuilder.mc(id, 19, "Was sagst du, wenn die Bedienung dir dein Essen an den Tisch bringt?", "Freundliche Umgangsformen.", listOf("'Vielen Dank!'", "Nichts", "'Das hat viel zu lange gedauert!'"), 0, "Genau! Ein freundliches 'Danke' macht beiden Freude.", 1),
            TaskBuilder.tf(id, 20, "Wenn du vor dem Besuch im Restaurant unsicher bist, kannst du dir die Speisekarte oft schon vorher online ansehen.", "Tolle Vorbereitung!", true, "Sehr praktisch! Dann kennst du Auswahl und Preise schon ganz entspannt vorab.", 2),
            TaskBuilder.mc(id, 21, "Wie machst du im vollen Café die Bedienung freundlich auf dich aufmerksam?", "Kurz und höflich.", listOf("Kurz Blickkontakt suchen und leicht die Hand heben", "Laut pfeifen oder schnipsen", "Mit dem Löffel ans Glas schlagen"), 0, "Perfekt! Freundliches Handzeichen wirkt immer respektvoll.", 1),
            TaskBuilder.mc(id, 22, "Was bedeutet 'Tagesgericht' auf einer Tafel?", "Besonderes Essen heute.", listOf("Ein Gericht, das es speziell heute frisch gibt (oft etwas günstiger)", "Ein Gericht, das den ganzen Tag dauert", "Nur Nachtisch"), 0, "Genau!", 2),
            TaskBuilder.scenario(id, 23, "Dein Essen kostet 11 Euro und dein Getränk 3 Euro. Du hast 20 Euro dabei. Reicht dein Geld?", "11 + 3 = 14 Euro.", listOf("Ja, zusammen sind es 14 Euro — es bleiben 6 Euro übrig", "Nein, es fehlen 5 Euro", "Es kostet 24 Euro"), 0, "Super gerechnet! Du hast sogar noch 6 Euro übrig.", 2),
            TaskBuilder.tf(id, 24, "Ein gemeinsamer Besuch im Café oder beim Bäcker ist eine schöne Möglichkeit, Selbstständigkeit zu genießen.", "Alltag genießen!", true, "Ganz genau! Lass es dir schmecken.", 1)
        )
        return LearningUnit(
            id = id, number = 30, domainId = "mobilitaet",
            title = "Im Café, Bäcker & Restaurant bestellen",
            subtitle = "Höflich auswählen, bestellen und entspannt bezahlen",
            easyExplanation = listOf(
                "Beim Bäcker, im Café oder Restaurant kannst du selbst bestellen und eine schöne Zeit genießen.",
                "Schau dir in Ruhe die Karte oder Theke an und prüfe kurz die Preise.",
                "Mit einfachen, freundlichen Sätzen klappt alles: 'Ich hätte gerne..., bitte' und 'Ich möchte gerne zahlen, bitte.'",
                "Bei Allergien oder wenn du mit Karte zahlen möchtest, frage einfach kurz vor dem Bestellen nach."
            ),
            ultraSimpleSummary = listOf(
                "Preise vorher kurz ansehen.",
                "Freundlich bestellen mit 'bitte'.",
                "'Getrennt zahlen' = jeder zahlt seines.",
                "Reste darf man einpacken lassen."
            ),
            keyRules = listOf(
                "Tische mit 'Reserviert' freilassen.",
                "Vorher fragen, ob Kartenzahlung möglich ist.",
                "Bei falscher Lieferung einfach freundlich Bescheid sagen."
            ),
            everydaySituation = "Du möchtest dir selbst beim Bäcker ein Frühstück holen oder mit Freunden einen Kakao im Café trinken.",
            mission = EverydayMission(
                title = "Meine nächste Bestellung",
                scenario = "Übe deine Lieblingsbestellung einmal laut und probiere sie beim nächsten Besuch aus.",
                steps = listOf(
                    "Überlege dir dein Lieblingsgetränk oder Brötchen.",
                    "Sprich den Satz einmal klar: 'Hallo, ich hätte gerne ..., bitte.'",
                    "Prüfe vor dem Bezahlen kurz, wie viel Geld du dabei hast."
                )
            ),
            diagramType = VisualDiagramType.BUS_AND_SHOPPING,
            illustrationRes = img,
            tasks = tasks
        )
    }
}
