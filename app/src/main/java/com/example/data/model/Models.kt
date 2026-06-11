package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class TargetAudience(val displayName: String) {
    PROFESSOR("Professor"),
    ESTUDANTE("Estudante"),
    GESTOR("Gestor / NRE"),
    AMBOS("Professores e Estudantes")
}

enum class EducationLevel(val displayName: String, val description: String) {
    INFANTIL("Educação Infantil", "Planejado para 0 a 5 anos. Foco em brincadeiras e atividades desplugadas."),
    FUNDAMENTAL_INICIAIS("Fund. - Anos Iniciais", "Planejado para 6 a 10 anos. Uso lúdico desplugado e introdução a algoritmos."),
    FUNDAMENTAL_FINAIS("Fund. - Anos Finais", "Planejado para 11 a 14 anos. Uso mediado e introdução a LLMs recomendada a partir dos 13 anos."),
    MEDIO("Ensino Médio", "Planejado para 15 a 18 anos. Autorregulação, aprofundamento técnico e uso crítico."),
    TODOS("Todos os Níveis", "Aplicável de forma geral a todas as etapas e níveis da Educação Básica.")
}

enum class StudyAxis(val displayName: String, val iconName: String) {
    ETICA_LEGAL("Diretrizes Éticas, Legais & Gestão de Riscos", "gavel"),
    LETRAMENTO_COMPUTACIONAL("Letramento Computacional & Algorítmico", "code"),
    LETRAMENTO_DIGITAL("Letramento Digital & Informacional", "language"),
    IMPACTOS_SOCIAIS("Impactos Sociais, Ambientais & Trabalho", "public")
}

data class Recommendation(
    val id: String,
    val title: String,
    val target: TargetAudience,
    val level: EducationLevel,
    val axis: StudyAxis,
    val summary: String,
    val fullText: String,
    val legalBasis: String = "",
    val actionTips: List<String> = emptyList(),
    val isCriticalWarning: Boolean = false
)

@Entity(tableName = "bookmarks")
data class Bookmark(
    @PrimaryKey val recommendationId: String,
    val isBookmarked: Boolean = true,
    val userNote: String = "",
    val lastUpdated: Long = System.currentTimeMillis()
)
