package com.example.composelearningpractice.textfieldcomponents


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.composelearningpractice.ui.theme.APPGREY

@Composable
fun NormalTextFieldComponent(
    fieldValue: String,
    valueChange: (String) -> Unit,
    fieldLabel: String,
    iconImage: ImageVector
) {
    OutlinedTextField(
        value = fieldValue,
        onValueChange = valueChange,
        label = { Text(
            text = fieldLabel,
            color = Color.Gray) },
        shape = RoundedCornerShape(20.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = APPGREY,
            unfocusedContainerColor = APPGREY,
            focusedBorderColor = Color.Transparent,
            unfocusedBorderColor = Color.Transparent
        ),
        modifier = Modifier.fillMaxWidth(),
        leadingIcon = {
            Icon(
                imageVector = iconImage,
                contentDescription = ""
            )
        }
    )
}

@Composable
fun PasswordTextFieldComponent(
    fieldValue: String,
    valueChange: (String) -> Unit,
    fieldLabel: String,
    iconImage: ImageVector
) {
    var isVisible by remember { mutableStateOf(true) }

    OutlinedTextField(
        value = fieldValue,
        onValueChange = valueChange,
        label = { Text(text = fieldLabel, color = Color.Gray) },
        shape = RoundedCornerShape(20.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = APPGREY,
            unfocusedContainerColor = APPGREY,
            focusedBorderColor = Color.Transparent,
            unfocusedBorderColor = Color.Transparent
        ),
        leadingIcon = {
            Icon(
                imageVector = iconImage,
                contentDescription = ""
            )
        },
        modifier = Modifier.fillMaxWidth(),
        trailingIcon = {
            val description = if (isVisible) "hide password" else "show password"
            val image = if (isVisible) Icons.Filled.Info else Icons.Filled.Search

            Icon(
                imageVector = image,
                contentDescription = description,
                modifier = Modifier.clickable(
                    onClickLabel = description,
                    onClick = { isVisible = !isVisible }
                )
            )
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        visualTransformation = if (isVisible) VisualTransformation.None else PasswordVisualTransformation()
    )
}