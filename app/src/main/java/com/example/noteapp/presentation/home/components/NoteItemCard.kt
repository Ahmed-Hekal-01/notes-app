@file:OptIn(ExperimentalSharedTransitionApi::class)

package com.example.noteapp.presentation.home.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import com.example.noteapp.R
import com.example.noteapp.domain.model.Note
import com.example.noteapp.ui.theme.NoteappTheme
import com.example.noteapp.util.LocalAnimatedVisibilityScope
import com.example.noteapp.util.LocalSharedTransitionScope
import com.example.noteapp.util.SharedTransitionKeys
import com.example.noteapp.util.SharedTransitionPreview

@Composable
fun NoteItemCard(
    note: Note,
    modifier: Modifier = Modifier,
) {
    val sharedTransitionScope = LocalSharedTransitionScope.current
    val animatedVisibilityScope = LocalAnimatedVisibilityScope.current

    with(sharedTransitionScope) {
        ElevatedCard(
            modifier = modifier
                .sharedElement(
                    sharedContentState = rememberSharedContentState(
                        key = SharedTransitionKeys.noteCard(
                            note.id
                        )
                    ),
                    animatedVisibilityScope = animatedVisibilityScope
                )
                .height(dimensionResource(R.dimen.note_item_height))
                .border(
                    width = dimensionResource(R.dimen.border_width),
                    color = colorResource(R.color.light_gray_border),
                    shape = MaterialTheme.shapes.medium
                ),
            shape = MaterialTheme.shapes.medium,
            elevation = CardDefaults.elevatedCardElevation(defaultElevation = dimensionResource(R.dimen.card_elevation)),
            colors = CardDefaults.elevatedCardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(dimensionResource(R.dimen.padding_medium)),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small))
                ) {
                    Text(
                        text = note.title,
                        style = MaterialTheme.typography.titleLarge,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.sharedElement(
                            sharedContentState = rememberSharedContentState(
                                key = SharedTransitionKeys.noteTitle(
                                    note.id
                                )
                            ),
                            animatedVisibilityScope = animatedVisibilityScope
                        )
                    )
                    Text(
                        text = note.description,
                        style = MaterialTheme.typography.bodyLarge,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.sharedElement(
                            sharedContentState = rememberSharedContentState(
                                key = SharedTransitionKeys.noteDescription(
                                    note.id
                                )
                            ),
                            animatedVisibilityScope = animatedVisibilityScope
                        )
                    )
                }
                Text(
                    text = note.dateString,
                    style = MaterialTheme.typography.labelLarge,
                    color = Color.Gray,
                )
            }
        }
    }
}

@Preview
@Composable
fun NoteItemCardPreview() {
    NoteappTheme {
        SharedTransitionPreview {
            NoteItemCard(
                note = Note(
                    id = 1,
                    title = "TODO()",
                    description = "TODO()",
                    timestamp = System.currentTimeMillis(),
                    dateString = "TODO()"
                ),
            )
        }
    }
}