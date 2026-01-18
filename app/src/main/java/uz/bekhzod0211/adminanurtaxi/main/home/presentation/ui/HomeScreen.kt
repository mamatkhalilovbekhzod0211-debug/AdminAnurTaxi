package uz.bekhzod0211.adminanurtaxi.main.home.presentation.ui

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.hilt.getViewModel
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect
import uz.bekhzod0211.adminanurtaxi.main.home.data.model.response.GetAllUsersResponse
import uz.bekhzod0211.adminanurtaxi.main.home.data.model.response.GetAllUsersResponseItem
import uz.bekhzod0211.adminanurtaxi.main.home.presentation.viewmodel.HomeContract
import uz.bekhzod0211.adminanurtaxi.main.home.presentation.viewmodel.HomeViewModel

class HomeScreen : Screen {
    @Composable
    override fun Content() {
        val context = LocalContext.current
        val viewModel: HomeContract.ViewModel = getViewModel<HomeViewModel>()

        viewModel.collectSideEffect {
            when(it){
                is HomeContract.SideEffect.Toast -> {
                    Toast.makeText(context, it.message, Toast.LENGTH_SHORT).show()
                }
            }
        }

        HomeScreenContent(
            uiState = viewModel.collectAsState(),
            onEventDispatcher = viewModel::onEventDispatcher
        )
    }
}


@Composable
fun HomeScreenContent(
    uiState: State<HomeContract.UiState>,
    onEventDispatcher:(HomeContract.Intent)-> Unit
) {
    onEventDispatcher.invoke(HomeContract.Intent.LoadData)


    when(uiState.value){
        HomeContract.UiState.Init->{

        }
        is HomeContract.UiState.AllData ->{
            val value = uiState.value as HomeContract.UiState.AllData


            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(value.list) { user ->
                    UserCard(user)
                }
            }
        }
    }

}


@Composable
fun UserCard(user: GetAllUsersResponseItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {

            Text(
                text = user.fullName,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            InfoRow("Telefon", user.phone)
            InfoRow("Jinsi", user.gender)
            InfoRow("Tug'ilgan sanasi", user.dateOfBirth)
            InfoRow("Tili", user.language)
            InfoRow("Shaxar", user.city)

            Divider()

            InfoRow("Haydovchi", user.isDriver)
            InfoRow("Dispetcher", user.isDispatcher)
            InfoRow("Admin", user.isAdmin)
            InfoRow("Aktiv", user.isActive)
            InfoRow("Tasdiqlangan", user.isApproved)

            Divider()

            InfoRow("Reyting", user.rating)
            InfoRow("Safarlar", user.totalRides)
            InfoRow("Balans", user.currentBalance)
            InfoRow("Deposit", user.requiredDeposit)

            Divider()

            InfoRow("Avtomobil toifasi", user.vehicleType)
            InfoRow("Markasi", user.vehicleMake)
            InfoRow("Modeli", user.vehicleModel)
            InfoRow("Rangi", user.vehicleColor)
            InfoRow("Raqami", user.licensePlate)

            Divider()

            InfoRow("Litsenziya", user.licenseNumber)
            InfoRow("Texpassport", user.techPassport)
            InfoRow("Lavozim", user.position)
            InfoRow("Yaratilgan", user.createdAt)
        }
    }
}

@Composable
fun InfoRow(label: String, value: Any?) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = Color.Gray
        )
        Text(
            text = value.toString(),
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium
        )
    }
}