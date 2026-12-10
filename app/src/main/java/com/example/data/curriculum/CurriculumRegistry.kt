package com.example.data.curriculum

import com.example.R
import com.example.model.LearningDomain
import com.example.model.LearningUnit
import com.example.model.MotivationBadge
import com.example.ui.theme.DomainAlltagColor
import com.example.ui.theme.DomainDigitalColor
import com.example.ui.theme.DomainFreizeitColor
import com.example.ui.theme.DomainGesundheitColor
import com.example.ui.theme.DomainKommunikationColor
import com.example.ui.theme.DomainLesenColor
import com.example.ui.theme.DomainMobilitaetColor
import com.example.ui.theme.DomainRechnenColor
import com.example.ui.theme.DomainSelbstbestimmungColor
import com.example.ui.theme.DomainSicherheitColor

object CurriculumRegistry {
    val domains: List<LearningDomain> = listOf(
        LearningDomain(
            id = "alltag",
            title = "Alltag & Wohnen",
            shortTitle = "Alltag",
            description = "Tagesplan, Küche, Wäsche, Ordnung und wichtige Post selbstständig meistern.",
            accentColor = DomainAlltagColor,
            illustrationRes = R.drawable.img_domain_alltag_sicherheit_1796892597218,
            iconKey = "home"
        ),
        LearningDomain(
            id = "sicherheit",
            title = "Sicherheit & Notfall",
            shortTitle = "Sicherheit",
            description = "Notruf 112 & 110, Brandschutz, Erste Hilfe, Grenzen schützen und sicher wohnen.",
            accentColor = DomainSicherheitColor,
            illustrationRes = R.drawable.img_domain_alltag_sicherheit_1796892597218,
            iconKey = "shield"
        ),
        LearningDomain(
            id = "kommunikation",
            title = "Kommunikation & Gefühle",
            shortTitle = "Gespräch",
            description = "Gefühle benennen, um Hilfe bitten, gut sprechen, Streit lösen und Arzttermine meistern.",
            accentColor = DomainKommunikationColor,
            illustrationRes = R.drawable.img_domain_kommunikation_gesundheit_1796892599464,
            iconKey = "chat"
        ),
        LearningDomain(
            id = "lesen",
            title = "Lesen, Schreiben & Verstehen",
            shortTitle = "Verstehen",
            description = "Schilder, kurze Nachrichten, Formulare, Listen und wichtige Alltagswörter sicher erfassen.",
            accentColor = DomainLesenColor,
            illustrationRes = R.drawable.img_domain_kommunikation_gesundheit_1796892599464,
            iconKey = "book"
        ),
        LearningDomain(
            id = "rechnen",
            title = "Rechnen, Geld & Zeit",
            shortTitle = "Geld & Zeit",
            description = "Euro-Münzen & Scheine, Bezahlen, Budget, Uhrzeit und Kalender sicher im Blick behalten.",
            accentColor = DomainRechnenColor,
            illustrationRes = R.drawable.img_domain_geld_mobilitaet_1796892597784,
            iconKey = "money"
        ),
        LearningDomain(
            id = "mobilitaet",
            title = "Mobilität & Einkaufen",
            shortTitle = "Unterwegs",
            description = "Straßenverkehr, Bus & Bahn, Orientierung, Supermarkt und entspannt im Café bestellen.",
            accentColor = DomainMobilitaetColor,
            illustrationRes = R.drawable.img_domain_geld_mobilitaet_1796892597784,
            iconKey = "bus"
        ),
        LearningDomain(
            id = "gesundheit",
            title = "Gesundheit & Selbstfürsorge",
            shortTitle = "Gesundheit",
            description = "Körperpflege, Ernährung, Schlaf, Medikamente und wirksame Wege gegen Stress.",
            accentColor = DomainGesundheitColor,
            illustrationRes = R.drawable.img_domain_kommunikation_gesundheit_1796892599464,
            iconKey = "heart"
        ),
        LearningDomain(
            id = "digital",
            title = "Digitales, Arbeit & Rechte",
            shortTitle = "Teilhabe",
            description = "Smartphone, Internet-Sicherheit, Arbeitsplatz, Freundschaften und eigene Rechte stärken.",
            accentColor = DomainDigitalColor,
            illustrationRes = R.drawable.img_hero_welcome_1796892595418,
            iconKey = "spark"
        ),
        LearningDomain(
            id = "freizeit",
            title = "Freizeit, Natur & Kultur",
            shortTitle = "Freizeit",
            description = "Hobbys gestalten, sicher bei jedem Wetter unterwegs, Bibliothek, Verein, Sport und Ausflüge.",
            accentColor = DomainFreizeitColor,
            illustrationRes = R.drawable.img_domain_geld_mobilitaet_1796892597784,
            iconKey = "park"
        ),
        LearningDomain(
            id = "selbstbestimmung",
            title = "Behörden, Wohnen & Zukunft",
            shortTitle = "Zukunft",
            description = "Briefe & Fristen verstehen, Verträge prüfen, Praktikum & Bewerbung, Nachbarschaft und Zukunftsziele.",
            accentColor = DomainSelbstbestimmungColor,
            illustrationRes = R.drawable.img_domain_alltag_sicherheit_1796892597218,
            iconKey = "balance"
        )
    )

    val allUnits: List<LearningUnit> =
        AlltagCurriculum.units +
            SicherheitCurriculum.units +
            KommunikationCurriculum.units +
            LesenCurriculum.units +
            RechnenGeldZeitCurriculum.units +
            MobilitaetEinkaufenCurriculum.units +
            GesundheitCurriculum.units +
            DigitalArbeitCurriculum.units +
            FreizeitNaturCurriculum.units +
            SelbstbestimmungCurriculum.units

    private val unitById: Map<String, LearningUnit> = allUnits.associateBy { it.id }
    private val domainById: Map<String, LearningDomain> = domains.associateBy { it.id }

    fun getUnit(unitId: String): LearningUnit? = unitById[unitId]

    fun getDomain(domainId: String): LearningDomain? = domainById[domainId]

    fun getUnitsForDomain(domainId: String): List<LearningUnit> =
        allUnits.filter { it.domainId == domainId }

    val badges: List<MotivationBadge> = listOf(
        MotivationBadge("first_step", "Erster Schritt", "Deine erste Übungseinheit erfolgreich abgeschlossen.", "star", requiredStars = 3),
        MotivationBadge("steady_learner", "Dranbleiber", "Schon 15 Lern-Sterne in deinem eigenen Tempo gesammelt.", "trophy", requiredStars = 15),
        MotivationBadge("confidence_builder", "Alltags-Stärke", "35 Lern-Sterne erreicht — dein Wissen wächst!", "spark", requiredStars = 35),
        MotivationBadge("master_path", "LernWeg-Profi", "80 Lern-Sterne gesammelt — großartige Ausdauer!", "medal", requiredStars = 80),
        MotivationBadge("domain_alltag", "Zuhause-Könner", "Fortschritte im Bereich Alltag & Wohnen gesammelt.", "home", requiredDomainId = "alltag"),
        MotivationBadge("domain_sicherheit", "Sicherheits-Anker", "Wichtige Schutzregeln bei Sicherheit & Notfall geübt.", "shield", requiredDomainId = "sicherheit"),
        MotivationBadge("domain_kommunikation", "Klare Stimme", "Übungen zu Kommunikation & Gefühlen gemeistert.", "chat", requiredDomainId = "kommunikation"),
        MotivationBadge("domain_lesen", "Alltags-Entdecker", "Schilder, Texte und wichtige Wörter erkundet.", "book", requiredDomainId = "lesen"),
        MotivationBadge("domain_rechnen", "Geld- & Zeit-Profi", "Sicher im Umgang mit Euro, Budget und Uhrzeit.", "money", requiredDomainId = "rechnen"),
        MotivationBadge("domain_mobilitaet", "Sicher Unterwegs", "Bus, Bahn, Verkehr und Einkaufen trainiert.", "bus", requiredDomainId = "mobilitaet"),
        MotivationBadge("domain_gesundheit", "Gut für mich", "Gesundheit, Ernährung und Ruhe-Übungen entdeckt.", "heart", requiredDomainId = "gesundheit"),
        MotivationBadge("domain_digital", "Selbstbestimmt & Sicher", "Digitales, Arbeit und eigene Rechte gestärkt.", "spark", requiredDomainId = "digital"),
        MotivationBadge("domain_freizeit", "Entdecker-Geist", "Freizeit, Natur, Kultur und Ausflüge erkundet.", "park", requiredDomainId = "freizeit"),
        MotivationBadge("domain_selbstbestimmung", "Zukunfts-Stark", "Briefe, Verträge, Wohnen und eigene Ziele gemeistert.", "balance", requiredDomainId = "selbstbestimmung"),
        MotivationBadge("super_champion", "LernWeg-Botschafter", "150 Lern-Sterne erreicht — beeindruckende Ausdauer!", "trophy", requiredStars = 150),
        MotivationBadge("everyday_hero", "Alltags-Meister", "250 Lern-Sterne gesammelt — du meisterst deinen Weg!", "medal", requiredStars = 250)
    )
}
