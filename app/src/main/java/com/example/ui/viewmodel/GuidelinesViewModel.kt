package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.model.*
import com.example.data.repository.BookmarkRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class GuidelinesViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: BookmarkRepository

    init {
        val database = AppDatabase.getDatabase(application)
        repository = BookmarkRepository(database.bookmarkDao())
    }

    // Filters
    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _selectedAudience = MutableStateFlow<TargetAudience?>(null)
    val selectedAudience = _selectedAudience.asStateFlow()

    private val _selectedLevel = MutableStateFlow<EducationLevel?>(null)
    val selectedLevel = _selectedLevel.asStateFlow()

    private val _selectedAxis = MutableStateFlow<StudyAxis?>(null)
    val selectedAxis = _selectedAxis.asStateFlow()

    private val _showBookmarksOnly = MutableStateFlow(false)
    val showBookmarksOnly = _showBookmarksOnly.asStateFlow()

    // Database Bookmarks state
    val bookmarks = repository.allBookmarks.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // Filtered Guidelines
    val filteredGuidelines = combine(
        combine(searchQuery, selectedAudience, selectedLevel) { q, aud, lvl ->
            Triple(q, aud, lvl)
        },
        combine(selectedAxis, showBookmarksOnly, bookmarks) { ax, bkn, bkl ->
            Triple(ax, bkn, bkl)
        }
    ) { group1, group2 ->
        val query = group1.first
        val audience = group1.second
        val level = group1.third
        
        val axis = group2.first
        val bookmarksOnly = group2.second
        val bookmarksList = group2.third

        GuidelinesData.items.filter { item ->
            // Search filter
            val matchesQuery = query.isEmpty() ||
                    item.title.contains(query, ignoreCase = true) ||
                    item.summary.contains(query, ignoreCase = true) ||
                    item.fullText.contains(query, ignoreCase = true)

            // Audience filter
            val matchesAudience = audience == null ||
                    item.target == audience ||
                    item.target == TargetAudience.AMBOS ||
                    (audience == TargetAudience.PROFESSOR && item.target == TargetAudience.AMBOS) ||
                    (audience == TargetAudience.ESTUDANTE && item.target == TargetAudience.AMBOS)

            // Level filter
            val matchesLevel = level == null ||
                    item.level == level ||
                    item.level == EducationLevel.TODOS

            // Axis filter
            val matchesAxis = axis == null || item.axis == axis

            // Bookmarks only filter
            val isBookmarked = bookmarksList.any { it.recommendationId == item.id && it.isBookmarked }
            val matchesBookmarksOnly = !bookmarksOnly || isBookmarked

            matchesQuery && matchesAudience && matchesLevel && matchesAxis && matchesBookmarksOnly
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = GuidelinesData.items
    )

    // Note in-progress editing
    private val _noteEditingState = MutableStateFlow<Map<String, String>>(emptyMap())
    val noteEditingState = _noteEditingState.asStateFlow()

    fun updateEditingNote(recommendationId: String, text: String) {
        _noteEditingState.update { current ->
            current + (recommendationId to text)
        }
    }

    // Toggle Bookmarking
    fun toggleBookmark(id: String) {
        viewModelScope.launch {
            repository.toggleBookmark(id)
        }
    }

    // Save personal notes
    fun saveNote(id: String, note: String) {
        viewModelScope.launch {
            repository.saveNote(id, note)
        }
    }

    // Reset filters
    fun clearFilters() {
        _searchQuery.value = ""
        _selectedAudience.value = null
        _selectedLevel.value = null
        _selectedAxis.value = null
        _showBookmarksOnly.value = false
    }

    fun setAudience(audience: TargetAudience?) {
        _selectedAudience.value = audience
    }

    fun setLevel(level: EducationLevel?) {
        _selectedLevel.value = level
    }

    fun setAxis(axis: StudyAxis?) {
        _selectedAxis.value = axis
    }

    fun setShowBookmarksOnly(show: Boolean) {
        _showBookmarksOnly.value = show
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    // Quiz / Scenarios Area
    data class QuizQuestion(
        val id: Int,
        val scenario: String,
        val options: List<String>,
        val correctAnswerIndex: Int,
        val explanation: String
    )

    val quizQuestions = listOf(
        QuizQuestion(
            id = 1,
            scenario = "O professor de Língua Portuguesa decide copiar e colar as redações completas de seus alunos em uma inteligência artificial pública na internet para obter notas automáticas rápidas e lançá-las no sistema de notas escolar municipal.",
            options = listOf(
                "Isso é recomendado, pois otimiza o tempo burocrático e acelera as entregas.",
                "Isso é proibido, pois viola a LGPD ao expor dados e produções autorais de estudantes na IA externa, além de abdicar do juízo avaliativo humano.",
                "Isso é permitido, desde que o criador não anexe dados pessoais dos alunos na pasta ou informe à equipe diretiva."
            ),
            correctAnswerIndex = 1,
            explanation = "Excelente resposta! De acordo com as diretrizes da SEED/PR, inserir produções discentes em IAs públicas externas viola a segurança, o ECA Digital(Lei 15.211/2025) e a LGPD. Além de que avaliações subjetivas devem contar obrigatoriamente com supervisão puramente humana significativa."
        ),
        QuizQuestion(
            id = 2,
            scenario = "Um aluno do Ensino Médio está com dificuldades para resumir um livro clássico de Sociologia. Ele entra no Gemini com sua conta educacional homologada e pede: 'Explique o conceito de Solidariedade Mecânica de Durkheim com exemplos do cotidiano escolar'.",
            options = listOf(
                "Isso é recomendado, pois o estudante está usando a IA regulada como mentora intelectual de apoio para sanar dúvidas e compreender temas complexos, exercendo autonomia.",
                "Isso é proibido, pois qualquer uso de ferramentas de IA no Ensino Médio é considerado descarga cognitiva prejudicial.",
                "Isso é inadequado, o estudante deveria apenas ler um livro físico de 300 páginas sem auxílio tecnológico digital."
            ),
            correctAnswerIndex = 0,
            explanation = "Corretíssimo! Utilizar a Inteligência Artificial sob função de mentoria e tutoria de reforço é estimulado, pois potencializa a compreensão lógica. O que deve ser combatido é o plágio liso de respostas prontas no dever escolar."
        ),
        QuizQuestion(
            id = 3,
            scenario = "A coordenação pedagógica planeja instalar um programa eletrônico de 'Detecção de Redações por IA' para verificar autoria de textos e punir severamente os estudantes cujas produções excederem 30% de similaridade sintética.",
            options = listOf(
                "Caminho adequado, pois combate o plágio robótico de forma implacável e limpa a escola de fraudes digitais.",
                "Caminho desaconselhado, devido à alta taxa de falsos positivos desses detectores que acusam redações humanas normais de robóticas, gerando avaliações injustas.",
                "Caminho opcional, bastando que a escola compre o software mais caro disponível no comércio."
            ),
            correctAnswerIndex = 1,
            explanation = "Exatamente! Estudos técnicos confirmam que softwares detectores de IA são imprecisos, geram graves injustiças e calúnias escolares. Recomenda-se pactuar acordos honestos com estudantes e exigir transparência nos prompts."
        )
    )

    private val _selectedAnswers = MutableStateFlow<Map<Int, Int>>(emptyMap())
    val selectedAnswers = _selectedAnswers.asStateFlow()

    fun answerQuestion(questionId: Int, optionIndex: Int) {
        _selectedAnswers.update { current ->
            current + (questionId to optionIndex)
        }
    }

    fun resetQuiz() {
        _selectedAnswers.value = emptyMap()
    }
}
