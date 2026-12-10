package com.example.data.curriculum

import com.example.R
import com.example.model.EverydayMission
import com.example.model.LearningUnit
import com.example.model.VisualDiagramType

object FreizeitNaturCurriculum {
    val units: List<LearningUnit> = listOf(
        unit41HobbysFreizeit(),
        unit42NaturWetterKleidung(),
        unit43BibliothekVereinKultur(),
        unit44SportBewegungFairPlay(),
        unit45AusfluegeReisenPlanen()
    )

    private fun unit41HobbysFreizeit() = LearningUnit(
        id = "u41_hobbys_freizeit",
        number = 41,
        domainId = "freizeit",
        title = "Hobbys & Freizeit gestalten",
        subtitle = "Freie Zeit sinnvoll, entspannt und nach eigenen Interessen nutzen",
        easyExplanation = listOf(
            "Freizeit ist die Zeit, in der du keine Pflichten hast. Du darfst selbst entscheiden, was dir guttut.",
            "Ein Hobby kann ruhig sein — wie Musik hören, Malen oder Puzzeln — oder aktiv — wie Spazieren, Schwimmen oder Kochen.",
            "Gute Freizeit gibt neue Kraft. Ein kurzer Wochenplan hilft, neben Bildschirmzeit auch echte Erlebnisse einzuplanen."
        ),
        ultraSimpleSummary = listOf(
            "Freizeit gehört dir.",
            "Wähle Dinge, die dir Freude machen und Ruhe geben.",
            "Plane auch Pausen vom Bildschirm ein."
        ),
        keyRules = listOf(
            "Eigene Interessen ausprobieren — niemand muss alles sofort perfekt können.",
            "Bildschirmzeit und echte Aktivitäten ausgewogen abwechseln.",
            "Wenn etwas keinen Spaß mehr macht, darf man ein neues Hobby testen."
        ),
        everydaySituation = "Am Samstag hast du den ganzen Nachmittag frei. Statt nur ziellos am Handy zu sitzen, schaust du auf deine Freizeit-Liste und gehst erst spazieren und hörst danach dein Lieblingshörbuch.",
        mission = EverydayMission(
            title = "Meine persönliche Freizeit-Liste",
            scenario = "Erstelle eine kleine Liste mit drei Dingen, die dir echte Freude machen.",
            steps = listOf(
                "Überlege ein ruhiges Hobby für zu Hause (z. B. Musik, Malen, Lesen).",
                "Überlege eine Aktivität draußen oder mit anderen.",
                "Plane einen festen Zeitpunkt in dieser Woche dafür ein."
            )
        ),
        diagramType = VisualDiagramType.DAILY_TIMELINE,
        illustrationRes = R.drawable.img_hero_welcome_1796892595418,
        tasks = listOf(
            TaskBuilder.mc("u41_hobbys_freizeit", 1, "Wofür ist Freizeit besonders wichtig?", "Denke an Erholung und Freude.", listOf("Um neue Kraft zu sammeln und Freude zu erleben", "Um noch mehr Stress zu haben", "Um nie zu schlafen"), 0, "Genau! Freizeit gibt Körper und Kopf neue Energie."),
            TaskBuilder.tf("u41_hobbys_freizeit", 2, "Man darf in der Freizeit selbst mitbestimmen, was einem guttut.", "Freizeit bedeutet Selbstbestimmung.", true, "Richtig! Deine Interessen zählen."),
            TaskBuilder.mc("u41_hobbys_freizeit", 3, "Was ist ein ruhiges Hobby für entspannte Tage?", "Welches braucht wenig Lärm?", listOf("Hörbuch hören oder Zeichnen", "Auf der Autobahn joggen", "Schwere Möbel werfen"), 0, "Super! Ruhige Hobbys helfen beim Abschalten."),
            TaskBuilder.scenario("u41_hobbys_freizeit", 4, "Dir ist am Sonntag langweilig. Was ist ein guter erster Schritt?", "Eine kleine Liste hilft.", listOf("Auf deine Ideen-Liste schauen und eine kleine Sache starten", "Stundenlang wütend werden", "Nichts trinken"), 0, "Sehr gut! Eine vorbereitete Ideen-Liste macht den Start leicht."),
            TaskBuilder.tf("u41_hobbys_freizeit", 5, "Ein neues Hobby muss man schon am ersten Tag perfekt beherrschen.", "Lernen braucht Übung.", false, "Genau — falsch! Ausprobieren und Spaß stehen im Mittelpunkt."),
            TaskBuilder.mc("u41_hobbys_freizeit", 6, "Was hilft, wenn du merkst, dass du zu lange aufs Handy schaust?", "Eine klare Grenze setzen.", listOf("Einen Timer stellen und danach kurz aufstehen", "Das Handy auf volle Lautstärke stellen", "Die Augen zukneifen und weitermachen"), 0, "Prima! Ein Timer hilft freundlich beim Wechseln."),
            TaskBuilder.seq("u41_hobbys_freizeit", 7, "Ordne die Schritte für einen schönen Freizeit-Nachmittag:", "Erst wählen, dann vorbereiten, dann genießen.", listOf("Hobby aussuchen", "Material oder Kleidung bereitlegen", "In Ruhe loslegen und genießen"), "Klasse Reihenfolge!"),
            TaskBuilder.mc("u41_hobbys_freizeit", 8, "Welches Hobby kostet kein oder kaum Geld?", "Überlege, was überall geht.", listOf("Spazieren gehen oder Bücher in der Bibliothek ausleihen", "Jeden Tag ein neues Auto kaufen", "Ein Flugzeug mieten"), 0, "Richtig! Viele tolle Hobbys sind kostenlos."),
            TaskBuilder.tf("u41_hobbys_freizeit", 9, "Musik hören kann helfen, die Stimmung zu verbessern.", "Musik wirkt auf Gefühle.", true, "Stimmt! Musik kann beruhigen oder fröhlich machen."),
            TaskBuilder.scenario("u41_hobbys_freizeit", 10, "Eine Freundin schlägt Kegeln vor, aber es ist dir heute zu laut. Was sagst du?", "Freundlich und ehrlich bleiben.", listOf("Danke fürs Fragen! Heute ist mir das zu laut, wollen wir lieber spazieren?", "Gar nichts sagen und einfach weglaufen", "Sie anschreien"), 0, "Super gelöst! Du achtest auf dich und bleibst freundlich."),
            TaskBuilder.mc("u41_hobbys_freizeit", 11, "Woran merkst du, dass ein Hobby gut zu dir passt?", "Achte auf dein Gefühl danach.", listOf("Du fühlst dich danach zufrieden oder entspannt", "Du bist danach immer traurig", "Du machst es nur wegen Druck von anderen"), 0, "Genau! Ein gutes Hobby tut dir gut."),
            TaskBuilder.tf("u41_hobbys_freizeit", 12, "Auch Pausen und Ausruhen gehören zu einer gesunden Freizeit.", "Nicht jede Minute muss verplant sein.", true, "Richtig! Ausruhen ist sehr wichtig."),
            TaskBuilder.mc("u41_hobbys_freizeit", 13, "Was kann man gemeinsam mit anderen in der Freizeit machen?", "Wähle eine passende Gruppen-Aktivität.", listOf("Gesellschaftsspiele spielen oder gemeinsam kochen", "Alle schauen schweigend die Wand an", "Sich gegenseitig ärgern"), 0, "Toll! Gemeinsame Spiele verbinden Menschen."),
            TaskBuilder.scenario("u41_hobbys_freizeit", 14, "Du möchtest Malen ausprobieren, hast aber noch nie gemalt. Was tust du?", "Klein anfangen.", listOf("Mit Papier und Buntstiften einfach spielerisch starten", "Sofort aufgeben", "Teure Profi-Ausrüstung für 500 Euro kaufen"), 0, "Kluge Entscheidung! Einfach klein starten."),
            TaskBuilder.tf("u41_hobbys_freizeit", 15, "Man darf ein Hobby wechseln, wenn man neue Interessen entdeckt.", "Interessen dürfen wachsen.", true, "Genau! Menschen verändern sich, Hobbys auch."),
            TaskBuilder.mc("u41_hobbys_freizeit", 16, "Wie schützt du dein Budget bei Hobbys?", "Vorher Kosten prüfen.", listOf("Vorher schauen, was ein Kurs oder Material kostet", "Einfach alles bestellen ohne auf den Preis zu schauen", "Geld für Essen dafür ausgeben"), 0, "Sehr umsichtig!"),
            TaskBuilder.seq("u41_hobbys_freizeit", 17, "Ordne die Schritte nach einem kreativen Bastel-Nachmittag:", "Aufräumen gehört zum Abschluss.", listOf("Kunstwerk sicher zum Trocknen legen", "Schere und Farben wegräumen", "Tisch abwischen und Hände waschen"), "Super geordnet!"),
            TaskBuilder.mc("u41_hobbys_freizeit", 18, "Was ist gut nach einem anstrengenden Tag?", "Etwas ohne Leistungsdruck.", listOf("Eine ruhige Beschäftigung ohne Zeitdruck", "Ein schwieriger Wettbewerb bis Mitternacht", "Keine Pause machen"), 0, "Richtig! Ruhe hilft beim Erholen."),
            TaskBuilder.tf("u41_hobbys_freizeit", 19, "Kreative Hobbys wie Fotografieren oder Basteln trainieren die Aufmerksamkeit.", "Man schaut genauer hin.", true, "Stimmt genau!"),
            TaskBuilder.scenario("u41_hobbys_freizeit", 20, "Du möchtest regelmäßig schwimmen gehen. Was hilft dabei dranzubleiben?", "Ein fester Tag im Kalender.", listOf("Einen festen Wochentag im Kalender eintragen", "Nur hoffen, dass man irgendwann Lust hat", "Keine Badesachen packen"), 0, "Sehr gut! Feste Termine machen es leicht."),
            TaskBuilder.mc("u41_hobbys_freizeit", 21, "Warum ist eine Mischung aus drinnen und draußen sinnvoll?", "Frische Luft tut gut.", listOf("Tageslicht und Bewegung stärken Stimmung und Schlaf", "Drinnen ist verboten", "Draußen darf man nie Musik hören"), 0, "Genau! Tageslicht ist super für Körper und Geist."),
            TaskBuilder.tf("u41_hobbys_freizeit", 22, "Freizeit ist auch für Erwachsene wichtig, nicht nur für Kinder.", "Jeder Mensch braucht Ausgleich.", true, "Richtig! Freizeit tut in jedem Alter gut."),
            TaskBuilder.mc("u41_hobbys_freizeit", 23, "Wo findet man inklusive Freizeitangebote vor Ort?", "Orte für alle Menschen.", listOf("Bei Volkshochschule, Vereinen, Stadtteilzentren oder Lebenshilfe", "Nur in geheimen Chatgruppen", "Auf leeren Parkplätzen"), 0, "Super! Vor Ort gibt es viele offene Angebote."),
            TaskBuilder.scenario("u41_hobbys_freizeit", 24, "Dein Puzzle klappt an einer Stelle nicht und du wirst ungeduldig. Was hilft?", "Druck rausnehmen.", listOf("Kurz Pause machen, etwas trinken und später frisch weiterschauen", "Das Puzzle vom Tisch werfen", "Nie wieder etwas spielen"), 0, "Klasse! Eine kurze Pause bringt oft die Lösung.")
        )
    )

    private fun unit42NaturWetterKleidung() = LearningUnit(
        id = "u42_natur_wetter_kleidung",
        number = 42,
        domainId = "freizeit",
        title = "Natur, Wetter & passende Kleidung",
        subtitle = "Bei Sonne, Regen, Kälte und Gewitter sicher draußen unterwegs",
        easyExplanation = listOf(
            "Draußen in der Natur zu sein tut gut. Vor dem Rausgehen lohnt sich ein kurzer Blick auf das Wetter und die Temperatur.",
            "Bei Hitze brauchst du Wasser, Schatten und Sonnenschutz. Bei Regen helfen Regenjacke und feste Schuhe. Im Winter schützen Mütze, Schal und warme Schichten.",
            "Bei starkem Gewitter gehst du sofort in ein festes Gebäude und stellst dich niemals unter einzelne Bäume."
        ),
        ultraSimpleSummary = listOf(
            "Vor dem Rausgehen Wetter prüfen.",
            "Bei Sonne: Wasser und Sonnencreme.",
            "Bei Gewitter: Schnell ins Haus gehen."
        ),
        keyRules = listOf(
            "Zwiebel-Prinzip: Lieber mehrere leichte Schichten anziehen.",
            "Im Sommer immer eine Flasche Wasser mitnehmen.",
            "Bei Blitz und Donner: Nicht unter Bäumen stehen, sondern Schutz im Haus suchen."
        ),
        everydaySituation = "Morgens scheint die Sonne, aber am Nachmittag ist Regen angekündigt. Du schaust kurz in den Wetterbericht und packst eine leichte Regenjacke in deinen Rucksack.",
        mission = EverydayMission(
            title = "Morgendlicher Wetter-Check",
            scenario = "Prüfe heute vor dem Rausgehen Temperatur und Regenrisiko.",
            steps = listOf(
                "Schaue aus dem Fenster und prüfe die Temperatur.",
                "Wähle passende Schuhe und Jacke für das Wetter.",
                "Packe bei Bedarf Wasser, Schirm oder Mütze ein."
            )
        ),
        diagramType = VisualDiagramType.NATURE_WEATHER,
        illustrationRes = R.drawable.img_domain_geld_mobilitaet_1796892597784,
        tasks = listOf(
            TaskBuilder.mc("u42_natur_wetter_kleidung", 1, "Was solltest du tun, bevor du einen langen Spaziergang machst?", "Kurz informieren.", listOf("Das Wetter prüfen und passende Kleidung anziehen", "Immer im Schlafanzug losgehen", "Keine Schuhe anziehen"), 0, "Super! So bist du gut vorbereitet."),
            TaskBuilder.tf("u42_natur_wetter_kleidung", 2, "Bei einem Gewitter darf man sich unter einen hohen einzelnen Baum stellen.", "Blitze schlagen oft in hohe Bäume ein.", false, "Genau — falsch! Unter Bäumen ist es bei Gewitter gefährlich."),
            TaskBuilder.mc("u42_natur_wetter_kleidung", 3, "Was gehört im heißen Sommer unbedingt in den Rucksack?", "Schutz vor Hitze.", listOf("Wasserflasche, Sonnencreme und Kopfbedeckung", "Dicke Winterhandschuhe", "Ein schwerer Heizlüfter"), 0, "Richtig! Trinken und Sonnenschutz sind bei Hitze wichtig."),
            TaskBuilder.scenario("u42_natur_wetter_kleidung", 4, "Es sind 3 Grad draußen und windig. Was ziehst du an?", "Warm einpacken.", listOf("Warme Winterjacke, Mütze, Schal und feste Schuhe", "Kurze Hose und Sandalen", "Nur ein T-Shirt"), 0, "Perfekt! So bleibst du gesund und warm."),
            TaskBuilder.tf("u42_natur_wetter_kleidung", 5, "Mehrere Kleidungsschichten (Zwiebel-Prinzip) sind praktisch, wenn das Wetter wechselt.", "Man kann eine Schicht ausziehen.", true, "Stimmt genau!"),
            TaskBuilder.mc("u42_natur_wetter_kleidung", 6, "Wo bist du bei starkem Gewitter am sichersten?", "Ein geschlossener Raum schützt.", listOf("In einem festen Haus oder Gebäude", "Auf einem offenen Feld", "Im See beim Schwimmen"), 0, "Richtig! Ein festes Gebäude schützt sicher."),
            TaskBuilder.seq("u42_natur_wetter_kleidung", 7, "Ordne die Vorbereitung für eine Wanderung im Park:", "Prüfen, packen, losgehen.", listOf("Wetterbericht anschauen", "Wasser und passende Jacke einpacken", "Auf gut sichtbaren Wegen spazieren"), "Klasse geordnet!"),
            TaskBuilder.mc("u42_natur_wetter_kleidung", 8, "Woran erkennst du im Winter Glatteis auf dem Gehweg?", "Vorsicht bei Frost.", listOf("Der Boden glänzt feucht bei Temperaturen um 0 Grad", "Es sind 30 Grad im Schatten", "Die Bäume blühen"), 0, "Gut beobachtet! Bei Glätte kleine, ruhige Schritte machen."),
            TaskBuilder.tf("u42_natur_wetter_kleidung", 9, "Müll aus der Natur nimmt man wieder mit oder wirft ihn in den Mülleimer.", "Natur schützen.", true, "Richtig! So bleibt die Natur sauber für Mensch und Tier."),
            TaskBuilder.scenario("u42_natur_wetter_kleidung", 10, "Im Wald siehst du unbekannte Beeren oder Pilze. Was tust du?", "Viele Wildpflanzen sind giftig.", listOf("Nur anschauen und nicht essen", "Eine Handvoll probieren", "Sie direkt schlucken"), 0, "Sehr sicher! Unbekannte Beeren und Pilze nie essen."),
            TaskBuilder.mc("u42_natur_wetter_kleidung", 11, "Welche Schuhe passen für einen matschigen Waldweg?", "Fester Halt schützt vor Ausrutschen.", listOf("Feste Schuhe mit gutem Profil", "Glatte Hausschuhe", "Badelatschen"), 0, "Richtig! Feste Schuhe geben sicheren Halt."),
            TaskBuilder.tf("u42_natur_wetter_kleidung", 12, "Nach einem Spaziergang durch hohes Gras sollte man kurz nach Zecken schauen.", "Zecken sitzen gern im Gras.", true, "Stimmt! Ein kurzer Check am Abend ist sehr sinnvoll."),
            TaskBuilder.mc("u42_natur_wetter_kleidung", 13, "Wann ist die Sonne im Sommer am stärksten?", "Mitten am Tag.", listOf("Zwischen 11 und 15 Uhr", "Um Mitternacht", "Um 4 Uhr morgens"), 0, "Genau! Mittags ist Schatten besonders angenehm."),
            TaskBuilder.scenario("u42_natur_wetter_kleidung", 14, "Es wird draußen schneller dunkel als gedacht. Wie bist du besser sichtbar?", "Licht und helle Farben helfen.", listOf("Helle Kleidung oder Reflektoren tragen und beleuchtete Wege nutzen", "Ganz in Schwarz mitten auf der Straße laufen", "Die Augen schließen"), 0, "Sehr klug! Sichtbarkeit schützt im Straßenverkehr."),
            TaskBuilder.tf("u42_natur_wetter_kleidung", 15, "Wildtiere im Park sollte man aus der Ferne ruhig beobachten und nicht bedrängen.", "Tiere brauchen Abstand.", true, "Richtig! Respekt vor Tieren schützt beide Seiten."),
            TaskBuilder.mc("u42_natur_wetter_kleidung", 16, "Was tust du bei plötzlichem starken Regen unterwegs?", "Trocken und sicher bleiben.", listOf("Kapuze oder Schirm nutzen und vorsichtig vor Pfützen gehen", "Mit voller Wucht durch tiefe Pfützen rennen", "Sofort die Jacke ausziehen"), 0, "Gut gelöst!"),
            TaskBuilder.seq("u42_natur_wetter_kleidung", 17, "Ordne die Schritte nach einem nassen Spaziergang:", "Trocken werden und wärmen.", listOf("Nasse Schuhe und Jacke zum Trocknen aufhängen", "Trockene, warme Kleidung anziehen", "Einen warmen Tee oder Wasser trinken"), "Super! So bleibst du gesund."),
            TaskBuilder.mc("u42_natur_wetter_kleidung", 18, "Wofür sind Wegweiser im Park oder Wald da?", "Sie zeigen die Richtung.", listOf("Um den richtigen Weg und die Entfernung zu erkennen", "Zum Klettern", "Sie haben keine Bedeutung"), 0, "Genau! Wegweiser geben Orientierung."),
            TaskBuilder.tf("u42_natur_wetter_kleidung", 19, "Auch wenn es bewölkt ist, kann man im Sommer einen Sonnenbrand bekommen.", "UV-Strahlen gehen durch dünne Wolken.", true, "Richtig! Sonnencreme lohnt sich im Sommer oft."),
            TaskBuilder.scenario("u42_natur_wetter_kleidung", 20, "Du hörst bei einem Spaziergang lauten Donner und siehst Blitze. Was machst du?", "Sofort Schutz suchen.", listOf("Den schnellsten Weg in ein festes Gebäude oder Café suchen", "Auf einen hohen Hügel klettern", "Einen Metall-Regenschirm hochhalten"), 0, "Genau richtig gehandelt!"),
            TaskBuilder.mc("u42_natur_wetter_kleidung", 21, "Warum sollte man bei Hitze regelmäßig trinken, auch bevor man starken Durst hat?", "Der Körper verliert Wasser.", listOf("Um fit zu bleiben und Kopfschmerzen zu vermeiden", "Damit die Flasche leer wird", "Trinken ist nur im Winter nötig"), 0, "Sehr gut gewusst!"),
            TaskBuilder.tf("u42_natur_wetter_kleidung", 22, "Im Winter schützen Handschuhe die Finger vor schmerzhafter Kälte.", "Finger kühlen schnell aus.", true, "Stimmt genau!"),
            TaskBuilder.mc("u42_natur_wetter_kleidung", 23, "Was nimmst du mit, wenn du allein eine längere Runde spazieren gehst?", "Sicherheit unterwegs.", listOf("Aufgeladenes Handy und Info, wann du ungefähr zurück bist", "Gar nichts und niemandem Bescheid sagen", "Einen Fernseher"), 0, "Vorbildlich vorbereitet!"),
            TaskBuilder.scenario("u42_natur_wetter_kleidung", 24, "Ein Hund im Park läuft frei auf dich zu und du bist unsicher. Was tust du?", "Ruhig bleiben.", listOf("Ruhig stehen bleiben, nicht rennen und die Besitzerin kurz ansprechen", "Laut schreien und wild fuchteln", "Dem Hund sofort an der Rute ziehen"), 0, "Sehr sicher und ruhig reagiert!")
        )
    )

    private fun unit43BibliothekVereinKultur() = LearningUnit(
        id = "u43_bibliothek_verein_kultur",
        number = 43,
        domainId = "freizeit",
        title = "Bibliothek, Verein & Kultur",
        subtitle = "Orte der Gemeinschaft nutzen — Bücher ausleihen, Kino, Museum & Verein",
        easyExplanation = listOf(
            "In deiner Stadt gibt es viele öffentliche Orte für alle: Bibliotheken, Museen, Kinos, Sportvereine und Bürgerhäuser.",
            "In einer Bibliothek kannst du Bücher, Hörbücher, Filme und Spiele günstig oder kostenlos ausleihen. Du gibst sie bis zum Rückgabedatum wieder ab.",
            "Mit einem Schwerbehindertenausweis oder Sozialpass bekommst du oft ermäßigten Eintritt — und bei Merkzeichen B darf eine Begleitperson häufig kostenlos mit."
        ),
        ultraSimpleSummary = listOf(
            "Bibliothek, Museum und Verein sind für alle da.",
            "Ausgeliehene Dinge pünktlich zurückgeben.",
            "Frage ruhig nach ermäßigtem Eintritt oder Barrierefreiheit."
        ),
        keyRules = listOf(
            "Rückgabedatum von ausgeliehenen Büchern oder Medien im Kalender notieren.",
            "In Bibliothek und Kino leise sprechen und Handy auf lautlos stellen.",
            "Nach Ermäßigung, Aufzug oder leichter Sprache fragen ist dein gutes Recht."
        ),
        everydaySituation = "Du möchtest ein Hörbuch ausleihen. In der Stadtbibliothek fragst du an der Theke freundlich nach der Hörbuch-Abteilung und trägst das Rückgabedatum direkt in deinen Kalender ein.",
        mission = EverydayMission(
            title = "Kultur- oder Vereinsangebot entdecken",
            scenario = "Informiere dich über einen Ort in deiner Nähe (Bibliothek, Museum, Kino oder Verein).",
            steps = listOf(
                "Suche einen interessanten Ort in deiner Stadt oder Gemeinde aus.",
                "Prüfe Öffnungszeiten, Eintritt und Barrierefreiheit.",
                "Überlege, ob du alleine oder mit einer Begleitperson hingehen möchtest."
            )
        ),
        diagramType = VisualDiagramType.SIGNS_AND_SYMBOLS,
        illustrationRes = R.drawable.img_domain_kommunikation_gesundheit_1796892599464,
        tasks = listOf(
            TaskBuilder.mc("u43_bibliothek_verein_kultur", 1, "Was kannst du in einer öffentlichen Bibliothek ausleihen?", "Es gibt dort nicht nur dicke Bücher.", listOf("Bücher, Hörbücher, Filme, Musik und oft auch Spiele", "Nur Brot und Milch", "Autos"), 0, "Richtig! Bibliotheken haben eine riesige Auswahl."),
            TaskBuilder.tf("u43_bibliothek_verein_kultur", 2, "Ausgeliehene Medien muss man bis zum Rückgabedatum zurückbringen oder verlängern.", "Sonst fallen kleine Gebühren an.", true, "Stimmt genau!"),
            TaskBuilder.mc("u43_bibliothek_verein_kultur", 3, "Wie verhältst du dich im Kino, wenn der Film läuft?", "Andere möchten den Film gut hören.", listOf("Handy auf lautlos stellen und leise sein", "Laut telefonieren", "Mit der Taschenlampe herumleuchten"), 0, "Super! So genießen alle den Film."),
            TaskBuilder.scenario("u43_bibliothek_verein_kultur", 4, "Du findest in der Bibliothek ein gesuchtes Buch nicht. Was machst du?", "Die Mitarbeitenden helfen gern.", listOf("Freundlich an der Information fragen", "Alle Regale ausräumen", "Sofort traurig nach Hause gehen"), 0, "Genau! Fragen ist in der Bibliothek ausdrücklich erwünscht."),
            TaskBuilder.tf("u43_bibliothek_verein_kultur", 5, "Mit einem Schwerbehindertenausweis bekommt man in vielen Museen Ermäßigung.", "Vorher an der Kasse fragen lohnt sich.", true, "Richtig! Oft ist der Eintritt günstiger."),
            TaskBuilder.mc("u43_bibliothek_verein_kultur", 6, "Was bedeutet ein Schild mit einem durchgestrichenen Fotoapparat im Museum?", "Achte auf das Symbol.", listOf("Hier darf man nicht fotografieren", "Hier gibt es kostenlose Kameras", "Hier ist der Ausgang"), 0, "Sehr gut erkannt!"),
            TaskBuilder.seq("u43_bibliothek_verein_kultur", 7, "Ordne die Schritte für einen Kinobesuch:", "Planen, Ticket holen, genießen.", listOf("Film und Uhrzeit aussuchen", "Ticket kaufen und Platz finden", "Handy lautlos stellen und Film ansehen"), "Klasse geordnet!"),
            TaskBuilder.mc("u43_bibliothek_verein_kultur", 8, "Was hilft, um das Rückgabedatum der Bibliothek nicht zu vergessen?", "Eine Erinnerung einrichten.", listOf("Den Zettel aufbewahren und das Datum im Kalender eintragen", "Den Zettel sofort wegwerfen", "Das Buch unter dem Bett verstecken"), 0, "Sehr praktisch!"),
            TaskBuilder.tf("u43_bibliothek_verein_kultur", 9, "Im Museum darf man empfindliche Kunstwerke meist nicht anfassen.", "Hände schützen die Kunst.", true, "Stimmt! Nur an Mitmach-Stationen ist Anfassen erlaubt."),
            TaskBuilder.scenario("u43_bibliothek_verein_kultur", 10, "Du möchtest einen Verein ausprobieren, bist aber unsicher, ob es dir gefällt. Was kannst du tun?", "Viele Vereine bieten Schnupperstunden.", listOf("Nach einer kostenlosen Schnupperstunde fragen", "Sofort einen 5-Jahres-Vertrag unterschreiben", "Gar nicht erst anrufen"), 0, "Kluge Idee! Schnuppern ist unverbindlich."),
            TaskBuilder.mc("u43_bibliothek_verein_kultur", 11, "Wofür steht das Merkzeichen B auf dem Schwerbehindertenausweis oft bei Veranstaltungen?", "B wie Begleitung.", listOf("Eine notwendige Begleitperson kommt oft kostenlos mit", "Man muss doppelt bezahlen", "Man darf nur dienstags kommen"), 0, "Richtig! Das wissen viele gar nicht — sehr hilfreich."),
            TaskBuilder.tf("u43_bibliothek_verein_kultur", 12, "In vielen Museen gibt es Audioguides oder Führungen in Leichter Sprache.", "Barrierefreie Kultur wächst.", true, "Genau! Einfach an der Kasse danach fragen."),
            TaskBuilder.mc("u43_bibliothek_verein_kultur", 13, "Was machst du, wenn du ein ausgeliehenes Buch noch nicht fertig gelesen hast?", "Rechtzeitig handeln.", listOf("Die Leihfrist vor dem Ablauf verlängern lassen", "Das Buch einfach ein Jahr behalten", "Die Seiten herausreißen"), 0, "Prima! Verlängern geht oft online oder am Telefon."),
            TaskBuilder.scenario("u43_bibliothek_verein_kultur", 14, "Im Museum wird es dir plötzlich zu voll und zu laut. Was tust du?", "Auf die eigenen Grenzen achten.", listOf("Eine ruhige Bank suchen oder kurz in den Vorraum gehen", "Mitten im Raum schreien", "Dort bleiben, bis es dir schlecht geht"), 0, "Sehr gut für dich gesorgt!"),
            TaskBuilder.tf("u43_bibliothek_verein_kultur", 15, "Auch Menschen mit Behinderungen haben das gleiche Recht auf Kultur und Freizeit wie alle anderen.", "Das steht in der UN-Behindertenrechtskonvention.", true, "Absolut richtig! Teilhabe ist ein Menschenrecht."),
            TaskBuilder.mc("u43_bibliothek_verein_kultur", 16, "Was brauchst du beim ersten Mal für einen Bibliotheksausweis?", "Die Bibliothek prüft deine Daten.", listOf("Personalausweis (und bei Jugendlichen Unterschrift der Eltern)", "Einen Reisepass für den Mond", "Gar nichts und keinen Namen"), 0, "Genau!"),
            TaskBuilder.seq("u43_bibliothek_verein_kultur", 17, "Ordne das Ausleihen eines Hörbuchs:", "Aussuchen, ausleihen, merken.", listOf("Hörbuch im Regal auswählen", "Mit dem Ausweis an der Theke oder am Automaten ausleihen", "Rückgabedatum notieren"), "Perfekt!"),
            TaskBuilder.mc("u43_bibliothek_verein_kultur", 18, "Welche Vorteile hat ein Verein?", "Gemeinsam etwas erleben.", listOf("Man trifft regelmäßig Menschen mit gleichen Interessen", "Man darf nie mit jemandem reden", "Man muss jeden Tag putzen"), 0, "Stimmt! Vereine fördern Freundschaften."),
            TaskBuilder.tf("u43_bibliothek_verein_kultur", 19, "Wenn du aus Versehen etwas in der Bibliothek beschädigst, sagst du es ehrlich bei der Rückgabe.", "Ehrlichkeit hilft immer weiter.", true, "Richtig! Gemeinsam findet man immer eine faire Lösung."),
            TaskBuilder.scenario("u43_bibliothek_verein_kultur", 20, "Du möchtest wissen, ob ein Konzertsaal einen Aufzug hat. Was machst du vorab?", "Vorher kurz prüfen.", listOf("Auf der Website schauen oder kurz dort anrufen", "Einfach hoffen und nichts prüfen", "Auf das Konzert verzichten ohne zu fragen"), 0, "Super! Ein kurzer Anruf gibt sofort Klarheit."),
            TaskBuilder.mc("u43_bibliothek_verein_kultur", 21, "Was bedeutet ein blaues Rollstuhl-Symbol an einem Eingang?", "Wichtiges Zeichen für Barrierefreiheit.", listOf("Stufenloser bzw. barrierefreier Zugang", "Zutritt verboten", "Nur für Fahrräder"), 0, "Richtig erkannt!"),
            TaskBuilder.tf("u43_bibliothek_verein_kultur", 22, "Im Theater oder Konzert klatscht man am Ende als Zeichen für Anerkennung.", "Applaus zeigt Freude.", true, "Genau!"),
            TaskBuilder.mc("u43_bibliothek_verein_kultur", 23, "Warum lohnt es sich, die Eintrittskarte bis zum Ende aufzubewahren?", "Falls noch einmal kontrolliert wird.", listOf("Man braucht sie manchmal beim Wiedereintritt nach der Pause", "Zum Essen", "Sie muss sofort zerrissen werden"), 0, "Sehr guter Alltagstipp!"),
            TaskBuilder.scenario("u43_bibliothek_verein_kultur", 24, "Bei einer Vereinsgruppe verstehst du eine Spielregel nicht. Was tust du?", "Nachfragen ist ganz normal.", listOf("Freundlich bitten: Kannst du das bitte nochmal langsam erklären?", "So tun als ob und frustriert sein", "Die anderen beschimpfen"), 0, "Klasse! Klar nachfragen macht das Mitmachen leicht.")
        )
    )

    private fun unit44SportBewegungFairPlay() = LearningUnit(
        id = "u44_sport_bewegung_fairplay",
        number = 44,
        domainId = "freizeit",
        title = "Bewegung, Sport & Fair Play",
        subtitle = "Gesund bewegen im eigenen Tempo und respektvoll miteinander spielen",
        easyExplanation = listOf(
            "Bewegung hält Körper und Kopf fit — egal ob Gehen, Schwimmen, Tanzen, Gymnastik oder Rollstuhlsport.",
            "Wichtig ist dein eigenes Tempo. Vor dem Sport kurz aufwärmen, zwischendurch Wasser trinken und bei Schmerzen rechtzeitig eine Pause machen.",
            "Fair Play bedeutet: Alle halten sich an Regeln, niemand wird ausgelacht, und nach dem Spiel bleibt man freundlich — egal wer gewonnen hat."
        ),
        ultraSimpleSummary = listOf(
            "Jede Bewegung zählt — in deinem Tempo.",
            "Trinke Wasser und mache Pausen, wenn es zu viel wird.",
            "Fair Play: freundlich bleiben beim Gewinnen und Verlieren."
        ),
        keyRules = listOf(
            "Auf den eigenen Körper hören: Schmerz ist ein Stopp-Signal.",
            "Niemanden auslachen, wenn ein Versuch nicht klappt.",
            "Gewinnen ist schön — aber respektvolles Miteinander ist wichtiger."
        ),
        everydaySituation = "Beim gemeinsamen Tischtennis verlierst du knapp. Du bist kurz enttäuscht, atmest einmal durch und sagst freundlich: „Gutes Spiel! Wollen wir noch eine Runde spielen?“",
        mission = EverydayMission(
            title = "10 Minuten Wohlfühl-Bewegung",
            scenario = "Wähle eine Bewegungsart, die zu deinem Körper passt, und genieße sie ohne Leistungsdruck.",
            steps = listOf(
                "Bequeme Kleidung und ein Glas Wasser bereitlegen.",
                "10 Minuten spazieren, dehnen, tanzen oder lockere Übungen machen.",
                "Danach spüren, wie sich dein Körper anfühlt, und etwas trinken."
            )
        ),
        diagramType = VisualDiagramType.CALM_BREATHING,
        illustrationRes = R.drawable.img_domain_kommunikation_gesundheit_1796892599464,
        tasks = listOf(
            TaskBuilder.mc("u44_sport_bewegung_fairplay", 1, "Was bedeutet Fair Play beim Sport und bei Spielen?", "Respektvoller Umgang.", listOf("Regeln achten, alle respektieren und niemanden auslachen", "Nur gewinnen zählt, egal wie", "Andere schubsen"), 0, "Genau! Fair Play macht Spiele für alle schön."),
            TaskBuilder.tf("u44_sport_bewegung_fairplay", 2, "Auch ein gemütlicher Spaziergang oder Tanzen zu Musik zählt als gute Bewegung.", "Jede Bewegung hilft.", true, "Stimmt! Sport muss kein Wettkampf sein."),
            TaskBuilder.mc("u44_sport_bewegung_fairplay", 3, "Was machst du, wenn dir beim Sport plötzlich schwindelig wird oder etwas wehtut?", "Auf deinen Körper hören.", listOf("Sofort Pause machen, hinsetzen, trinken und Bescheid sagen", "Noch schneller weitermachen", "Niemandem etwas sagen"), 0, "Sehr sicher! Der Körper gibt wichtige Warnsignale."),
            TaskBuilder.scenario("u44_sport_bewegung_fairplay", 4, "Du verlierst ein Spiel und ärgerst dich. Was ist eine gute Reaktion?", "Gefühle sind okay, Verhalten bleibt fair.", listOf("Kurz durchatmen, gratulieren und beim nächsten Mal neu versuchen", "Das Spielbrett kaputt machen", "Die andere Person beleidigen"), 0, "Stark und reif reagiert!"),
            TaskBuilder.tf("u44_sport_bewegung_fairplay", 5, "Vor dem Sport sollte man sich kurz locker aufwärmen.", "Muskeln mögen einen sanften Start.", true, "Richtig! Aufwärmen schützt vor Verletzungen."),
            TaskBuilder.mc("u44_sport_bewegung_fairplay", 6, "Was gehört in deine Sporttasche?", "Gut ausgerüstet.", listOf("Bequeme Kleidung, passende Schuhe, Handtuch und Wasser", "Ein schwerer Kochtopf", "Nur Süßigkeiten"), 0, "Perfekt gepackt!"),
            TaskBuilder.seq("u44_sport_bewegung_fairplay", 7, "Ordne eine gesunde Bewegungs-Einheit:", "Starten, bewegen, ausklingen.", listOf("Locker aufwärmen", "Im eigenen Tempo bewegen", "Kurz dehnen und Wasser trinken"), "Super Ablauf!"),
            TaskBuilder.mc("u44_sport_bewegung_fairplay", 8, "Jemand in deiner Gruppe braucht etwas länger für eine Übung. Was ist fair?", "Miteinander statt gegeneinander.", listOf("Ermutigen und geduldig warten", "Auslachen und drängeln", "Weglaufen"), 0, "Wunderbar! Geduld stärkt das Team."),
            TaskBuilder.tf("u44_sport_bewegung_fairplay", 9, "Beim Schwimmen darf man nicht vom Beckenrand springen, wenn dort ein Verbotsschild steht.", "Flaches Wasser ist gefährlich.", true, "Richtig! Baderegeln schützen vor Verletzungen."),
            TaskBuilder.scenario("u44_sport_bewegung_fairplay", 10, "Du gewinnst ein Spiel deutlich. Wie verhältst du dich fair?", "Freuen ohne andere klein zu machen.", listOf("Dich freuen und dem anderen für das gemeinsame Spiel danken", "Den Verlierer verspotten", "Angeben und lachen"), 0, "Vorbildliches Fair Play!"),
            TaskBuilder.mc("u44_sport_bewegung_fairplay", 11, "Was hilft nach dem Sport gegen Muskelkater?", "Sanfte Erholung.", listOf("Genug trinken, locker dehnen und ausruhen", "Sofort 3 Stunden schwer heben", "Gar nichts essen"), 0, "Genau!"),
            TaskBuilder.tf("u44_sport_bewegung_fairplay", 12, "Inklusive Sportgruppen passen Übungen so an, dass alle mitmachen können.", "Sport ist für alle Körper da.", true, "Richtig! Jeder kann auf seine Weise aktiv sein."),
            TaskBuilder.mc("u44_sport_bewegung_fairplay", 13, "Welche Baderegel ist beim Schwimmen wichtig?", "Sicherheit im Wasser.", listOf("Nie mit ganz vollem Magen schwimmen und nie allein ins tiefe Wasser", "Andere unter Wasser drücken", "Auf nassem Boden rennen"), 0, "Sehr wichtig für sicheres Schwimmen!"),
            TaskBuilder.scenario("u44_sport_bewegung_fairplay", 14, "Im Sportkurs ist dir eine Übung zu schwer für deine Knie. Was machst du?", "Grenzen zeigen.", listOf("Der Trainerin Bescheid sagen und nach einer sanfteren Variante fragen", "Trotz starker Schmerzen weitermachen", "Ohne Wort verschwinden"), 0, "Genau richtig! Gute Trainer zeigen sofort Alternativen."),
            TaskBuilder.tf("u44_sport_bewegung_fairplay", 15, "Regelmäßige Bewegung hilft oft auch dabei, abends besser zu schlafen.", "Körperliche Aktivität baut Stress ab.", true, "Stimmt!"),
            TaskBuilder.mc("u44_sport_bewegung_fairplay", 16, "Was ist im Schwimmbad verboten, weil man leicht ausrutscht?", "Nasse Fliesen sind glatt.", listOf("Rennen am Beckenrand", "Langsam gehen", "Badeschuhe tragen"), 0, "Richtig! Langsam gehen verhindert Stürze."),
            TaskBuilder.seq("u44_sport_bewegung_fairplay", 17, "Ordne die Schritte nach dem Sport:", "Hygiene und Erholung.", listOf("Verschwitzte Kleidung ausziehen", "Duschen oder frisch waschen", "Saubere Kleidung anziehen und etwas trinken"), "Sehr ordentlich!"),
            TaskBuilder.mc("u44_sport_bewegung_fairplay", 18, "Warum sind Pausen beim Training wichtig?", "Der Körper braucht Erholung.", listOf("Muskeln und Kreislauf tanken neue Kraft", "Pausen sind Zeitverschwendung", "Man darf nur einmal im Jahr pausieren"), 0, "Richtig!"),
            TaskBuilder.tf("u44_sport_bewegung_fairplay", 19, "Schiedsrichter oder Spielleiter verdienen Respekt, auch wenn man anderer Meinung ist.", "Ohne Leitung klappt kein Spiel.", true, "Genau! Ruhig bleiben hilft immer."),
            TaskBuilder.scenario("u44_sport_bewegung_fairplay", 20, "Zwei Spieler streiten, ob der Ball im Aus war. Was ist eine faire Lösung?", "Konflikte schnell lösen.", listOf("Den Punkt einfach noch einmal wiederholen", "Sich eine Stunde anschreien", "Den Ball kaputt stechen"), 0, "Super Lösung! Ein Wiederholungspunkt ist immer fair."),
            TaskBuilder.mc("u44_sport_bewegung_fairplay", 21, "Wie merkst du, dass dein Bewegungstempo gesund ist?", "Der Sprechtest hilft.", listOf("Du kannst dabei noch normal atmen und kurze Sätze sprechen", "Du bekommst kaum noch Luft", "Dir wird schwarz vor Augen"), 0, "Prima Merkregel!"),
            TaskBuilder.tf("u44_sport_bewegung_fairplay", 22, "Bewegung kann auch im Sitzen gemacht werden, z. B. Arm-, Schulter- und Dehnübungen.", "Jeder Körper kann sich bewegen.", true, "Richtig! Sitzgymnastik ist super wirksam."),
            TaskBuilder.mc("u44_sport_bewegung_fairplay", 23, "Welches Getränk ist beim Sport am besten?", "Ohne viel Zucker.", listOf("Stillwasser oder verdünnte Saftschorle", "Sehr süße Limonade oder Energy-Drinks", "Kaffee mit viel Sahne"), 0, "Genau! Wasser löscht den Durst am besten."),
            TaskBuilder.scenario("u44_sport_bewegung_fairplay", 24, "Du hattest heute kaum Energie für langen Sport. Was ist trotzdem ein toller Erfolg?", "Kleine Schritte zählen.", listOf("5 Minuten frische Luft und leichtes Dehnen", "Dich selbst beschimpfen", "Nie wieder bewegen"), 0, "Ganz genau! Jeder kleine Schritt zählt.")
        )
    )

    private fun unit45AusfluegeReisenPlanen() = LearningUnit(
        id = "u45_ausfluege_reisen_planen",
        number = 45,
        domainId = "freizeit",
        title = "Ausflüge & Reisen planen",
        subtitle = "Packliste, Fahrtzeit, Geld, Pausen und Sicherheit unterwegs vorbereiten",
        easyExplanation = listOf(
            "Ein Ausflug oder eine kleine Reise macht am meisten Spaß, wenn man vorher ruhig plant. Eine Packliste hilft, nichts Wichtiges zu vergessen.",
            "Wichtige Dinge gehören immer ins Handgepäck oder nah an den Körper: Ausweis, Fahrkarte, Geld, Handy, Ladekabel und notwendige Medikamente.",
            "Plane immer etwas Pufferzeit beim Umsteigen ein und notiere die Adresse deines Ziels und eine wichtige Telefonnummer auch auf einem Zettel."
        ),
        ultraSimpleSummary = listOf(
            "Mit einer Packliste vergisst du nichts.",
            "Ausweis, Ticket, Geld und Medikamente griffbereit halten.",
            "Immer genug Zeit zum Umsteigen einplanen."
        ),
        keyRules = listOf(
            "Einen Tag vor dem Ausflug in Ruhe packen — nicht erst in letzter Minute.",
            "Wichtige Adressen und Telefonnummern auch auf Papier mitnehmen (falls der Akku leer ist).",
            "Am Bahnhof oder Flughafen auf Gepäck achten und bei Fragen Personal ansprechen."
        ),
        everydaySituation = "Am Samstag machst du einen Tagesausflug in den Zoo. Am Freitagabend packst du mit deiner Checkliste Rucksack, Ticket, Wasser, Ausweis und Regenjacke und stellst deinen Wecker rechtzeitig.",
        mission = EverydayMission(
            title = "Meine Ausflugs-Packliste",
            scenario = "Stelle deine persönliche Checkliste für den nächsten Tagesausflug zusammen.",
            steps = listOf(
                "Prüfe wichtige Dokumente: Ausweis, Fahrkarte, Geld oder Karte.",
                "Prüfe Versorgung: Wasser, kleiner Snack, ggf. Medikamente.",
                "Prüfe Technik & Info: Geladenes Handy + Zieladresse auf Zettel."
            )
        ),
        diagramType = VisualDiagramType.BUS_AND_SHOPPING,
        illustrationRes = R.drawable.img_domain_geld_mobilitaet_1796892597784,
        tasks = listOf(
            TaskBuilder.mc("u45_ausfluege_reisen_planen", 1, "Wann packst du am besten für einen Ausflug?", "Ohne Hektik.", listOf("Schon am Abend vorher in Ruhe mit einer Liste", "Erst 2 Minuten vor der Abfahrt", "Gar nicht"), 0, "Genau! Vorher packen nimmt den Stress raus."),
            TaskBuilder.tf("u45_ausfluege_reisen_planen", 2, "Wichtige Medikamente sollten bei einer Reise immer im Handgepäck griffbereit sein.", "Falls ein Koffer verloren geht oder du sie unterwegs brauchst.", true, "Richtig! Medikamente gehören immer zu dir."),
            TaskBuilder.mc("u45_ausfluege_reisen_planen", 3, "Warum ist es klug, wichtige Telefonnummern auch auf einen Zettel zu schreiben?", "Technik kann ausfallen.", listOf("Falls der Handy-Akku leer wird oder das Handy weg ist", "Weil Zettel leuchten", "Weil Handys verboten sind"), 0, "Super Sicherheits-Tipp!"),
            TaskBuilder.scenario("u45_ausfluege_reisen_planen", 4, "Dein Zug fährt um 10:15 Uhr. Wann solltest du am Bahnhof ankommen?", "Pufferzeit einplanen.", listOf("Etwa 15 bis 20 Minuten vorher, um in Ruhe das Gleis zu finden", "Genau um 10:15 Uhr am Eingang", "Um 10:30 Uhr"), 0, "Sehr gut geplant! Pufferzeit hält entspannt."),
            TaskBuilder.tf("u45_ausfluege_reisen_planen", 5, "Am Bahnhof sollte man sein Gepäck nie unbeaufsichtigt stehen lassen.", "Sicherheit für deine Sachen.", true, "Stimmt genau!"),
            TaskBuilder.mc("u45_ausfluege_reisen_planen", 6, "Was gehört bei einem Tagesausflug unbedingt ins Portemonnaie?", "Wichtige Karten.", listOf("Ausweis, Krankenkassenkarte, Fahrkarte und etwas Geld", "Nur alte Kassenbons", "Der ganze Aktenordner"), 0, "Alles Wichtige dabei!"),
            TaskBuilder.seq("u45_ausfluege_reisen_planen", 7, "Ordne die Schritte der Reise-Vorbereitung:", "Ziel prüfen, packen, losfahren.", listOf("Verbindung und Abfahrtszeit prüfen", "Rucksack mit Packliste packen", "Pünktlich mit Pufferzeit losgehen"), "Perfekte Reihenfolge!"),
            TaskBuilder.mc("u45_ausfluege_reisen_planen", 8, "Was machst du, wenn dein Anschlusszug Verspätung hat oder ausfällt?", "Ruhig Hilfe holen.", listOf("Auf der Anzeigetafel schauen oder am DB-Info-Schalter fragen", "In Panik weglaufen", "In irgendeinen Zug steigen ohne zu schauen"), 0, "Sehr souverän! Am Info-Schalter hilft man gern."),
            TaskBuilder.tf("u45_ausfluege_reisen_planen", 9, "Die Bahn bietet einen Mobilitätsservice für Menschen an, die Hilfe beim Ein- und Aussteigen brauchen.", "Kann vorab angemeldet werden.", true, "Richtig! Ein super Service für stressfreies Reisen."),
            TaskBuilder.scenario("u45_ausfluege_reisen_planen", 10, "Im Hotel merkst du, dass dein Zimmer sehr warm ist und das Fenster klemmt. Was tust du?", "Rezeption ansprechen.", listOf("Freundlich an der Rezeption Bescheid sagen", "Das Fenster mit Gewalt aufbrechen", "Die ganze Nacht nicht schlafen und nichts sagen"), 0, "Genau richtig! Dafür ist die Rezeption da."),
            TaskBuilder.mc("u45_ausfluege_reisen_planen", 11, "Wo bewahrst du Geld und Ausweis unterwegs am sichersten auf?", "Sicher vor Taschendieben.", listOf("In einer geschlossenen Innentasche oder Brusttasche", "Locker in der hinteren Hosentasche", "Ganz oben in einer offenen Tüte"), 0, "Sehr sicher verstaut!"),
            TaskBuilder.tf("u45_ausfluege_reisen_planen", 12, "Auf einem Ausflug darf man Pausen einplanen, wenn viele Eindrücke müde machen.", "Pausen gehören zum Genießen.", true, "Stimmt! Ein ruhiges Café oder eine Bank tun gut."),
            TaskBuilder.mc("u45_ausfluege_reisen_planen", 13, "Woran denkst du, bevor du deine Wohnung für mehrere Tage verlässt?", "Wohnung sichern.", listOf("Fenster schließen, Herd aus, Müll raus und Schlüssel mitnehmen", "Alle Fenster weit offen lassen", "Den Herd anlassen"), 0, "Prima Check vor der Abreise!"),
            TaskBuilder.scenario("u45_ausfluege_reisen_planen", 14, "Du bist mit einer Gruppe unterwegs und verlierst kurz den Anschluss. Was tust du?", "Ruhe bewahren.", listOf("Stehen bleiben, die Begleitperson anrufen oder am vereinbarten Treffpunkt warten", "Einfach weit weg rennen", "Fremde Menschen nach Hause begleiten"), 0, "Genau richtig! Vorher einen Treffpunkt absprechen ist ideal."),
            TaskBuilder.tf("u45_ausfluege_reisen_planen", 15, "Ein kleiner Zettel mit deinem Namen am Koffer hilft, falls Gepäck vertauscht wird.", "Kofferanhänger sind praktisch.", true, "Richtig!"),
            TaskBuilder.mc("u45_ausfluege_reisen_planen", 16, "Was prüfst du bei der Rückfahrt schon vor dem Ausflug?", "Sicher wieder heimkommen.", listOf("Wann der letzte Bus oder Zug zurückfährt", "Gar nichts, es fährt immer was", "Nur die Hinfahrt"), 0, "Sehr vorausschauend!"),
            TaskBuilder.seq("u45_ausfluege_reisen_planen", 17, "Ordne die Ankunft im Hotel oder in der Jugendherberge:", "Anmelden, Zimmer finden, ankommen.", listOf("An der Rezeption anmelden und Schlüssel erhalten", "Zimmer aufschließen und in Ruhe auspacken", "Notausgang und Frühstückszeit kurz merken"), "Klasse geordnet!"),
            TaskBuilder.mc("u45_ausfluege_reisen_planen", 18, "Warum ist eine Powerbank oder ein Ladekabel auf Reisen nützlich?", "Für Handy-Ticket und Erreichbarkeit.", listOf("Damit der Akku für Fahrkarte und Notfälle reicht", "Zum Kochen", "Für das Wetter"), 0, "Genau!"),
            TaskBuilder.tf("u45_ausfluege_reisen_planen", 19, "Vor dem Aussteigen aus dem Zug schaut man kurz auf seinen Platz, ob man nichts vergessen hat.", "Der kurze Rückblick rettet Jacken und Handys.", true, "Stimmt! Ein super Reflex."),
            TaskBuilder.scenario("u45_ausfluege_reisen_planen", 20, "Am Ausflugsziel möchtest du ein Souvenir kaufen, das sehr teuer ist. Was überlegst du?", "Budget im Blick.", listOf("Prüfen, ob genug Geld für Essen und Rückfahrt übrig bleibt", "Alles Geld sofort ausgeben", "Ohne zu bezahlen mitnehmen"), 0, "Sehr verantwortungsvoll!"),
            TaskBuilder.mc("u45_ausfluege_reisen_planen", 21, "Was gehört bei einer Übernachtung in den Kulturbeutel?", "Tägliche Pflege.", listOf("Zahnbürste, Zahnpasta, Seife, Kamm und ggf. Creme", "Ein Teller", "Ein Bügeleisen"), 0, "Alles Wichtige drin!"),
            TaskBuilder.tf("u45_ausfluege_reisen_planen", 22, "Es ist hilfreich, einer Vertrauensperson zu sagen, wohin der Ausflug geht.", "So weiß jemand Bescheid.", true, "Richtig! Das gibt Sicherheit."),
            TaskBuilder.mc("u45_ausfluege_reisen_planen", 23, "Was machst du, wenn du im Zug unsicher bist, an welcher Station du aussteigen musst?", "Nachschauen oder fragen.", listOf("Auf die Anzeige schauen oder die Zugbegleitung freundlich fragen", "Einfach irgendwo aussteigen", "Im Zug übernachten"), 0, "Sehr gut gelöst!"),
            TaskBuilder.scenario("u45_ausfluege_reisen_planen", 24, "Nach dem Ausflug kommst du müde nach Hause. Was ist ein guter Abschluss?", "Ruhig ankommen.", listOf("Wichtige Sachen wie Ausweis und Schlüssel an ihren festen Platz legen und ausruhen", "Alles im Flur verlieren", "Sofort die nächste Reise starten"), 0, "Perfekter Abschluss eines schönen Tages!")
        )
    )
}
