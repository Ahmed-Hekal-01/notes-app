package com.example.noteapp.presentation.add_edit_note

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.isImeVisible
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.noteapp.R
import com.example.noteapp.presentation.components.StandardButton
import com.example.noteapp.presentation.components.StandardTextField
import com.example.noteapp.presentation.components.StandardTopAppBar
import kotlinx.coroutines.flow.collectLatest

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditNoteScreen(
    onNavigate: (IAddEditNoteNavigation) -> Unit = {}
) {
    val viewModel: AddEditNoteViewModel = hiltViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effect.collectLatest { event ->
            when (event) {
                is IAddEditNoteEffect.NoteSavedSuccessfully -> {
                    onNavigate(IAddEditNoteNavigation.NavigateUp)
                }
            }
        }
    }

    AddEditNoteScreenContent(
        state = state,
        onEvent = viewModel::onEvent,
        onNavigate = onNavigate
    )
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun AddEditNoteScreenContent(
    state: AddEditNoteState,
    onEvent: (IAddEditNoteEvent) -> Unit = {},
    onNavigate: (IAddEditNoteNavigation) -> Unit = {}
) {

    val focusManager = LocalFocusManager.current
    val isImeVisible = WindowInsets.isImeVisible

    LaunchedEffect(isImeVisible) {
        if (!isImeVisible) {
            focusManager.clearFocus(force = true)
        }
    }
    Scaffold(
        topBar = {
            StandardTopAppBar(
                title = stringResource(if (state.isEditing) R.string.edit_note else R.string.add_note),
                onNavigateUp = { onNavigate(IAddEditNoteNavigation.NavigateUp) },
                navigationIcon = Icons.AutoMirrored.Filled.ArrowBackIos
            )
        }, modifier = Modifier.pointerInput(Unit) {
            detectTapGestures(onTap = {
                focusManager.clearFocus(force = true)
            })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(dimensionResource(R.dimen.padding_medium))
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
            ) {
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_medium)))

                StandardTextField(
                    label = stringResource(R.string.label_title),
                    value = state.title,
                    onValueChange = { onEvent(IAddEditNoteEvent.EnteredTitle(it)) },
                    placeholder = stringResource(R.string.title_placeholder),
                    errorText = state.titleError?.asString(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_medium)))

                StandardTextField(
                    label = stringResource(R.string.label_description),
                    value = state.description,
                    onValueChange = { onEvent(IAddEditNoteEvent.EnteredDescription(it)) },
                    placeholder = stringResource(R.string.description_placeholder),
                    errorText = state.descriptionError?.asString(),
                    textFieldModifier = Modifier
                        .fillMaxWidth()
                        .height(dimensionResource(R.dimen.note_description_height))
                )
            }

            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_medium)))

            StandardButton(
                text = stringResource(R.string.save_note),
                onClick = { onEvent(IAddEditNoteEvent.SaveNoteClicked) }
            )
        }
    }
}
