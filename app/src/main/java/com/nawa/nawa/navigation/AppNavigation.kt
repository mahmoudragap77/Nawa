package com.nawa.nawa.navigation

import android.app.Activity
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.nawa.nawa.data.ZAKAT_CALCULATOR_ID
import com.nawa.nawa.screens.AboutScreenRoute
import com.nawa.nawa.screens.HomeScreenRoute
import com.nawa.nawa.screens.MoreScreenRoute
import com.nawa.nawa.screens.MyDonationsRoute
import com.nawa.nawa.screens.NotificationsScreenRoute
import com.nawa.nawa.screens.ProjectDetailsScreenRoute
import com.nawa.nawa.screens.ProjectsScreenRoute
import com.nawa.nawa.ui.projects.ProjectDetailsViewModel
import com.nawa.nawa.ui.projects.ProjectsViewModel

private val noTransition = NavDisplay.transitionSpec {
    EnterTransition.None togetherWith ExitTransition.None
}

@Composable
fun AppNav(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val backStack = rememberNavBackStack(HomeKey)

    val tabKeys = remember { BottomTabs.entries.map { it.key } }

    val onTabSelected: (BottomTabs) -> Unit = { tab ->
        if (backStack.lastOrNull() != tab.key) {
            backStack.remove(tab.key)
            backStack.add(tab.key)
        }
    }

    NavDisplay(
        backStack = backStack,
        modifier = modifier,
        onBack = {
            val current = backStack.lastOrNull()
            when {
                // الرئيسية: اخرج من التطبيق
                current == HomeKey -> (context as? Activity)?.finish()

                // أي تاب تاني: ارجع للرئيسية (والتابات التانية تفضل محفوظة)
                current in tabKeys -> {
                    backStack.remove(HomeKey)
                    backStack.add(HomeKey)
                }

                // أي شاشة تانية (تفاصيل، إشعارات، عن الجمعية، فئة): ارجع خطوة
                else -> backStack.removeLastOrNull()
            }
        },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),

        entryProvider = entryProvider {

            entry<HomeKey>(metadata = noTransition) {
                MainScaffold(BottomTabs.Home, onTabSelected) {
                    HomeScreenRoute(
                        onCategoryClick = { id ->
                            if (id != ZAKAT_CALCULATOR_ID) backStack.add(ProjectsKey(id)) // TODO: zakat calculator
                        },
                        onNotificationClick = { backStack.add(NotificationsKey) },
                    )
                }
            }

            entry<ProjectsKey>(metadata = noTransition) { key ->
                val vm = hiltViewModel<ProjectsViewModel, ProjectsViewModel.Factory>(
                    creationCallback = { factory -> factory.create(key.categoryId) }
                )
                MainScaffold(BottomTabs.Projects, onTabSelected) {
                    ProjectsScreenRoute(
                        viewModel = vm,
                        onProjectClick = { backStack.add(ProjectDetailKey(it)) }
                    )
                }
            }
            entry<ProjectDetailKey> { key ->
                val viewModel =
                    hiltViewModel<ProjectDetailsViewModel, ProjectDetailsViewModel.Factory>(
                        creationCallback = { factory -> factory.create(key.id) }
                    )
                ProjectDetailsScreenRoute(
                    viewModel = viewModel,
                    onBackClick = { backStack.removeLastOrNull() },
                    onShareClick = {  /*TODO:Share*/ },
                )
            }
            entry<MyDonationsKey>(metadata = noTransition) {
                MainScaffold(BottomTabs.MyDonation, onTabSelected) { MyDonationsRoute() }
            }

            entry<MoreKey>(metadata = noTransition) {
                MainScaffold(BottomTabs.More, onTabSelected) {
                    MoreScreenRoute(
                        onAboutClick = { backStack.add(AboutKey) },
                        onNotificationsClick = { backStack.add(NotificationsKey) },
                    )
                }
            }
            entry<AboutKey> {
                AboutScreenRoute(onBackClick = { backStack.removeLastOrNull() })
            }
            entry<NotificationsKey> {
                NotificationsScreenRoute(onBackClick = { backStack.removeLastOrNull() })
            }


        }
    )
}
