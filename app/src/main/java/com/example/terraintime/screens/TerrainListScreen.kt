package com.example.terraintime.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.terraintime.R
import com.example.terraintime.navigation.Screens

// ⭐ DESIGN PATTERN ITERATEUR - Modèle de données
data class Terrain(
    val id: String,
    val name: String,
    val address: String,
    val capacity: Int,
    val imageRes: Int,
    val sportType: String
)

// ⭐ ITERATEUR - Liste des terrains (peut être étendue)
val terrainsList = listOf(
    Terrain(
        id = "1",
        name = "Terrain Central - Football & Athlétisme",
        address = "123 Rue Principale, Paris",
        capacity = 20,
        imageRes = R.drawable.terrain1,
        sportType = "Football"
    ),
    Terrain(
        id = "2",
        name = "Complexe Sportif Est - Basketball",
        address = "45 Avenue du Parc, Lyon",
        capacity = 15,
        imageRes = R.drawable.terrain2,
        sportType = "Basketball"
    ),
    Terrain(
        id = "3",
        name = "Stade de Tennis Sud - Terre Battue",
        address = "78 Boulevard des Sports, Marseille",
        capacity = 8,
        imageRes = R.drawable.terrain3,
        sportType = "Tennis"
    ),
    Terrain(
        id = "4",
        name = "Terrain Ouest - Multi-Sports",
        address = "22 Allée Verte, Bordeaux",
        capacity = 30,
        imageRes = R.drawable.terrain4,
        sportType = "Multi-Sports"
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TerrainListScreen(navController: NavController) {

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Liste des Terrains",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Retour")
                    }
                },
                actions = {
                    IconButton(onClick = { /* Recherche */ }) {
                        Icon(Icons.Default.Search, contentDescription = "Recherche")
                    }
                    IconButton(onClick = { /* Profil */ }) {
                        Icon(Icons.Default.Person, contentDescription = "Profil")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF2196F3),
                    titleContentColor = Color.White,
                    actionIconContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        },
        containerColor = Color.White, // ⭐ AJOUT DU FOND BLANC POUR LE SCAFFOLD
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Row {
                    Text("Recherche", color = Color.Gray, modifier = Modifier.padding(horizontal = 8.dp))
                    Text("Mes Réservations", color = Color.Gray, modifier = Modifier.padding(horizontal = 8.dp))
                    Text("Profil", color = Color.Gray, modifier = Modifier.padding(horizontal = 8.dp))
                }
            }
        }
    ) { paddingValues ->
        // ⭐ ITERATEUR - Utilisation de LazyColumn pour itérer sur la liste
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White) // ⭐ AJOUT DU FOND BLANC
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // ⭐ ITERATION sur chaque terrain dans la liste
            items(terrainsList) { terrain ->
                TerrainCard(
                    terrain = terrain,
                    onTerrainClick = {
                        // Navigation vers détails avec ID du terrain
                        navController.navigate("${Screens.TerrainDetails.route}/${terrain.id}")
                    }
                )
            }
        }
    }
}

@Composable
fun TerrainCard(terrain: Terrain, onTerrainClick: () -> Unit) {
    Card(
        onClick = onTerrainClick,
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Image du terrain
                Image(
                    painter = painterResource(id = terrain.imageRes),
                    contentDescription = terrain.name,
                    modifier = Modifier
                        .size(80.dp)
                        .weight(1f)
                )

                Spacer(modifier = Modifier.width(16.dp))

                // Informations du terrain
                Column(
                    modifier = Modifier.weight(2f)
                ) {
                    Text(
                        text = terrain.name,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = terrain.address,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Capacité: ${terrain.capacity} personnes",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF2196F3)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun TerrainListScreenPreview() {
    MaterialTheme {
        TerrainListScreen(navController = rememberNavController())
    }
}