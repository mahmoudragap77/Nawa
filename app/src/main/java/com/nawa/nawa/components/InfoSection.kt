package com.nawa.nawa.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.nawa.nawa.ui.theme.NawaTheme

@Composable
fun InfoSection(text: String, modifier: Modifier = Modifier, description: String = "") {

    Column(
        modifier = modifier.fillMaxWidth(),
    ) {
        SectionTitle(
            text = text
        )

        SectionDescription(
            text = description
        )

    }
}

@Preview(locale = "ar", showSystemUi = true)
@Composable
private fun InfoSectionPreview() {
    NawaTheme {
        InfoSection(
            text = "عن الكفالة ",
            description = "كفالة مادية ومعنوية للأيتام. نتابع حالة كل يتيم ونوصّل المبلغ لأسرته كل شهر"
        )
    }
}