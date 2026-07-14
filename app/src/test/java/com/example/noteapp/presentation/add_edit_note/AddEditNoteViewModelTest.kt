package com.example.noteapp.presentation.add_edit_note

import androidx.lifecycle.SavedStateHandle
import app.cash.turbine.test
import com.example.noteapp.domain.usecase.AddNoteUseCase
import com.example.noteapp.domain.usecase.NoteUseCases
import com.example.noteapp.domain.usecase.INoteValidationResult
import com.example.noteapp.utils.MainDispatcherRule
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class AddEditNoteViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var viewModel: AddEditNoteViewModel
    private lateinit var noteUseCases: NoteUseCases

    @Before
    fun setUp() {
        noteUseCases = mockk(relaxed = true)
        val savedStateHandle = SavedStateHandle()

        viewModel = AddEditNoteViewModel(noteUseCases, savedStateHandle)
    }

    @Test
    fun `EnteredTitle event updates the state correctly`() = runTest {
        // ACTION: User types a title
        viewModel.onEvent(IAddEditNoteEvent.EnteredTitle("Hello World"))

        // ASSERT: The state instantly reflects the typed text
        assertEquals("Hello World", viewModel.state.value.title)
        assertEquals(null, viewModel.state.value.titleError)
    }

    @Test
    fun `SaveNoteClicked with valid note triggers NoteSavedSuccessfully effect`() = runTest {
        // SETUP: Fake a successful database save
        val addNoteMock = mockk<AddNoteUseCase>()
        coEvery { addNoteMock.invoke(any()) } returns INoteValidationResult.Success
        every { noteUseCases.addNote } returns addNoteMock

        // Fill in the title and description
        viewModel.onEvent(IAddEditNoteEvent.EnteredTitle("Valid Title"))
        viewModel.onEvent(IAddEditNoteEvent.EnteredDescription("Valid Description"))

        // ASSERT: Use Turbine to cleanly test the one-time Effect!
        viewModel.effect.test {
            // ACTION: Click save
            viewModel.onEvent(IAddEditNoteEvent.SaveNoteClicked)
            
            val effect = awaitItem()
            assertEquals(IAddEditNoteEffect.NoteSavedSuccessfully, effect)
        }
    }
}
