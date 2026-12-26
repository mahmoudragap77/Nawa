package com.nawa.nawa.components

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.nawa.R
import com.nawa.nawa.data.FEATURED_DEFAULT_AMOUNT
import com.nawa.nawa.data.Project
import com.nawa.nawa.data.ProjectType
import com.nawa.nawa.data.featuredAmounts
import com.nawa.nawa.ui.theme.NawaTheme


@Composable
fun FeaturedProjectCard(
    project: Project,
    selectedAmount: Int,
    onAmountSelected: (Int) -> Unit,
    onDonateClick: () -> Unit,
    modifier: Modifier = Modifier,
    amounts: List<Int> = featuredAmounts
) {
    val raised = project.raised
    val goal = project.goal
    val endDate = project.endDate

    val interaction = remember { MutableInteractionSource() }

    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier,
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.kafala),
                    contentDescription = stringResource(R.string.kafala_description),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                )
                BadgeBox(
                    project = project,
                    modifier = Modifier.padding(12.dp)
                )
            }

            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()
            ) {
                SectionTitle(
                    text = project.title
                )
                SectionDescription(
                    text = project.description
                )
                Spacer(modifier = Modifier.height(20.dp))
                if (goal != null && raised != null && goal > 0) {

                    val progress = (raised.toFloat() / goal).coerceIn(0f, 1f)

                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        SectionTitle(
                            text = stringResource(R.string.total_amount_egp, raised)
                        )
                        SectionDescription(
                            text = stringResource(R.string.of_goal_egp, goal)
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                    ProgressIndicator(
                        currentProgress = progress
                    )
                    Spacer(Modifier.height(8.dp))
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        SectionDescription(
                            text = stringResource(
                                R.string.remaining,
                                (goal - raised).coerceAtLeast(0)
                            )
                        )
                        endDate?.let {
                            SectionDescription(
                                text = stringResource(R.string.ends_on, it)
                            )
                        }
                    }

                } else {
                    project.tagline?.let {
                        SectionTitle(
                            text = it,
                            modifier = Modifier.align(Alignment.CenterHorizontally)
                        )
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .selectableGroup(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                amounts.forEach { amount ->
                    AmountChip(
                        amount = amount,
                        selected = amount == selectedAmount,
                        onClick = { onAmountSelected(amount) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            Button(
                onClick = onDonateClick,
                interactionSource = interaction,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .height(56.dp)
                    .pressScale(interaction),
                shape = RoundedCornerShape(28.dp)
            ) {
                Text(
                    text = stringResource(R.string.donate_now_with_amount, selectedAmount),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.width(8.dp))
                Icon(
                    painter = painterResource(R.drawable.heart),
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(Modifier.height(8.dp))


        }
    }
}

@Preview(showSystemUi = true, locale = "ar")
@Composable
private fun FeaturedProjectCardLightPreview() {
    NawaTheme {
        FeaturedProjectCard(
            project = Project(
                id = "4",
                title = "مستشفى خيري متكامل",
                description = "مستشفى خيري متكامل",
                type = ProjectType.FundingGoal,
                categoryId = 3,
                raised = 2000,
                goal = 50000,
            ),
            selectedAmount = FEATURED_DEFAULT_AMOUNT,
            onDonateClick = {},
            onAmountSelected = {}
        )
    }
}

@Preview(
    showSystemUi = true, locale = "ar",
    uiMode = Configuration.UI_MODE_NIGHT_YES or Configuration.UI_MODE_TYPE_NORMAL
)
@Composable
private fun FeaturedProjectCardDarkPreview() {
    NawaTheme {
        FeaturedProjectCard(
            project = Project(
                id = "4",
                title = "مستشفى خيري متكامل",
                description = "مستشفى خيري متكامل",
                type = ProjectType.FundingGoal,
                categoryId = 3,
                raised = 2000,
                goal = 50000,
            ),
            selectedAmount = FEATURED_DEFAULT_AMOUNT,
            onDonateClick = {},
            onAmountSelected = {}
        )

    }
}

