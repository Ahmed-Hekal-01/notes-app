@file:OptIn(ExperimentalSharedTransitionApi::class)

package com.example.noteapp.presentation.note_detail

import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.sharp.Delete
import androidx.compose.material.icons.twotone.Delete
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.noteapp.R
import com.example.noteapp.presentation.components.EmptyState
import com.example.noteapp.presentation.components.StandardOutlinedButton
import com.example.noteapp.presentation.components.StandardTopAppBar
import com.example.noteapp.presentation.note_detail.components.NoteDetailDate
import com.example.noteapp.presentation.note_detail.components.NoteDetailDescription
import com.example.noteapp.presentation.note_detail.components.NoteDetailHeader
import com.example.noteapp.util.SharedTransitionKeys

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteDetailScreen(
    onNavigate: (INoteDetailNavigation) -> Unit,
    sharedTransitionScope: SharedTransitionScope,
    animatedVisibilityScope: AnimatedVisibilityScope
) {
    val viewModel: NoteDetailViewModel = hiltViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effect.collect { event ->
            when (event) {
                is INoteDetailEffect.DeleteNote -> onNavigate(INoteDetailNavigation.NavigateUp)
                is INoteDetailEffect.NavigateToEditNote -> onNavigate(INoteDetailNavigation.ToEditNote(event.noteId))
            }
        }
    }

    NoteDetailScreenContent(
        state = state,
        onEvent = viewModel::onEvent,
        onNavigate = onNavigate,
        sharedTransitionScope = sharedTransitionScope,
        animatedVisibilityScope = animatedVisibilityScope
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteDetailScreenContent(
    state: NoteDetailState,
    onEvent: (INoteDetailEvent) -> Unit,
    onNavigate: (INoteDetailNavigation) -> Unit,
    sharedTransitionScope: SharedTransitionScope,
    animatedVisibilityScope: AnimatedVisibilityScope
) {

    Scaffold(
        topBar = {
            StandardTopAppBar(
                title = stringResource(R.string.note_details),
                onNavigateUp = { onNavigate(INoteDetailNavigation.NavigateUp) },
                actions = {
                    IconButton(onClick = { onEvent(INoteDetailEvent.EditNote) }) {
                        Icon(
                            imageVector = Icons.Outlined.Edit,
                            contentDescription = stringResource(R.string.edit_note)
                        )
                    }
                }
            )
        }
    ) { padding ->
        if (state.isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else if (state.note != null) {
            with(sharedTransitionScope) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(dimensionResource(R.dimen.padding_medium))
                        .sharedElement(
                            sharedContentState = rememberSharedContentState(key = SharedTransitionKeys.noteCard(state.note.id)),
                            animatedVisibilityScope = animatedVisibilityScope
                        )
                ) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .verticalScroll(rememberScrollState())
                    ) {
                        NoteDetailHeader(
                            title = state.note.title,
                            noteId = state.note.id,
                            sharedTransitionScope = sharedTransitionScope,
                            animatedVisibilityScope = animatedVisibilityScope
                        )
                        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_medium)))

                        NoteDetailDescription(
                            description = state.note.description,
                            noteId = state.note.id,
                            sharedTransitionScope = sharedTransitionScope,
                            animatedVisibilityScope = animatedVisibilityScope
                        )

                        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_medium)))
                        HorizontalDivider(color = colorResource(R.color.light_gray_border))
                        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_medium)))

                        NoteDetailDate(dateString = state.note.dateString)
                    }

                    Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_medium)))

                    StandardOutlinedButton(
                        text = stringResource(R.string.delete_note),
                        onClick = { onEvent(INoteDetailEvent.DeleteNote) },
                        icon = painterResource(R.drawable.trash_can_outline),
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        } else {
            EmptyState(text = stringResource(R.string.note_not_found))
        }
    }
}
