package com.example.app_navegacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.app_navegacion.ui.theme.App_NavegacionTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            App_NavegacionTheme {
                MainApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainApp() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val canPop = navBackStackEntry?.destination?.route != "main"

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "MI NAVEGACIÓN",
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 2.sp,
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color(0xFF110D26), // Color oscuro del fondo del logo
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                ),
                navigationIcon = {
                    if (canPop) {
                        IconButton(onClick = { navController.navigateUp() }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Regresar"
                            )
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        NavigationGraph(navController, Modifier.padding(innerPadding))
    }
}

@Composable
fun NavigationGraph(navController: NavHostController, modifier: Modifier) {
    NavHost(navController, startDestination = "main", modifier = modifier) {
        composable("main") {
            MainScreen(
                onNavigateToHome = { navController.navigate("home") },
                onNavigateToForm = { navController.navigate("form") }
            )
        }
        composable("home") {
            HomeScreen()
        }
        composable("form") {
            FormScreen(onSend = { text ->
                navController.navigate("result/$text")
            })
        }
        composable(
            route = "result/{text}",
            arguments = listOf(navArgument("text") { type = NavType.StringType })
        ) { backStackEntry ->
            val text = backStackEntry.arguments?.getString("text") ?: ""
            ResultScreen(text)
        }
    }
}

@Composable
fun MainScreen(onNavigateToHome: () -> Unit, onNavigateToForm: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = onNavigateToHome,
            modifier = Modifier
                .fillMaxWidth()
                .height(85.dp)
                .padding(vertical = 10.dp),
            shape = RoundedCornerShape(20.dp),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF9A05E)) // Naranja de "Andes"
        ) {
            Text("HOME", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.Black)
        }
        
        OutlinedButton(
            onClick = onNavigateToForm,
            modifier = Modifier
                .fillMaxWidth()
                .height(85.dp)
                .padding(vertical = 10.dp),
            shape = RoundedCornerShape(20.dp),
            border = ButtonDefaults.outlinedButtonBorder(true).copy(width = 2.dp, brush = Brush.linearGradient(listOf(Color(0xFFF9A05E), Color(0xFF635BFF))))
        ) {
            Text("FORM", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun HomeScreen() {
    var message by remember { mutableStateOf("Hola mundo") }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ElevatedCard(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(vertical = 32.dp),
            shape = RoundedCornerShape(30.dp),
            colors = CardDefaults.elevatedCardColors(
                containerColor = Color(0xFFF5F5F5)
            )
        ) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                Text(
                    text = message,
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Black,
                    color = Color(0xFF110D26),
                    style = MaterialTheme.typography.displayMedium
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = { message = "Hola mundo" },
                modifier = Modifier
                    .weight(1f)
                    .height(75.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF9A05E)), // Naranja de "Andes"
                shape = RoundedCornerShape(16.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
            ) {
                Text("HOLA", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = Color.Black)
            }
            Button(
                onClick = { message = "Adios mundo" },
                modifier = Modifier
                    .weight(1f)
                    .height(75.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF635BFF)), // Púrpura de "Shop"
                shape = RoundedCornerShape(16.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
            ) {
                Text("ADIOS", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
            }
        }
    }
}

@Composable
fun FormScreen(onSend: (String) -> Unit) {
    var textState by remember { mutableStateOf("") }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = textState,
            onValueChange = { textState = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Escribe aquí tu mensaje") },
            shape = RoundedCornerShape(16.dp),
            singleLine = true
        )
        
        Spacer(modifier = Modifier.height(40.dp))
        
        Button(
            onClick = { if (textState.isNotBlank()) onSend(textState) },
            modifier = Modifier
                .fillMaxWidth()
                .height(70.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF635BFF))
        ) {
            Text("ENVIAR", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun ResultScreen(text: String) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFF635BFF), Color.White)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        ElevatedCard(
            elevation = CardDefaults.elevatedCardElevation(defaultElevation = 12.dp),
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier.padding(24.dp)
        ) {
            Column(
                modifier = Modifier.padding(40.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "¡MENSAJE RECIBIDO!",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Hola, $text",
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Black,
                    color = Color(0xFF635BFF)
                )
            }
        }
    }
}
