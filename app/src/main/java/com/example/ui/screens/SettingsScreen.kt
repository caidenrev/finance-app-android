package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.NeobrutalCard
import com.example.ui.theme.NeoFonts
import com.example.viewmodel.FinanceViewModel

@Composable
fun SettingsScreen(viewModel: FinanceViewModel) {
    val isKeyReady = viewModel.isGeminiKeyConfigured()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF9F9F9))
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
        contentPadding = PaddingValues(top = 20.dp, bottom = 140.dp)
    ) {
        // Screen Header Title
        item {
            Text(
                text = "Settings",
                style = NeoFonts.HeadlineLarge,
                color = Color.Black,
                fontSize = 32.sp
            )
        }

        // 1. Profile Block Card
        item {
            NeobrutalCard(
                modifier = Modifier.fillMaxWidth(),
                backgroundColor = Color.White,
                shadowOffset = 6.dp
            ) {
                Row(
                    modifier = Modifier.padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .background(Color(0xFFFFD700))
                            .border(3.dp, Color.Black),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Avatar",
                            tint = Color.Black,
                            modifier = Modifier.size(36.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Column {
                        Text(
                            text = "Voltage Pro User",
                            style = NeoFonts.HeadlineMedium,
                            color = Color.Black
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Alpha Tester • Jago Tier",
                            style = NeoFonts.LabelSmall,
                            color = Color.Gray,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // 2. Secret Key status Card
        item {
            NeobrutalCard(
                modifier = Modifier.fillMaxWidth(),
                backgroundColor = Color.White,
                shadowOffset = 6.dp
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "GEMINI AI PREVIEW PORT",
                        style = NeoFonts.LabelBold,
                        color = Color.Gray
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Secrets Integration Status:",
                            style = NeoFonts.BodyLarge,
                            color = Color.Black
                        )

                        if (isKeyReady) {
                            Box(
                                modifier = Modifier
                                    .background(Color(0xFF86EFAC)) // Green
                                    .border(2.dp, Color.Black)
                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = "READY",
                                    style = NeoFonts.LabelBold,
                                    color = Color.Black,
                                    fontSize = 11.sp
                                )
                            }
                        } else {
                            Box(
                                modifier = Modifier
                                    .background(Color(0xFFFFDAD6)) // Red Alert
                                    .border(2.dp, Color.Black)
                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = "STANDARD DEMO",
                                    style = NeoFonts.LabelBold,
                                    color = Color.Black,
                                    fontSize = 10.sp
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = if (isKeyReady) {
                            "Status is ACTIVE. Live spending alerts, budget forecasts, and chat inputs will stream directly from the generative model successfully!"
                        } else {
                            "Currently running on high-fidelity localized simulation! Enter your GEMINI_API_KEY inside the Google AI Studio Secrets Panel to automatically activate instant real-time live spending analytics."
                        },
                        style = NeoFonts.BodyMedium,
                        color = Color.Gray
                    )
                }
            }
        }

        // 3. App Details
        item {
            NeobrutalCard(
                modifier = Modifier.fillMaxWidth(),
                backgroundColor = Color.White,
                shadowOffset = 6.dp
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "ABOUT VOLTAGE FINANCE",
                        style = NeoFonts.LabelBold,
                        color = Color.Gray
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Voltage is built strictly adhering to modern Jetpack Compose styling constructs under Neobrutalist design specifications.",
                        style = NeoFonts.BodyMedium,
                        color = Color.Black
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = "Version 1.0.0 (Release Alpha)\nGoogle AI Studio Build Integration",
                        style = NeoFonts.LabelSmall,
                        color = Color.Gray,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
