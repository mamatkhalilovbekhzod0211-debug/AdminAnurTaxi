package uz.bekhzod0211.adminanurtaxi.login.admin_signup.presentation.ui

import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.hilt.getViewModel
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect
import uz.bekhzod0211.adminanurtaxi.login.admin_signup.presentation.viewmodel.AdminSignupContract
import uz.bekhzod0211.adminanurtaxi.login.admin_signup.presentation.viewmodel.AdminSignupViewmodel

class AdminSignupScreen : Screen {
    @Composable
    override fun Content() {
        val context: Context = LocalContext.current

        val viewModel: AdminSignupContract.ViewModel = getViewModel<AdminSignupViewmodel>()


        viewModel.collectSideEffect {
            when(it){
                is AdminSignupContract.SideEffect.Toast->{
                    Toast.makeText(context, it.message, Toast.LENGTH_SHORT).show()
                }
            }
        }

        AdminSignupScreenContent(
            uiState = viewModel.collectAsState(),
            onEventDispatcher = viewModel::onEventDispatcher
        )


    }
}

@Composable
fun AdminSignupScreenContent(
    uiState: State<AdminSignupContract.UiState>,
    onEventDispatcher: (AdminSignupContract.Intent) -> Unit
) {
    var fullName by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            text = "Registratsiya",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(
                top = 80.dp
            )
        )

        OutlinedTextField(
            value = fullName,
            onValueChange = { fullName = it },
            label = { Text("FIO") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it },
            label = { Text("Telefon") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Phone
            ),
            singleLine = true
        )

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Parol") },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            singleLine = true
        )

        Button(
            onClick = {
                onEventDispatcher
                    .invoke(AdminSignupContract.Intent.EnterButtonClicked(
                        fullName = fullName,
                        phone = phone,
                        password = password
                    )
                )
            },
            modifier = Modifier
                .height(48.dp)
                .fillMaxWidth()
        ) {
            Text("Yuborish")
        }
    }
}

@Preview
@Composable
fun AdminSignupScreenPreview() {
    AdminSignupScreenContent(
        uiState = remember {
            mutableStateOf(AdminSignupContract.UiState.Init)
        }
    ) {

    }
}

