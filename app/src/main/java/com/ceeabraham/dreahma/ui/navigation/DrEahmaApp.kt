package com.ceeabraham.dreahma.ui.navigation

import android.app.Activity
import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.activity.compose.BackHandler
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ceeabraham.dreahma.R
import com.ceeabraham.dreahma.ui.screens.AskDrEahmaScreen
import com.ceeabraham.dreahma.ui.screens.FollowUpsScreen
import com.ceeabraham.dreahma.ui.screens.NewCaseScreen
import com.ceeabraham.dreahma.ui.screens.ReportsScreen
import com.ceeabraham.dreahma.ui.screens.RepertoryScreen

object Routes {
    const val NEW_CASE = "new_case"
    const val FOLLOW_UPS = "follow_ups"
    const val REPERTORY = "repertory"
    const val ASK_DR_EAHMA = "ask_dr_eahma"
    const val REPORTS = "reports"
}

private data class BottomNavItem(
    val route: String,
    @StringRes val label: Int,
    val icon: ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DrEahmaApp() {
    val navController = rememberNavController()
    val currentRoute by navController.currentBackStackEntryAsState()
    val activity = LocalContext.current as? Activity
    var showExitDialog by remember { mutableStateOf(false) }

    val items = listOf(
        BottomNavItem(Routes.NEW_CASE, R.string.nav_new_case, Icons.Default.Home),
        BottomNavItem(Routes.FOLLOW_UPS, R.string.nav_follow_ups, Icons.Default.History),
        BottomNavItem(Routes.REPERTORY, R.string.nav_repertory, Icons.Default.Search),
        BottomNavItem(Routes.ASK_DR_EAHMA, R.string.nav_ask_dr_eahma, Icons.Default.Email),
        BottomNavItem(Routes.REPORTS, R.string.nav_reports, Icons.Default.Star)
    )

    BackHandler {
        if (currentRoute?.destination?.route == Routes.NEW_CASE) {
            showExitDialog = true
        } else {
            navController.popBackStack()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text(stringResource(R.string.app_title)) })
        },
        bottomBar = {
            NavigationBar {
                items.forEach { item ->
                    NavigationBarItem(
                        selected = currentRoute?.destination?.route == item.route,
                        onClick = {
                            navController.navigate(item.route) {
                                popUpTo(Routes.NEW_CASE) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = stringResource(item.label)
                            )
                        },
                        label = { Text(stringResource(item.label)) }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.NEW_CASE,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Routes.NEW_CASE) {
                NewCaseScreen(viewModel())
            }
            composable(Routes.FOLLOW_UPS) {
                FollowUpsScreen()
            }
            composable(Routes.REPERTORY) {
                RepertoryScreen()
            }
            composable(Routes.ASK_DR_EAHMA) {
                AskDrEahmaScreen()
            }
            composable(Routes.REPORTS) {
                ReportsScreen()
            }
        }
    }

    if (showExitDialog) {
        AlertDialog(
            onDismissRequest = { showExitDialog = false },
            title = { Text(stringResource(R.string.exit_title)) },
            text = { Text(stringResource(R.string.exit_message)) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showExitDialog = false
                        activity?.finish()
                    }
                ) {
                    Text(stringResource(R.string.exit_confirm))
                }
            },
            dismissButton = {
                TextButton(onClick = { showExitDialog = false }) {
                    Text(stringResource(R.string.exit_cancel))
                }
            }
        )
    }
}
