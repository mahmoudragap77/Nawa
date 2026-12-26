package com.nawa.nawa.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nawa.nawa.R
import com.nawa.nawa.components.DonationSheetRoute
import com.nawa.nawa.components.EmptyView
import com.nawa.nawa.components.ErrorView
import com.nawa.nawa.components.LoadingView
import com.nawa.nawa.data.DEFAULT_AMOUNT
import com.nawa.nawa.ui.projects.ProjectDetailsViewModel

@Composable
fun ProjectDetailsScreenRoute(
    viewModel: ProjectDetailsViewModel,
    onBackClick: () -> Unit,
    onShareClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    var selectedAmount by rememberSaveable { mutableIntStateOf(DEFAULT_AMOUNT) }
    var showDonationSheet by rememberSaveable { mutableStateOf(false) }

    val project = state.project
    when {
        state.isLoading -> LoadingView(modifier = modifier)
        state.isError -> ErrorView(
            message = stringResource(R.string.error_generic),
            onRetryClick = viewModel::onRetry,
            modifier = modifier,
        )

        project == null -> EmptyView(
            message = stringResource(R.string.project_not_found),
            modifier = modifier,
        )

        else -> {
            ProjectDetailsScreen(
                project = project,
                selectedAmount = selectedAmount,
                onAmountSelected = { selectedAmount = it },
                onBackClick = onBackClick,
                onShareClick = onShareClick,
                onDonateClick = { showDonationSheet = true },
                onSaveClick = {},
                modifier = modifier,
            )
            if (showDonationSheet) {
                DonationSheetRoute(
                    projectName = project.title,
                    initialAmount = selectedAmount,
                    onDismiss = { showDonationSheet = false },
                )
            }
        }
    }
}