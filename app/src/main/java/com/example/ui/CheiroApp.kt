package com.example.ui

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.R
import com.example.ui.screens.BookScreen
import com.example.ui.screens.CalculatorScreen
import com.example.ui.screens.HarmonyScreen
import com.example.ui.screens.NumberDetailScreen

object CheiroRoutes {
    const val CALCULATOR = "calculator"
    const val BOOK = "book"
    const val HARMONY = "harmony"
    const val NUMBER_DETAIL = "number_detail/{number}"

    fun detailRoute(number: Int): String = "number_detail/$number"
}

private data class TopLevelDestination(
    val route: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val topDestinations = listOf(
    TopLevelDestination(
        route = CheiroRoutes.CALCULATOR,
        labelRes = R.string.nav_calculator,
        selectedIcon = Icons.Filled.Calculate,
        unselectedIcon = Icons.Outlined.Calculate,
        testTag = "nav_calculator"
    ),
    TopLevelDestination(
        route = CheiroRoutes.BOOK,
        labelRes = R.string.nav_book,
        selectedIcon = Icons.Filled.AutoStories,
        unselectedIcon = Icons.Outlined.AutoStories,
        testTag = "nav_book"
    ),
    TopLevelDestination(
        route = CheiroRoutes.HARMONY,
        labelRes = R.string.nav_harmony,
        selectedIcon = Icons.Filled.Favorite,
        unselectedIcon = Icons.Outlined.FavoriteBorder,
        testTag = "nav_harmony"
    )
)

@Composable
fun CheiroApp(
    uiState: CheiroUiState,
    viewModel: CheiroViewModel,
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val isTopLevel = topDestinations.any { it.route == currentRoute }

    fun navigateTop(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        BoxWithConstraints(modifier = modifier.fillMaxSize()) {
            val useRail = maxWidth >= 600.dp

            Scaffold(
                contentWindowInsets = WindowInsets.safeDrawing,
                containerColor = MaterialTheme.colorScheme.background,
                bottomBar = {
                    if (isTopLevel && !useRail) {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface
                        ) {
                            topDestinations.forEach { dest ->
                                val selected = currentRoute == dest.route
                                val label = stringResource(dest.labelRes)
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateTop(dest.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = label
                                        )
                                    },
                                    label = { Text(label) },
                                    modifier = Modifier.testTag(dest.testTag)
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    if (isTopLevel && useRail) {
                        NavigationRail(
                            containerColor = MaterialTheme.colorScheme.surface
                        ) {
                            topDestinations.forEach { dest ->
                                val selected = currentRoute == dest.route
                                val label = stringResource(dest.labelRes)
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { navigateTop(dest.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = label
                                        )
                                    },
                                    label = { Text(label) },
                                    modifier = Modifier.testTag(dest.testTag)
                                )
                            }
                        }
                    }

                    NavHost(
                        navController = navController,
                        startDestination = CheiroRoutes.CALCULATOR,
                        modifier = Modifier.weight(1f)
                    ) {
                        composable(CheiroRoutes.CALCULATOR) {
                            CalculatorScreen(
                                uiState = uiState,
                                onBirthDatePartsChange = viewModel::updateBirthDateParts,
                                onBirthDatePicked = viewModel::setBirthDateFromPicker,
                                onFullNameChange = viewModel::updateFullName,
                                onClearName = viewModel::clearInputs,
                                onApplyPreset = viewModel::applyPresetChart,
                                onOpenNumberDetail = { number ->
                                    navController.navigate(CheiroRoutes.detailRoute(number))
                                },
                                onToggleTheme = viewModel::toggleThemeMode
                            )
                        }
                        composable(CheiroRoutes.BOOK) {
                            BookScreen(
                                uiState = uiState,
                                onSelectTab = viewModel::setBookFilterTab,
                                onSearchChange = viewModel::updateBookSearch,
                                onTogglePolarity = viewModel::togglePolarityFilter,
                                onMatrixWordChange = viewModel::updateMatrixTestWord,
                                onOpenNumberDetail = { number ->
                                    navController.navigate(CheiroRoutes.detailRoute(number))
                                }
                            )
                        }
                        composable(CheiroRoutes.HARMONY) {
                            HarmonyScreen(
                                uiState = uiState,
                                onPartnerNameChange = viewModel::updatePartnerName,
                                onPartnerDatePartsChange = viewModel::updatePartnerDateParts,
                                onPartnerDatePicked = viewModel::setPartnerDateFromPicker,
                                onOpenNumberDetail = { number ->
                                    navController.navigate(CheiroRoutes.detailRoute(number))
                                }
                            )
                        }
                        composable(
                            route = CheiroRoutes.NUMBER_DETAIL,
                            arguments = listOf(navArgument("number") { type = NavType.IntType })
                        ) { entry ->
                            val number = entry.arguments?.getInt("number") ?: 1
                            NumberDetailScreen(
                                number = number,
                                onBack = { navController.popBackStack() },
                                onNavigateToNumber = { nextNumber ->
                                    navController.navigate(CheiroRoutes.detailRoute(nextNumber))
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
