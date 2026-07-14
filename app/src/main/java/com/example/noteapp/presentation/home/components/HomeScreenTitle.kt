package com.example.noteapp.presentation.home.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import com.example.noteapp.R

@Composable
fun HomeTitle(
    title: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = title,
        modifier = modifier
            .padding(
                horizontal = dimensionResource(R.dimen.padding_medium)
            ),
        style = MaterialTheme.typography.headlineMedium
    )
}