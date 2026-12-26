package com.nawa.nawa.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.nawa.data.Project
import com.nawa.nawa.data.ProjectType
import com.nawa.nawa.ui.theme.NawaTheme

@Composable
fun ProjectInfoHeader(project: Project, modifier: Modifier = Modifier) {
    val (container, content) = badgeColor(project.type)
    Column(modifier = modifier, horizontalAlignment = Alignment.Start) {
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .background(container)
                .padding(horizontal = 12.dp, vertical = 4.dp)
        ) {

            Text(
                text = stringResource(project.type.badge),
                style = MaterialTheme.typography.labelLarge.copy(
                    fontWeight = FontWeight.ExtraBold,
                    color = content
                ),
            )
        }

        SectionTitle(
            text = project.title
        )

        Spacer(modifier = Modifier.height(2.dp))

        SectionDescription(
            text = project.description
        )

    }
}

@Preview(locale = "ar", showSystemUi = true)
@Composable
private fun ProjectInfoHeaderPreview() {
    NawaTheme {
        ProjectInfoHeader(
            project = Project(
                id = "4",
                title = "مستشفى خيري متكامل",
                description = "مستشفى خيري متكامل",
                type = ProjectType.FundingGoal,
                categoryId = 3,
                raised = 2000,
                goal = 50000,
            )
        )
    }
}