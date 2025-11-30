package com.example.terraintime.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.terraintime.R
import com.example.terraintime.navigation.Screens

@Composable
fun WelcomeScreen(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White) // ⭐ FOND BLANC
    ) {
        // SUPPRIME l'image de fond et l'overlay sombre

        // Contenu
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Logo
            Image(
                painter = painterResource(id = R.drawable.logo_terraintime),
                contentDescription = "Logo TerrainTime",
                modifier = Modifier
                    .size(120.dp)
                    .padding(bottom = 16.dp)
            )

            // Titre - CHANGE EN NOIR
            Text(
                text = "TerrainTime",
                style = MaterialTheme.typography.headlineLarge,
                color = Color.Black, // ⭐ CHANGÉ EN NOIR
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            // Sous-titre - CHANGE EN NOIR
            Text(
                text = "Réservez vos terrains en toute simplicité",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.Black, // ⭐ CHANGÉ EN NOIR
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 40.dp)
            )

            // Bouton Commencer - CHANGE COULEURS
            Button(
                onClick = {
                    navController.navigate(Screens.Signup.route)
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF2196F3), // ⭐ BLEU
                    contentColor = Color.White // ⭐ TEXTE BLANC
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text(
                    text = "Commencer",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold
                )
            }

            // Lien "Se connecter" - CHANGE EN BLEU
            TextButton(
                onClick = {
                    navController.navigate(Screens.Login.route)
                }
            ) {
                Text(
                    text = "Se connecter",
                    color = Color(0xFF2196F3), // ⭐ CHANGÉ EN BLEU
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun WelcomeScreenPreview() {
    MaterialTheme {
        WelcomeScreen(navController = rememberNavController())
    }
}