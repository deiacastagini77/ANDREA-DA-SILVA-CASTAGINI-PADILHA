package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.*
import com.example.ui.viewmodel.GuidelinesViewModel
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GuidelinesScreen(
    viewModel: GuidelinesViewModel,
    modifier: Modifier = Modifier
) {
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val selectedAudience by viewModel.selectedAudience.collectAsStateWithLifecycle()
    val selectedLevel by viewModel.selectedLevel.collectAsStateWithLifecycle()
    val selectedAxis by viewModel.selectedAxis.collectAsStateWithLifecycle()
    val showBookmarksOnly by viewModel.showBookmarksOnly.collectAsStateWithLifecycle()
    val filteredGuidelines by viewModel.filteredGuidelines.collectAsStateWithLifecycle()
    val bookmarks by viewModel.bookmarks.collectAsStateWithLifecycle()
    val noteEditingMap by viewModel.noteEditingState.collectAsStateWithLifecycle()

    var activeTab by remember { mutableStateOf(0) }
    var selectedGuidelineForDetail by remember { mutableStateOf<Recommendation?>(null) }
    val clipboardManager = LocalClipboardManager.current
    val context = LocalContext.current

    // Background Container
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            
            // Header Brand Banner
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.primaryContainer)
                    .padding(horizontal = 20.dp, vertical = 24.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Default.Home,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier
                            .size(36.dp)
                            .padding(end = 6.dp)
                    )
                    Column {
                        Text(
                            text = "DIRETRIZES DE IA",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary,
                                letterSpacing = 2.sp
                            )
                        )
                        Text(
                            text = "Guia IA SEED Paraná",
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        )
                    }
                }
                Text(
                    text = "Adoção ética, segura e pedagógica da Inteligência Artificial baseada no referencial oficial da Rede Estadual de Ensino.",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                    ),
                    modifier = Modifier.padding(top = 8.dp)
                )
            }

            // Tab Bar Switcher
            TabRow(
                selectedTabIndex = activeTab,
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.primary,
                modifier = Modifier.fillMaxWidth()
            ) {
                Tab(
                    selected = activeTab == 0,
                    onClick = { activeTab = 0 },
                    text = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Search, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Explorar", fontWeight = FontWeight.Bold)
                        }
                    },
                    modifier = Modifier.testTag("tab_explore")
                )
                Tab(
                    selected = activeTab == 1,
                    onClick = { activeTab = 1 },
                    text = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Simulado", fontWeight = FontWeight.Bold)
                        }
                    },
                    modifier = Modifier.testTag("tab_quiz")
                )
                Tab(
                    selected = activeTab == 2,
                    onClick = { activeTab = 2 },
                    text = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Info, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Mandala", fontWeight = FontWeight.Bold)
                        }
                    },
                    modifier = Modifier.testTag("tab_mandala")
                )
            }

            // Tabs Content
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f)
            ) {
                when (activeTab) {
                    0 -> ExploreGuidelinesTab(
                        searchQuery = searchQuery,
                        selectedAudience = selectedAudience,
                        selectedLevel = selectedLevel,
                        selectedAxis = selectedAxis,
                        showBookmarksOnly = showBookmarksOnly,
                        filteredGuidelines = filteredGuidelines,
                        bookmarks = bookmarks,
                        onSearchChange = { viewModel.setSearchQuery(it) },
                        onAudienceChange = { viewModel.setAudience(it) },
                        onLevelChange = { viewModel.setLevel(it) },
                        onAxisChange = { viewModel.setAxis(it) },
                        onBookmarksOnlyChange = { viewModel.setShowBookmarksOnly(it) },
                        onClearFilters = { viewModel.clearFilters() },
                        onGuidelineSelect = { selectedGuidelineForDetail = it },
                        onBookmarkToggle = { viewModel.toggleBookmark(it) }
                    )
                    1 -> ReflectiveQuizTab(
                        viewModel = viewModel
                    )
                    2 -> MandalaAboutTab(
                        onCopyDeclaration = {
                            clipboardManager.setText(AnnotatedString(it))
                        }
                    )
                }
            }
        }

        // Details Modal Dialog
        if (selectedGuidelineForDetail != null) {
            val recommendation = selectedGuidelineForDetail!!
            val bookmarkedObj = bookmarks.find { it.recommendationId == recommendation.id }
            val isCurrentlyBookmarked = bookmarkedObj?.isBookmarked == true
            val savedNoteText = bookmarkedObj?.userNote ?: ""
            
            // Set editing note context
            val currentEditText = noteEditingMap[recommendation.id] ?: savedNoteText

            DetailDialog(
                recommendation = recommendation,
                isBookmarked = isCurrentlyBookmarked,
                noteText = currentEditText,
                onDismiss = { selectedGuidelineForDetail = null },
                onBookmarkToggle = { viewModel.toggleBookmark(recommendation.id) },
                onNoteTextChange = { viewModel.updateEditingNote(recommendation.id, it) },
                onSaveNote = { viewModel.saveNote(recommendation.id, currentEditText) }
            )
        }
    }
}

@Composable
fun ExploreGuidelinesTab(
    searchQuery: String,
    selectedAudience: TargetAudience?,
    selectedLevel: EducationLevel?,
    selectedAxis: StudyAxis?,
    showBookmarksOnly: Boolean,
    filteredGuidelines: List<Recommendation>,
    bookmarks: List<Bookmark>,
    onSearchChange: (String) -> Unit,
    onAudienceChange: (TargetAudience?) -> Unit,
    onLevelChange: (EducationLevel?) -> Unit,
    onAxisChange: (StudyAxis?) -> Unit,
    onBookmarksOnlyChange: (Boolean) -> Unit,
    onClearFilters: () -> Unit,
    onGuidelineSelect: (Recommendation) -> Unit,
    onBookmarkToggle: (String) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        
        // Filter Controls Board
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                
                // Search Field
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = onSearchChange,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("search_field"),
                    placeholder = { Text("Pesquisar nas orientações...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { onSearchChange("") }) {
                                Icon(Icons.Default.Close, contentDescription = "Clear")
                            }
                        }
                    },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surface
                    )
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Scrollable filters
                Text(
                    text = "Público-Alvo:",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurfaceVariant)
                )
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.padding(vertical = 4.dp)
                ) {
                    item {
                        FilterChip(
                            selected = selectedAudience == null,
                            onClick = { onAudienceChange(null) },
                            label = { Text("Todos") }
                        )
                    }
                    items(TargetAudience.values()) { audience ->
                        if (audience != TargetAudience.AMBOS) {
                            FilterChip(
                                selected = selectedAudience == audience,
                                onClick = { onAudienceChange(audience) },
                                label = { Text(audience.displayName) }
                            )
                        }
                    }
                    item {
                        FilterChip(
                            selected = showBookmarksOnly,
                            onClick = { onBookmarksOnlyChange(!showBookmarksOnly) },
                            label = { Text("Salvos ⭐") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Nível de Ensino:",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurfaceVariant)
                )
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.padding(vertical = 4.dp)
                ) {
                    item {
                        FilterChip(
                            selected = selectedLevel == null,
                            onClick = { onLevelChange(null) },
                            label = { Text("Todos os Níveis") }
                        )
                    }
                    items(EducationLevel.values()) { level ->
                        if (level != EducationLevel.TODOS) {
                            FilterChip(
                                selected = selectedLevel == level,
                                onClick = { onLevelChange(level) },
                                label = { Text(level.displayName) }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Eixo Temático:",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurfaceVariant)
                )
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.padding(vertical = 4.dp)
                ) {
                    item {
                        FilterChip(
                            selected = selectedAxis == null,
                            onClick = { onAxisChange(null) },
                            label = { Text("Ver Todos os Eixos") }
                        )
                    }
                    items(StudyAxis.values()) { axis ->
                        FilterChip(
                            selected = selectedAxis == axis,
                            onClick = { onAxisChange(axis) },
                            label = { Text(axis.displayName) },
                            leadingIcon = {
                                Icon(
                                    imageVector = when (axis) {
                                        StudyAxis.ETICA_LEGAL -> Icons.Default.Info
                                        StudyAxis.LETRAMENTO_COMPUTACIONAL -> Icons.Default.Info
                                        StudyAxis.LETRAMENTO_DIGITAL -> Icons.Default.Info
                                        StudyAxis.IMPACTOS_SOCIAIS -> Icons.Default.Info
                                    },
                                    contentDescription = null,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        )
                    }
                }

                // Selected indicator & Clear button
                if (selectedAudience != null || selectedLevel != null || selectedAxis != null || showBookmarksOnly || searchQuery.isNotEmpty()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Filtros Ativos",
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontStyle = FontStyle.Italic,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        )
                        Button(
                            onClick = onClearFilters,
                            colors = ButtonDefaults.textButtonColors(),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 2.dp),
                            modifier = Modifier.height(32.dp).testTag("clear_filters_button")
                        ) {
                            Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Limpar Filtros", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }
        }

        // List Header Count
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${filteredGuidelines.size} recomendações encontradas",
                style = MaterialTheme.typography.labelMedium.copy(color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f))
            )
        }

        if (filteredGuidelines.isEmpty()) {
            EmptyResultsSearch(onReset = onClearFilters)
        } else {
            // LazyColumn list of Guideline Cards
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(filteredGuidelines) { recommendation ->
                    val isSaved = bookmarks.any { it.recommendationId == recommendation.id && it.isBookmarked }
                    val hasNotes = bookmarks.find { it.recommendationId == recommendation.id }?.userNote?.isNotEmpty() == true

                    GuidelineCard(
                        recommendation = recommendation,
                        isSaved = isSaved,
                        hasNotes = hasNotes,
                        onCardClick = { onGuidelineSelect(recommendation) },
                        onBookmarkClick = { onBookmarkToggle(recommendation.id) }
                    )
                }
            }
        }
    }
}

@Composable
fun GuidelineCard(
    recommendation: Recommendation,
    isSaved: Boolean,
    hasNotes: Boolean,
    onCardClick: () -> Unit,
    onBookmarkClick: () -> Unit
) {
    ElevatedCard(
        onClick = onCardClick,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("guideline_card_${recommendation.id}"),
        colors = CardDefaults.elevatedCardColors(
            containerColor = if (recommendation.isCriticalWarning) {
                MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.15f)
            } else {
                MaterialTheme.colorScheme.surface
            }
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Badges row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            color = when (recommendation.axis) {
                                StudyAxis.ETICA_LEGAL -> MaterialTheme.colorScheme.primaryContainer
                                StudyAxis.LETRAMENTO_COMPUTACIONAL -> MaterialTheme.colorScheme.secondaryContainer
                                StudyAxis.LETRAMENTO_DIGITAL -> MaterialTheme.colorScheme.tertiaryContainer
                                StudyAxis.IMPACTOS_SOCIAIS -> MaterialTheme.colorScheme.surfaceVariant
                            },
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = recommendation.axis.displayName.split(" ")[0],
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        
                        Surface(
                            color = MaterialTheme.colorScheme.outlineVariant,
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = recommendation.target.displayName,
                                style = MaterialTheme.typography.labelSmall,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                }
                
                // Bookmark star
                IconButton(
                    onClick = onBookmarkClick,
                    modifier = Modifier.size(28.dp).testTag("bookmark_${recommendation.id}")
                ) {
                    Icon(
                        imageVector = if (isSaved) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Salvar Diretriz",
                        tint = if (isSaved) Color(0xFFBA1A1A) else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Title
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (recommendation.isCriticalWarning) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = "Aviso Impeditivo",
                        tint = MaterialTheme.colorScheme.error,
                        modifier = Modifier
                            .padding(end = 6.dp)
                            .size(18.dp)
                    )
                }
                Text(
                    text = recommendation.title,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = if (recommendation.isCriticalWarning) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Summary text
            Text(
                text = recommendation.summary,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f),
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )

            // Flags bar (Critical, level, notes existence)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Applicability Level Badge
                Text(
                    text = "Nível: ${recommendation.level.displayName}",
                    style = MaterialTheme.typography.labelSmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)),
                )

                if (hasNotes) {
                    Surface(
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(4.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Edit,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(10.dp)
                            )
                            Spacer(modifier = Modifier.width(3.dp))
                            Text(
                                "Com Anotações",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = MaterialTheme.colorScheme.primary,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun EmptyResultsSearch(onReset: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(40.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.Info,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.3f),
            modifier = Modifier.size(54.dp)
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Nenhuma diretriz encontrada",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            textAlign = TextAlign.Center
        )
        Text(
            text = "Altere os termos de busca ou redefina os filtros do painel superior para obter mais resultados.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 6.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onReset) {
            Text("Limpar Todos os Filtros")
        }
    }
}

@Composable
fun DetailDialog(
    recommendation: Recommendation,
    isBookmarked: Boolean,
    noteText: String,
    onDismiss: () -> Unit,
    onBookmarkToggle: () -> Unit,
    onNoteTextChange: (String) -> Unit,
    onSaveNote: () -> Unit
) {
    var isSavingEffect by remember { mutableStateOf(false) }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.85f),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                // Header with title & close button
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = if (recommendation.isCriticalWarning) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = if (recommendation.isCriticalWarning) "IMPEDITIVO / RISCO" else recommendation.axis.displayName,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = if (recommendation.isCriticalWarning) MaterialTheme.colorScheme.onErrorContainer else MaterialTheme.colorScheme.onPrimaryContainer
                            ),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }

                    Row {
                        IconButton(onClick = onBookmarkToggle) {
                            Icon(
                                imageVector = if (isBookmarked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                contentDescription = "Salvar Diretriz",
                                tint = if (isBookmarked) Color(0xFFBA1A1A) else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        IconButton(onClick = onDismiss) {
                            Icon(imageVector = Icons.Default.Close, contentDescription = "Fechar")
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Scrollable Content
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // Recommendation title
                    item {
                        Text(
                            text = recommendation.title,
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                            color = if (recommendation.isCriticalWarning) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
                        )
                    }

                    // Metadata row
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Column(modifier = Modifier.padding(8.dp)) {
                                    Text("PÚBLICO-ALVO", style = MaterialTheme.typography.labelSmall, fontStyle = FontStyle.Italic)
                                    Text(recommendation.target.displayName, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold))
                                }
                            }
                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Column(modifier = Modifier.padding(8.dp)) {
                                    Text("NÍVEL RECOMENDADO", style = MaterialTheme.typography.labelSmall, fontStyle = FontStyle.Italic)
                                    Text(recommendation.level.displayName, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold))
                                }
                            }
                        }
                    }

                    // Warning banner if critical
                    if (recommendation.isCriticalWarning) {
                        item {
                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.5f)),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.error)
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Warning,
                                        contentDescription = "Aviso Crucial",
                                        tint = MaterialTheme.colorScheme.error,
                                        modifier = Modifier.size(24.dp)
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text(
                                        text = "ATENÇÃO: Este uso é rotulado como IMPEDITIVO ou ALTAMENTE DESACONSELHÁVEL pelas diretrizes da SEED/PR.",
                                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onErrorContainer)
                                    )
                                }
                            }
                        }
                    }

                    // Full Text Description
                    item {
                        Column {
                            Text(
                                "Fundamentação Pedagógica:",
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = recommendation.fullText,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                lineHeight = 20.sp
                            )
                        }
                    }

                    // Legal Basis Section
                    if (recommendation.legalBasis.isNotEmpty()) {
                        item {
                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.2f)),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Info,
                                        contentDescription = "Legal Basis",
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column {
                                        Text(
                                            "Apoio e Respeito aos Marcos Legais:",
                                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                        )
                                        Text(
                                            text = recommendation.legalBasis,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Clear Actions list checklist
                    if (recommendation.actionTips.isNotEmpty()) {
                        item {
                            Column {
                                Text(
                                    "Conselhos de Ação & Práticas recomendadas:",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    recommendation.actionTips.forEach { tip ->
                                        Row(
                                            verticalAlignment = Alignment.Top,
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Check,
                                                contentDescription = null,
                                                tint = MaterialTheme.colorScheme.secondary,
                                                modifier = Modifier
                                                    .size(16.dp)
                                                    .padding(top = 2.dp)
                                            )
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text(
                                                text = tip,
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Personal Notebook Zone (Room PERSISTENCE)
                    item {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Default.Edit,
                                            contentDescription = "My Notes",
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            "Meu Bloco de Notas:",
                                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                                        )
                                    }

                                    if (noteText.isNotEmpty()) {
                                        Text(
                                            "Modificado",
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                color = MaterialTheme.colorScheme.primary,
                                                fontStyle = FontStyle.Italic
                                            )
                                        )
                                    }
                                }
                                Text(
                                    text = "Salve anotações, reflexões pessoais ou de aula associadas a esta diretriz.",
                                    style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant),
                                    modifier = Modifier.padding(bottom = 8.dp)
                                )

                                OutlinedTextField(
                                    value = noteText,
                                    onValueChange = onNoteTextChange,
                                    placeholder = { Text("Escreva algo ou planeje sua atividade com IA aqui...", fontSize = 13.sp) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(110.dp)
                                        .testTag("notes_textfield_${recommendation.id}"),
                                    textStyle = TextStyle(fontSize = 13.sp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedContainerColor = MaterialTheme.colorScheme.surface,
                                        unfocusedContainerColor = MaterialTheme.colorScheme.surface
                                    )
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Button(
                                    onClick = {
                                        onSaveNote()
                                        isSavingEffect = true
                                    },
                                    modifier = Modifier
                                        .align(Alignment.End)
                                        .testTag("save_notes_button_${recommendation.id}"),
                                    shape = RoundedCornerShape(8.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                                ) {
                                    Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(14.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Salvar Anotação", fontSize = 12.sp)
                                }
                            }
                        }
                    }
                }

                // Alert when saved notes
                AnimatedVisibility(visible = isSavingEffect) {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp)
                            .clickable { isSavingEffect = false },
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(8.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = MaterialTheme.colorScheme.onPrimaryContainer, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Anotações guardadas localmente!", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onPrimaryContainer)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ReflectiveQuizTab(
    viewModel: GuidelinesViewModel
) {
    val selectedAnswers by viewModel.selectedAnswers.collectAsStateWithLifecycle()
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Area Banner
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(44.dp)
                )
                Spacer(modifier = Modifier.width(14.dp))
                Column {
                    Text(
                        "Dilemas Éticos & Cenários Reais",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                    )
                    Text(
                        "Responda a cenários cotidianos e aprenda o que é correto e seguro perante as normas de IA da SEED-PR.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Quiz items
        viewModel.quizQuestions.forEach { question ->
            val selectedOptionIndex = selectedAnswers[question.id]
            val isAnswered = selectedOptionIndex != null

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
                    .testTag("quiz_scenario_${question.id}"),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Text(
                            text = "ESTUDO DE CASO #${question.id}",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary,
                                letterSpacing = 1.sp
                            )
                        )
                        if (isAnswered) {
                            val correct = selectedOptionIndex == question.correctAnswerIndex
                            Surface(
                                color = if (correct) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.errorContainer,
                                shape = RoundedCornerShape(4.dp)
                            ) {
                                Text(
                                    text = if (correct) "CORRETO" else "EQUIVOCADO",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = if (correct) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onErrorContainer
                                    ),
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = question.scenario,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.onSurface,
                        lineHeight = 20.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Options list
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        question.options.forEachIndexed { index, option ->
                            val isSelected = selectedOptionIndex == index
                            val isCorrectAlternative = index == question.correctAnswerIndex

                            val containerColor = when {
                                !isAnswered -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
                                isSelected && isCorrectAlternative -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
                                isSelected && !isCorrectAlternative -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.3f)
                                isCorrectAlternative -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.15f)
                                else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.1f)
                            }

                            val borderColor = when {
                                !isAnswered -> MaterialTheme.colorScheme.outlineVariant
                                isSelected && isCorrectAlternative -> MaterialTheme.colorScheme.primary
                                isSelected && !isCorrectAlternative -> MaterialTheme.colorScheme.error
                                isCorrectAlternative -> MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
                                else -> MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                            }

                            Surface(
                                onClick = {
                                    if (!isAnswered) {
                                        viewModel.answerQuestion(question.id, index)
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("scenario_${question.id}_option_$index"),
                                shape = RoundedCornerShape(8.dp),
                                color = containerColor,
                                border = BorderStroke(1.dp, borderColor)
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    RadioButton(
                                        selected = isSelected,
                                        onClick = {
                                            if (!isAnswered) {
                                                viewModel.answerQuestion(question.id, index)
                                            }
                                        },
                                        enabled = !isAnswered,
                                        colors = RadioButtonDefaults.colors(
                                            selectedColor = if (isCorrectAlternative) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                                        )
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = option,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }

                    // Explanation field
                    if (isAnswered) {
                        Spacer(modifier = Modifier.height(14.dp))
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.1f)),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Info,
                                        contentDescription = "Explicação SEED",
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        "Fundamentação Técnica:",
                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = question.explanation,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    lineHeight = 16.sp
                                )
                            }
                        }
                    }
                }
            }
        }

        // Reset game board
        if (selectedAnswers.isNotEmpty()) {
            Button(
                onClick = { viewModel.resetQuiz() },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp)
                    .testTag("reset_quiz_button"),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
            ) {
                Icon(Icons.Default.Refresh, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Refazer Simulado")
            }
        }
    }
}

@Composable
fun MandalaAboutTab(
    onCopyDeclaration: (String) -> Unit
) {
    var copyStatus by remember { mutableStateOf(false) }
    var expandedMandalaItem by remember { mutableStateOf<String?>(null) }
    
    val declarationOfficialText = "Declaração de Uso de Inteligência Artificial: Este material contou com o suporte de ferramentas de Inteligência Artificial (IA) generativa para fins de síntese de referências, apoio à redação e revisão linguística. Assegura-se que não foram inseridos nos sistemas informações sigilosas da Rede Estadual de Ensino do Paraná, nem dados pessoais identificáveis de estudantes ou da comunidade escolar. A utilização dessas tecnologias ocorreu em estrita conformidade com a Lei Geral de Proteção de Dados (Lei nº 13.709/2018) e com o Estatuto da Criança e do Adolescente (Lei nº 8.069/1990 e atualizações). Ressalta-se que todas as interações e conteúdos gerados foram supervisionados por autores humanos, preservando-se a agência humana e a responsabilidade intelectual. O texto final foi analisado criticamente, revisado e validado pelos autores, que assumem integralmente a responsabilidade pelo teor deste documento, sua aderência aos marcos legais vigentes e sua coerência pedagógica."

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        
        // Introductory Board
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "A Mandala de Aprendizagens da IA",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "A SEED/PR adota o modelo pedagógico proposto nas orientações do MEC para correlacionar o estudo da inteligência artificial à BNCC Computação. O letramento deve ser articulado sobre as três dimensões estruturantes seguintes:",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Column of Interactive Mandala Items
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            
            // Item 1: Mundo Digital
            MandalaExpandableCard(
                title = "1. MUNDO DIGITAL (Segurança & Direitos)",
                subtitle = "Compreender a proteção de dados de menores e privacidade legal.",
                colorTheme = MaterialTheme.colorScheme.primary,
                isExpanded = expandedMandalaItem == "mundo_digital",
                onToggle = {
                    expandedMandalaItem = if (expandedMandalaItem == "mundo_digital") null else "mundo_digital"
                },
                content = {
                    Text(
                        text = "Abrange os Direitos Digitais e o Letramento Digital e Midiático. Esta dimensão orienta o estudante a entender o ciclo de vida de seus dados de rede, o perigo de perfilamento comercial de algoritmos e o direito civil e legal de contestar decisões de máquina autônomas (Explicabilidade).",
                        style = MaterialTheme.typography.bodyMedium,
                        lineHeight = 18.sp
                    )
                }
            )

            // Item 2: Cultura Digital
            MandalaExpandableCard(
                title = "2. CULTURA DIGITAL (Ética & Cidadania)",
                subtitle = "Agir com criticidade e responsabilidade em espaços algorítmicos.",
                colorTheme = MaterialTheme.colorScheme.secondary,
                isExpanded = expandedMandalaItem == "cultura_digital",
                onToggle = {
                    expandedMandalaItem = if (expandedMandalaItem == "cultura_digital") null else "cultura_digital"
                },
                content = {
                    Text(
                        text = "Enforca a cidadania digital e a capacidade de interagir de forma empática no ciberespaço. Combate severamente o assédio, a clonagem de mídias alheias (deepfakes) e busca entender as influências socioeconômicas, desigualdades produtivas globais e sustentabilidade ecológica da IA.",
                        style = MaterialTheme.typography.bodyMedium,
                        lineHeight = 18.sp
                    )
                }
            )

            // Item 3: Pensamento Computacional
            MandalaExpandableCard(
                title = "3. PENSAMENTO COMPUTACIONAL (Técnica & Engenharia)",
                subtitle = "Resolver problemas e modelar soluções lógicas e de algoritmo.",
                colorTheme = MaterialTheme.colorScheme.tertiary,
                isExpanded = expandedMandalaItem == "computational",
                onToggle = {
                    expandedMandalaItem = if (expandedMandalaItem == "computational") null else "computational"
                },
                content = {
                    Text(
                        text = "Trabalha o Letramento Computacional. Decompõe problemas em etapas curtas estruturadas lógicas, ensina como as IAs aprendem com dados históricos (Machine Learning), classificação inteligente de padrões probabilísticos e Engenharia de Prompts eficiente.",
                        style = MaterialTheme.typography.bodyMedium,
                        lineHeight = 18.sp
                    )
                }
            )
        }

        // Official Declaration box to copy
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Info, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            "Declaração de Uso de IA Autor",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                    IconButton(onClick = {
                        onCopyDeclaration(declarationOfficialText)
                        copyStatus = true
                    }) {
                        Icon(
                            imageVector = if (copyStatus) Icons.Default.Check else Icons.Default.Share,
                            contentDescription = "Copiar Declaração",
                            tint = if (copyStatus) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Text(
                    text = "A SEED/PR exige que materiais oficiais de docentes e tarefas discentes produzidas com ajuda de IAs tragam anexado formalmente este selo de integridade ética autoral:",
                    style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant),
                    modifier = Modifier.padding(vertical = 8.dp)
                )

                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = declarationOfficialText,
                        style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace, fontSize = 11.sp),
                        modifier = Modifier.padding(10.dp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                if (copyStatus) {
                    Text(
                        text = "✓ Texto copiado para a área de transferência escolar!",
                        style = MaterialTheme.typography.labelSmall.copy(color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold),
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun MandalaExpandableCard(
    title: String,
    subtitle: String,
    colorTheme: Color,
    isExpanded: Boolean,
    onToggle: () -> Unit,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onToggle() },
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, colorTheme.copy(alpha = 0.5f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, color = colorTheme)
                )
                Icon(
                    imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    contentDescription = if (isExpanded) "Recolher" else "Expandir",
                    tint = colorTheme
                )
            }
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant),
                modifier = Modifier.padding(top = 2.dp)
            )

            AnimatedVisibility(
                visible = isExpanded,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Column(modifier = Modifier.padding(top = 12.dp)) {
                    Divider(color = colorTheme.copy(alpha = 0.2f))
                    Spacer(modifier = Modifier.height(8.dp))
                    content()
                }
            }
        }
    }
}
