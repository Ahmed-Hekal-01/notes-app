package com.example.noteapp.presentation.home.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.noteapp.R
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size

@Composable
fun AddNoteFloatingActionButton(onClickAction: () -> Unit = {}) {

    FloatingActionButton(
        onClick = onClickAction,
        shape = CircleShape,
        containerColor = colorResource(R.color.dark_purple),
        contentColor = Color.White,
        modifier = Modifier
            .offset(y = (-dimensionResource(R.dimen.fab_offset).value).dp)
            .size(dimensionResource(R.dimen.fab_size))
    ) {
        Icon(
            imageVector = Icons.Default.Add,
            contentDescription = stringResource(R.string.add_note),
            modifier = Modifier.size(dimensionResource(R.dimen.fab_icon_size))
        )
    }

}