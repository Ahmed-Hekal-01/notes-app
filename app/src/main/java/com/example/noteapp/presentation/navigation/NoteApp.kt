@file:OptIn(ExperimentalSharedTransitionApi::class)

package com.example.noteapp.presentation.navigation

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.integerResource
import com.example.noteapp.R
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.noteapp.presentation.add_edit_note.AddEditNoteNavigation
import com.example.noteapp.presentation.add_edit_note.AddEditNoteScreen
import com.example.noteapp.presentation.home.HomeNavigation
import com.example.noteapp.presentation.home.HomeScreen
import com.example.noteapp.presentation.note_detail.NoteDetailNavigation
import com.example.noteapp.presentation.note_detail.NoteDetailScreen

@Composable
fun NoteApp() {
    SharedTransitionLayout {
        val navController = rememberNavController()
        val animDuration = integerResource(R.integer.anim_duration_medium)
        
        NavHost(
            navController = navController,
            startDestination = Screens.Home,
            enterTransition = { fadeIn(animationSpec = tween(animDuration)) },
            exitTransition = { fadeOut(animationSpec = tween(animDuration)) },
            popEnterTransition = { fadeIn(animationSpec = tween(animDuration)) },
            popExitTransition = { fadeOut(animationSpec = tween(animDuration)) }
        ) {
            composable<Screens.Home> {
                HomeScreen(
                    onNavigate = { navigation ->
                        when (navigation) {
                            is HomeNavigation.ToAddEditNote -> {
                                navController.navigate(Screens.AddEditNote())
                            }

                            is HomeNavigation.ToNoteDetail -> {
                                navController.navigate(
                                    Screens.NoteDetail(
                                        navigation.noteId
                                    )
                                )
                            }
                        }
                    },
                    sharedTransitionScope = this@SharedTransitionLayout,
                    animatedVisibilityScope = this@composable
                )
            }
            composable<Screens.AddEditNote> {
                AddEditNoteScreen(
                    onNavigate = { navigation ->
                        when (navigation) {
                            is AddEditNoteNavigation.NavigateUp -> navController.navigateUp()
                        }
                    }
                )
            }
            composable<Screens.NoteDetail> {
                NoteDetailScreen(
                    onNavigate = { navigation ->
                        when (navigation) {
                            is NoteDetailNavigation.NavigateUp -> navController.navigateUp()
                            is NoteDetailNavigation.ToEditNote -> navController.navigate(
                                Screens.AddEditNote(
                                    noteId = navigation.noteId
                                )
                            )
                        }
                    },
                    sharedTransitionScope = this@SharedTransitionLayout,
                    animatedVisibilityScope = this@composable
                )
            }
        }
    }
}
