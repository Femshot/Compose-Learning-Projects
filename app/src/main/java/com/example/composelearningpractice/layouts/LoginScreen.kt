package com.example.composelearningpractice.layouts

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBox
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composelearningpractice.textcomponents.HeadingTextComponent
import com.example.composelearningpractice.textcomponents.NormalTextComponent
import com.example.composelearningpractice.textfieldcomponents.NormalTextFieldComponent
import com.example.composelearningpractice.textfieldcomponents.PasswordTextFieldComponent

@Composable
fun LoginScreen(modifier: Modifier = Modifier) {
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Box(
        contentAlignment = Alignment.TopCenter,
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
            .padding(top = 40.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            NormalTextComponent("Hello There,")
            HeadingTextComponent("Create an Account")
            Spacer(Modifier.height(12.dp))
            NormalTextFieldComponent(
                fieldValue = firstName,
                fieldLabel = "First Name",
                valueChange = { firstName = it },
                iconImage = Icons.Outlined.AccountBox
            )
            Spacer(Modifier.height(8.dp))
            NormalTextFieldComponent(
                fieldValue = lastName,
                fieldLabel = "Last Name",
                valueChange = { lastName = it },
                iconImage = Icons.Outlined.AccountBox
            )
            Spacer(Modifier.height(8.dp))
            NormalTextFieldComponent(
                fieldValue = email,
                fieldLabel = "Email",
                valueChange = { email = it },
                iconImage = Icons.Outlined.Email
            )
            Spacer(Modifier.height(8.dp))
            PasswordTextFieldComponent(
                fieldValue = password,
                fieldLabel = "Password",
                valueChange = { password = it },
                iconImage = Icons.Outlined.Lock
            )
            Spacer(Modifier.height(8.dp))

        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LoginScreenPreview() {
    LoginScreen()
}