package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.book.CheiroSingleNumbers
import com.example.domain.model.AffinityLevel
import com.example.ui.CheiroUiState
import com.example.ui.components.AffinityPill
import com.example.ui.components.CheiroDatePickerDialog
import com.example.ui.components.ManuscriptDivider
import com.example.ui.components.NumberChipButton
import com.example.ui.components.OrbitalResonanceGauge
import com.example.ui.components.PlanetarySigil

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HarmonyScreen(
    uiState: CheiroUiState,
    onPartnerNameChange: (String) -> Unit,
    onPartnerDatePartsChange: (String, String, String) -> Unit,
    onPartnerDatePicked: (Int, Int, Int) -> Unit,
    onOpenNumberDetail: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var showPartnerDatePicker by remember { mutableStateOf(false) }
    val report = uiState.compatibilityReport

    if (showPartnerDatePicker) {
        CheiroDatePickerDialog(
            initialDay = report.personBReading.day,
            initialMonth = report.personBReading.month,
            initialYear = report.personBReading.year,
            onDismiss = { showPartnerDatePicker = false },
            onDateSelected = onPartnerDatePicked
        )
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 840.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = stringResource(R.string.harmony_subtitle),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = stringResource(R.string.harmony_title),
                            style = MaterialTheme.typography.headlineLarge
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        OrbitalResonanceGauge(score = report.overallScore)
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = report.title,
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = report.summary,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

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
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "مقایسه با شخص دوم",
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = "در مقایسه با ${report.personAName} (${report.personAReading.day}/${report.personAReading.month}/${report.personAReading.year})",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            FilledTonalButton(
                                onClick = { showPartnerDatePicker = true },
                                modifier = Modifier.testTag("pick_partner_date_button")
                            ) {
                                Icon(imageVector = Icons.Filled.CalendarMonth, contentDescription = null)
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("تاریخ")
                            }
                        }

                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                            OutlinedTextField(
                                value = uiState.partnerNameInput,
                                onValueChange = onPartnerNameChange,
                                label = { Text("نام شخص دوم به انگلیسی (همسر، دوست یا همکار)") },
                                leadingIcon = {
                                    Icon(imageVector = Icons.Filled.Person, contentDescription = null)
                                },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(
                                    capitalization = KeyboardCapitalization.Words
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("partner_name_input")
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                OutlinedTextField(
                                    value = uiState.partnerDayInput,
                                    onValueChange = {
                                        onPartnerDatePartsChange(it, uiState.partnerMonthInput, uiState.partnerYearInput)
                                    },
                                    label = { Text("روز (DD)") },
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("partner_day_input")
                                )
                                OutlinedTextField(
                                    value = uiState.partnerMonthInput,
                                    onValueChange = {
                                        onPartnerDatePartsChange(uiState.partnerDayInput, it, uiState.partnerYearInput)
                                    },
                                    label = { Text("ماه (MM)") },
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("partner_month_input")
                                )
                                OutlinedTextField(
                                    value = uiState.partnerYearInput,
                                    onValueChange = {
                                        onPartnerDatePartsChange(uiState.partnerDayInput, uiState.partnerMonthInput, it)
                                    },
                                    label = { Text("سال (YYYY)") },
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                    modifier = Modifier
                                        .weight(1.4f)
                                        .testTag("partner_year_input")
                                )
                            }
                        }

                        AnimatedVisibility(visible = uiState.partnerDateError != null) {
                            Text(
                                text = uiState.partnerDateError.orEmpty(),
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }

            item {
                PairingRowCard(
                    title = "ارتعاش عدد تولد (درون‌نگر و نفس)",
                    numA = report.personAReading.psychicSingle,
                    numB = report.personBReading.psychicSingle,
                    affinity = report.psychicAffinity,
                    onInspect = onOpenNumberDetail
                )
            }
            item {
                PairingRowCard(
                    title = "ارتعاش عدد فادیک (مسیر سرنوشت)",
                    numA = report.personAReading.lifePathSingle,
                    numB = report.personBReading.lifePathSingle,
                    affinity = report.lifePathAffinity,
                    onInspect = onOpenNumberDetail
                )
            }
            if (report.nameAffinity != null &&
                report.personAReading.nameCalculation != null &&
                report.personBReading.nameCalculation != null
            ) {
                item {
                    PairingRowCard(
                        title = "ارتعاش نام کلدانی",
                        numA = report.personAReading.nameCalculation.singleNumber,
                        numB = report.personBReading.nameCalculation.singleNumber,
                        affinity = report.nameAffinity,
                        onInspect = onOpenNumberDetail
                    )
                }
            }

            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "توصیه زمان‌بندی و پیمان مشترک",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = report.guidance,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        ManuscriptDivider()
                        Text(
                            text = "تاریخ‌های مشترک خوش‌یمن ماه میلادی",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            report.sharedFavorableDates.forEach { d ->
                                NumberChipButton(
                                    number = d,
                                    onClick = {
                                        val reduced = if (d > 9) ((d - 1) % 9) + 1 else d
                                        onOpenNumberDetail(reduced)
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PairingRowCard(
    title: String,
    numA: Int,
    numB: Int,
    affinity: AffinityLevel,
    onInspect: (Int) -> Unit
) {
    val planetA = CheiroSingleNumbers.get(numA).planet
    val planetB = CheiroSingleNumbers.get(numB).planet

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
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f)
                )
                AffinityPill(affinity = affinity)
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    PlanetarySigil(singleDigit = numA, size = 64.dp)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = planetA,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    NumberChipButton(
                        number = numA,
                        labelPrefix = "مطالعه ",
                        onClick = { onInspect(numA) }
                    )
                }

                Icon(
                    imageVector = Icons.Filled.CompareArrows,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    PlanetarySigil(singleDigit = numB, size = 64.dp)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = planetB,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    NumberChipButton(
                        number = numB,
                        labelPrefix = "مطالعه ",
                        onClick = { onInspect(numB) }
                    )
                }
            }
        }
    }
}
