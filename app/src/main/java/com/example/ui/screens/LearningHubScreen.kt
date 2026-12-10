package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.CurriculumRegistry
import com.example.engine.AdaptiveLearningEngine
import com.example.model.LearningUnit
import com.example.ui.components.AccessibleCard
import com.example.ui.components.AccessibleSecondaryButton
import com.example.ui.components.AccessibleTabBar
import com.example.ui.components.AccessibleTabItem
import com.example.ui.components.DomainBadgeCircle
import com.example.ui.components.MasteryProgressBar
import com.example.ui.components.SpeakButton
import com.example.ui.theme.LocalAccessibilityUiConfig
import com.example.ui.theme.SuccessGreen
import com.example.viewmodel.LernWegUiState

private enum class HubSearchFilter(val label: String) {
    ALL("Alle"),
    REVIEW("Wiederholen"),
    OPEN("Noch offen"),
    DONE("Erledigt")
}

@Composable
fun LearningHubScreen(
    uiState: LernWegUiState,
    selectedDomainId: String?,
    onSelectDomain: (String?) -> Unit,
    isSpeaking: Boolean,
    onOpenUnit: (String) -> Unit,
    onSpeak: (String) -> Unit,
    onStopSpeaking: () -> Unit
) {
    val a11y = LocalAccessibilityUiConfig.current
    var activeTab by rememberSaveable { mutableIntStateOf(0) }
    var searchQuery by remember { mutableStateOf("") }
    var searchFilter by remember { mutableStateOf(HubSearchFilter.ALL) }

    val unlockedDomainIds = uiState.unlockedDomains
    val unlockedDomains = CurriculumRegistry.domains.filter { it.id in unlockedDomainIds }
    val selectedDomain = selectedDomainId?.let { CurriculumRegistry.getDomain(it) }

    BackHandler(enabled = activeTab == 0 && selectedDomain != null) {
        onSelectDomain(null)
    }

    val hubTabs = listOf(
        AccessibleTabItem("Bereiche", Icons.Filled.GridView, "hub_tab_domains"),
        AccessibleTabItem("Suchen", Icons.Filled.Search, "hub_tab_search")
    )

    val domainUnits = remember(selectedDomainId, unlockedDomainIds) {
        if (selectedDomainId == null) emptyList()
        else CurriculumRegistry.allUnits.filter {
            it.domainId == selectedDomainId && it.domainId in unlockedDomainIds
        }
    }

    val searchUnits = remember(searchQuery, searchFilter, unlockedDomainIds, uiState.unitProgressMap) {
        val q = searchQuery.trim().lowercase()
        CurriculumRegistry.allUnits.filter { unit ->
            if (unit.domainId !in unlockedDomainIds) return@filter false
            val matchesQuery = q.isEmpty() ||
                unit.title.lowercase().contains(q) ||
                unit.subtitle.lowercase().contains(q) ||
                unit.everydaySituation.lowercase().contains(q)
            if (!matchesQuery) return@filter false

            val progress = uiState.unitProgressMap[unit.id]
            val mastery = AdaptiveLearningEngine.computeUnitMasteryFraction(unit, progress)
            when (searchFilter) {
                HubSearchFilter.ALL -> true
                HubSearchFilter.REVIEW -> (progress?.reviewTaskIds?.size ?: 0) > 0
                HubSearchFilter.OPEN -> mastery < 0.8f
                HubSearchFilter.DONE -> mastery >= 0.8f || progress?.everydayMissionDone == true
            }
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("learning_hub_list"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(a11y.sectionSpacing),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Header + 2 clean tabs
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Lernen",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                AccessibleTabBar(
                    tabs = hubTabs,
                    selectedIndex = activeTab,
                    onSelect = { activeTab = it }
                )
            }
        }

        if (activeTab == 0) {
            // TAB 0: BEREICHE — Show either 10 domains OR the 5 units of 1 chosen domain
            if (selectedDomain == null) {
                item {
                    Text(
                        text = "Wähle einen Lebensbereich aus (${unlockedDomains.size} Bereiche):",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    )
                }

                items(unlockedDomains, key = { it.id }) { domain ->
                    val stats = uiState.domainStats[domain.id]
                    AccessibleCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                            .testTag("domain_chip_${domain.id}"),
                        onClick = { onSelectDomain(domain.id) }
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            DomainBadgeCircle(
                                iconKey = domain.iconKey,
                                accentColor = domain.accentColor,
                                sizeDp = 46
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = domain.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = domain.description,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = "${domain.title} öffnen",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                        if (stats != null) {
                            Spacer(Modifier.height(10.dp))
                            MasteryProgressBar(
                                progress = stats.masteryFraction,
                                label = "${stats.totalUnits} Lerneinheiten",
                                detail = "${stats.masteredTasks}/${stats.totalTasks} Aufgaben",
                                accentColor = if (a11y.highContrast) MaterialTheme.colorScheme.primary else domain.accentColor
                            )
                        }
                    }
                }
            } else {
                // Focused 5-unit view for the chosen domain
                item {
                    AccessibleCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp),
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(
                            alpha = if (a11y.highContrast) 1f else 0.45f
                        ),
                        accentBorderColor = if (a11y.highContrast) MaterialTheme.colorScheme.primary else selectedDomain.accentColor
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            DomainBadgeCircle(
                                iconKey = selectedDomain.iconKey,
                                accentColor = selectedDomain.accentColor,
                                sizeDp = 46
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = selectedDomain.title,
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${domainUnits.size} Lerneinheiten in diesem Bereich",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Spacer(Modifier.height(12.dp))
                        AccessibleSecondaryButton(
                            text = "Alle Bereiche anzeigen",
                            onClick = { onSelectDomain(null) },
                            icon = Icons.AutoMirrored.Filled.ArrowBack,
                            testTag = "domain_chip_all",
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                items(domainUnits, key = { it.id }) { unit ->
                    HubUnitCard(
                        unit = unit,
                        uiState = uiState,
                        isSpeaking = isSpeaking,
                        onOpenUnit = onOpenUnit,
                        onSpeak = onSpeak,
                        onStopSpeaking = onStopSpeaking
                    )
                }
            }
        } else {
            // TAB 1: SUCHEN — Clean search + quick status filter chips
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 680.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("hub_search_input"),
                        label = { Text("Thema suchen (z. B. Notruf, Geld, Bus)") },
                        leadingIcon = {
                            Icon(Icons.Filled.Search, contentDescription = "Suchen")
                        },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(onClick = { searchQuery = "" }) {
                                    Icon(Icons.Filled.Clear, contentDescription = "Suche leeren")
                                }
                            }
                        },
                        singleLine = true,
                        shape = MaterialTheme.shapes.medium
                    )

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(HubSearchFilter.entries) { filter ->
                            FilterChip(
                                selected = searchFilter == filter,
                                onClick = { searchFilter = filter },
                                label = { Text(filter.label) },
                                modifier = Modifier.testTag("hub_filter_${filter.name.lowercase()}")
                            )
                        }
                    }

                    Text(
                        text = "${searchUnits.size} passende Lerneinheiten",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (searchUnits.isEmpty()) {
                item {
                    AccessibleCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    ) {
                        Text(
                            text = "Keine passenden Lerneinheiten gefunden. Lösche den Suchbegriff oder wähle „Alle“.",
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            } else {
                items(searchUnits, key = { it.id }) { unit ->
                    HubUnitCard(
                        unit = unit,
                        uiState = uiState,
                        isSpeaking = isSpeaking,
                        onOpenUnit = onOpenUnit,
                        onSpeak = onSpeak,
                        onStopSpeaking = onStopSpeaking
                    )
                }
            }
        }

        item { Spacer(Modifier.height(24.dp)) }
    }
}

@Composable
private fun HubUnitCard(
    unit: LearningUnit,
    uiState: LernWegUiState,
    isSpeaking: Boolean,
    onOpenUnit: (String) -> Unit,
    onSpeak: (String) -> Unit,
    onStopSpeaking: () -> Unit
) {
    val a11y = LocalAccessibilityUiConfig.current
    val domain = CurriculumRegistry.getDomain(unit.domainId)
    val progress = uiState.unitProgressMap[unit.id]
    val masteryFraction = AdaptiveLearningEngine.computeUnitMasteryFraction(unit, progress)
    val masteredCount = progress?.masteredTaskIds?.count { id -> unit.tasks.any { it.id == id } } ?: 0
    val reviewCount = progress?.reviewTaskIds?.size ?: 0

    AccessibleCard(
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 680.dp)
            .testTag("unit_card_${unit.id}"),
        onClick = { onOpenUnit(unit.id) }
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (domain != null) {
                DomainBadgeCircle(
                    iconKey = domain.iconKey,
                    accentColor = domain.accentColor,
                    sizeDp = 42
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Einheit ${unit.number} • ${domain?.shortTitle ?: ""}",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = unit.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = unit.subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            SpeakButton(
                textToSpeak = "Einheit ${unit.number}: ${unit.title}. ${unit.subtitle}",
                ttsEnabled = uiState.profile.ttsEnabled,
                isSpeaking = isSpeaking,
                onSpeak = onSpeak,
                onStop = onStopSpeaking,
                label = "",
                compact = true,
                testTag = "unit_speak_${unit.id}"
            )
        }

        Spacer(Modifier.height(10.dp))
        MasteryProgressBar(
            progress = masteryFraction,
            label = "Aufgaben-Pool",
            detail = "$masteredCount / ${unit.tasks.size}",
            accentColor = if (a11y.highContrast) MaterialTheme.colorScheme.primary else (domain?.accentColor ?: MaterialTheme.colorScheme.primary)
        )

        if (reviewCount > 0 || progress?.everydayMissionDone == true) {
            Spacer(Modifier.height(8.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (reviewCount > 0) {
                    Surface(
                        shape = MaterialTheme.shapes.small,
                        color = MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Refresh,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "$reviewCount zum Wiederholen",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                    }
                }
                if (progress?.everydayMissionDone == true) {
                    Surface(
                        shape = MaterialTheme.shapes.small,
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = null,
                                tint = SuccessGreen,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "Alltag erledigt",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                }
            }
        }
    }
}
