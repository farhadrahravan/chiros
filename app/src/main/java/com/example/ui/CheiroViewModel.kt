package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.book.CheiroCompoundNumbers
import com.example.data.book.CheiroSingleNumbers
import com.example.data.preferences.UserPreferencesRepository
import com.example.domain.engine.CheiroCalculator
import com.example.domain.model.CompatibilityReport
import com.example.domain.model.CompoundNumberInterpretation
import com.example.domain.model.NumerologyReading
import com.example.domain.model.SingleNumberInterpretation
import com.example.domain.model.ThemeMode
import com.example.domain.model.VibrationPolarity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class BookFilterTab(val label: String) {
    SINGLE("اعداد ساده (1–9)"),
    COMPOUND("اعداد مرکب (10–52)"),
    CHALDEAN("جدول کلدانی (A–Z)")
}

data class CheiroUiState(
    val dayInput: String = "10",
    val monthInput: String = "12",
    val yearInput: String = "1994",
    val fullNameInput: String = "Ada Lovelace",
    val dateError: String? = null,
    val reading: NumerologyReading = CheiroCalculator.calculateReading(10, 12, 1994, "Ada Lovelace"),
    val partnerNameInput: String = "Nikola Tesla",
    val partnerDayInput: String = "10",
    val partnerMonthInput: String = "7",
    val partnerYearInput: String = "1856",
    val partnerDateError: String? = null,
    val compatibilityReport: CompatibilityReport = CheiroCalculator.calculateCompatibility(
        "Ada Lovelace", 10, 12, 1994,
        "Nikola Tesla", 10, 7, 1856
    ),
    val bookFilterTab: BookFilterTab = BookFilterTab.SINGLE,
    val bookSearchQuery: String = "",
    val polarityFilter: VibrationPolarity? = null,
    val matrixTestWord: String = "CHEIRO",
    val themeMode: ThemeMode = ThemeMode.DARK
) {
    val filteredSingles: List<SingleNumberInterpretation>
        get() {
            val q = bookSearchQuery.trim().lowercase()
            if (q.isEmpty()) return CheiroSingleNumbers.all
            return CheiroSingleNumbers.all.filter { item ->
                item.number.toString() == q ||
                    item.planet.lowercase().contains(q) ||
                    item.archetype.lowercase().contains(q) ||
                    item.overview.lowercase().contains(q)
            }
        }

    val filteredCompounds: List<CompoundNumberInterpretation>
        get() {
            val q = bookSearchQuery.trim().lowercase()
            return CheiroCompoundNumbers.all.filter { item ->
                val matchesPolarity = polarityFilter == null || item.polarity == polarityFilter
                val matchesQuery = q.isEmpty() ||
                    item.number.toString().contains(q) ||
                    item.title.lowercase().contains(q) ||
                    item.summary.lowercase().contains(q) ||
                    item.rootNumber.toString() == q
                matchesPolarity && matchesQuery
            }
        }
}

class CheiroViewModel(application: Application) : AndroidViewModel(application) {

    private val prefsRepo = UserPreferencesRepository(application.applicationContext)

    private val _uiState = MutableStateFlow(CheiroUiState())
    val uiState: StateFlow<CheiroUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val saved = prefsRepo.preferencesFlow.first()
            val primaryReading = CheiroCalculator.calculateReading(
                saved.birthDay,
                saved.birthMonth,
                saved.birthYear,
                saved.fullName
            )
            val compat = CheiroCalculator.calculateCompatibility(
                saved.fullName, saved.birthDay, saved.birthMonth, saved.birthYear,
                saved.partnerName, saved.partnerDay, saved.partnerMonth, saved.partnerYear
            )
            _uiState.update {
                it.copy(
                    dayInput = saved.birthDay.toString(),
                    monthInput = saved.birthMonth.toString(),
                    yearInput = saved.birthYear.toString(),
                    fullNameInput = saved.fullName,
                    reading = primaryReading,
                    partnerNameInput = saved.partnerName,
                    partnerDayInput = saved.partnerDay.toString(),
                    partnerMonthInput = saved.partnerMonth.toString(),
                    partnerYearInput = saved.partnerYear.toString(),
                    compatibilityReport = compat,
                    themeMode = saved.themeMode
                )
            }
        }
    }

    fun updateBirthDateParts(day: String, month: String, year: String) {
        val cleanDay = day.filter { it.isDigit() }.take(2)
        val cleanMonth = month.filter { it.isDigit() }.take(2)
        val cleanYear = year.filter { it.isDigit() }.take(4)

        val d = cleanDay.toIntOrNull()
        val m = cleanMonth.toIntOrNull()
        val y = cleanYear.toIntOrNull()

        val valid = d != null && m != null && y != null && cleanYear.length == 4 &&
            CheiroCalculator.isValidDate(d, m, y)

        _uiState.update { state ->
            if (valid && d != null && m != null && y != null) {
                val newReading = CheiroCalculator.calculateReading(d, m, y, state.fullNameInput)
                val newCompat = recomputeCompatibility(
                    state.copy(
                        dayInput = cleanDay,
                        monthInput = cleanMonth,
                        yearInput = cleanYear,
                        reading = newReading
                    )
                )
                persistPrimary(d, m, y, state.fullNameInput)
                state.copy(
                    dayInput = cleanDay,
                    monthInput = cleanMonth,
                    yearInput = cleanYear,
                    dateError = null,
                    reading = newReading,
                    compatibilityReport = newCompat
                )
            } else {
                val errorMsg = if (cleanYear.length == 4 && d != null && m != null && y != null) {
                    "لطفاً یک تاریخ میلادی معتبر وارد کنید (1800–2100)"
                } else {
                    null
                }
                state.copy(
                    dayInput = cleanDay,
                    monthInput = cleanMonth,
                    yearInput = cleanYear,
                    dateError = errorMsg
                )
            }
        }
    }

    fun setBirthDateFromPicker(day: Int, month: Int, year: Int) {
        updateBirthDateParts(day.toString(), month.toString(), year.toString())
    }

    fun updateFullName(name: String) {
        val sanitized = name.take(64)
        _uiState.update { state ->
            val d = state.dayInput.toIntOrNull() ?: state.reading.day
            val m = state.monthInput.toIntOrNull() ?: state.reading.month
            val y = state.yearInput.toIntOrNull() ?: state.reading.year
            val validDate = CheiroCalculator.isValidDate(d, m, y)
            val newReading = if (validDate) {
                CheiroCalculator.calculateReading(d, m, y, sanitized)
            } else {
                state.reading.copy(nameCalculation = CheiroCalculator.calculateNameNumber(sanitized))
            }
            if (validDate) {
                persistPrimary(d, m, y, sanitized)
            }
            val updated = state.copy(fullNameInput = sanitized, reading = newReading)
            updated.copy(compatibilityReport = recomputeCompatibility(updated))
        }
    }

    fun applyPresetChart(name: String, day: Int, month: Int, year: Int) {
        _uiState.update { state ->
            val newReading = CheiroCalculator.calculateReading(day, month, year, name)
            persistPrimary(day, month, year, name)
            val updated = state.copy(
                dayInput = day.toString(),
                monthInput = month.toString(),
                yearInput = year.toString(),
                fullNameInput = name,
                dateError = null,
                reading = newReading
            )
            updated.copy(compatibilityReport = recomputeCompatibility(updated))
        }
    }

    fun clearInputs() {
        _uiState.update { state ->
            val clearedName = ""
            val d = state.reading.day
            val m = state.reading.month
            val y = state.reading.year
            val newReading = CheiroCalculator.calculateReading(d, m, y, clearedName)
            persistPrimary(d, m, y, clearedName)
            val updated = state.copy(fullNameInput = clearedName, reading = newReading)
            updated.copy(compatibilityReport = recomputeCompatibility(updated))
        }
    }

    fun updatePartnerName(name: String) {
        val sanitized = name.take(64)
        _uiState.update { state ->
            val d = state.partnerDayInput.toIntOrNull() ?: state.compatibilityReport.personBReading.day
            val m = state.partnerMonthInput.toIntOrNull() ?: state.compatibilityReport.personBReading.month
            val y = state.partnerYearInput.toIntOrNull() ?: state.compatibilityReport.personBReading.year
            if (CheiroCalculator.isValidDate(d, m, y)) {
                persistPartner(d, m, y, sanitized)
            }
            val updated = state.copy(partnerNameInput = sanitized)
            updated.copy(compatibilityReport = recomputeCompatibility(updated))
        }
    }

    fun updatePartnerDateParts(day: String, month: String, year: String) {
        val cleanDay = day.filter { it.isDigit() }.take(2)
        val cleanMonth = month.filter { it.isDigit() }.take(2)
        val cleanYear = year.filter { it.isDigit() }.take(4)

        val d = cleanDay.toIntOrNull()
        val m = cleanMonth.toIntOrNull()
        val y = cleanYear.toIntOrNull()
        val valid = d != null && m != null && y != null && cleanYear.length == 4 &&
            CheiroCalculator.isValidDate(d, m, y)

        _uiState.update { state ->
            if (valid && d != null && m != null && y != null) {
                persistPartner(d, m, y, state.partnerNameInput)
                val updated = state.copy(
                    partnerDayInput = cleanDay,
                    partnerMonthInput = cleanMonth,
                    partnerYearInput = cleanYear,
                    partnerDateError = null
                )
                updated.copy(compatibilityReport = recomputeCompatibility(updated))
            } else {
                val err = if (cleanYear.length == 4 && d != null && m != null && y != null) {
                    "تاریخ میلادی نامعتبر است"
                } else null
                state.copy(
                    partnerDayInput = cleanDay,
                    partnerMonthInput = cleanMonth,
                    partnerYearInput = cleanYear,
                    partnerDateError = err
                )
            }
        }
    }

    fun setPartnerDateFromPicker(day: Int, month: Int, year: Int) {
        updatePartnerDateParts(day.toString(), month.toString(), year.toString())
    }

    fun setBookFilterTab(tab: BookFilterTab) {
        _uiState.update { it.copy(bookFilterTab = tab) }
    }

    fun updateBookSearch(query: String) {
        _uiState.update { it.copy(bookSearchQuery = query) }
    }

    fun togglePolarityFilter(polarity: VibrationPolarity?) {
        _uiState.update { state ->
            val next = if (state.polarityFilter == polarity) null else polarity
            state.copy(polarityFilter = next)
        }
    }

    fun updateMatrixTestWord(word: String) {
        _uiState.update { it.copy(matrixTestWord = word.take(32)) }
    }

    fun toggleThemeMode() {
        val next = when (_uiState.value.themeMode) {
            ThemeMode.DARK -> ThemeMode.LIGHT
            ThemeMode.LIGHT -> ThemeMode.DARK
            ThemeMode.SYSTEM -> ThemeMode.LIGHT
        }
        _uiState.update { it.copy(themeMode = next) }
        viewModelScope.launch {
            prefsRepo.setThemeMode(next)
        }
    }

    private fun recomputeCompatibility(state: CheiroUiState): CompatibilityReport {
        val dA = state.dayInput.toIntOrNull()?.takeIf {
            CheiroCalculator.isValidDate(
                it,
                state.monthInput.toIntOrNull() ?: 0,
                state.yearInput.toIntOrNull() ?: 0
            )
        } ?: state.reading.day
        val mA = state.monthInput.toIntOrNull()?.takeIf { it in 1..12 } ?: state.reading.month
        val yA = state.yearInput.toIntOrNull()?.takeIf { it in 1800..2100 } ?: state.reading.year

        val dB = state.partnerDayInput.toIntOrNull()
        val mB = state.partnerMonthInput.toIntOrNull()
        val yB = state.partnerYearInput.toIntOrNull()
        val validB = dB != null && mB != null && yB != null && CheiroCalculator.isValidDate(dB, mB, yB)

        val finalDB = if (validB) dB!! else state.compatibilityReport.personBReading.day
        val finalMB = if (validB) mB!! else state.compatibilityReport.personBReading.month
        val finalYB = if (validB) yB!! else state.compatibilityReport.personBReading.year

        return CheiroCalculator.calculateCompatibility(
            nameA = state.fullNameInput,
            dayA = dA,
            monthA = mA,
            yearA = yA,
            nameB = state.partnerNameInput,
            dayB = finalDB,
            monthB = finalMB,
            yearB = finalYB
        )
    }

    private fun persistPrimary(day: Int, month: Int, year: Int, name: String) {
        viewModelScope.launch {
            prefsRepo.savePrimaryChart(day, month, year, name)
        }
    }

    private fun persistPartner(day: Int, month: Int, year: Int, name: String) {
        viewModelScope.launch {
            prefsRepo.savePartnerChart(day, month, year, name)
        }
    }
}
