package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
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
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.domain.engine.CheiroCalculator
import com.example.domain.model.CompoundNumberInterpretation
import com.example.domain.model.SingleNumberInterpretation
import com.example.domain.model.VibrationPolarity
import com.example.ui.BookFilterTab
import com.example.ui.CheiroUiState
import com.example.ui.components.ChaldeanLetterTile
import com.example.ui.components.ManuscriptDivider
import com.example.ui.components.NumberChipButton
import com.example.ui.components.PlanetarySigil
import com.example.ui.components.PolarityBadge

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BookScreen(
    uiState: CheiroUiState,
    onSelectTab: (BookFilterTab) -> Unit,
    onSearchChange: (String) -> Unit,
    onTogglePolarity: (VibrationPolarity?) -> Unit,
    onMatrixWordChange: (String) -> Unit,
    onOpenNumberDetail: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 840.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Card(
                    shape = MaterialTheme.shapes.large,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(152.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_book_banner),
                            contentDescription = "جلد کتاب اعداد کایرو",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(
                                            Color.Black.copy(alpha = 0.65f),
                                            Color.Black.copy(alpha = 0.85f)
                                        )
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(20.dp),
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = stringResource(R.string.book_subtitle),
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = stringResource(R.string.book_title),
                                style = MaterialTheme.typography.headlineLarge,
                                color = Color.White
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "مرور کامل 9 عدد سیاره‌ای ساده، تمام 43 کلید مرکب (10 تا 52) و جدول حروف کلدانی.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                        }
                    }
                }
            }

            item {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    BookFilterTab.entries.forEach { tab ->
                        FilterChip(
                            selected = uiState.bookFilterTab == tab,
                            onClick = { onSelectTab(tab) },
                            label = { Text(tab.label) },
                            modifier = Modifier.testTag("book_tab_${tab.name.lowercase()}")
                        )
                    }
                }
            }

            if (uiState.bookFilterTab != BookFilterTab.CHALDEAN) {
                item {
                    OutlinedTextField(
                        value = uiState.bookSearchQuery,
                        onValueChange = onSearchChange,
                        placeholder = { Text("جست‌وجوی عدد، نام سیاره یا عنوان...") },
                        leadingIcon = {
                            Icon(imageVector = Icons.Filled.Search, contentDescription = null)
                        },
                        trailingIcon = {
                            if (uiState.bookSearchQuery.isNotEmpty()) {
                                IconButton(
                                    onClick = { onSearchChange("") },
                                    modifier = Modifier.testTag("book_clear_search")
                                ) {
                                    Icon(imageVector = Icons.Filled.Clear, contentDescription = "پاک کردن جست‌وجو")
                                }
                            }
                        },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("book_search_input")
                    )
                }
            }

            if (uiState.bookFilterTab == BookFilterTab.COMPOUND) {
                item {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        VibrationPolarity.entries.forEach { polarity ->
                            FilterChip(
                                selected = uiState.polarityFilter == polarity,
                                onClick = { onTogglePolarity(polarity) },
                                label = { Text(polarity.label) },
                                modifier = Modifier.testTag("polarity_filter_${polarity.name.lowercase()}")
                            )
                        }
                    }
                }
            }

            when (uiState.bookFilterTab) {
                BookFilterTab.SINGLE -> {
                    val itemsList = uiState.filteredSingles
                    if (itemsList.isEmpty()) {
                        item { EmptyBookState() }
                    } else {
                        items(itemsList, key = { it.number }) { item ->
                            SingleNumberRowCard(
                                item = item,
                                onClick = { onOpenNumberDetail(item.number) }
                            )
                        }
                    }
                }

                BookFilterTab.COMPOUND -> {
                    val itemsList = uiState.filteredCompounds
                    if (itemsList.isEmpty()) {
                        item { EmptyBookState() }
                    } else {
                        items(itemsList, key = { it.number }) { item ->
                            CompoundNumberRowCard(
                                item = item,
                                onClick = { onOpenNumberDetail(item.number) }
                            )
                        }
                    }
                }

                BookFilterTab.CHALDEAN -> {
                    item {
                        ChaldeanMatrixCard(
                            testWord = uiState.matrixTestWord,
                            onWordChange = onMatrixWordChange,
                            onInspectNumber = onOpenNumberDetail
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SingleNumberRowCard(
    item: SingleNumberInterpretation,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick)
            .testTag("single_card_${item.number}"),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            PlanetarySigil(
                singleDigit = item.number,
                size = 66.dp
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${item.planet} • ${item.element}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = item.archetype,
                    style = MaterialTheme.typography.headlineSmall
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = item.cheiroAxiom,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = "مشاهده عدد ${item.number}",
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun CompoundNumberRowCard(
    item: CompoundNumberInterpretation,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick)
            .testTag("compound_card_${item.number}"),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            PlanetarySigil(
                singleDigit = item.rootNumber,
                size = 64.dp,
                displayLabel = item.number.toString()
            )
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    PolarityBadge(polarity = item.polarity)
                    Text(
                        text = if (item.borrowedFrom != null) {
                            "ریشه ${item.rootNumber} • کلید ${item.borrowedFrom}"
                        } else {
                            "ریشه ${item.rootNumber}"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = item.summary,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = "مشاهده عدد مرکب ${item.number}",
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ChaldeanMatrixCard(
    testWord: String,
    onWordChange: (String) -> Unit,
    onInspectNumber: (Int) -> Unit
) {
    val calc = CheiroCalculator.calculateNameNumber(testWord)

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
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
                    text = "جدول الفبای کلدانی (Chaldean Alphabet)",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "برخلاف نظام فیثاغورثی که حروف انگلیسی را به ترتیب 1 تا 9 می‌چیند، کایرو از مقیاس باستانی کلدانی بر پایه ارتعاش آوایی بهره می‌برد. عدد 9 مقدس است و به هیچ حرفی اختصاص نمی‌یابد.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                (1..9).forEach { digit ->
                    val letters = CheiroCalculator.chaldeanGroups[digit].orEmpty()
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                        shape = MaterialTheme.shapes.small,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(MaterialTheme.shapes.small)
                            .clickable { onInspectNumber(digit) }
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "$digit",
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                                Text(
                                    text = if (letters.isEmpty()) {
                                        "Sacred — Unassigned (مقدس)"
                                    } else {
                                        letters.joinToString("  •  ")
                                    },
                                    style = MaterialTheme.typography.titleSmall,
                                    color = if (letters.isEmpty()) {
                                        MaterialTheme.colorScheme.secondary
                                    } else {
                                        MaterialTheme.colorScheme.onSurface
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }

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
                    text = "آزمایشگر واژه، نام تجاری یا عنوان",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.primary
                )
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                    OutlinedTextField(
                        value = testWord,
                        onValueChange = onWordChange,
                        label = { Text("Enter English word or brand name") },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("matrix_word_input")
                    )
                }
                if (calc != null) {
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            calc.letters.forEach { ChaldeanLetterTile(it) }
                        }
                    }
                    ManuscriptDivider()
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        NumberChipButton(
                            number = calc.compoundTotal,
                            labelPrefix = "مجموع مرکب ",
                            onClick = { onInspectNumber(calc.compoundTotal) }
                        )
                        NumberChipButton(
                            number = calc.singleNumber,
                            labelPrefix = "ریشه فادیک ",
                            onClick = { onInspectNumber(calc.singleNumber) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyBookState() {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.MenuBook,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "فصل یا عدد هم‌خوانی یافت نشد",
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "عبارت دیگری جست‌وجو کنید یا فیلتر قطبیت را پاک نمایید.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
