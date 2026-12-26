package com.nawa.nawa.screens

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.nawa.R
import com.nawa.nawa.components.CategoryGrid
import com.nawa.nawa.components.ContactOptionsDialog
import com.nawa.nawa.components.DayBanner
import com.nawa.nawa.components.DonationSheetRoute
import com.nawa.nawa.components.FeaturedProjectCard
import com.nawa.nawa.components.HomeHeader
import com.nawa.nawa.components.ImpactStatCard
import com.nawa.nawa.components.OrganizationInfoCard
import com.nawa.nawa.components.SectionTitle
import com.nawa.nawa.data.FEATURED_DEFAULT_AMOUNT
import com.nawa.nawa.data.Project
import com.nawa.nawa.data.ProjectType
import com.nawa.nawa.data.categories
import com.nawa.nawa.data.impactStats
import com.nawa.nawa.ui.theme.NawaTheme
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale

@Composable
fun HomeScreen(
    project: Project?,
    onCategoryClick: (Int) -> Unit,
    onNotificationClick: () -> Unit,
    onCallClick: () -> Unit,
    onWhatsAppClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val currentDay = remember {
        LocalDate.now()
            .dayOfWeek
            .getDisplayName(TextStyle.FULL, Locale.getDefault())
    }
    var selectedAmount by rememberSaveable { mutableIntStateOf(FEATURED_DEFAULT_AMOUNT) }
    var showDonationSheet by rememberSaveable { mutableStateOf(false) }
    var showContactDialog by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        HomeHeader(onNotificationClick = onNotificationClick)

        DayBanner(
            currentDay = currentDay,
            onDonateClick = { showDonationSheet = true },
        )
        project?.let {
            FeaturedProjectCard(
                project = it,
                selectedAmount = selectedAmount,
                onAmountSelected = { selectedAmount = it },
                onDonateClick = { showDonationSheet = true },
            )

        }

        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            SectionTitle(text = stringResource(R.string.choose_category))
            CategoryGrid(
                categories = categories,
                selectedId = null,
                onCategoryClick = { onCategoryClick(it.id) },
            )
        }

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            SectionTitle(text = stringResource(R.string.our_impact))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                impactStats.forEach { stat ->
                    ImpactStatCard(stat = stat, modifier = Modifier.weight(1f))
                }
            }
        }

        OrganizationInfoCard(onContactClick = { showContactDialog = true })
    }

    if (showDonationSheet) {
        DonationSheetRoute(
            projectName = project!!.title,
            initialAmount = selectedAmount,
            onDismiss = { showDonationSheet = false },
        )
    }

    if (showContactDialog) {
        ContactOptionsDialog(
            onDismiss = { showContactDialog = false },
            onCallClick = onCallClick,
            onWhatsAppClick = onWhatsAppClick,
        )
    }
}

private val previewProject = Project(
    id = "4",
    title = "مستشفى خيري متكامل",
    description = "مستشفى خيري متكامل",
    type = ProjectType.FundingGoal,
    categoryId = 3,
    raised = 2000,
    goal = 50000,
)

@Preview(showSystemUi = true, locale = "ar")
@Composable
private fun HomeScreenPreview() {
    NawaTheme {
        HomeScreen(
            project = previewProject,
            onCategoryClick = {},
            onNotificationClick = {},
            onCallClick = {},
            onWhatsAppClick = {},
        )
    }
}

@Preview(
    showSystemUi = true,
    locale = "ar",
    uiMode = Configuration.UI_MODE_NIGHT_YES or Configuration.UI_MODE_TYPE_NORMAL,
    showBackground = true,
)
@Composable
private fun HomeScreenNightPreview() {
    NawaTheme {
        HomeScreen(
            project = previewProject,
            onCategoryClick = {},
            onNotificationClick = {},
            onCallClick = {},
            onWhatsAppClick = {},
        )
    }
}