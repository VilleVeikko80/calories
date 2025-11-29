package com.example.calories.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.toSize


@Composable
fun IntensityList(onClick: (Float) -> Unit) {
    var expand by remember { mutableStateOf(false) }
    var selectedText by remember { mutableStateOf("Kevyt") }
    var textFieldSize by remember { mutableStateOf(Size.Zero) }
    val item = listOf("Kevyt", "Tavallinen", "Kohtalainen", "Hyvä", "Super")


    val icon = if (expand)
        Icons.Filled.KeyboardArrowUp
    else
        Icons.Filled.KeyboardArrowDown

    Column {
        OutlinedTextField (
            readOnly = true,
            value = selectedText,
            onValueChange = { selectedText = it },
            modifier = Modifier
                .fillMaxWidth()
                .onGloballyPositioned { coordinates ->
                    textFieldSize = coordinates.size.toSize()
                },
            label = {Text("Valitse intensiteetti")},
            trailingIcon = {
                Icon(icon, "Select intensity",
                    modifier = Modifier.clickable { expand = !expand })
            }
        )
        DropdownMenu(
            expanded = expand,
            onDismissRequest = { expand = false },
            modifier = Modifier
                .width(with(LocalDensity.current) { textFieldSize.width.toDp() })
        ) {
            item.forEach{items ->
                val intensity: Float = when(items) {
                    "Kevyt" -> 1.3f
                    "Tavallinen" -> 1.5f
                    "Kohtalainen" -> 1.7f
                    "Hyvä" -> 2f
                    "Super" -> 2.2f
                    else -> 0.0f
                }
                DropdownMenuItem(
                    text = { Text(text = items) },
                    onClick = {
                        onClick(intensity)
                        selectedText = items
                        expand = false
                    }
                )
            }
        }
    }
}
