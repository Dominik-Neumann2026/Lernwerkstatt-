package com.example.data.curriculum

import com.example.R
import com.example.model.EverydayMission
import com.example.model.LearningUnit
import com.example.model.VisualDiagramType

object GesundheitCurriculum {
    private val img = R.drawable.img_domain_kommunikation_gesundheit_1796892599464

    val units: List<LearningUnit> = listOf(
        buildUnit31Koerperpflege(),
        buildUnit32Ernaehrung(),
        buildUnit33BewegungSchlaf(),
        buildUnit34Medikamente(),
        buildUnit35StressRuhe()
    )

    private fun buildUnit31Koerperpflege(): LearningUnit {
        val id = "u31_koerperpflege"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Wie oft am Tag solltest du deine Zähne putzen?", "Morgens und abends.", listOf("Mindestens zweimal am Tag (morgens und abends)", "Einmal pro Woche", "Nur sonntags"), 0, "Genau! Morgens und abends jeweils etwa 2 Minuten halten Zähne gesund.", 1, "Hygiene"),
            TaskBuilder.mc(id, 2, "Wann ist Händewaschen mit Seife besonders wichtig?", "Nach draußen, Toilette und vor Essen.", listOf("Nach der Toilette, nach dem Heimkommen und vor dem Essen", "Nur wenn die Hände bunt sind", "Gar nicht"), 0, "Super! Gründliches Händewaschen schützt dich vor Erkältungen und Bauchweh.", 1),
            TaskBuilder.tf(id, 3, "Gutes Händewaschen mit Seife dauert ungefähr 20 bis 30 Sekunden (auch zwischen den Fingern und am Daumen).", "Gründlich schützt am besten.", true, "Genau! Zweimal kurz 'Happy Birthday' im Kopf singen ist genau richtig.", 1),
            TaskBuilder.seq(id, 4, "Bringe das gründliche Händewaschen in die richtige Reihenfolge:", "Nass, Seife, abspülen, trocknen.", listOf("Hände nass machen und gut einseifen (20–30 Sekunden)", "Seife unter klarem Wasser vollständig abspülen", "Hände mit einem sauberen Handtuch abtrocknen"), "Klasse! Saubere Hände schützen jeden Tag.", 1),
            TaskBuilder.mc(id, 5, "Wofür benutzt man nach dem Duschen oder morgens ein Deo (Deodorant)?", "Frisches Gefühl unter den Achseln.", listOf("Um unangenehmen Schweißgeruch zu vermeiden", "Zum Zähneputzen", "Für die Schuhe"), 0, "Richtig! Auf sauberer Haut wirkt Deo am besten.", 1),
            TaskBuilder.scenario(id, 6, "Du hast Sport gemacht und stark geschwitzt. Was tut dir jetzt gut?", "Frisch machen!", listOf("Duschen und frische Kleidung anziehen", "In den verschwitzten Sachen schlafen gehen", "Nur Parfüm drübersprühen"), 0, "Genau! Nach dem Schwitzen fühlt sich eine Dusche richtig gut an.", 1),
            TaskBuilder.mc(id, 7, "Wie oft solltest du deine Zahnbürste (oder den Bürstenkopf) wechseln?", "Wenn die Borsten abgenutzt sind.", listOf("Etwa alle 2 bis 3 Monate — und nach einer starken Erkältung", "Alle 5 Jahre", "Niemals"), 0, "Super gewusst! Frische Borsten putzen viel besser.", 2),
            TaskBuilder.tf(id, 8, "Wenn du niesen oder husten musst, hustest du in deine Armbeuge oder ein Taschentuch — nicht in die offene Hand.", "So schützt du andere vor Ansteckung.", true, "Genau! Und benutzte Papiertaschentücher danach direkt in den Müll werfen.", 1),
            TaskBuilder.mc(id, 9, "Warum schneiden wir unsere Fingernägel regelmäßig?", "Sauber und sicher.", listOf("Damit sich kein Schmutz darunter sammelt und sie nicht einreißen", "Damit die Finger kürzer werden", "Ohne Grund"), 0, "Richtig! Gepflegte Nägel fühlen sich gut an.", 1),
            TaskBuilder.mc(id, 10, "Wie schützt du deine Haut im Sommer bei starker Sonne?", "Sonnenbrand vermeiden.", listOf("Mit Sonnencreme, Schatten und Kopfbedeckung", "Ohne Schutz mittags in die pralle Sonne legen", "Mit kaltem Wasser allein"), 0, "Genau! Sonnencreme schützt deine Haut zuverlässig.", 1),
            TaskBuilder.tf(id, 11, "Jede Person im Haushalt benutzt immer ihre eigene Zahnbürste und ihr eigenes Handtuch.", "Persönliche Hygiene.", true, "Richtig! Zahnbürsten teilt man niemals mit anderen.", 1),
            TaskBuilder.scenario(id, 12, "Deine Lippen oder Hände sind im Winter sehr trocken und rissig. Was hilft?", "Sanfte Pflege.", listOf("Eine milde Handcreme oder Lippenpflege auftragen", "Mit eiskaltem Wasser waschen ohne einzucremen", "Nichts tun"), 0, "Sehr gut! Eincremen schützt die Haut vor Kälte.", 1),
            TaskBuilder.mc(id, 13, "Woran merkst du, dass dein Handtuch im Bad gewechselt werden sollte?", "Regelmäßig frisch.", listOf("Nach etwa einer Woche oder wenn es nicht mehr frisch riecht", "Erst nach einem halben Jahr", "Niemals"), 0, "Genau! Ein frisches Handtuch gehört zur guten Pflege dazu.", 1),
            TaskBuilder.mc(id, 14, "Welche Temperatur sollte das Duschwasser haben?", "Angenehm warm, nicht kochend heiß.", listOf("Angenehm warm — kurz mit der Hand testen, bevor man druntergeht", "So heiß wie möglich", "Eiskalt"), 0, "Genau! Kurz testen schützt vor Verbrühungen.", 1),
            TaskBuilder.tf(id, 15, "Nach dem Duschen trocknest du dich — auch zwischen den Zehen — gut ab.", "Schützt die Haut an den Füßen.", true, "Sehr guter Tipp! Trockene Füße bleiben gesund.", 2),
            TaskBuilder.mc(id, 16, "Was hilft beim Zähneputzen, damit du keinen Bereich vergisst?", "Eine feste Reihenfolge.", listOf("Erst Kauflächen, dann Außenseiten, dann Innenseiten putzen (KAI-Regel)", "Immer nur vorne 10 Sekunden putzen", "Ohne Zahnpasta"), 0, "Prima! Mit einer festen Reihenfolge wird jeder Zahn sauber.", 2),
            TaskBuilder.scenario(id, 17, "Du merkst, dass deine Zahnpasta oder dein Duschgel fast leer ist. Was tust du?", "Rechtzeitig nachkaufen.", listOf("Es direkt auf die Einkaufsliste schreiben", "Warten bis nichts mehr da ist und nicht mehr putzen", "Geschirrspülmittel zum Duschen nehmen"), 0, "Super mitgedacht!", 1),
            TaskBuilder.mc(id, 18, "Wann solltest du regelmäßig zur Kontrolle zum Zahnarzt gehen?", "Vorsorge tut nicht weh und schützt.", listOf("Ein- bis zweimal im Jahr zur Vorsorge", "Erst wenn es sehr stark wehtut", "Niemals"), 0, "Genau! Regelmäßige Kontrolle hält Zähne stark.", 1),
            TaskBuilder.tf(id, 19, "Eine elektrische Zahnbürste mit 2-Minuten-Timer kann das Zähneputzen viel einfacher machen.", "Tolle Unterstützung!", true, "Ja! Viele Menschen mögen elektrische Zahnbürsten sehr.", 1),
            TaskBuilder.mc(id, 20, "Wie pflegst du deine Haare einfach und gesund?", "Sanft waschen und kämmen.", listOf("Regelmäßig mit mildem Shampoo waschen, gut ausspülen und kämmen", "Mit Spülmittel waschen", "Nie ausspülen"), 0, "Genau! Gut ausspülen hält die Kopfhaut gesund.", 1),
            TaskBuilder.scenario(id, 21, "Du benutzt eine öffentliche Toilette unterwegs. Was machst du danach?", "Hygiene unterwegs.", listOf("Hände gründlich mit Seife waschen und abtrocknen", "Direkt wieder rausgehen", "Hände an der Hose abwischen"), 0, "Sehr hygienisch!", 1),
            TaskBuilder.seq(id, 22, "Deine Abend-Pflege im Bad:", "Ruhig und gründlich.", listOf("Gesicht waschen", "Zähne 2 Minuten gründlich putzen", "Schlafkleidung anziehen"), "Wunderbar! So gehst du frisch und entspannt ins Bett.", 1),
            TaskBuilder.mc(id, 23, "Warum ist eine milde, parfümfreie Creme bei empfindlicher Haut gut?", "Sanft zur Haut.", listOf("Sie reizt die Haut nicht und spendet Feuchtigkeit", "Sie färbt die Haut", "Sie reinigt den Boden"), 0, "Richtig!", 2),
            TaskBuilder.tf(id, 24, "Körperpflege hat viel mit Wohlfühlen und Selbstachtung zu tun — du tust dir damit selbst etwas Gutes.", "Gut für dich sorgen!", true, "Ganz genau!", 1)
        )
        return LearningUnit(
            id = id, number = 31, domainId = "gesundheit",
            title = "Körperpflege & Hygiene",
            subtitle = "Sich frisch, gesund und wohlfühlen",
            easyExplanation = listOf(
                "Gute Körperpflege schützt dich vor Krankheiten und sorgt dafür, dass du dich in deinem Körper wohlfühlst.",
                "Wasche deine Hände regelmäßig mit Seife — besonders nach der Toilette, nach dem Heimkommen und vor dem Essen.",
                "Putze deine Zähne morgens und abends 2 Minuten lang und wechsle regelmäßig Handtücher und Kleidung.",
                "Eine feste Routine im Bad macht Körperpflege ganz leicht."
            ),
            ultraSimpleSummary = listOf(
                "2x täglich Zähne putzen.",
                "Hände 20–30 Sekunden mit Seife waschen.",
                "Nach Schwitzen duschen & frische Kleidung.",
                "In die Armbeuge husten & niesen."
            ),
            keyRules = listOf(
                "Eigene Zahnbürste und eigenes Handtuch nutzen.",
                "Duschwasser kurz mit der Hand testen.",
                "Im Sommer Sonnencreme nicht vergessen."
            ),
            everydaySituation = "Du möchtest eine einfache, angenehme Morgen- und Abend-Routine im Badezimmer aufbauen.",
            mission = EverydayMission(
                title = "Mein Wohlfühl-Check im Bad",
                scenario = "Prüfe heute deine Pflegesachen im Badezimmer.",
                steps = listOf(
                    "Wasche deine Hände heute einmal ganz bewusst 20 Sekunden mit Seife.",
                    "Prüfe, ob Zahnpasta, Seife und Duschgel noch genug da sind.",
                    "Putze abends 2 Minuten gründlich die Zähne (gerne mit Timer)."
                )
            ),
            diagramType = VisualDiagramType.HEALTHY_PLATE,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit32Ernaehrung(): LearningUnit {
        val id = "u32_ernaehrung"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Welches Getränk ist für deinen Körper im Alltag am allerbesten?", "Löscht Durst ohne Zucker.", listOf("Wasser oder ungesüßter Tee", "Nur Cola und Energydrinks", "Flüssige Schokolade"), 0, "Genau! Wasser gibt deinem Kopf und Körper frische Energie.", 1, "Ernährung"),
            TaskBuilder.mc(id, 2, "Wie viel solltest du als Jugendlicher oder Erwachsener ungefähr am Tag trinken?", "Über den Tag verteilt.", listOf("Etwa 1,5 bis 2 Liter (6 bis 8 Gläser Wasser)", "Nur einen einzigen Schluck", "10 Liter Cola"), 0, "Super! Eine gefüllte Trinkflasche in Sichtweite erinnert dich leicht daran.", 1),
            TaskBuilder.tf(id, 3, "Buntes Gemüse und Obst liefern wichtige Vitamine und machen deinen Körper stark.", "Je bunter der Teller, desto besser!", true, "Richtig! Apfel, Banane, Gurke, Paprika oder Möhren sind tolle Alltags-Snacks.", 1),
            TaskBuilder.mc(id, 4, "Was gehört auf einen ausgewogenen Mittagstisch?", "Gemüse, Sattmacher und Eiweiß.", listOf("Viel Gemüse, dazu z. B. Kartoffeln/Reis/Vollkornbrot und etwas Eiweiß (Bohnen, Ei, Käse oder Fisch)", "Nur eine Tüte Chips", "Nur Zuckerwürfel"), 0, "Klasse! So bleibst du lange satt und fit.", 1),
            TaskBuilder.scenario(id, 5, "Du hast am Nachmittag kleinen Hunger und möchtest fit bleiben. Welcher Snack ist gut?", "Gibt gleichmäßige Energie.", listOf("Ein Apfel mit ein paar Nüssen oder ein Joghurt", "Drei Tafeln Schokolade", "Gar nichts essen bis morgen"), 0, "Sehr lecker und gesund gewählt!", 1),
            TaskBuilder.tf(id, 6, "Süßigkeiten sind komplett verboten — man darf niemals Schokolade oder Kuchen essen.", "In kleinen Mengen genießen ist völlig okay!", false, "Genau erkannt! Es gibt keine Verbote — kleine Portionen bewusst genießen passt wunderbar.", 1),
            TaskBuilder.mc(id, 7, "Warum ist ein Frühstück (oder ein kleiner Morgen-Snack) hilfreich?", "Start-Energie für dein Gehirn.", listOf("Es gibt dir Kraft und hilft dir, dich gut zu konzentrieren", "Es macht sofort müde", "Es ist unwichtig"), 0, "Richtig! Ein Vollkornbrot, Haferflocken oder Obst geben tollen Schwung.", 1),
            TaskBuilder.mc(id, 8, "Worin steckt oft viel versteckter Zucker, ohne dass man es sofort merkt?", "Auf das Etikett schauen.", listOf("In Limonaden, Eistee, Energydrinks und vielen Fertigsoßen", "In klarem Leitungswasser", "In frischer Gurke"), 0, "Super aufgepasst! Mit Wasser oder selbst gemischter Saftschorle sparst du viel Zucker.", 2),
            TaskBuilder.scenario(id, 9, "Du trinkst oft zu wenig, weil du es einfach vergisst. Welcher Trick hilft dir?", "Sichtbare Erinnerung.", listOf("Zu jeder Mahlzeit ein Glas Wasser trinken und eine Flasche auf den Tisch stellen", "Die Flasche im Schrank verstecken", "Erst trinken, wenn du Kopfschmerzen hast"), 0, "Toller Alltagstrick! Ein Glas zu jedem Essen wirkt Wunder.", 1),
            TaskBuilder.mc(id, 10, "Warum ist Vollkornbrot besser für lange Energie als helles Weißbrot?", "Hält länger satt.", listOf("Vollkorn hat mehr Ballaststoffe und macht dich länger satt", "Es ist immer süßer", "Es wiegt weniger"), 0, "Genau! Vollkorn gibt langsame, gleichmäßige Kraft.", 2),
            TaskBuilder.tf(id, 11, "Langsam essen und gut kauen hilft deinem Bauch, das Essen gut zu verdauen und rechtzeitig zu merken, wann du satt bist.", "In Ruhe schmeckt es auch besser!", true, "Absolut richtig!", 1),
            TaskBuilder.mc(id, 12, "Welches einfache, gesunde Gericht kannst du selbst ganz leicht zubereiten?", "Frisch und unkompliziert.", listOf("Vollkornbrot mit Frischkäse, Gurke und Tomate — oder Gemüse-Nudeln", "Nur rohe Kartoffeln", "Trockene Haferflocken ohne alles"), 0, "Lecker, einfach und richtig nahrhaft!", 1),
            TaskBuilder.mc(id, 13, "Woran merkst du manchmal, dass dein Körper dringend Wasser braucht?", "Frühe Signale.", listOf("Trockener Mund, Müdigkeit oder leichte Kopfschmerzen", "Du läufst schneller", "Deine Haare wachsen"), 0, "Genau! Bei leichten Kopfschmerzen hilft oft schon ein großes Glas Wasser.", 2),
            TaskBuilder.scenario(id, 14, "An einem sehr heißen Sommertag bist du viel draußen unterwegs. Worauf achtest du beim Trinken?", "Bei Hitze braucht dein Körper mehr.", listOf("Deutlich mehr Wasser als sonst trinken und eine Flasche mitnehmen", "Weniger trinken", "Nur Energydrinks trinken"), 0, "Sehr wichtig bei Hitze!", 1),
            TaskBuilder.mc(id, 15, "Was bedeutet '5 am Tag' in der Ernährung?", "Einfache Merkregel.", listOf("Etwa 5 kleine Handvoll Gemüse und Obst über den Tag verteilt", "5 Mal am Tag Pommes", "5 Liter Limonade"), 0, "Super gemerkt! Zum Beispiel 3 Handvoll Gemüse und 2 Handvoll Obst.", 2),
            TaskBuilder.tf(id, 16, "Tiefkühl-Gemüse (ohne Sahnesoße) ist oft genauso vitaminreich wie frisches Gemüse und sehr praktisch zum Kochen.", "Gesund und einfach!", true, "Genau! TK-Gemüse ist schon geschnitten und schnell warm.", 2),
            TaskBuilder.mc(id, 17, "Warum sollte man abends nicht riesige Mengen sehr schweres Essen direkt vor dem Schlafen essen?", "Für guten Schlaf.", listOf("Weil der Bauch dann schwer arbeiten muss und man schlechter schläft", "Weil Essen nachts verschwindet", "Das macht keinen Unterschied"), 0, "Richtig! Ein leichtes Abendessen lässt dich ruhiger schlafen.", 2),
            TaskBuilder.seq(id, 18, "Eine gesunde Mahlzeit zusammenstellen:", "Farbe, Energie, Getränk.", listOf("Gemüse oder Obst als bunte Basis wählen", "Sattmacher (Brot, Reis, Nudeln, Kartoffeln) und Eiweiß dazulegen", "Ein großes Glas Wasser daneben stellen"), "Perfekt zusammengestellt!", 2),
            TaskBuilder.mc(id, 19, "Was ist eine leichte, erfrischende Alternative zu süßer Limonade?", "Wenig Zucker, viel Geschmack.", listOf("Wasser mit einem Spritzer Zitrone, Beeren oder etwas Apfelsaft (Schorle)", "Purer Sirup", "Drei Energydrinks"), 0, "Lecker und super erfrischend!", 1),
            TaskBuilder.tf(id, 20, "Energydrinks enthalten sehr viel Koffein und Zucker und können Herzrasen und Schlafprobleme auslösen.", "Lieber die Finger davon lassen.", true, "Sehr wichtig! Wasser oder Tee sind viel besser für deinen Körper.", 2),
            TaskBuilder.scenario(id, 21, "Du magst ein bestimmtes Gemüse überhaupt nicht. Musst du es essen?", "Es gibt so viel Auswahl!", listOf("Nein, suche dir einfach andere Gemüse- und Obstsorten aus, die dir schmecken", "Ja, man muss essen, was man hasst", "Dann gar kein Gemüse mehr essen"), 0, "Genau! Gesund essen darf und soll schmecken.", 1),
            TaskBuilder.mc(id, 22, "Was gehört in eine praktische Brotdose für Arbeit, Schule oder Ausflug?", "Hält dich fit unterwegs.", listOf("Belegtes Brot, geschnittenes Obst/Gemüse und eine Wasserflasche", "Nur Kaugummi", "Nichts"), 0, "Super! So sparst du unterwegs auch noch Geld.", 1),
            TaskBuilder.mc(id, 23, "Warum hilft es, beim Essen nicht ständig aufs Handy oder den Fernseher zu starren?", "Bewusst genießen.", listOf("Du schmeckst das Essen besser und merkst gut, wann du satt bist", "Das Essen wird kalt", "Der Fernseher geht aus"), 0, "Sehr achtsam!", 2),
            TaskBuilder.tf(id, 24, "Regelmäßige Mahlzeiten halten deinen Blutzucker stabil und machen dich ruhiger und ausgeglichener.", "Gut versorgt durch den Tag!", true, "Genau!", 1)
        )
        return LearningUnit(
            id = id, number = 32, domainId = "gesundheit",
            title = "Gesund essen & genug trinken",
            subtitle = "Energie für Kopf und Körper im Alltag",
            easyExplanation = listOf(
                "Dein Körper braucht jeden Tag gute Energie — genau wie ein Handy seinen Akku laden muss.",
                "Am wichtigsten ist genug Wasser: etwa 6 bis 8 Gläser über den Tag verteilt.",
                "Ein bunter Teller mit Gemüse, Obst, Vollkorn und Eiweiß hält dich lange fit und konzentriert.",
                "Süßigkeiten sind nicht verboten — genieße sie einfach in kleinen Mengen und iss in Ruhe."
            ),
            ultraSimpleSummary = listOf(
                "Viel Wasser trinken (6–8 Gläser).",
                "Jeden Tag etwas Obst & Gemüse.",
                "In Ruhe essen und gut kauen.",
                "Süßes in kleinen Mengen genießen."
            ),
            keyRules = listOf(
                "Zu jeder Mahlzeit ein Glas Wasser trinken.",
                "Energydrinks und zu viel Zucker vermeiden.",
                "Tiefkühl-Gemüse ist eine super einfache Hilfe."
            ),
            everydaySituation = "Du planst deine Mahlzeiten für heute und möchtest genug trinken, um dich fit zu fühlen.",
            mission = EverydayMission(
                title = "Mein Trink- und Frische-Ziel",
                scenario = "Versorge deinen Körper heute besonders gut.",
                steps = listOf(
                    "Stelle dir heute eine gefüllte Wasserflasche oder ein Glas gut sichtbar hin.",
                    "Iss heute mindestens ein Stück frisches Obst oder Gemüse.",
                    "Nimm dir für eine Mahlzeit bewusst Ruhe ohne Bildschirm."
                )
            ),
            diagramType = VisualDiagramType.HEALTHY_PLATE,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit33BewegungSchlaf(): LearningUnit {
        val id = "u33_bewegung_schlaf"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Warum braucht jeder Mensch guten Schlaf?", "Nachts erholt sich dein Körper.", listOf("Damit Gehirn und Körper neue Kraft sammeln und Gelerntes speichern", "Schlaf ist Zeitverschwendung", "Nur im Winter nötig"), 0, "Genau! Im Schlaf sortiert dein Gehirn sogar alles, was du heute gelernt hast.", 1, "Schlaf & Bewegung"),
            TaskBuilder.mc(id, 2, "Wie viele Stunden Schlaf brauchen die meisten Jugendlichen und Erwachsenen?", "Genug Erholung.", listOf("Etwa 7 bis 9 Stunden pro Nacht", "2 Stunden", "18 Stunden"), 0, "Richtig! 7 bis 9 Stunden geben dir Kraft für den Tag.", 1),
            TaskBuilder.tf(id, 3, "Helles Handy- oder Fernsehlicht direkt vor dem Einschlafen macht das Gehirn wieder wacher.", "Bildschirme eine halbe Stunde vorher weglegen hilft!", true, "Genau! Ruhige Musik, ein Hörbuch oder Lesen lassen dich viel besser einschlafen.", 1),
            TaskBuilder.mc(id, 4, "Welche Alltags-Bewegung tut fast jedem Menschen gut — ganz ohne teures Fitnessstudio?", "Jede Bewegung zählt!", listOf("Spazieren gehen, Dehnen, Tanzen, Schwimmen oder Rollstuhl-Ausfahrt an der frischen Luft", "Den ganzen Tag unbewegt sitzen", "Nichts tun"), 0, "Super! Schon 20 bis 30 Minuten frische Luft und Bewegung heben die Stimmung enorm.", 1),
            TaskBuilder.scenario(id, 5, "Du liegst abends im Bett und deine Gedanken kreisen, sodass du nicht einschlafen kannst. Was hilft?", "Ruhig bleiben, nicht ärgern.", listOf("Langsam ausatmen, ein ruhiges Hörbuch anmachen oder Gedanken kurz auf einen Zettel schreiben", "Auf das Handy schauen und Nachrichten lesen", "Kaffee trinken"), 0, "Sehr guter Trick! Sorgen aufschreiben macht den Kopf frei.", 2),
            TaskBuilder.mc(id, 6, "Was sorgt für eine gute Schlaf-Umgebung im Zimmer?", "Dunkel, frisch und ruhig.", listOf("Vor dem Schlafen kurz lüften, Zimmer abdunkeln und ruhig halten", "Grelles Deckenlicht anlassen", "Laute Musik voll aufdrehen"), 0, "Genau! Frische Luft und ein kühleres Zimmer verbessern den Schlaf sofort.", 1),
            TaskBuilder.tf(id, 7, "Wenn du lange sitzt (z. B. am Schreibtisch oder Computer), tut es gut, jede Stunde kurz aufzustehen oder die Schultern zu lockern.", "Kurze Bewegungs-Pausen wirken Wunder.", true, "Absolut! Das beugt Nacken- und Rückenschmerzen vor.", 1),
            TaskBuilder.mc(id, 8, "Wann solltest du am besten keinen Kaffee, schwarzen Tee oder Cola mehr trinken?", "Koffein hält lange wach.", listOf("Am späten Nachmittag und Abend", "Morgens um 8 Uhr", "Mittags um 12 Uhr"), 0, "Richtig! Abends lieber Wasser oder Kräutertee trinken.", 2),
            TaskBuilder.scenario(id, 9, "Du hast heute kaum Lust auf Sport, fühlst dich aber schlapp. Was ist ein machbarer erster Schritt?", "Klein anfangen!", listOf("Nur 10 Minuten an der frischen Luft spazieren gehen oder kurz strecken", "Sofort 2 Stunden Marathon laufen", "Den ganzen Tag im Bett bleiben"), 0, "Genial! Nach 10 Minuten draußen fühlt man sich fast immer viel besser.", 2),
            TaskBuilder.mc(id, 10, "Warum ist Tageslicht am Morgen oder Vormittag gut für deinen Schlaf in der Nacht?", "Deine innere Uhr.", listOf("Tageslicht sagt deiner inneren Uhr: Jetzt ist Tag — dann wirst du abends leichter müde", "Es hat keinen Einfluss", "Es macht sofort schläfrig"), 0, "Spannendes Wissen! Morgens kurz ans Fenster oder rausgehen hilft enorm.", 2),
            TaskBuilder.tf(id, 11, "Bewegung bedeutet nicht Höchstleistung — jeder bewegt sich so, wie es zu seinem eigenen Körper passt.", "Respekt vor dem eigenen Körper.", true, "Ganz genau! Auch sanfte Sitz-Gymnastik, Dehnen oder Schwimmen sind großartig.", 1),
            TaskBuilder.seq(id, 12, "Deine entspannte Abend-Routine für guten Schlaf:", "Runterfahren vor dem Licht aus.", listOf("30 Minuten vor dem Schlafen Handy weglegen", "Zimmer kurz lüften und Zähne putzen", "Ruhig im Bett entspannen oder ein kurzes Hörbuch hören"), "Wunderbar! Feste Abend-Rituale zeigen dem Körper: Jetzt ist Schlafenszeit.", 2),
            TaskBuilder.mc(id, 13, "Was hilft bei kurzen Pausen während der Arbeit oder beim Lernen?", "Kopf kurz frei bekommen.", listOf("Kurz aufstehen, ein Glas Wasser trinken und aus dem Fenster in die Ferne schauen", "Ohne Pause durcharbeiten", "Hektisch am Handy scrollen"), 0, "Super! In die Ferne schauen entspannt sogar deine Augen.", 1),
            TaskBuilder.mc(id, 14, "Wann hilft ein kurzes Mittagsschläfchen (Powernap)?", "Kurz, damit du abends noch müde bist.", listOf("Wenn es kurz bleibt (ca. 15–20 Minuten) und nicht zu spät am Tag liegt", "Wenn es 4 Stunden dauert", "Um 19 Uhr abends"), 0, "Gut gewusst! 15–20 Minuten erfrischen, ohne den Nachtschlaf zu stören.", 2),
            TaskBuilder.tf(id, 15, "Gemeinsam mit Freunden spazieren zu gehen oder in einer inklusiven Sportgruppe mitzumachen motiviert oft besonders.", "Zusammen macht Bewegung doppelt Spaß!", true, "Absolut! Inklusive Sportvereine gibt es für viele Sportarten.", 1),
            TaskBuilder.mc(id, 16, "Was machst du vor und nach körperlicher Bewegung?", "Auf deinen Körper achten.", listOf("Genug Wasser trinken und langsam starten", "Nichts trinken", "Sofort bis zur Erschöpfung trainieren"), 0, "Genau! Langsam anfangen schützt Muskeln und Gelenke.", 1),
            TaskBuilder.scenario(id, 17, "Du bist am Wochenende bis tief in die Nacht wach geblieben und fühlst dich montags erschöpft. Was hilft?", "Regelmäßige Zeiten.", listOf("Möglichst ähnliche Aufsteh- und Schlafenszeiten einhalten", "Montags gar nicht schlafen", "Fünf Energydrinks trinken"), 0, "Sehr klug! Ein stabiler Rhythmus gibt dir viel mehr Energie.", 2),
            TaskBuilder.mc(id, 18, "Welche positive Wirkung hat regelmäßige Bewegung auf deine Stimmung?", "Glücksgefühle!", listOf("Sie baut Stress ab und hebt die Laune", "Sie macht immer schlechte Laune", "Sie schadet der Laune"), 0, "Genau! Bewegung ist ein natürlicher Stimmungsaufheller.", 1),
            TaskBuilder.tf(id, 19, "Wenn du bei einer Bewegung Schmerzen bekommst, hörst du sofort auf und zwingst dich nicht weiter.", "Schmerz ist ein wichtiges Stoppsignal.", true, "Sehr wichtig! Bewegung soll gut tun, niemals weh tun.", 1),
            TaskBuilder.mc(id, 20, "Was ist eine gute Alternative zum Aufzug, wenn du gut Treppen steigen kannst und es nur 1–2 Stockwerke sind?", "Kleine Alltags-Bewegung.", listOf("Die Treppe nehmen — das trainiert ganz nebenbei", "Immer warten", "Rennen"), 0, "Genau! Kleine Alltags-Bewegungen summieren sich toll.", 1),
            TaskBuilder.scenario(id, 21, "Du merkst, dass du schon mehrere Wochen sehr schlecht schläfst und tagsüber immer müde bist. Was tust du?", "Hilfe holen!", listOf("Das beim Arzt oder einer Vertrauensperson ansprechen", "Es einfach jahrelang aushalten", "Selbst starke Schlaftabletten von anderen nehmen"), 0, "Genau richtig! Ärztlicher Rat findet oft einfache Lösungen.", 2),
            TaskBuilder.mc(id, 22, "Wie entspannst du deine Schultern nach einem langen Tag?", "Ganz einfache Übung.", listOf("Schultern langsam nach hinten kreisen und locker hängen lassen", "Schultern hoch zu den Ohren ziehen", "Gar nicht bewegen"), 0, "Probier es gleich mal aus — das tut sofort gut!", 1),
            TaskBuilder.mc(id, 23, "Warum ist eine bequeme Matratze und frische Bettwäsche wichtig?", "Wohlfühlen im Bett.", listOf("Weil man in einem angenehmen, frischen Bett ruhiger schläft", "Nur wegen der Farbe", "Unwichtig"), 0, "Genau! Bettwäsche alle 2 bis 3 Wochen wechseln fühlt sich herrlich an.", 1),
            TaskBuilder.tf(id, 24, "Pausen sind kein Zeichen von Faulheit — sie sind notwendig, damit du gesund und stark bleibst.", "Pausen sind Krafttankstellen!", true, "Absolut wahr!", 1)
        )
        return LearningUnit(
            id = id, number = 33, domainId = "gesundheit",
            title = "Bewegung, Pausen & guter Schlaf",
            subtitle = "Kraft tanken und den eigenen Rhythmus finden",
            easyExplanation = listOf(
                "Bewegung, kleine Pausen und guter Schlaf geben dir Kraft für jeden Tag.",
                "Jeder Mensch bewegt sich in seinem eigenen Tempo — spazieren gehen, dehnen, tanzen oder schwimmen tun Körper und Laune gut.",
                "Für guten Schlaf helfen feste Zeiten, ein gelüftetes Zimmer und 30 Minuten Bildschirmpause vor dem Einschlafen.",
                "Höre immer auf deinen Körper: Bei Schmerzen oder starker Müdigkeit machst du Pause."
            ),
            ultraSimpleSummary = listOf(
                "Jeden Tag kurz an die frische Luft.",
                "Regelmäßige Pausen machen.",
                "Vor dem Schlafen Handy weglegen.",
                "7 bis 9 Stunden schlafen."
            ),
            keyRules = listOf(
                "Abends keinen Kaffee oder Cola trinken.",
                "Zimmer vor dem Schlafen kurz lüften.",
                "Bei Schmerzen sofort Pause machen."
            ),
            everydaySituation = "Du möchtest abends leichter einschlafen und tagsüber mehr Energie haben.",
            mission = EverydayMission(
                title = "10 Minuten frische Luft & Abend-Ruhe",
                scenario = "Schenke deinem Körper heute eine kleine Bewegung und einen ruhigen Abend.",
                steps = listOf(
                    "Bewege dich heute 10 Minuten locker (Spaziergang, Dehnen oder Lieblingsmusik).",
                    "Lüfte heute Abend vor dem Schlafen dein Zimmer 5 Minuten lang.",
                    "Lege dein Handy heute 20 Minuten vor dem Schlafen zur Seite."
                )
            ),
            diagramType = VisualDiagramType.CALM_BREATHING,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit34Medikamente(): LearningUnit {
        val id = "u34_medikamente"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Wer entscheidet, welche verschreibungspflichtigen Medikamente du nehmen musst?", "Fachwissen schützt dich.", listOf("Dein Arzt oder deine Ärztin", "Werbung im Internet", "Ein Freund auf der Straße"), 0, "Genau! Nimm niemals einfach fremde Medikamente ein.", 1, "Medikamente"),
            TaskBuilder.mc(id, 2, "Wofür hilft eine Tablettenbox (Wochen-Dosette mit Morgen, Mittag, Abend)?", "Volle Übersicht.", listOf("Du siehst auf einen Blick, ob du deine Tabletten heute schon genommen hast", "Zum Aufbewahren von Münzen", "Sie heilt allein"), 0, "Super! Eine Wochenbox verhindert Vergessen und doppelte Einnahme.", 1),
            TaskBuilder.tf(id, 3, "Du darfst deine regelmäßigen Medikamente niemals einfach selbst absetzen, ohne vorher mit deinem Arzt zu sprechen.", "Immer erst ärztlich abklären!", true, "Sehr wichtig! Auch wenn du dich besser fühlst, erst mit dem Arzt sprechen.", 1),
            TaskBuilder.scenario(id, 4, "Du hast aus Versehen vergessen, eine Tablette zu nehmen. Was machst du auf KEINEN Fall?", "Niemals doppelt einnehmen!", listOf("Beim nächsten Mal einfach die doppelte Menge nehmen", "Im Medikamentenplan nachschauen oder in der Arztpraxis/Apotheke nachfragen", "Ruhig bleiben"), 0, "Lebenswichtig! Niemals einfach doppelt schlucken — kurz in Praxis oder Apotheke fragen.", 3),
            TaskBuilder.mc(id, 5, "Mit welchem Getränk schluckst du Tabletten am besten?", "Neutral und sicher.", listOf("Mit einem großen Glas klarem Leitungswasser", "Mit Energydrink oder Alkohol", "Ganz trocken ohne Wasser"), 0, "Genau! Stilles Wasser verträgt sich mit fast allen Medikamenten am besten.", 1),
            TaskBuilder.mc(id, 6, "Wo bekommst du Medikamente und eine gute kostenlose Beratung dazu?", "Das rote A.", listOf("In der Apotheke", "An der Tankstelle", "Im Schuhgeschäft"), 0, "Richtig! Apotheker erklären dir geduldig, wie jedes Mittel wirkt.", 1),
            TaskBuilder.tf(id, 7, "Auf jeder Medikamenten-Packung steht ein Verfallsdatum ('verwendbar bis'). Abgelaufene Medikamente nimmst du nicht mehr ein.", "Alte Medizin kann wirken verlieren oder schaden.", true, "Genau! Abgelaufene Medikamente entsorgst du sicher im Restmüll oder fragst in der Apotheke.", 2),
            TaskBuilder.mc(id, 8, "Was ist ein 'Medikamentenplan'?", "Dein persönlicher Überblick.", listOf("Eine Liste von deiner Ärztin mit allen deinen Medikamenten, Zeiten und Mengen", "Ein Einkaufsprospekt", "Ein Fahrplan"), 0, "Super! Diesen Plan nimmst du zu jedem Arzt- oder Krankenhausbesuch mit.", 1),
            TaskBuilder.scenario(id, 9, "Du nimmst ein neues Medikament und bekommst plötzlich starken Hautausschlag oder Übelkeit. Was tust du?", "Nebenwirkungen ernst nehmen!", listOf("Sofort in der Arztpraxis anrufen (bei Atemnot sofort 112!)", "Es niemandem sagen", "Noch mehr davon nehmen"), 0, "Sehr sicher reagiert! Nebenwirkungen immer sofort melden.", 3),
            TaskBuilder.mc(id, 10, "Wie bewahrst du Medikamente zu Hause sicher auf?", "Trocken, kühl und sicher.", listOf("In der Originalpackung an einem trockenen, kühlen Platz (außerhalb der Reichweite von Kindern)", "Lose auf dem Küchentisch", "In der feuchten Dusche"), 0, "Richtig! Die Originalpackung enthält wichtige Infos und das Datum.", 1),
            TaskBuilder.tf(id, 11, "Ein Handy-Wecker jeden Tag zur gleichen Zeit hilft zuverlässig, an deine Medikamente zu denken.", "Einfach und zuverlässig!", true, "Genau! Ein täglicher Erinnerungs-Wecker entlastet enorm.", 1),
            TaskBuilder.mc(id, 12, "Was bedeutet 'vor dem Essen' auf dem Einnahmeplan?", "Zeitabstand beachten.", listOf("Ungefähr 30 bis 60 Minuten vor der Mahlzeit einnehmen", "Mitten beim Kauen", "Direkt nach dem Nachtisch"), 0, "Gut gewusst! In der Apotheke kannst du immer noch einmal genau nachfragen.", 2),
            TaskBuilder.mc(id, 13, "Was machst du, wenn du merkst, dass deine wichtigen Tabletten nur noch für etwa 1 Woche reichen?", "Rechtzeitig neues Rezept holen!", listOf("Rechtzeitig bei der Arztpraxis ein neues Rezept bestellen", "Warten bis alles komplett leer ist", "Einfach aufhören"), 0, "Sehr vorausschauend! So entsteht nie eine Lücke.", 2),
            TaskBuilder.scenario(id, 14, "Ein Bekannter bietet dir gegen Kopfschmerzen eine Tablette aus seiner Hosentasche an. Du weißt nicht, was es ist. Was tust du?", "Niemals unbekannte Tabletten nehmen!", listOf("Freundlich ablehnen: 'Danke, ich nehme keine Tabletten, die ich nicht kenne.'", "Sofort schlucken", "Gleich zwei nehmen"), 0, "Sehr sicher gehandelt!", 2),
            TaskBuilder.mc(id, 15, "Was steht im 'Beipackzettel' in der Packung?", "Wichtige Infos zum Medikament.", listOf("Wofür das Medikament ist, wie man es einnimmt und mögliche Nebenwirkungen", "Kochrezepte", "Wetterdaten"), 0, "Genau! Wenn er zu klein oder kompliziert ist, erklärt dir die Apotheke das Wichtigste einfach.", 1),
            TaskBuilder.tf(id, 16, "Auch freiverkäufliche Mittel aus der Apotheke können sich manchmal mit anderen Medikamenten nicht vertragen — frag immer kurz nach.", "Wechselwirkungen vermeiden.", true, "Sehr klug! Sag in der Apotheke kurz, welche Mittel du sonst nimmst.", 2),
            TaskBuilder.seq(id, 17, "Ein Rezept sicher einlösen:", "Arzt, Apotheke, Plan.", listOf("Gesundheitskarte beim Arzt vorzeigen (E-Rezept wird gespeichert)", "In der Apotheke Karte vorzeigen und Medikament abholen", "Einnahmehinweise verstehen und Medikament sicher zu Hause einordnen"), "Perfekt! Du kennst den ganzen Weg sicher.", 2),
            TaskBuilder.mc(id, 18, "Was bedeutet der Apotheken-Notdienst?", "Hilfe nachts und am Wochenende.", listOf("Es gibt immer eine Apotheke in der Nähe, die auch nachts und sonntags geöffnet hat", "Alle Apotheken sind für immer zu", "Das ist die Polizei"), 0, "Gut zu wissen! An jeder Apotheken-Tür hängt ein Schild, welche Notdienst-Apotheke gerade offen hat.", 2),
            TaskBuilder.scenario(id, 19, "Du fährst für 5 Tage in den Urlaub. Worauf achtest du bei deinen Medikamenten?", "Genug einpacken!", listOf("Ausreichend Medikamente für alle Tage plus 2 Tage Reserve und den Plan einpacken", "Medikamente zu Hause lassen", "Nur eine einzige Tablette mitnehmen"), 0, "Sehr gut vorbereitet! 2 Tage Reserve geben Sicherheit bei Verspätungen.", 2),
            TaskBuilder.mc(id, 20, "Darf man Alkohol und Medikamente einfach zusammen trinken?", "Vorsicht!", listOf("Nein, Alkohol kann die Wirkung gefährlich verändern — erst Arzt oder Apotheke fragen", "Ja, immer", "Das verstärkt Vitamine"), 0, "Sehr wichtig! Alkohol und viele Medikamente passen gar nicht zusammen.", 2),
            TaskBuilder.tf(id, 21, "Wenn du eine Tablette schwer schlucken kannst, darfst du in der Apotheke fragen, ob es Tropfen, Saft oder teilbare Tabletten gibt.", "Nicht jede Tablette darf einfach zerdrückt werden — fragen hilft!", true, "Tolles Wissen! Apotheken kennen oft viel leichtere Alternativen.", 2),
            TaskBuilder.mc(id, 22, "Woran erkennst du, dass du bei einer Erkältung lieber zum Arzt gehst?", "Auf Warnsignale achten.", listOf("Bei hohem Fieber, starken Schmerzen, Atemnot oder wenn es nach einigen Tagen nicht besser wird", "Bei einmaligem Niesen", "Niemals"), 0, "Richtig eingeschätzt!", 2),
            TaskBuilder.mc(id, 23, "Wer kann dich beim Sortieren deiner Wochen-Tablettenbox unterstützen, wenn du möchtest?", "Unterstützung gibt Sicherheit.", listOf("Vertrauensperson, Familie, Pflegedienst oder Betreuung", "Niemand", "Fremde auf der Straße"), 0, "Genau! Gemeinsam prüfen gibt 100 % Sicherheit.", 1),
            TaskBuilder.tf(id, 24, "Regelmäßige Kontrolltermine beim Arzt helfen sicherzustellen, dass deine Medikamente genau richtig für dich eingestellt sind.", "Gut betreut bleiben.", true, "Absolut richtig!", 1)
        )
        return LearningUnit(
            id = id, number = 34, domainId = "gesundheit",
            title = "Medikamente & Arztbesuch",
            subtitle = "Sicher einnehmen, planen und in der Apotheke fragen",
            easyExplanation = listOf(
                "Medikamente helfen dir, gesund zu werden oder stabil zu bleiben — wenn man sie genau richtig einnimmt.",
                "Nimm nur Medikamente, die dir deine Ärztin oder Apotheke empfohlen hat. Schlucke Tabletten immer mit einem Glas Wasser.",
                "Eine Wochen-Tablettenbox und ein Handy-Wecker helfen dir, nichts zu vergessen und nichts doppelt zu nehmen.",
                "Bestelle neue Rezepte rechtzeitig, wenn deine Packung noch etwa eine Woche reicht."
            ),
            ultraSimpleSummary = listOf(
                "Nur eigene Medikamente nehmen.",
                "Immer mit Wasser einnehmen.",
                "Nie doppelt nachnehmen!",
                "Bei Fragen: Arzt oder Apotheke fragen."
            ),
            keyRules = listOf(
                "Medikamente nie eigenmächtig absetzen.",
                "Medikamentenplan immer zu Arztterminen mitnehmen.",
                "Abgelaufene Packungen nicht mehr benutzen."
            ),
            everydaySituation = "Du möchtest deine Medikamente zuverlässig einnehmen und rechtzeitig ein neues Rezept in der Apotheke abholen.",
            mission = EverydayMission(
                title = "Mein Gesundheits-Überblick",
                scenario = "Prüfe heute gemeinsam oder allein deine wichtigsten Gesundheits-Helfer.",
                steps = listOf(
                    "Schau, wo deine Gesundheitskarte liegt.",
                    "Prüfe (falls du Medikamente nimmst), ob dein Vorrat noch länger als 1 Woche reicht.",
                    "Notiere dir die Telefonnummer deiner Hausarztpraxis im Handy."
                )
            ),
            diagramType = VisualDiagramType.HEALTHY_PLATE,
            illustrationRes = img,
            tasks = tasks
        )
    }

    private fun buildUnit35StressRuhe(): LearningUnit {
        val id = "u35_stress_ruhe"
        val tasks = listOf(
            TaskBuilder.mc(id, 1, "Woran merkst du früh, dass dir gerade alles zu viel (Stress) wird?", "Dein Körper sendet Warnsignale.", listOf("Unruhe, Herzklopfen, verspannte Schultern oder das Gefühl, dass alles zu laut ist", "Du fühlst dich tiefenentspannt", "Du merkst gar nichts"), 0, "Genau! Wer frühe Zeichen erkennt, kann rechtzeitig eine Pause machen.", 1, "Ruhe"),
            TaskBuilder.mc(id, 2, "Welche einfache Atemübung beruhigt deinen Körper in weniger als einer Minute?", "Länger ausatmen als einatmen!", listOf("4 Sekunden ruhig einatmen und 6 Sekunden langsam ausatmen", "Ganz schnell hecheln", "Die Luft so lange wie möglich anhalten"), 0, "Wunderbar! Langes Ausatmen aktiviert dein inneres Ruhe-System.", 1),
            TaskBuilder.tf(id, 3, "Wenn es dir zu laut oder zu voll ist, darfst du Kopfhörer (Lärmschutz) aufsetzen oder kurz an einen ruhigeren Ort gehen.", "Selbstschutz vor Reizüberflutung ist klug!", true, "Absolut richtig! Reize zu reduzieren spart sehr viel Kraft.", 1),
            TaskBuilder.seq(id, 4, "Dein 3-Schritte-Notfallplan bei Stress:", "Stopp, Atmen, Erdung.", listOf("Kurz stoppen und Schultern locker fallen lassen", "Dreimal langsam und tief ausatmen", "Etwas Hilfreiches tun: Wasser trinken oder 5 Minuten Pause nehmen"), "Klasse! Diesen kleinen Plan hast du immer dabei.", 2),
            TaskBuilder.scenario(id, 5, "Auf einer Familienfeier wird es dir nach 2 Stunden viel zu laut und anstrengend. Was tust du?", "Freundlich Pause nehmen.", listOf("Kurz Bescheid sagen und 10 Minuten an die frische Luft oder in ein ruhiges Zimmer gehen", "Bleiben, bis du weinen oder schreien musst", "Ohne ein Wort weglaufen"), 0, "Sehr gut für dich gesorgt! Nach 10 Minuten Ruhe geht es oft viel besser.", 2),
            TaskBuilder.mc(id, 6, "Was ist die '5-4-3-2-1'-Übung bei starker Unruhe?", "Sinne holen dich ins Hier und Jetzt.", listOf("Sich umschauen und bewusst Dinge sehen, fühlen und hören, die gerade sicher da sind", "Rückwärts rennen", "Bis 1000 zählen"), 0, "Super Übung! Zum Beispiel 3 Dinge benennen, die du gerade siehst, und deine Füße fest auf dem Boden spüren.", 2),
            TaskBuilder.tf(id, 7, "Jeder Mensch hat unterschiedliche Dinge, die ihn beruhigen — wichtig ist, DEINE eigene Ruhe-Hilfe zu kennen.", "Individualität zählt!", true, "Genau! Manche mögen Musik, manche spazieren gehen, manche einen Igelball oder warmen Tee.", 1),
            TaskBuilder.mc(id, 8, "Was hilft sofort, wenn deine Gedanken sich im Kreis drehen?", "Aus dem Kopf rausbringen.", listOf("Mit einer Vertrauensperson reden oder die Sorgen kurz aufschreiben", "Allein immer weiter grübeln", "Dich selbst kritisieren"), 0, "Sehr hilfreich! Ausgesprochene Sorgen werden sofort kleiner.", 1),
            TaskBuilder.scenario(id, 9, "Du hast heute drei Aufgaben, aber merkst, dass dir gerade alles zu viel ist. Was tust du?", "Druck rausnehmen!", listOf("Nur die eine wichtigste Aufgabe wählen und die anderen auf morgen verschieben", "Alle drei sofort perfekt erzwingen", "Aufgeben und dich schlecht machen"), 0, "Sehr weise entschieden! Weniger Druck bringt oft bessere Ergebnisse.", 2),
            TaskBuilder.mc(id, 10, "Wie wirkt kaltes Wasser an den Handgelenken oder im Gesicht bei starker Aufregung?", "Schneller Körper-Reset.", listOf("Es erfrischt und hilft dem Körper sofort, ruhiger zu werden", "Es macht noch nervöser", "Es hat keine Wirkung"), 0, "Toller Tipp! Kaltes Wasser an den Handgelenken wirkt erstaunlich schnell.", 2),
            TaskBuilder.tf(id, 11, "Nein zu sagen, wenn dein Kalender schon voll ist, schützt dich vor Überlastung.", "Deine Kraft ist wertvoll.", true, "Genau! Du musst nicht jede Einladung oder Aufgabe annehmen.", 1),
            TaskBuilder.mc(id, 12, "Was ist ein persönlicher 'Rückzugsort'?", "Dein sicherer Ruhe-Platz.", listOf("Ein ruhiger Platz (z. B. dein Zimmer oder eine Parkbank), an dem du ungestört Kraft tanken kannst", "Der lauteste Platz am Bahnhof", "Ein Versteck unter dem Tisch"), 0, "Richtig! Jeder Mensch braucht einen Ort zum Durchatmen.", 1),
            TaskBuilder.scenario(id, 13, "Du hast einen Fehler gemacht und ärgerst dich sehr über dich selbst. Welcher Gedanke hilft dir?", "Freundlich mit dir selbst sein!", listOf("'Fehler passieren jedem Menschen. Ich atme durch und versuche es einfach noch einmal.'", "'Ich kann überhaupt nichts!'", "'Alles ist kaputt!'"), 0, "Wunderbar! Mit dir selbst freundlich zu sprechen macht dich wirklich stark.", 1),
            TaskBuilder.mc(id, 14, "Welche Wirkung hat ständiges Anschauen schlechter Nachrichten am Handy?", "Medien-Pause tut gut.", listOf("Es kann Angst und Stress verstärken — bewusste Handy-Pausen tun gut", "Es entspannt immer", "Es ersetzt Schlaf"), 0, "Genau! Einmal am Tag kurz informieren reicht völlig.", 2),
            TaskBuilder.tf(id, 15, "Lachen, Musik hören, Tiere streicheln oder in der Natur sein senken Stress nachweislich.", "Schöne Momente sind Medizin!", true, "Absolut! Plane jeden Tag mindestens eine kleine schöne Sache ein.", 1),
            TaskBuilder.mc(id, 16, "Wie spürst du bei einer kurzen Entspannungsübung sicheren Halt?", "Erdung.", listOf("Beide Füße fest auf den Boden stellen und den Stuhl unter dir spüren", "Auf einem Bein hüpfen", "Die Luft anhalten"), 0, "Sehr gute Übung! Füße auf dem Boden geben sofort Stabilität.", 1),
            TaskBuilder.scenario(id, 17, "Vor einem neuen Termin klopft dein Herz sehr stark. Was sagst du dir?", "Aufregung ist normal.", listOf("'Mein Körper will mir Energie geben. Ich atme langsam aus und mache Schritt für Schritt.'", "'Ich darf niemals nervös sein!'", "'Ich gehe einfach nicht hin.'"), 0, "Stark gedacht! Aufregung heißt nur, dass dir etwas wichtig ist.", 2),
            TaskBuilder.mc(id, 18, "Was gehört in einen persönlichen 'Ruhe-Koffer' (oder eine kleine Tasche) für stressige Tage?", "Deine Lieblings-Helfer.", listOf("Kopfhörer, Wasserflasche, Lieblingsmusik oder ein Stressball zum Kneten", "Zehn schwere Steine", "Nichts"), 0, "Super Idee! So hast du deine Ruhe-Helfer auch unterwegs immer griffbereit.", 2),
            TaskBuilder.tf(id, 19, "Wenn Stress oder Ängste dich über längere Zeit belasten, ist es eine gute Entscheidung, ärztliche oder psychologische Hilfe anzunehmen.", "Professionelle Hilfe ist für alle da.", true, "Absolut richtig! Du musst schwere Zeiten nicht allein tragen.", 1),
            TaskBuilder.mc(id, 20, "Was hilft, wenn du nach der Arbeit oder Schule nach Hause kommst und noch angespannt bist?", "Übergangs-Ritual.", listOf("Bequeme Kleidung anziehen, 10 Minuten Ruhe oder Tee trinken, bevor es weitergeht", "Sofort die nächste schwere Aufgabe starten", "Streiten"), 0, "Sehr wohltuend! Ein kleines Ankommens-Ritual trennt Arbeit und Freizeit.", 1),
            TaskBuilder.seq(id, 21, "Die einfache 4-6-Atemübung:", "Ganz in Ruhe.", listOf("Bequem hinsetzen und Schultern lockern", "Ruhig bis 4 zählend durch die Nase einatmen", "Langsam bis 6 zählend durch den Mund ausatmen"), "Wunderbar! Schon 3 Wiederholungen lassen den Puls sinken.", 1),
            TaskBuilder.mc(id, 22, "Was bedeutet 'Reizüberflutung'?", "Zu viele Eindrücke auf einmal.", listOf("Zu viel Lärm, Licht, Menschen oder Infos gleichzeitig — dann hilft eine reizarme Pause", "Zu viel Wasser im Glas", "Langeweile"), 0, "Genau erkannt! Viele Menschen kennen das — Pause und Ruhe helfen sofort.", 2),
            TaskBuilder.scenario(id, 23, "Dein Tag war super anstrengend. Was tust du am Abend bewusst für dich?", "Selbstfürsorge!", listOf("Etwas tun, das dich beruhigt — z. B. warm duschen, ruhige Musik hören und früh schlafen", "Noch bis 2 Uhr nachts aufräumen", "Dich selbst unter Druck setzen"), 0, "Sehr liebevoll zu dir selbst!", 1),
            TaskBuilder.tf(id, 24, "Du bist genau richtig so, wie du bist — und du darfst in deinem eigenen Tempo leben und lernen.", "Kein unnötiger Leistungsdruck!", true, "Das ist die wichtigste Regel überhaupt!", 1)
        )
        return LearningUnit(
            id = id, number = 35, domainId = "gesundheit",
            title = "Stress erkennen & zur Ruhe kommen",
            subtitle = "Atemübungen, Rückzug und liebevolle Selbstfürsorge",
            easyExplanation = listOf(
                "Jeder Mensch erlebt manchmal Stress oder Momente, in denen alles zu laut und zu viel wird.",
                "Wenn du frühe Zeichen merkst — wie Herzklopfen, Unruhe oder verspannte Schultern — darfst du sofort eine Pause machen.",
                "Ein einfacher Sofort-Helfer ist deine Atmung: 4 Sekunden ruhig einatmen, 6 Sekunden langsam ausatmen.",
                "Richte dir kleine Ruhe-Inseln ein und sprich freundlich mit dir selbst — du darfst in deinem Tempo gehen."
            ),
            ultraSimpleSummary = listOf(
                "Bei Stress kurz stoppen.",
                "4 Sekunden ein, 6 Sekunden aus.",
                "Ruhigen Ort oder Kopfhörer nutzen.",
                "Freundlich zu mir selbst sein."
            ),
            keyRules = listOf(
                "Nein sagen schützt vor Überlastung.",
                "Kaltes Wasser an den Handgelenken beruhigt schnell.",
                "Bei langen Sorgen Hilfe holen."
            ),
            everydaySituation = "Es ist laut um dich herum oder du merkst vor einem Termin, dass du sehr aufgeregt bist.",
            mission = EverydayMission(
                title = "Meine 1-Minute-Ruhepause",
                scenario = "Probiere heute einmal ganz in Ruhe die 4-6-Atemübung aus.",
                steps = listOf(
                    "Setze dich bequem hin und stelle beide Füße fest auf den Boden.",
                    "Atme dreimal ruhig ein (bis 4 zählen) und langsam aus (bis 6 zählen).",
                    "Überlege dir 2 Dinge, die dich im Alltag besonders gut beruhigen."
                )
            ),
            diagramType = VisualDiagramType.CALM_BREATHING,
            illustrationRes = img,
            tasks = tasks
        )
    }
}
