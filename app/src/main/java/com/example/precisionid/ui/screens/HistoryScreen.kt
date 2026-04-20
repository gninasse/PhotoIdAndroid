package com.example.precisionid.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.precisionid.ui.components.PrecisionBottomNavigation
import com.example.precisionid.ui.components.PrecisionTopAppBar
import com.example.precisionid.ui.navigation.Routes
import com.example.precisionid.ui.theme.Primary

data class HistoryItemData(
    val title: String,
    val date: String,
    val imageUrl: String,
    val isDraft: Boolean
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(navController: NavController) {
    val items = listOf(
        HistoryItemData(
            title = "Passeport FR",
            date = "Ajouté le 24 Octobre 2023",
            imageUrl = "https://lh3.googleusercontent.com/aida-public/AB6AXuD7G6AxUKzXzww7g8OGEbNBzL1QiQTe8ToWy96VTKsA86vwMprbF947mOosGJ_03SArjb5m4gu6t-aFKs5VZYCrXbEJCJoolNjgico4uO0fXDhWv8eVhqm5cHn0yde0mYj7jJVO-lQKSgTU9vQ2xPrt5RboYJesxSj3SYhg-AZoyL4G4LsSpZGy8iBxwrahIR3smrJo6zljO52f3nEYPB-jK3uJ-Gmh_mTyjorpQTO-A81n1_2Ad5g8H8T0cd2wGpvPzUlC9dzh4T8",
            isDraft = false
        ),
        HistoryItemData(
            title = "Visa US",
            date = "Ajouté le 12 Septembre 2023",
            imageUrl = "https://lh3.googleusercontent.com/aida-public/AB6AXuDSLSpqgxglkhxhrshPGAWm59jLOoU844AkAf28SWho3KT6wevqeIMMYe-4sIEKBdW9KT7O6H_x8bKeXztr2PRYf2OC9UomTGYDe_GRibBGZ_C70jN6R8rnJFJwAdyfSYNRnY2HOikaI-T_3FrlEQBCIw0UEkJdUWdY0l4oQMsXKlYwwhQiKTpeI83hv_HGF4cxmdB-LaZ8MXjFnkF1S2ewOo15_zSZV4OYueF5lIq_r6FCAIKOvBAUQEVs6Nb0fuDbDwnjqxmCGvg",
            isDraft = true
        ),
        HistoryItemData(
            title = "Carte Vitale",
            date = "Ajouté le 05 Août 2023",
            imageUrl = "https://lh3.googleusercontent.com/aida-public/AB6AXuDAQg35RHCjE-4YpgMwCs_zJgqsrEUtVV1Ary3Ayypi2kDU9sVnOQJETTNJeYL8BkDJvmAZ2KRx9a5h9zjSDqODatbx2KmBLeUymaVqAPayrAm3tv48oDQKHXjSAeRPYyjyFloAXpcJ1d4NwFONjb4HGLRlQ3gdwEbTMShBDnJQ-pDa5Cq6EwfFISzmBYLKp-bhwlaEhXdatSfYGCl0DgWkjjnPE6BbGQu8gFyV9SDhwG1LpGPm62i12Ss8IvZI-IdUZPw7ewOjY9Y",
            isDraft = false
        )
    )

    Scaffold(
        topBar = {
            PrecisionTopAppBar(
                actions = {
                    IconButton(
                        onClick = { /* Add Action */ },
                        modifier = Modifier
                            .background(Primary.copy(alpha = 0.1f), CircleShape)
                            .padding(4.dp)
                    ) {
                        Icon(imageVector = Icons.Default.Add, contentDescription = "Add", tint = Primary)
                    }
                }
            )
        },
        bottomBar = {
            PrecisionBottomNavigation(navController = navController, currentRoute = Routes.HISTORY)
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.surface)
                .padding(paddingValues)
        ) {
            // Header Content
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Mes Photos",
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Ici c'est des images d'identité que j'ai créées.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                // Filter Chips
                Row(
                    modifier = Modifier.padding(top = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = true,
                        onClick = { /* Select */ },
                        label = { Text("Récentes", fontWeight = FontWeight.Bold) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Primary,
                            selectedLabelColor = Color.White
                        ),
                        shape = RoundedCornerShape(16.dp),
                        border = null
                    )
                    FilterChip(
                        selected = false,
                        onClick = { /* Select */ },
                        label = { Text("Archives", fontWeight = FontWeight.SemiBold) },
                        colors = FilterChipDefaults.filterChipColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                            labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        shape = RoundedCornerShape(16.dp),
                        border = null
                    )
                    FilterChip(
                        selected = false,
                        onClick = { /* Select */ },
                        label = { Text("Brouillons", fontWeight = FontWeight.SemiBold) },
                        colors = FilterChipDefaults.filterChipColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                            labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        shape = RoundedCornerShape(16.dp),
                        border = null
                    )
                }
            }

            // List
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(items) { item ->
                    HistoryItemRow(item = item)
                }

                item {
                    // Create New Photo Button
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp)
                            .height(64.dp)
                            .border(
                                width = 2.dp,
                                color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
                                shape = RoundedCornerShape(16.dp)
                            )
                            .clickable { navController.navigate(Routes.CAPTURE) },
                        contentAlignment = Alignment.Center
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Icon(imageVector = Icons.Default.AddCircle, contentDescription = "Add", tint = Primary)
                            Text(
                                text = "Créer une nouvelle photo",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun HistoryItemRow(item: HistoryItemData) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp) // Simulated shadow-sm
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Thumbnail
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant)
            ) {
                AsyncImage(
                    model = item.imageUrl,
                    contentDescription = item.title,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                    alpha = if (item.isDraft) 0.7f else 1.0f // Grayscale approximation
                )
            }

            // Content
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    // Status Badge
                    if (item.isDraft) {
                        Row(
                            modifier = Modifier
                                .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(6.dp))
                                .padding(horizontal = 6.dp, vertical = 2.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(imageVector = Icons.Default.Pending, contentDescription = null, modifier = Modifier.size(12.dp))
                            Text(text = "BROUILLON", fontSize = 9.sp, fontWeight = FontWeight.Bold)
                        }
                    } else {
                        Row(
                            modifier = Modifier
                                .background(MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.3f), RoundedCornerShape(6.dp))
                                .padding(horizontal = 6.dp, vertical = 2.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = null,
                                modifier = Modifier.size(12.dp),
                                tint = MaterialTheme.colorScheme.secondary
                            )
                            Text(
                                text = "CONFORME",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                }

                Text(
                    text = item.date,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 2.dp, bottom = 8.dp)
                )

                // Actions
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    if (item.isDraft) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clickable { }) {
                            Icon(imageVector = Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(16.dp), tint = Primary)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(text = "Reprendre", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Primary)
                        }
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clickable { }) {
                            Icon(imageVector = Icons.Default.Delete, contentDescription = null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.error)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(text = "Supprimer", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.error)
                        }
                    } else {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clickable { }) {
                            Icon(imageVector = Icons.Default.Download, contentDescription = null, modifier = Modifier.size(16.dp), tint = Primary)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(text = "Télécharger", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Primary)
                        }
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clickable { }) {
                            Icon(imageVector = Icons.Default.Share, contentDescription = null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(text = "Partager", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }
    }
}
