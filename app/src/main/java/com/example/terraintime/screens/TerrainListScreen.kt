package com.example.terraintime.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack // ✅ CORRIGÉ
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.terraintime.R
import com.example.terraintime.navigation.Screens

// Modèle de données pour un terrain // ✅ CORRIGÉ : faute de frappe
data class Terrain(
    val id: String,
    val name: String,
    val address: String,
    val capacity: Int,
    val imageRes: Int,
    val sportType: String,
    val price: String = "25€/h" // ✅ CORRIGÉ : fautes de frappe
)

// Liste des terrains (DataSource)
val terrainsList = listOf(
    Terrain(
        id = "1",
        name = "Terrain Central - Football & Athlétisme",
        address = "123 Rue Principale, Paris",
        capacity = 20,
        imageRes = R.drawable.terrain1,
        sportType = "Football",
        price = "30€/h"
    ),
    Terrain(
        id = "2",
        name = "Complexe Sportif Est - Basketball",
        address = "45 Avenue du Parc, Lyon",
        capacity = 15,
        imageRes = R.drawable.terrain2,
        sportType = "Basketball",
        price = "25€/h"
    ),
    Terrain(
        id = "3",
        name = "Stade de Tennis Sud - Terre Battue",
        address = "78 Boulevard des Sports, Marseille",
        capacity = 8,
        imageRes = R.drawable.terrain3,
        sportType = "Tennis",
        price = "35€/h"
    ),
    Terrain(
        id = "4",
        name = "Terrain Ouest - Multi-Sports",
        address = "22 Allée Verte, Bordeaux",
        capacity = 30,
        imageRes = R.drawable.terrain4,
        sportType = "Multi-Sports",
        price = "40€/h"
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
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack, // ✅ CORRIGÉ
                            contentDescription = "Retour"
                        )
                    }
                },
                actions = {
                    IconButton(onClick = {
                        // TODO: Implémenter la recherche
                    }) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Recherche"
                        )
                    }
                    IconButton(onClick = {
                        // TODO: Navigation vers le profil
                        navController.navigate(Screens.Profile.route)
                    }) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Profil"
                        )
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
        containerColor = Color.White
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(terrainsList) { terrain ->
                TerrainCard(
                    terrain = terrain,
                    onTerrainClick = {
                        // Navigation vers les détails avec l'ID
                        navController.navigate("${Screens.TerrainDetails.route}/${terrain.id}")
                    }
                )
            }

            // Espace en bas pour éviter que le dernier élément soit caché
            item {
                Spacer(modifier = Modifier.height(16.dp))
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
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Image du terrain
            Image(
                painter = painterResource(id = terrain.imageRes),
                contentDescription = "Image de ${terrain.name}",
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(8.dp))
            )

            Spacer(modifier = Modifier.width(16.dp))

            // Informations du terrain
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = terrain.name,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    maxLines = 2
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = terrain.address,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray,
                    maxLines = 1
                )

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Capacité: ${terrain.capacity} pers",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF2196F3)
                    )

                    Text(
                        text = terrain.price,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF4CAF50)
                    )
                }

                // Badge type de sport
                Text(
                    text = terrain.sportType,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFF2196F3),
                    modifier = Modifier
                        .padding(top = 4.dp)
                        .background(
                            color = Color(0xFFE3F2FD),
                            shape = RoundedCornerShape(4.dp)
                        )
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                )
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

@Preview(showBackground = true)
@Composable
fun TerrainCardPreview() {
    MaterialTheme {
        TerrainCard(
            terrain = terrainsList[0],
            onTerrainClick = {}
        )
    }
} // ✅ CORRIGÉ : pas de problème de syntaxe