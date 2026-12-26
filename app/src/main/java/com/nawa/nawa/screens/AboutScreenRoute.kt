package com.nawa.nawa.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.nawa.nawa.components.dial
import com.nawa.nawa.components.openWhatsApp
import com.nawa.nawa.data.aboutInfo

@Composable
fun AboutScreenRoute(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current

    AboutScreen(
        info = aboutInfo,
        onBackClick = onBackClick,
        onCallClick = { context.dial(aboutInfo.phone) },
        onWhatsAppClick = { context.openWhatsApp(aboutInfo.whatsApp) },
        modifier = modifier
    )
}

