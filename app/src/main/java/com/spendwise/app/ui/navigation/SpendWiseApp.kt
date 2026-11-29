package com.spendwise.app.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.spendwise.app.ui.expenses.AddExpenseScreen
import com.spendwise.app.ui.expenses.ExpensesScreen
import com.spendwise.app.ui.theme.SpendWiseTheme

private const val ROUTE_ADD_EXPENSE = "add_expense"

@Composable
fun SpendWiseApp() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    Scaffold(
        bottomBar = {
            NavigationBar {
                Destination.bottomBarItems.forEach { item ->
                    val selected = currentDestination?.hierarchy?.any { it.route == item.route } == true
                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                contentDescription = item.label
                            )
                        },
                        label = { Text(item.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Destination.Dashboard.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Destination.Dashboard.route) {
                EmptyScreen("Tableau de bord")
            }
            composable(Destination.Expenses.route) {
                ExpensesScreen(
                    onAddClick = { navController.navigate(ROUTE_ADD_EXPENSE) }
                )
            }
            composable(ROUTE_ADD_EXPENSE) {
                AddExpenseScreen(
                    onSaved = { navController.popBackStack() }
                )
            }
            composable(Destination.Budgets.route) {
                EmptyScreen("Budgets")
            }
            composable(Destination.Settings.route) {
                EmptyScreen("Paramètres")
            }
        }
    }
}

@Composable
fun EmptyScreen(title: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = "$title — écran à implémenter")
    }
}

@Preview(showBackground = true)
@Composable
fun SpendWiseAppPreview() {
    SpendWiseTheme {
        SpendWiseApp()
    }
}