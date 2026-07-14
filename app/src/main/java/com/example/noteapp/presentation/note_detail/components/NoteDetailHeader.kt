package com.example.noteapp.presentation.note_detail.components

import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.noteapp.util.SharedTransitionKeys

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun NoteDetailHeader(
    modifier: Modifier = Modifier,
    title: String = "",
    noteId: Int,
    sharedTransitionScope: SharedTransitionScope,
    animatedVisibilityScope: AnimatedVisibilityScope
) {
    with(sharedTransitionScope) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            modifier = modifier.sharedElement(
                sharedContentState = rememberSharedContentState(key = SharedTransitionKeys.noteTitle(noteId)),
                animatedVisibilityScope = animatedVisibilityScope
            )
        )
    }
}
