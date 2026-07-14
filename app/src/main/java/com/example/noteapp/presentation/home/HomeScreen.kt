@file:OptIn(ExperimentalSharedTransitionApi::class)

package com.example.noteapp.presentation.home

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.isImeVisible
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.noteapp.R
import com.example.noteapp.presentation.components.EmptyState
import com.example.noteapp.presentation.home.components.AddNoteFloatingActionButton
import com.example.noteapp.presentation.home.components.HomeTitle
import com.example.noteapp.presentation.home.components.SearchBar
import com.example.noteapp.presentation.home.components.SwipeToDeleteNoteItem
import kotlinx.coroutines.flow.collectLatest

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigate: (IHomeNavigation) -> Unit = {},
    sharedTransitionScope: SharedTransitionScope,
    animatedVisibilityScope: AnimatedVisibilityScope
) {
    val viewModel: HomeViewModel = hiltViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                is IHomeEffect.NavigateToNoteDetail -> {
                    onNavigate(IHomeNavigation.ToNoteDetail(effect.noteId))
                }
            }
        }
    }

    Scaffold(
        floatingActionButton = {
            AddNoteFloatingActionButton(onClickAction = { onNavigate(IHomeNavigation.ToAddEditNote) })
        }
    ) { paddingValues ->
        HomeScreenContent(
            state = state,
            onEvent = viewModel::onEvent,
            paddingValues = paddingValues,
            sharedTransitionScope = sharedTransitionScope,
            animatedVisibilityScope = animatedVisibilityScope
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun HomeScreenContent(
    state: HomeState = HomeState(),
    onEvent: (IHomeEvent) -> Unit = {},
    paddingValues: PaddingValues = PaddingValues(),
    sharedTransitionScope: SharedTransitionScope,
    animatedVisibilityScope: AnimatedVisibilityScope
) {

    val focusManager = LocalFocusManager.current
    val isImeVisible = WindowInsets.isImeVisible

    LaunchedEffect(isImeVisible) {
        if (!isImeVisible) {
            focusManager.clearFocus(force = true)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .pointerInput(Unit) {
                detectTapGestures(onTap = {
                    focusManager.clearFocus(force = true)
                })
            }
    ) {

        SearchBar(
            query = state.searchQuery,
            onQueryChange = { onEvent(IHomeEvent.SearchQueryChanged(it)) }
        )

        HomeTitle(title = stringResource(R.string.home_title))

        AnimatedContent(
            targetState = when {
                state.isLoading -> 0
                state.notes.isEmpty() -> 1
                else -> 2
            },
            label = stringResource(R.string.empty_state_animation)
        ) { targetState ->
            when (targetState) {
                0 -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
                1 -> {
                    EmptyState(text = stringResource(R.string.no_notes_found))
                }
                2 -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(
                            horizontal = dimensionResource(R.dimen.padding_medium),
                            vertical = dimensionResource(R.dimen.padding_small)
                        ),
                        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small))
                    ) {
                        items(state.notes, key = { it.id }) { note ->
                            SwipeToDeleteNoteItem(
                                note = note,
                                onDelete = { onEvent(IHomeEvent.DeleteNote(note)) },
                                onClick = { onEvent(IHomeEvent.NoteClicked(note.id)) },
                                modifier = Modifier.animateItem(),
                                sharedTransitionScope = sharedTransitionScope,
                                animatedVisibilityScope = animatedVisibilityScope
                            )
                        }
                    }
                }
            }
        }
    }
}

