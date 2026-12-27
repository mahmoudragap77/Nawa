package com.nawa.nawa.components

import android.content.res.Configuration
import androidx.annotation.StringRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nawa.nawa.R
import com.nawa.nawa.data.Project
import com.nawa.nawa.data.ProjectType
import com.nawa.nawa.data.projects
import com.nawa.nawa.ui.theme.NawaTheme


@Composable
fun ProjectCard(
    project: Project,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    val progress = if (project.raised != null && project.goal != null && project.goal > 0) {
        (project.raised.toFloat() / project.goal).coerceIn(0f, 1f)
    } else {
        0f // default to 0 if values are missing or invalid
    }

    val (container, content) = badgeColor(project.type)

    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(120.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.outlineVariant
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Image(
                painter = painterResource(projectImageRes(project.imageUrl)),
                contentDescription = null,
                modifier = Modifier
                    .size(88.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop,
                alignment = Alignment.Center
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 16.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(container)
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                ) {

                    Text(
                        text = stringResource(project.type.badgeRes()),
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = content
                        ),
                    )
                }



                Text(
                    text = project.title,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontSize = 16.sp
                    ),
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1
                )

                Spacer(modifier = Modifier.height(2.dp))

                if (project.raised != null && project.goal != null) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp)
                    ) {
                        ProgressIndicator(currentProgress = progress)
                        Text(
                            text = stringResource(
                                R.string.raised_of_goal,
                                project.raised,
                                project.goal
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                } else {
                    Text(
                        text = project.description,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 1
                    )
                }


            }


        }
    }
}

@StringRes
private fun ProjectType.badgeRes(): Int = when (this) {
    ProjectType.Monthly -> R.string.monthly
    ProjectType.Seasonal -> R.string.season_project
    ProjectType.FundingGoal -> R.string.goal
}

@Preview(showBackground = true, showSystemUi = true, locale = "ar")
@Composable
private fun ProjectCardMonthlyPreview() {
    NawaTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            ProjectCard(
                project = projects.first(),
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true, locale = "ar")
@Composable
private fun ProjectCardSeasonPreview() {
    NawaTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            ProjectCard(
                project = projects.first(),
            )
        }
    }
}

@Preview(
    showBackground = true, showSystemUi = true, locale = "ar",
    uiMode = Configuration.UI_MODE_NIGHT_YES or Configuration.UI_MODE_TYPE_NORMAL
)
@Composable
private fun ProjectCardGoalPreview() {
    NawaTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            ProjectCard(
                project = projects.first(),
            )
        }
    }
}
