package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.book.CheiroCompoundNumbers
import com.example.data.book.CheiroSingleNumbers
import com.example.domain.model.ThemeMode
import com.example.ui.CheiroUiState
import com.example.ui.components.ChaldeanLetterTile
import com.example.ui.components.CheiroDatePickerDialog
import com.example.ui.components.ManuscriptDivider
import com.example.ui.components.NumberChipButton
import com.example.ui.components.PlanetarySigil
import com.example.ui.components.PolarityBadge

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CalculatorScreen(
    uiState: CheiroUiState,
    onBirthDatePartsChange: (String, String, String) -> Unit,
    onBirthDatePicked: (Int, Int, Int) -> Unit,
    onFullNameChange: (String) -> Unit,
    onClearName: () -> Unit,
    onApplyPreset: (String, Int, Int, Int) -> Unit,
    onOpenNumberDetail: (Int) -> Unit,
    onToggleTheme: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showDatePicker by remember { mutableStateOf(false) }

    if (showDatePicker) {
        CheiroDatePickerDialog(
            initialDay = uiState.reading.day,
            initialMonth = uiState.reading.month,
            initialYear = uiState.reading.year,
            onDismiss = { showDatePicker = false },
            onDateSelected = onBirthDatePicked
        )
    }

    val reading = uiState.reading
    val psychicInfo = CheiroSingleNumbers.get(reading.psychicSingle)
    val lifePathInfo = CheiroSingleNumbers.get(reading.lifePathSingle)
    val lifePathCompoundInfo = if (reading.lifePathCompound >= 10) {
        CheiroCompoundNumbers.getOrDerive(reading.lifePathCompound)
    } else null

    BoxWithConstraints(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        val isWide = maxWidth >= 700.dp

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 840.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Hero Celestial Banner
            item {
                Card(
                    shape = MaterialTheme.shapes.large,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(176.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_celestial_banner),
                            contentDescription = "نگاره اسطرلاب آسمانی کتاب کایرو",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(
                                            Color.Black.copy(alpha = 0.72f),
                                            Color.Black.copy(alpha = 0.86f)
                                        )
                                    )
                                )
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(20.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = stringResource(R.string.hero_subtitle),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = stringResource(R.string.hero_title),
                                    style = MaterialTheme.typography.headlineLarge,
                                    color = Color.White
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "محاسبه عدد تولد، عدد فادیک (سرنوشت)، عدد نام کلدانی و سال‌های سرنوشت‌ساز بر پایه کتاب اصلی کایرو.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color.White.copy(alpha = 0.9f)
                                )
                            }
                            IconButton(
                                onClick = onToggleTheme,
                                modifier = Modifier.testTag("theme_toggle_button")
                            ) {
                                Icon(
                                    imageVector = if (uiState.themeMode == ThemeMode.DARK) {
                                        Icons.Filled.LightMode
                                    } else {
                                        Icons.Filled.DarkMode
                                    },
                                    contentDescription = stringResource(R.string.theme_toggle_description),
                                    tint = Color.White
                                )
                            }
                        }
                    }
                }
            }

            // 2. Birth Date & English Chaldean Name Input Card
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "مشخصات نمودار شخصی",
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            FilledTonalButton(
                                onClick = { showDatePicker = true },
                                modifier = Modifier.testTag("pick_birth_date_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.CalendarMonth,
                                    contentDescription = null
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(stringResource(R.string.pick_date_cta))
                            }
                        }

                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                OutlinedTextField(
                                    value = uiState.dayInput,
                                    onValueChange = {
                                        onBirthDatePartsChange(it, uiState.monthInput, uiState.yearInput)
                                    },
                                    label = { Text("روز (DD)") },
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("birth_day_input")
                                )
                                OutlinedTextField(
                                    value = uiState.monthInput,
                                    onValueChange = {
                                        onBirthDatePartsChange(uiState.dayInput, it, uiState.yearInput)
                                    },
                                    label = { Text("ماه (MM)") },
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("birth_month_input")
                                )
                                OutlinedTextField(
                                    value = uiState.yearInput,
                                    onValueChange = {
                                        onBirthDatePartsChange(uiState.dayInput, uiState.monthInput, it)
                                    },
                                    label = { Text("سال (YYYY)") },
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                    modifier = Modifier
                                        .weight(1.4f)
                                        .testTag("birth_year_input")
                                )
                            }
                        }

                        AnimatedVisibility(visible = uiState.dateError != null) {
                            Text(
                                text = uiState.dateError.orEmpty(),
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }

                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                            OutlinedTextField(
                                value = uiState.fullNameInput,
                                onValueChange = onFullNameChange,
                                label = { Text(stringResource(R.string.full_name_label)) },
                                placeholder = { Text(stringResource(R.string.full_name_hint)) },
                                leadingIcon = {
                                    Icon(imageVector = Icons.Filled.Person, contentDescription = null)
                                },
                                trailingIcon = {
                                    if (uiState.fullNameInput.isNotEmpty()) {
                                        IconButton(
                                            onClick = onClearName,
                                            modifier = Modifier.testTag("clear_name_button")
                                        ) {
                                            Icon(
                                                imageVector = Icons.Filled.Clear,
                                                contentDescription = stringResource(R.string.reset_cta)
                                            )
                                        }
                                    }
                                },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(
                                    capitalization = KeyboardCapitalization.Words
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("full_name_input")
                            )
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "نمونه‌های مشهور جهت آزمون",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                AssistChip(
                                    onClick = { onApplyPreset("Ada Lovelace", 10, 12, 1815) },
                                    label = { Text("Ada Lovelace") },
                                    modifier = Modifier.testTag("preset_ada")
                                )
                                AssistChip(
                                    onClick = { onApplyPreset("Nikola Tesla", 10, 7, 1856) },
                                    label = { Text("Nikola Tesla") },
                                    modifier = Modifier.testTag("preset_tesla")
                                )
                                AssistChip(
                                    onClick = { onApplyPreset("Marie Curie", 7, 11, 1867) },
                                    label = { Text("Marie Curie") },
                                    modifier = Modifier.testTag("preset_curie")
                                )
                            }
                        }
                    }
                }
            }

            // 3. Three Sacred Pillars (Psychic & Fadic/Life Path)
            item {
                if (isWide) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        PillarCard(
                            title = stringResource(R.string.psychic_title),
                            subtitle = stringResource(R.string.psychic_subtitle),
                            singleNumber = reading.psychicSingle,
                            compoundNumber = reading.psychicCompound,
                            planet = psychicInfo.planet,
                            archetype = psychicInfo.archetype,
                            equation = reading.psychicSteps.joinToString(" -> ") { "${it.expression} = ${it.result}" }
                                .ifEmpty { "Day ${reading.day} = ${reading.psychicSingle}" },
                            summary = psychicInfo.cheiroAxiom,
                            testTag = "psychic_pillar_card",
                            onInspectSingle = { onOpenNumberDetail(reading.psychicSingle) },
                            onInspectCompound = reading.psychicCompound?.let { c ->
                                { onOpenNumberDetail(c) }
                            },
                            modifier = Modifier.weight(1f)
                        )
                        PillarCard(
                            title = stringResource(R.string.life_path_title),
                            subtitle = stringResource(R.string.life_path_subtitle),
                            singleNumber = reading.lifePathSingle,
                            compoundNumber = reading.lifePathCompound.takeIf { it >= 10 },
                            planet = lifePathInfo.planet,
                            archetype = lifePathInfo.archetype,
                            equation = reading.lifePathSteps.joinToString(" -> ") { "${it.expression} = ${it.result}" },
                            summary = lifePathCompoundInfo?.summary ?: lifePathInfo.overview,
                            testTag = "life_path_pillar_card",
                            onInspectSingle = { onOpenNumberDetail(reading.lifePathSingle) },
                            onInspectCompound = if (reading.lifePathCompound >= 10) {
                                { onOpenNumberDetail(reading.lifePathCompound) }
                            } else null,
                            modifier = Modifier.weight(1f)
                        )
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        PillarCard(
                            title = stringResource(R.string.psychic_title),
                            subtitle = stringResource(R.string.psychic_subtitle),
                            singleNumber = reading.psychicSingle,
                            compoundNumber = reading.psychicCompound,
                            planet = psychicInfo.planet,
                            archetype = psychicInfo.archetype,
                            equation = reading.psychicSteps.joinToString(" -> ") { "${it.expression} = ${it.result}" }
                                .ifEmpty { "Day ${reading.day} = ${reading.psychicSingle}" },
                            summary = psychicInfo.cheiroAxiom,
                            testTag = "psychic_pillar_card",
                            onInspectSingle = { onOpenNumberDetail(reading.psychicSingle) },
                            onInspectCompound = reading.psychicCompound?.let { c ->
                                { onOpenNumberDetail(c) }
                            }
                        )
                        PillarCard(
                            title = stringResource(R.string.life_path_title),
                            subtitle = stringResource(R.string.life_path_subtitle),
                            singleNumber = reading.lifePathSingle,
                            compoundNumber = reading.lifePathCompound.takeIf { it >= 10 },
                            planet = lifePathInfo.planet,
                            archetype = lifePathInfo.archetype,
                            equation = reading.lifePathSteps.joinToString(" -> ") { "${it.expression} = ${it.result}" },
                            summary = lifePathCompoundInfo?.summary ?: lifePathInfo.overview,
                            testTag = "life_path_pillar_card",
                            onInspectSingle = { onOpenNumberDetail(reading.lifePathSingle) },
                            onInspectCompound = if (reading.lifePathCompound >= 10) {
                                { onOpenNumberDetail(reading.lifePathCompound) }
                            } else null
                        )
                    }
                }
            }

            // 4. Chaldean Name Number Breakdown
            item {
                val nameCalc = reading.nameCalculation
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.testTag("name_vibration_card")
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        if (nameCalc == null) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.AutoAwesome,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Column {
                                    Text(
                                        text = "ارتعاش نام در جدول کلدانی",
                                        style = MaterialTheme.typography.headlineSmall
                                    )
                                    Text(
                                        text = "نام خود را به حروف انگلیسی وارد کنید تا مجموع کلدانی، عدد مرکب و ریشه فادیک آن محاسبه شود.",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        } else {
                            val nameSingleInfo = CheiroSingleNumbers.get(nameCalc.singleNumber)
                            val nameCompoundInfo = CheiroCompoundNumbers.getOrDerive(nameCalc.compoundTotal)

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                PlanetarySigil(
                                    singleDigit = nameCalc.singleNumber,
                                    displayLabel = "${nameCalc.compoundTotal}/${nameCalc.singleNumber}",
                                    size = 82.dp
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = stringResource(R.string.name_number_title),
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = nameCompoundInfo.title,
                                        style = MaterialTheme.typography.headlineSmall
                                    )
                                    Text(
                                        text = "مرکب ${nameCalc.compoundTotal} ← ریشه ${nameCalc.singleNumber} (${nameSingleInfo.planet})",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    PolarityBadge(polarity = nameCompoundInfo.polarity)
                                }
                            }

                            ManuscriptDivider()

                            Text(
                                text = "تفکیک حروف انگلیسی در مقیاس کلدانی",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                                FlowRow(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    nameCalc.letters.forEach { letter ->
                                        ChaldeanLetterTile(item = letter)
                                    }
                                }
                            }

                            if (nameCalc.firstWordCompound != null && nameCalc.firstWordSingle != null) {
                                Text(
                                    text = "عدد نام کوچک (نامی که با آن خوانده می‌شوید): ${nameCalc.firstWordCompound} ← ${nameCalc.firstWordSingle} (${CheiroSingleNumbers.get(nameCalc.firstWordSingle).planet})",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            Text(
                                text = nameCompoundInfo.summary,
                                style = MaterialTheme.typography.bodyMedium
                            )

                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                NumberChipButton(
                                    number = nameCalc.compoundTotal,
                                    labelPrefix = "تفسیر مرکب ",
                                    onClick = { onOpenNumberDetail(nameCalc.compoundTotal) }
                                )
                                NumberChipButton(
                                    number = nameCalc.singleNumber,
                                    labelPrefix = "ریشه ",
                                    onClick = { onOpenNumberDetail(nameCalc.singleNumber) }
                                )
                            }
                        }
                    }
                }
            }

            // 5. Zodiac Alignment, Law of Periodicity & Traditional Correspondences
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "جمع‌بندی سیاره‌ای و قانون تناوب کایرو",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = reading.internalAlignment,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                            shape = MaterialTheme.shapes.small
                        ) {
                            Text(
                                text = reading.zodiacPeriodNote,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                        ManuscriptDivider()
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Schedule,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary
                            )
                            Text(
                                text = "قانون تناوب (سن‌ها و سال‌های میلادی مهم)",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = "Important Ages: ${reading.importantAges.joinToString(", ")}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "Upcoming Years: ${reading.upcomingImportantYears.joinToString(", ")}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                        ManuscriptDivider()
                        CorrespondenceLine("تاریخ‌های خوش‌یمن ماه میلادی", reading.favorableDates.joinToString(", "))
                        CorrespondenceLine("روزهای مبارک هفته", reading.luckyDays.joinToString(" • "))
                        CorrespondenceLine("رنگ‌های هم‌ارتعاش", reading.signatureColors.joinToString(" • "))
                        CorrespondenceLine("جواهرات موافق", reading.gemstones.joinToString(" • "))
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PillarCard(
    title: String,
    subtitle: String,
    singleNumber: Int,
    compoundNumber: Int?,
    planet: String,
    archetype: String,
    equation: String,
    summary: String,
    testTag: String,
    onInspectSingle: () -> Unit,
    onInspectCompound: (() -> Unit)?,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onInspectSingle)
            .testTag(testTag),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                PlanetarySigil(
                    singleDigit = singleNumber,
                    size = 74.dp,
                    displayLabel = singleNumber.toString()
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = archetype,
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Text(
                        text = "$subtitle • $planet",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = "مشاهده تفسیر کامل",
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            Surface(
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                shape = MaterialTheme.shapes.small
            ) {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                    Text(
                        text = equation,
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 8.dp)
                    )
                }
            }

            Text(
                text = summary,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                NumberChipButton(
                    number = singleNumber,
                    labelPrefix = "تفسیر عدد ",
                    onClick = onInspectSingle
                )
                if (compoundNumber != null && onInspectCompound != null) {
                    NumberChipButton(
                        number = compoundNumber,
                        labelPrefix = "مرکب ",
                        onClick = onInspectCompound
                    )
                }
            }
        }
    }
}

@Composable
private fun CorrespondenceLine(label: String, value: String) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.secondary
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
