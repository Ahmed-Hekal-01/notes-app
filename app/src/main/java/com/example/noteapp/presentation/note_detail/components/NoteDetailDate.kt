package com.example.noteapp.presentation.note_detail.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.example.noteapp.R

@Composable
fun NoteDetailDate(
    modifier: Modifier = Modifier,
    dateString: String = ""
) {
    Column(modifier = modifier) {
        Text(
            text = stringResource(R.string.label_created),
            style = MaterialTheme.typography.labelLarge,
            color = colorResource(R.color.dark_purple)
        )
        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_medium)))
        Text(
            text = dateString,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
