package com.example.practiceno99
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

class ca10 : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WorkshopApp()
        }
    }
}

@Composable
fun WorkshopApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "registration") {


        composable("registration") {
            RegistrationScreen1(navController)
        }


        composable(
            route = "confirmation/{title}/{id}/{sessions}",
            arguments = listOf(
                navArgument("title") { type = NavType.StringType },
                navArgument("id") { type = NavType.StringType },
                navArgument("sessions") { type = NavType.StringType }
            )
        ) { backStackEntry ->

            val title = backStackEntry.arguments?.getString("title") ?: ""
            val id = backStackEntry.arguments?.getString("id") ?: ""
            val sessions = backStackEntry.arguments?.getString("sessions") ?: ""

            ConfirmationScreen1(title, id, sessions)
        }
    }
}

@Composable
fun RegistrationScreen1(navController: NavController) {

    var title by remember { mutableStateOf("") }
    var workshopId by remember { mutableStateOf("") }
    var sessions by remember { mutableStateOf("") }
    var isConfirmed by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Workshop Registration", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(20.dp))


        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Workshop Title") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))


        OutlinedTextField(
            value = workshopId,
            onValueChange = { workshopId = it },
            label = { Text("Workshop ID") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))


        OutlinedTextField(
            value = sessions,
            onValueChange = { input ->
                // Ensure only numbers are entered
                if (input.all { it.isDigit() }) {
                    sessions = input
                }
            },
            label = { Text("Number of Sessions") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))


        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Checkbox(
                checked = isConfirmed,
                onCheckedChange = { isConfirmed = it }
            )
            Text(text = "I confirm my registration details")
        }

        Spacer(modifier = Modifier.height(20.dp))


        Button(
            onClick = {
                val sessionsCount = sessions.toIntOrNull() ?: 0


                if (sessionsCount > 0 && isConfirmed && title.isNotBlank() && workshopId.isNotBlank()) {
                    errorMessage = ""
                    navController.navigate("confirmation/$title/$workshopId/$sessions")
                } else {

                    errorMessage = "Please enter valid details and confirm the registration."
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Register")
        }


        if (errorMessage.isNotEmpty()) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = errorMessage,
                color = Color.Red,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
fun ConfirmationScreen1(title: String, id: String, sessions: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Registration Confirmed!", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.primary)

        Spacer(modifier = Modifier.height(20.dp))


        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "Workshop Title: $title", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "Workshop ID: $id", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "Number of Sessions: $sessions", style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}