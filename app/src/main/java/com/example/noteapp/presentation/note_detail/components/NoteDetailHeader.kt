@file:OptIn(ExperimentalSharedTransitionApi::class)

package com.example.noteapp.presentation.note_detail.components

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.noteapp.util.LocalAnimatedVisibilityScope
import com.example.noteapp.util.LocalSharedTransitionScope
import com.example.noteapp.util.SharedTransitionKeys

@Composable
fun NoteDetailHeader(
    modifier: Modifier = Modifier,
    title: String = "",
    noteId: Int,
) {
    val sharedTransitionScope = LocalSharedTransitionScope.current
    val animatedVisibilityScope = LocalAnimatedVisibilityScope.current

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
