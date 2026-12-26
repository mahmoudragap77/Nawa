package com.nawa.nawa.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.nawa.R
import com.nawa.nawa.components.AmountSelectorCard
import com.nawa.nawa.components.DonateBottomBar
import com.nawa.nawa.components.DonationBreakdownCard
import com.nawa.nawa.components.InfoSection
import com.nawa.nawa.components.PrivacyNoteCard
import com.nawa.nawa.components.ProjectImage
import com.nawa.nawa.components.ProjectInfoHeader
import com.nawa.nawa.components.RegistrationNote
import com.nawa.nawa.data.Project
import com.nawa.nawa.data.projects
import com.nawa.nawa.ui.theme.NawaTheme


@Composable
fun ProjectDetailsScreen(
    project: Project,
    selectedAmount: Int,
    onAmountSelected: (Int) -> Unit,
    onBackClick: () -> Unit,
    onShareClick: () -> Unit,
    onDonateClick: (Int) -> Unit,
    onSaveClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    Scaffold(
        modifier = modifier,
        bottomBar = {
            DonateBottomBar(
                selectedAmount = selectedAmount,
                onDonateClick = onDonateClick,
                onSaveClick = onSaveClick
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            ProjectImage(
                painter = painterResource(R.drawable.kafala),
                description = project.title,
                onBackClick = onBackClick,
                onShareClick = onShareClick

            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .offset(y = (-16).dp)
                    .clip(RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp))
                    .background(MaterialTheme.colorScheme.background)
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                ProjectInfoHeader(project = project)
                AmountSelectorCard(
                    projectTitle = project.title,
                    subtitle = stringResource(R.string.amount_stop_anytime),
                    selectedAmount = selectedAmount,
                    onAmountSelected = onAmountSelected
                )
                InfoSection(
                    text = stringResource(R.string.about, project.title),
                    description = project.description
                )
                DonationBreakdownCard(
                    project = project
                )
                PrivacyNoteCard()
                RegistrationNote()


            }
        }
    }

}


@Preview(showSystemUi = true, showBackground = true, locale = "ar")
@Composable
private fun ProjectDetailsScreenPreview() {
    NawaTheme {
        ProjectDetailsScreen(
            project = projects.first(),
            selectedAmount = 500,
            onAmountSelected = { },
            onBackClick = {},
            onShareClick = {},
            onDonateClick = { },
            onSaveClick = {},
        )
    }


}