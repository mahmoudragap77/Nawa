package com.nawa.nawa.screens


import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nawa.nawa.components.dial
import com.nawa.nawa.components.openWhatsApp
import com.nawa.nawa.data.aboutInfo
import com.nawa.nawa.ui.home.HomeViewModel

@Composable
fun HomeScreenRoute(
    onCategoryClick: (Int) -> Unit,
    onNotificationClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val context = LocalContext.current
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    HomeScreen(
        project = state.featuredProject,
        onCategoryClick = onCategoryClick,
        onNotificationClick = onNotificationClick,
        onCallClick = { context.dial(aboutInfo.phone) },
        onWhatsAppClick = { context.openWhatsApp(aboutInfo.whatsApp) },
        modifier = modifier,
    )
}