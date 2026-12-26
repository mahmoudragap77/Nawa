package com.nawa.nawa.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.nawa.R
import com.nawa.nawa.components.ActiveSponsorshipCard
import com.nawa.nawa.components.DonationCard
import com.nawa.nawa.components.DonationFilterChips
import com.nawa.nawa.components.DonationsSummaryCard
import com.nawa.nawa.components.EmptyView
import com.nawa.nawa.components.ErrorView
import com.nawa.nawa.components.LoadingView
import com.nawa.nawa.data.Donation
import com.nawa.nawa.data.DonationStatus
import com.nawa.nawa.data.MonthlySponsorship
import com.nawa.nawa.data.PaymentMethod
import com.nawa.nawa.ui.donationscreen.DonationFilter
import com.nawa.nawa.ui.donationscreen.MyDonationsUiState
import com.nawa.nawa.ui.theme.NawaTheme

@Composable
fun MyDonationsScreen(
    uiState: MyDonationsUiState,
    onFilterSelected: (DonationFilter) -> Unit,
    onStopSponsorshipClick: () -> Unit,
    onReceiptClick: (Donation) -> Unit,
    onDonateAgainClick: (Donation) -> Unit,
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val showContent = !uiState.isLoading && !uiState.isError && uiState.donations.isNotEmpty()

    if (showContent) {
        MyDonationsContent(
            uiState = uiState,
            onFilterSelected = onFilterSelected,
            onStopSponsorshipClick = onStopSponsorshipClick,
            onReceiptClick = onReceiptClick,
            onDonateAgainClick = onDonateAgainClick,
            modifier = modifier,
        )
    } else {
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            Text(
                text = stringResource(R.string.my_donations_title),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
            )
            val stateModifier = Modifier
                .weight(1f)
                .fillMaxWidth()
            when {
                uiState.isLoading -> LoadingView(stateModifier)
                uiState.isError -> ErrorView(
                    message = stringResource(R.string.error_generic),
                    onRetryClick = onRetryClick,
                    modifier = stateModifier,
                )

                else -> EmptyView(
                    message = stringResource(R.string.no_donations_yet),
                    modifier = stateModifier,
                )
            }
        }
    }
}

@Composable
private fun MyDonationsContent(
    uiState: MyDonationsUiState,
    onFilterSelected: (DonationFilter) -> Unit,
    onStopSponsorshipClick: () -> Unit,
    onReceiptClick: (Donation) -> Unit,
    onDonateAgainClick: (Donation) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Text(
                text = stringResource(R.string.my_donations_title),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
            )
        }

        item {
            DonationsSummaryCard(
                amount = uiState.totalAmount,
                projectCount = uiState.projectCount,
                donationCount = uiState.donationCount,
            )
        }

        uiState.activeSponsorship?.let { sponsorship ->
            item {
                ActiveSponsorshipCard(
                    title = sponsorship.title,
                    amount = sponsorship.amount,
                    nextDate = sponsorship.nextDate,
                    onStopClick = onStopSponsorshipClick,
                )
            }
        }

        item {
            DonationFilterChips(
                selected = uiState.selectedFilter,
                onFilterSelected = onFilterSelected,
            )
        }

        if (uiState.visibleDonations.isEmpty()) {
            item {
                Text(
                    text = stringResource(R.string.no_donations_in_filter),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        } else {
            items(uiState.visibleDonations, key = { it.id }) { donation ->
                DonationCard(
                    donation = donation,
                    onReceiptClick = { onReceiptClick(donation) },
                    onDonateAgainClick = { onDonateAgainClick(donation) },
                )
            }
        }
    }
}

@Preview(locale = "ar", showSystemUi = true)
@Composable
private fun MyDonationsScreenPreview() {
    NawaTheme {
        var state by remember {
            mutableStateOf(
                MyDonationsUiState(
                    donations = previewDonations,
                    activeSponsorship = MonthlySponsorship("كفالة الأيتام", 300, "1 يناير 2027"),
                )
            )
        }
        MyDonationsScreen(
            uiState = state,
            onFilterSelected = { state = state.copy(selectedFilter = it) },
            onStopSponsorshipClick = {},
            onReceiptClick = {},
            onDonateAgainClick = {},
            onRetryClick = {},
        )
    }
}

private val previewDonations = listOf(
    Donation(
        id = 1, projectId = "3", title = "بطانية الشتاء", amount = 50,
        date = "12 نوفمبر 2026", paymentMethod = PaymentMethod.VODAFONE_CASH,
        receiptNumber = "10234", status = DonationStatus.CONFIRMED,
        update = "تحديث عام من الجمعية، دون أسماء أو صور المستفيدين",
    ),
    Donation(
        id = 2, projectId = "5", title = "زكاة المال", amount = 500,
        date = "28 نوفمبر 2026", paymentMethod = PaymentMethod.INSTA_PAY,
        receiptNumber = null, status = DonationStatus.PENDING,
    ),
)