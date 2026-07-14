@file:OptIn(ExperimentalSharedTransitionApi::class)

package com.example.noteapp.presentation.note_detail.components

import androidx.compose.animation.ExperimentalSharedTransitionApi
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
import com.example.noteapp.util.LocalAnimatedVisibilityScope
import com.example.noteapp.util.LocalSharedTransitionScope
import com.example.noteapp.util.SharedTransitionKeys

@Composable
fun NoteDetailDescription(
    modifier: Modifier = Modifier,
    description: String = "",
    noteId: Int,
) {
    val sharedTransitionScope = LocalSharedTransitionScope.current
    val animatedVisibilityScope = LocalAnimatedVisibilityScope.current

    Column(modifier = modifier) {
        Text(
            text = stringResource(R.string.label_description),
            style = MaterialTheme.typography.labelLarge,
            color = colorResource(R.color.dark_purple)
        )
        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_medium)))
        with(sharedTransitionScope) {
            Text(
                text = description,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.sharedElement(
                    sharedContentState = rememberSharedContentState(key = SharedTransitionKeys.noteDescription(noteId)),
                    animatedVisibilityScope = animatedVisibilityScope
                )
            )
        }
    }
}
