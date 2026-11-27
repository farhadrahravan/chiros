package com.example.ui.screens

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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Diamond
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.ThumbDown
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material.icons.filled.WorkOutline
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.book.CheiroCompoundNumbers
import com.example.data.book.CheiroSingleNumbers
import com.example.ui.components.ManuscriptDivider
import com.example.ui.components.NumberChipButton
import com.example.ui.components.PlanetarySigil
import com.example.ui.components.PolarityBadge

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun NumberDetailScreen(
    number: Int,
    onBack: () -> Unit,
    onNavigateToNumber: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val isSingle = number in 1..9
    val singleInfo = if (isSingle) CheiroSingleNumbers.get(number) else null
    val compoundInfo = if (!isSingle) CheiroCompoundNumbers.getOrDerive(number) else null
    val rootDigit = singleInfo?.number ?: compoundInfo?.rootNumber ?: 1

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (isSingle) {
                            "عدد $number — ${singleInfo?.planet}"
                        } else {
                            "عدد مرکب $number"
                        },
                        style = MaterialTheme.typography.headlineSmall
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("detail_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back_description)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 720.dp),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        ),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            PlanetarySigil(
                                singleDigit = rootDigit,
                                size = 96.dp,
                                displayLabel = number.toString()
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            if (singleInfo != null) {
                                Text(
                                    text = singleInfo.archetype,
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = "${singleInfo.planet} • ${singleInfo.element}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = "«${singleInfo.cheiroAxiom}»",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            } else if (compoundInfo != null) {
                                Text(
                                    text = compoundInfo.title,
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    PolarityBadge(polarity = compoundInfo.polarity)
                                    Surface(
                                        color = MaterialTheme.colorScheme.secondaryContainer,
                                        shape = MaterialTheme.shapes.extraSmall
                                    ) {
                                        Text(
                                            text = "ریشه فادیک $rootDigit (${CheiroSingleNumbers.get(rootDigit).planet})",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                    if (compoundInfo.borrowedFrom != null) {
                                        Surface(
                                            color = MaterialTheme.colorScheme.surfaceVariant,
                                            shape = MaterialTheme.shapes.extraSmall
                                        ) {
                                            Text(
                                                text = "برگرفته از کلید ${compoundInfo.borrowedFrom}",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.primary,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                            )
                                        }
                                    }
                                }
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = "نماد اسرارآمیز: ${compoundInfo.esotericSymbol}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }

                if (singleInfo != null) {
                    item {
                        DetailManuscriptCard(
                            icon = Icons.Filled.AutoAwesome,
                            title = "جوهره و ارتعاش کلی",
                            body = singleInfo.overview
                        )
                    }
                    item {
                        DetailManuscriptCard(
                            icon = Icons.Filled.Public,
                            title = "دوره نجومی و بروج تقویت‌کننده",
                            body = singleInfo.zodiacPeriod
                        )
                    }
                    item {
                        DetailManuscriptCard(
                            icon = Icons.Filled.ThumbUp,
                            title = "ویژگی‌های مثبت (قطب روشن)",
                            body = singleInfo.positiveTraits
                        )
                    }
                    item {
                        DetailManuscriptCard(
                            icon = Icons.Filled.ThumbDown,
                            title = "نقاط آسیب‌پذیر (قطب منفی)",
                            body = singleInfo.negativeTraits
                        )
                    }
                    item {
                        DetailManuscriptCard(
                            icon = Icons.Filled.Psychology,
                            title = "منش و ساختار ذهن",
                            body = singleInfo.characterAndMind
                        )
                    }
                    item {
                        DetailManuscriptCard(
                            icon = Icons.Filled.WorkOutline,
                            title = "شغل، رسالت و ثروت",
                            body = singleInfo.callingAndFortune
                        )
                    }
                    item {
                        DetailManuscriptCard(
                            icon = Icons.Filled.Favorite,
                            title = "عشق، ازدواج و همدلی",
                            body = singleInfo.loveAndCompanionship
                        )
                    }
                    item {
                        DetailManuscriptCard(
                            icon = Icons.Filled.HealthAndSafety,
                            title = "تمایلات جسمانی و سلامتی",
                            body = singleInfo.healthGuidance
                        )
                    }
                    item {
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surface
                            ),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Text(
                                    text = "تطبیق‌های سنتی کتاب کایرو",
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                CorrespondenceRow(
                                    icon = Icons.Filled.CalendarMonth,
                                    label = "تاریخ‌های خوش‌یمن ماه میلادی",
                                    value = singleInfo.favorableDates.joinToString(", ")
                                )
                                CorrespondenceRow(
                                    icon = Icons.Filled.CalendarMonth,
                                    label = "روزهای مبارک هفته",
                                    value = singleInfo.luckyDays.joinToString(" • ")
                                )
                                CorrespondenceRow(
                                    icon = Icons.Filled.Palette,
                                    label = "رنگ‌های هم‌ارتعاش",
                                    value = singleInfo.signatureColors.joinToString(" • ")
                                )
                                CorrespondenceRow(
                                    icon = Icons.Filled.Diamond,
                                    label = "سنگ‌ها و جواهرات موافق",
                                    value = singleInfo.gemstones.joinToString(" • ")
                                )
                                ManuscriptDivider()
                                Text(
                                    text = "اعداد هم‌نوا و موافق",
                                    style = MaterialTheme.typography.titleSmall
                                )
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    singleInfo.harmoniousNumbers.forEach { n ->
                                        NumberChipButton(
                                            number = n,
                                            onClick = { onNavigateToNumber(n) }
                                        )
                                    }
                                }
                                Text(
                                    text = "اعداد متضاد و چالش‌برانگیز",
                                    style = MaterialTheme.typography.titleSmall
                                )
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    singleInfo.challengingNumbers.forEach { n ->
                                        NumberChipButton(
                                            number = n,
                                            onClick = { onNavigateToNumber(n) }
                                        )
                                    }
                                }
                            }
                        }
                    }
                } else if (compoundInfo != null) {
                    item {
                        DetailManuscriptCard(
                            icon = Icons.Filled.AutoAwesome,
                            title = "خلاصه ارتعاش",
                            body = compoundInfo.summary
                        )
                    }
                    item {
                        DetailManuscriptCard(
                            icon = Icons.Filled.Psychology,
                            title = "تفسیر دقیق کتاب کایرو",
                            body = compoundInfo.detailedInterpretation
                        )
                    }
                    item {
                        DetailManuscriptCard(
                            icon = Icons.Filled.WorkOutline,
                            title = "توصیه کاربردی",
                            body = compoundInfo.counsel
                        )
                    }
                    item {
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surface
                            ),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(
                                    text = "بررسی عدد پایه و ریشه فادیک",
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text(
                                    text = "در نظام کایرو، عدد مرکب نیروی پنهان رویدادها را نشان می‌دهد و ریشه منفرد $rootDigit شخصیت بیرونی و سیاره حاکم را بیان می‌کند.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    NumberChipButton(
                                        number = rootDigit,
                                        labelPrefix = "ریشه ",
                                        onClick = { onNavigateToNumber(rootDigit) }
                                    )
                                    if (compoundInfo.borrowedFrom != null) {
                                        NumberChipButton(
                                            number = compoundInfo.borrowedFrom,
                                            labelPrefix = "کلید پایه ",
                                            onClick = { onNavigateToNumber(compoundInfo.borrowedFrom) }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DetailManuscriptCard(
    icon: ImageVector,
    title: String,
    body: String
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            Text(
                text = body,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun CorrespondenceRow(
    icon: ImageVector,
    label: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.secondary
        )
        Column {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
