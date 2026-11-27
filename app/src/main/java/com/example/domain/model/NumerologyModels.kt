package com.example.domain.model

enum class ThemeMode {
    SYSTEM,
    DARK,
    LIGHT
}

enum class VibrationPolarity(val label: String) {
    FORTUNATE("خوش‌یمن"),
    BALANCED("متعادل"),
    KARMIC("آزمون کارمیک"),
    WARNING("هشداردهنده")
}

data class SingleNumberInterpretation(
    val number: Int,
    val planet: String,
    val archetype: String,
    val element: String,
    val zodiacPeriod: String,
    val cheiroAxiom: String,
    val overview: String,
    val positiveTraits: String,
    val negativeTraits: String,
    val characterAndMind: String,
    val callingAndFortune: String,
    val loveAndCompanionship: String,
    val healthGuidance: String,
    val favorableDates: List<Int>,
    val luckyDays: List<String>,
    val signatureColors: List<String>,
    val gemstones: List<String>,
    val harmoniousNumbers: List<Int>,
    val neutralNumbers: List<Int>,
    val challengingNumbers: List<Int>
)

data class CompoundNumberInterpretation(
    val number: Int,
    val rootNumber: Int,
    val borrowedFrom: Int? = null,
    val title: String,
    val esotericSymbol: String,
    val polarity: VibrationPolarity,
    val summary: String,
    val detailedInterpretation: String,
    val counsel: String
)

data class ChaldeanLetterValue(
    val letter: Char,
    val value: Int? // null for spaces
)

data class ReductionStep(
    val expression: String,
    val result: Int
)

data class NameCalculation(
    val rawName: String,
    val letters: List<ChaldeanLetterValue>,
    val compoundTotal: Int,
    val bookMappedCompound: Int,
    val singleNumber: Int,
    val reductionSteps: List<ReductionStep>,
    val firstWordCompound: Int?,
    val firstWordSingle: Int?
)

data class NumerologyReading(
    val day: Int,
    val month: Int,
    val year: Int,
    val psychicSingle: Int,
    val psychicCompound: Int?,
    val psychicSteps: List<ReductionStep>,
    val lifePathCompound: Int,
    val lifePathBookCompound: Int,
    val lifePathSingle: Int,
    val lifePathSteps: List<ReductionStep>,
    val nameCalculation: NameCalculation?,
    val zodiacPeriodNote: String,
    val internalAlignment: String,
    val importantAges: List<Int>,
    val upcomingImportantYears: List<Int>,
    val favorableDates: List<Int>,
    val luckyDays: List<String>,
    val signatureColors: List<String>,
    val gemstones: List<String>
)

enum class AffinityLevel(val label: String) {
    HARMONIOUS("هم‌آوا و سازگار"),
    COMPLEMENTARY("مکمل و متعادل"),
    CHALLENGING("چالش‌برانگیز")
}

data class CompatibilityReport(
    val personAName: String,
    val personBName: String,
    val personAReading: NumerologyReading,
    val personBReading: NumerologyReading,
    val psychicAffinity: AffinityLevel,
    val lifePathAffinity: AffinityLevel,
    val nameAffinity: AffinityLevel?,
    val overallScore: Int,
    val title: String,
    val summary: String,
    val sharedFavorableDates: List<Int>,
    val guidance: String
)
