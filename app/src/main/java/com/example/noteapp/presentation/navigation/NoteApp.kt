@file:OptIn(ExperimentalSharedTransitionApi::class)

package com.example.noteapp.presentation.navigation

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.res.integerResource
import com.example.noteapp.R
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.noteapp.presentation.add_edit_note.IAddEditNoteNavigation
import com.example.noteapp.presentation.add_edit_note.AddEditNoteScreen
import com.example.noteapp.presentation.home.IHomeNavigation
import com.example.noteapp.presentation.home.HomeScreen
import com.example.noteapp.presentation.note_detail.INoteDetailNavigation
import com.example.noteapp.presentation.note_detail.NoteDetailScreen
import com.example.noteapp.util.LocalAnimatedVisibilityScope
import com.example.noteapp.util.LocalSharedTransitionScope

@Composable
fun NoteApp() {
    SharedTransitionLayout {
        val navController = rememberNavController()
        val animDuration = integerResource(R.integer.anim_duration_medium)

        CompositionLocalProvider(LocalSharedTransitionScope provides this@SharedTransitionLayout) {
            NavHost(
                navController = navController,
                startDestination = Screens.Home,
                enterTransition = { fadeIn(animationSpec = tween(animDuration)) },
                exitTransition = { fadeOut(animationSpec = tween(animDuration)) },
                popEnterTransition = { fadeIn(animationSpec = tween(animDuration)) },
                popExitTransition = { fadeOut(animationSpec = tween(animDuration)) }
            ) {
                composable<Screens.Home> {
                    CompositionLocalProvider(LocalAnimatedVisibilityScope provides this@composable) {
                        HomeScreen(
                            onNavigate = { navigation ->
                                when (navigation) {
                                    is IHomeNavigation.ToAddEditNote -> {
                                        navController.navigate(Screens.AddEditNote())
                                    }

                                    is IHomeNavigation.ToNoteDetail -> {
                                        navController.navigate(
                                            Screens.NoteDetail(
                                                navigation.noteId
                                            )
                                        )
                                    }
                                }
                            }
                        )
                    }
                }
                composable<Screens.AddEditNote> {
                    AddEditNoteScreen(
                        onNavigate = { navigation ->
                            when (navigation) {
                                is IAddEditNoteNavigation.NavigateUp -> navController.navigateUp()
                            }
                        }
                    )
                }
                composable<Screens.NoteDetail> {
                    CompositionLocalProvider(LocalAnimatedVisibilityScope provides this@composable) {
                        NoteDetailScreen(
                            onNavigate = { navigation ->
                                when (navigation) {
                                    is INoteDetailNavigation.NavigateUp -> navController.navigateUp()
                                    is INoteDetailNavigation.ToEditNote -> navController.navigate(
                                        Screens.AddEditNote(
                                            noteId = navigation.noteId
                                        )
                                    )
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}
