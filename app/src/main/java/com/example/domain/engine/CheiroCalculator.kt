package com.example.domain.engine

import com.example.data.book.CheiroSingleNumbers
import com.example.domain.model.AffinityLevel
import com.example.domain.model.ChaldeanLetterValue
import com.example.domain.model.CompatibilityReport
import com.example.domain.model.NameCalculation
import com.example.domain.model.NumerologyReading
import com.example.domain.model.ReductionStep
import java.util.Locale

object CheiroCalculator {

    // Authentic Chaldean Alphabet Vibration Table (9 is sacred and unassigned to letters)
    val chaldeanMap: Map<Char, Int> = mapOf(
        'A' to 1, 'I' to 1, 'J' to 1, 'Q' to 1, 'Y' to 1,
        'B' to 2, 'K' to 2, 'R' to 2,
        'C' to 3, 'G' to 3, 'L' to 3, 'S' to 3,
        'D' to 4, 'M' to 4, 'T' to 4,
        'E' to 5, 'H' to 5, 'N' to 5, 'X' to 5,
        'U' to 6, 'V' to 6, 'W' to 6,
        'O' to 7, 'Z' to 7,
        'F' to 8, 'P' to 8
    )

    val chaldeanGroups: Map<Int, List<Char>> = mapOf(
        1 to listOf('A', 'I', 'J', 'Q', 'Y'),
        2 to listOf('B', 'K', 'R'),
        3 to listOf('C', 'G', 'L', 'S'),
        4 to listOf('D', 'M', 'T'),
        5 to listOf('E', 'H', 'N', 'X'),
        6 to listOf('U', 'V', 'W'),
        7 to listOf('O', 'Z'),
        8 to listOf('F', 'P'),
        9 to emptyList()
    )

    fun isValidDate(day: Int, month: Int, year: Int): Boolean {
        if (year !in 1800..2100) return false
        if (month !in 1..12) return false
        val maxDay = when (month) {
            1, 3, 5, 7, 8, 10, 12 -> 31
            4, 6, 9, 11 -> 30
            2 -> if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) 29 else 28
            else -> return false
        }
        return day in 1..maxDay
    }

    fun reduceDigitsWithSteps(initialSum: Int): Pair<Int, List<ReductionStep>> {
        val steps = mutableListOf<ReductionStep>()
        var current = initialSum
        while (current >= 10) {
            val digits = current.toString().map { it.digitToInt() }
            val next = digits.sum()
            steps.add(
                ReductionStep(
                    expression = digits.joinToString(" + "),
                    result = next
                )
            )
            current = next
        }
        return current to steps
    }

    fun reduceToSingleDigit(value: Int): Int {
        var current = kotlin.math.abs(value)
        if (current == 0) return 0
        while (current >= 10) {
            current = current.toString().sumOf { it.digitToInt() }
        }
        return current
    }

    /**
     * In Cheiro's Book of Numbers, compound meanings stop at 52 (52 weeks of the year).
     * Totals > 52 are reduced into 10..52 by digit-addition first or subtracting 9 cycles.
     */
    fun normalizeCompoundForBook(compoundNumber: Int): Int {
        if (compoundNumber <= 52) return compoundNumber
        var reduced = compoundNumber
        while (reduced > 52) {
            val digitSum = reduced.toString().sumOf { it.digitToInt() }
            reduced = if (digitSum in 10..52) {
                digitSum
            } else {
                reduced - 9
            }
        }
        return reduced
    }

    fun calculateNameNumber(rawName: String): NameCalculation? {
        val trimmed = rawName.trim()
        if (trimmed.isEmpty()) return null

        val letters = trimmed.uppercase(Locale.US).mapNotNull { ch ->
            when {
                ch in chaldeanMap -> ChaldeanLetterValue(ch, chaldeanMap[ch])
                ch == ' ' -> ChaldeanLetterValue(' ', null)
                else -> null
            }
        }
        val letterDigits = letters.mapNotNull { it.value }
        if (letterDigits.isEmpty()) return null

        val compoundTotal = letterDigits.sum()
        val bookMapped = normalizeCompoundForBook(compoundTotal)
        val (single, reductionSteps) = reduceDigitsWithSteps(compoundTotal)

        val words = trimmed.split(Regex("\\s+")).filter { it.isNotBlank() }
        val firstWordTotal = if (words.size > 1) {
            words.first().uppercase(Locale.US).mapNotNull { chaldeanMap[it] }.sum().takeIf { it > 0 }
        } else {
            null
        }
        val firstWordSingle = firstWordTotal?.let { reduceToSingleDigit(it) }

        return NameCalculation(
            rawName = trimmed,
            letters = letters,
            compoundTotal = compoundTotal,
            bookMappedCompound = bookMapped,
            singleNumber = single,
            reductionSteps = reductionSteps,
            firstWordCompound = firstWordTotal,
            firstWordSingle = firstWordSingle
        )
    }

    private fun evaluateZodiacWindow(day: Int, month: Int, psychicSingle: Int): String {
        val mmdd = month * 100 + day
        val signName = when (mmdd) {
            in 321..419 -> "برج حمل (Aries: 21 Mar – 19 Apr)"
            in 420..520 -> "برج ثور (Taurus: 20 Apr – 20 May)"
            in 521..620 -> "برج جوزا (Gemini: 21 May – 20 Jun)"
            in 621..720 -> "برج سرطان (Cancer: 21 Jun – 20 Jul)"
            in 721..820 -> "برج اسد (Leo: 21 Jul – 20 Aug)"
            in 821..920 -> "برج سنبله (Virgo: 21 Aug – 20 Sep)"
            in 921..1020 -> "برج میزان (Libra: 21 Sep – 20 Oct)"
            in 1021..1120 -> "برج عقرب (Scorpio: 21 Oct – 20 Nov)"
            in 1121..1220 -> "برج قوس (Sagittarius: 21 Nov – 20 Dec)"
            in 1221..1231, in 101..120 -> "برج جدی (Capricorn: 21 Dec – 20 Jan)"
            in 121..219 -> "برج دلو (Aquarius: 21 Jan – 19 Feb)"
            else -> "برج حوت (Pisces: 20 Feb – 20 Mar)"
        }

        val isPositivePeriod = when (psychicSingle) {
            1 -> mmdd in 721..828 || mmdd in 321..428
            2 -> mmdd in 621..727
            3 -> mmdd in 1121..1220 || mmdd in 220..320
            4 -> mmdd in 121..219 || mmdd in 721..820
            5 -> mmdd in 521..620 || mmdd in 821..920
            6 -> mmdd in 420..520 || mmdd in 921..1020
            7 -> mmdd in 621..720 || mmdd in 220..320
            8 -> mmdd in 1221..1231 || mmdd in 101..219
            9 -> mmdd in 321..419 || mmdd in 1021..1120
            else -> false
        }

        return if (isPositivePeriod) {
            "تولد در دوره مثبت $signName: طبق کتاب کایرو، سیاره حاکم بر عدد $psychicSingle در این بازه خورشیدی بیشترین توان، قدرت اجرایی و تأثیر مثبت خود را آشکار می‌سازد."
        } else {
            "تولد در $signName: در این بازه زمانی، عدد $psychicSingle ویژگی‌های درونی و متعادل‌کننده سیاره خود را نشان می‌دهد و تعامل آن با عدد فادیک ($signName) اهمیت مضاعفی دارد."
        }
    }

    fun calculateImportantAges(psychicSingle: Int, lifePathSingle: Int): List<Int> {
        val baseSet = (1..81).filter { age ->
            val r = reduceToSingleDigit(age)
            r == psychicSingle || r == lifePathSingle
        }
        return baseSet.take(12)
    }

    fun calculateUpcomingImportantYears(birthYear: Int, psychicSingle: Int, lifePathSingle: Int): List<Int> {
        val startYear = maxOf(birthYear + 18, 2024)
        return (startYear..(startYear + 30)).filter { y ->
            val r = reduceToSingleDigit(y)
            r == psychicSingle || r == lifePathSingle
        }.take(6)
    }

    fun calculateReading(
        day: Int,
        month: Int,
        year: Int,
        name: String = ""
    ): NumerologyReading {
        val safeDay = day.coerceIn(1, 31)
        val safeMonth = month.coerceIn(1, 12)
        val safeYear = year.coerceIn(1800, 2100)

        // 1. Psychic (Birth) Number
        val (psychicSingle, psychicSteps) = reduceDigitsWithSteps(safeDay)
        val psychicCompound = if (safeDay >= 10) safeDay else null

        // 2. Fadic / Destiny / Life Path Number: sum every digit of DD + MM + YYYY
        val dateString = String.format(Locale.US, "%02d%02d%04d", safeDay, safeMonth, safeYear)
        val allDigits = dateString.map { it.digitToInt() }
        val lifePathCompound = allDigits.sum()
        val lifePathBookCompound = normalizeCompoundForBook(lifePathCompound)
        val firstLifeStep = ReductionStep(
            expression = allDigits.joinToString(" + "),
            result = lifePathCompound
        )
        val (lifePathSingle, tailSteps) = reduceDigitsWithSteps(lifePathCompound)
        val lifePathSteps = listOf(firstLifeStep) + tailSteps

        // 3. Chaldean Name Number
        val nameCalc = calculateNameNumber(name)

        // 4. Planetary & Harmonic Synthesis
        val psychicInfo = CheiroSingleNumbers.get(psychicSingle)
        val lifePathInfo = CheiroSingleNumbers.get(lifePathSingle)

        val affinity = evaluateAffinity(psychicSingle, lifePathSingle)
        val alignmentText = buildString {
            append("عدد تولد یا نفس شما $psychicSingle (${psychicInfo.planet}) و عدد فادیک یا سرنوشت شما $lifePathSingle (${lifePathInfo.planet}) ")
            append(
                when (affinity) {
                    AffinityLevel.HARMONIOUS -> "در هم‌نوایی کامل سیاره‌ای قرار دارند؛ این هماهنگی موجب جریان روان میان اراده درونی و رویدادهای بیرونی زندگی می‌شود."
                    AffinityLevel.COMPLEMENTARY -> "رابطه‌ای مکمل دارند؛ ویژگی‌های متفاوت دو سیاره با آگاهی و تلاش هدفمند یکدیگر را تکمیل می‌کنند."
                    AffinityLevel.CHALLENGING -> "در کشش متضاد قرار دارند؛ طبق آموزه کایرو این تقابل قدرت اراده را صیقل می‌دهد اما نیازمند هوشیاری و تعادل است."
                }
            )
            if (nameCalc != null) {
                val nameAffinity = evaluateAffinity(nameCalc.singleNumber, psychicSingle)
                append(" همچنین عدد نام کلدانی شما (${nameCalc.compoundTotal} -> ${nameCalc.singleNumber}) با عدد تولدتان ")
                append(
                    when (nameAffinity) {
                        AffinityLevel.HARMONIOUS -> "هم‌ارتعاش و پشتیبان است؛ کایرو چنین نامی را تقویت‌کننده بخت و اقبال می‌داند."
                        AffinityLevel.COMPLEMENTARY -> "ارتعاش ثانویه مستقلی می‌سازد و برای داوری دقیق باید عدد مرکب ${nameCalc.bookMappedCompound} را بررسی کرد."
                        AffinityLevel.CHALLENGING -> "در تضاد ارتعاشی قرار دارد؛ در سنت کایرو در چنین حالتی بررسی عدد مرکب ${nameCalc.bookMappedCompound} و در صورت نیاز تعدیل املای نام توصیه می‌شود."
                    }
                )
            }
        }

        val combinedDates = (psychicInfo.favorableDates + lifePathInfo.favorableDates)
            .distinct()
            .sorted()

        val combinedDays = (psychicInfo.luckyDays + lifePathInfo.luckyDays).distinct()
        val combinedColors = (psychicInfo.signatureColors + lifePathInfo.signatureColors).distinct()
        val combinedGems = (psychicInfo.gemstones + lifePathInfo.gemstones).distinct()

        return NumerologyReading(
            day = safeDay,
            month = safeMonth,
            year = safeYear,
            psychicSingle = psychicSingle,
            psychicCompound = psychicCompound,
            psychicSteps = psychicSteps,
            lifePathCompound = lifePathCompound,
            lifePathBookCompound = lifePathBookCompound,
            lifePathSingle = lifePathSingle,
            lifePathSteps = lifePathSteps,
            nameCalculation = nameCalc,
            zodiacPeriodNote = evaluateZodiacWindow(safeDay, safeMonth, psychicSingle),
            internalAlignment = alignmentText,
            importantAges = calculateImportantAges(psychicSingle, lifePathSingle),
            upcomingImportantYears = calculateUpcomingImportantYears(safeYear, psychicSingle, lifePathSingle),
            favorableDates = combinedDates,
            luckyDays = combinedDays,
            signatureColors = combinedColors,
            gemstones = combinedGems
        )
    }

    fun evaluateAffinity(numA: Int, numB: Int): AffinityLevel {
        val a = reduceToSingleDigit(numA).coerceIn(1, 9)
        val b = reduceToSingleDigit(numB).coerceIn(1, 9)
        if (a == b) return AffinityLevel.HARMONIOUS
        val infoA = CheiroSingleNumbers.get(a)
        val infoB = CheiroSingleNumbers.get(b)
        return when {
            b in infoA.harmoniousNumbers || a in infoB.harmoniousNumbers -> AffinityLevel.HARMONIOUS
            b in infoA.challengingNumbers || a in infoB.challengingNumbers -> AffinityLevel.CHALLENGING
            else -> AffinityLevel.COMPLEMENTARY
        }
    }

    fun calculateCompatibility(
        nameA: String,
        dayA: Int,
        monthA: Int,
        yearA: Int,
        nameB: String,
        dayB: Int,
        monthB: Int,
        yearB: Int
    ): CompatibilityReport {
        val readingA = calculateReading(dayA, monthA, yearA, nameA)
        val readingB = calculateReading(dayB, monthB, yearB, nameB)

        val psychicAffinity = evaluateAffinity(readingA.psychicSingle, readingB.psychicSingle)
        val lifePathAffinity = evaluateAffinity(readingA.lifePathSingle, readingB.lifePathSingle)
        val nameAffinity = if (readingA.nameCalculation != null && readingB.nameCalculation != null) {
            evaluateAffinity(
                readingA.nameCalculation.singleNumber,
                readingB.nameCalculation.singleNumber
            )
        } else {
            null
        }

        fun scoreFor(level: AffinityLevel, sameBonus: Boolean): Int {
            val base = when (level) {
                AffinityLevel.HARMONIOUS -> 88
                AffinityLevel.COMPLEMENTARY -> 68
                AffinityLevel.CHALLENGING -> 42
            }
            return (if (sameBonus) base + 8 else base).coerceAtMost(98)
        }

        val pScore = scoreFor(psychicAffinity, readingA.psychicSingle == readingB.psychicSingle)
        val lScore = scoreFor(lifePathAffinity, readingA.lifePathSingle == readingB.lifePathSingle)
        val nScore = nameAffinity?.let {
            scoreFor(it, readingA.nameCalculation?.singleNumber == readingB.nameCalculation?.singleNumber)
        }

        val overallScore = if (nScore != null) {
            ((pScore * 0.42) + (lScore * 0.38) + (nScore * 0.20)).toInt()
        } else {
            ((pScore * 0.52) + (lScore * 0.48)).toInt()
        }.coerceIn(25, 99)

        val displayA = nameA.trim().ifEmpty { "نمودار اول (${readingA.psychicSingle})" }
        val displayB = nameB.trim().ifEmpty { "نمودار دوم (${readingB.psychicSingle})" }

        val infoA = CheiroSingleNumbers.get(readingA.psychicSingle)
        val infoB = CheiroSingleNumbers.get(readingB.psychicSingle)

        val title = when {
            overallScore >= 85 -> "پیوند هم‌نوا: ${infoA.planet} و ${infoB.planet}"
            overallScore >= 65 -> "ارتعاش مکمل و متوازن"
            else -> "تضاد کارمیک و جاذبه متضاد"
        }

        val sharedDates = readingA.favorableDates.intersect(readingB.favorableDates.toSet()).sorted()
            .ifEmpty {
                listOf(readingA.psychicSingle, readingB.psychicSingle).distinct().sorted()
            }

        val summary = buildString {
            append("$displayA (عدد ${readingA.psychicSingle} - ${infoA.planet}) و $displayB (عدد ${readingB.psychicSingle} - ${infoB.planet}) ")
            append(
                when {
                    overallScore >= 85 -> "دارای هم‌دلی طبیعی و پیوند سیاره‌ای بسیار نزدیک هستند. ریتم ذهنی و زمان‌بندی تصمیم‌های هر دو به‌خوبی با هم همسو می‌شود."
                    overallScore >= 65 -> "ارتعاشی متعادل و مکمل دارند؛ تفاوت‌های دو سیاره در صورت احترام متقابل می‌تواند به همکاری سازنده تبدیل شود."
                    else -> "در محورهای متضاد کتاب کایرو قرار دارند. در این نظام، اعداد متضاد اغلب کشش اولیه شدیدی ایجاد می‌کنند اما برای دوام نیازمند شکیبایی و اهداف مشترک شفاف هستند."
                }
            )
        }

        val guidance = buildString {
            append("هم‌خوانی عدد تولد (${readingA.psychicSingle} و ${readingB.psychicSingle}): ${psychicAffinity.label}. ")
            append("هم‌خوانی عدد سرنوشت یا فادیک (${readingA.lifePathSingle} و ${readingB.lifePathSingle}): ${lifePathAffinity.label}. ")
            if (sharedDates.isNotEmpty()) {
                append("برای قرارها، پیمان‌ها و آغاز کارهای مشترک، روزهای ${sharedDates.take(4).joinToString(", ")} ماه میلادی مناسب‌تر است.")
            }
        }

        return CompatibilityReport(
            personAName = displayA,
            personBName = displayB,
            personAReading = readingA,
            personBReading = readingB,
            psychicAffinity = psychicAffinity,
            lifePathAffinity = lifePathAffinity,
            nameAffinity = nameAffinity,
            overallScore = overallScore,
            title = title,
            summary = summary,
            sharedFavorableDates = sharedDates,
            guidance = guidance
        )
    }
}
