package com.example.precisionid.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.precisionid.ui.theme.Primary
import com.example.precisionid.ui.theme.PrimaryContainer

@Composable
fun GalleryScreen(navController: NavController) {
    var selectedIndex by remember { mutableStateOf(0) }

    val imageUrls = listOf(
        "https://lh3.googleusercontent.com/aida-public/AB6AXuA0B7bUKSsJmppL8K82sBWpV733toFB_aKXF6_NipDUVY_W2UzADqbKyIwjih5AJ5pvCxJKzIWx6yoEL0YtJX6keVO44lCnEeJIa7Ye3N5pYtnKfqpFPu8IoEX9YQkKghFUfMgBsSRZmxJuyybw5qwyH0Vn4aRIl6t4QlJFOOgGSQtJMDFaUDU4oHRjmnE8ZExMl4SLeTP52rvccGbJlMnu2Vhh93zwnMt3NaIKWnvMwMYGcY2DDNoVy-ACOEJCTLi7mNsEmCEO8X0",
        "https://lh3.googleusercontent.com/aida-public/AB6AXuB1Wpgkg-I0lPaM7FXYcRSBC0ZIbSyGK5u95EBgmhEjHNZZI5DShKbFpzfGoxwRaUe_vCFBvtYVKvm2WSSx-VN0F3foG7zyHWCOfCuNPkpT3boi-gOv2TljaZ14D7gfhvykI30rAbhY8y8pQgZZ7WAC8dGcox9HDTJ0i9siuNdmtHqBfKfva5WA8Mr7OWLLUN0ILf75sIstqun8_8wgMGDRl_h9xH_0qZXHm36FQR1CPMjenfzL65vcXQIbIk1v-0edgqbAJXhzMrk",
        "https://lh3.googleusercontent.com/aida-public/AB6AXuCeBtYFOVtQXWj9Q3-u6rqKpZP1SMgurmGv4JEaaabNtpRNLzCUGjWBch4RvJsVn3liDgIZC3dG4g_ioObqAa1iDJhIMSeaqryJ2xRX49TYnVpaNG47ReigvROKrIFvxJX-CMS7b--8hWdjDgPF1TI7h0CPg7n5Z5ZlZ0e-y00ned1ZP2cIhoiAB290A-pt9EpQzLthEXFMKV7G_3N9rngwNe1iyk1-Ky1n0D-JTkCWvoYUZNLWhRK-vobWIiG0RTIT3_f5m9QvdM8",
        "https://lh3.googleusercontent.com/aida-public/AB6AXuCwPH5WGftCDHdfZpAjgjXpGhfE5iBvdXlEcFIqEuLqAAe5886QCgdixXMu-cxBj6z1qh04iB8FUhKmS0E_k--b-0HldiBxuRIXXFt0LLsVZVSlBiVtPNZpaYB345O_RVl4Uk985PwQqJFWosdFG_aUZS3hJQLKH3prbaCWybLHabSUmGqkaCZZ8g48ECi8yBynROycsTIUb8dK2FZT8xIJnl36xg7i6cYpitxg2jwtz0gljIy5dNBsSfrKbmhAyF-OHQlYRo4KZnM",
        "https://lh3.googleusercontent.com/aida-public/AB6AXuD9Dsmvn8W8-1g1x7-XfPGyVQRW5sF_oFLO3EpA7_MCCF7nGwStI5auLcbgCORU9bdoKpDsZp7qsBI_3gbalMkbauSeDKHfJZteuAavZgPR7EgPzqL3wNtsaqmdmkh-gzXtU6s5FpkdM5vUDBbcRK9WCUywJYTWRjAjqTRjdgewk6mfBk9234RrpFZyDjYaYHFuTgloPJi3IEfjBlH5s6336m3-SM-Bp9WXW3MJZynyz1i3PDP8Sl30FH5QrL3ccn-qu4ej2kzdesA",
        "https://lh3.googleusercontent.com/aida-public/AB6AXuCyFaAWfXJPgd4GL60-YwKwgt_LUfI5hGMBN64s1ORJKQCLScoNzrEhQzZmYXGH0_Y3d8O400aOT9SiD_944xt4PquCDcs1eInsIjrjHWPmHHUvrNIQzkYfKDuh_1baLXBt-z3Pn99B9DL_zSZmTHJjzVEUASJqPI5Gmutr1834vxq5A4IzNHai-NdATdpzh-Lehs090JSg22L1CMur5I0RJHN7EZcPdKL_F0h3XG0h2dAMOO-mawPGmubWgkVg0WiuAwOgBp1WqEM",
        "https://lh3.googleusercontent.com/aida-public/AB6AXuAMU7O0Ta0lJziklyTHoFIEp3Z9EFlf-isoALCBEq_78VokacELwAl3V2uIPqB2-7Ovh9pnLc2kgmAEq3ODrewrBHCkZUsLa41rpvWoZH6Ur8QSEI8cfKfTTscjB9Gb8Up0Iu30dpNWzZllHCDlQTsRva_cSqDI1sDvfINsM-thRJ1sbYysOYSptUnzFN5-wb93HroabvzpZe9fIjbJKn42th-xA8MMxTWCU_6mTrhS7M2OguheXrL0zrwYAN2jV2AOLvQbbzOLY-Y"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Task-Focused Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.9f))
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Annuler",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.tertiary,
                    modifier = Modifier.clickable { navController.popBackStack() }
                )
                Text(
                    text = "Galerie",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.width(60.dp)) // For balance
            }

            // Photo Grid
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                contentPadding = PaddingValues(bottom = 100.dp, top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.padding(horizontal = 4.dp)
            ) {
                items(imageUrls.size) { index ->
                    GalleryItem(
                        imageUrl = imageUrls[index],
                        isSelected = index == selectedIndex,
                        onClick = { selectedIndex = index }
                    )
                }

                // Extra Items per design
                item {
                    Box(
                        modifier = Modifier
                            .aspectRatio(1f)
                            .background(MaterialTheme.colorScheme.surfaceVariant),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.PhotoLibrary,
                            contentDescription = "Library",
                            tint = MaterialTheme.colorScheme.outline,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }
                item {
                    Box(
                        modifier = Modifier
                            .aspectRatio(1f)
                            .background(MaterialTheme.colorScheme.surfaceVariant),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.PhotoCamera,
                            contentDescription = "Camera",
                            tint = MaterialTheme.colorScheme.outline,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }
            }
        }

        // Floating Action Area (Bottom)
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, MaterialTheme.colorScheme.surface.copy(alpha = 0.95f), MaterialTheme.colorScheme.surface)
                    )
                )
                .padding(horizontal = 24.dp, vertical = 24.dp)
                .padding(bottom = 16.dp)
        ) {
            Button(
                onClick = { /* Validate Action */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                contentPadding = PaddingValues(0.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.linearGradient(colors = listOf(Primary, PrimaryContainer)),
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Valider",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Icon(
                            imageVector = Icons.Default.ArrowForward,
                            contentDescription = "Next",
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun GalleryItem(imageUrl: String, isSelected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .aspectRatio(1f)
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .clickable { onClick() }
    ) {
        AsyncImage(
            model = imageUrl,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        if (isSelected) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Primary.copy(alpha = 0.1f))
                    .border(width = 4.dp, color = Primary, shape = RectangleShape)
            )
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp)
                    .size(24.dp)
                    .background(Primary, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Selected",
                    tint = Color.White,
                    modifier = Modifier.size(16.dp)
                )
            }
        } else {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp)
                    .size(24.dp)
                    .background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f), CircleShape)
                    .border(width = 1.5.dp, color = Color.White.copy(alpha = 0.8f), shape = CircleShape)
            )
        }
    }
}
