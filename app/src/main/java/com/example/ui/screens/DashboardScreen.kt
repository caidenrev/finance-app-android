package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.Transaction
import com.example.ui.components.NeobrutalCard
import com.example.ui.theme.NeoFonts
import com.example.viewmodel.FinanceViewModel

@Composable
fun DashboardScreen(
    viewModel: FinanceViewModel,
    onNavigateToTab: (Int) -> Unit
) {
    val balance by viewModel.balanceState.collectAsState()
    val transactions by viewModel.transactions.collectAsState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF9F9F9))
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
        contentPadding = PaddingValues(top = 20.dp, bottom = 120.dp)
    ) {
        // 1. Total Balance Card
        item {
            NeobrutalCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("total_balance_card"),
                backgroundColor = Color.White,
                shadowOffset = 8.dp
            ) {
                Column(
                    modifier = Modifier.padding(24.dp)
                ) {
                    Text(
                        text = "TOTAL BALANCE",
                        style = NeoFonts.LabelBold,
                        color = Color(0xFF6B7280)
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Text(
                            text = String.format("$%,.2f", balance).split(".")[0],
                            style = NeoFonts.DisplayLarge,
                            color = Color.Black
                        )
                        Text(
                            text = "." + String.format("$%,.2f", balance).split(".")[1],
                            style = NeoFonts.HeadlineLarge,
                            color = Color(0xFF4B5563),
                            modifier = Modifier.padding(bottom = 4.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.TrendingUp,
                            contentDescription = "Trending Up",
                            tint = Color(0xFF16A34A),
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "+12.5% this month",
                            style = NeoFonts.LabelBold,
                            color = Color(0xFF16A34A)
                        )
                    }
                }
            }
        }

        // 2. Quick Action Grid
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Top Up
                NeobrutalCard(
                    modifier = Modifier
                        .weight(1f)
                        .height(84.dp),
                    backgroundColor = Color(0xFFFFD700), // Primary Bright Yellow
                    shadowOffset = 4.dp,
                    onClick = {
                        viewModel.addNewTransaction("Top Up Refund", "Income", 250.00)
                    }
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.AddCircle,
                            contentDescription = "Top Up",
                            tint = Color.Black,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Top Up",
                            style = NeoFonts.LabelBold,
                            color = Color.Black
                        )
                    }
                }

                // Transfer
                NeobrutalCard(
                    modifier = Modifier
                        .weight(1f)
                        .height(84.dp),
                    backgroundColor = Color.White,
                    shadowOffset = 4.dp,
                    onClick = {
                        viewModel.addNewTransaction("Wire Transfer Out", "Shopping", 75.00)
                    }
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Send,
                            contentDescription = "Transfer",
                            tint = Color.Black,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Transfer",
                            style = NeoFonts.LabelBold,
                            color = Color.Black
                        )
                    }
                }

                // Pay
                NeobrutalCard(
                    modifier = Modifier
                        .weight(1f)
                        .height(84.dp),
                    backgroundColor = Color.White,
                    shadowOffset = 4.dp,
                    onClick = {
                        viewModel.addNewTransaction("Card Payment", "Shopping", 50.00)
                    }
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Payments,
                            contentDescription = "Pay",
                            tint = Color.Black,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Pay",
                            style = NeoFonts.LabelBold,
                            color = Color.Black
                        )
                    }
                }
            }
        }

        // 3. Gemini AI Quick Insight Box
        item {
            Box(
                modifier = Modifier.fillMaxWidth()
            ) {
                NeobrutalCard(
                    modifier = Modifier.fillMaxWidth(),
                    backgroundColor = Color.White,
                    shadowOffset = 8.dp
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {
                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = "Your coffee spending is up 20%! Better cut back today.",
                            style = NeoFonts.HeadlineMedium,
                            color = Color.Black,
                            lineHeight = 28.sp
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        // Analyze More custom Neobrutal Button
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(46.dp)
                                .background(Color(0xFFFFD700), RoundedCornerShape(4.dp))
                                .border(2.dp, Color.Black, RoundedCornerShape(4.dp))
                                .clickable {
                                    onNavigateToTab(2) // Navigate to AI Assistant (Tab index 2)
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "ANALYZE MORE",
                                style = NeoFonts.LabelBold,
                                color = Color.Black
                            )
                        }
                    }
                }

                // Overlapping "Gemini AI" Tag in top right
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .offset(x = (-8).dp, y = (-2).dp)
                        .background(Color(0xFFFFD700), RoundedCornerShape(topEnd = 8.dp, bottomStart = 8.dp))
                        .border(
                            2.dp,
                            Color.Black,
                            RoundedCornerShape(topEnd = 8.dp, bottomStart = 8.dp)
                        )
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = "Stars",
                            tint = Color.Black,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = "Gemini AI",
                            style = NeoFonts.LabelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    }
                }
            }
        }

        // 4. Recent Activity List
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Text(
                    text = "Recent Activity",
                    style = NeoFonts.HeadlineMedium,
                    color = Color.Black
                )
                Text(
                    text = "See All",
                    style = NeoFonts.LabelBold,
                    color = Color(0xFF705D00),
                    modifier = Modifier
                        .clickable { onNavigateToTab(1) } // Navigate to History
                        .padding(bottom = 2.dp)
                )
            }
        }

        // Display top 3 transactions dynamically
        items(transactions.take(3)) { tx ->
            val icon = getCategoryIcon(tx.category)
            val iconBg = getCategoryColor(tx.category)

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(2.dp, Color.Black)
                    .background(Color.White)
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Circular/Square physical Neobrutal Icon Block
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .background(iconBg)
                        .border(2.dp, Color.Black),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = tx.category,
                        tint = if (iconBg == Color.Black) Color.White else Color.Black,
                        modifier = Modifier.size(22.dp)
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = tx.title,
                        style = NeoFonts.BodyLarge,
                        color = Color.Black
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = tx.groupDate + ", " + tx.timestamp,
                        style = NeoFonts.LabelSmall,
                        color = Color(0xFF6B7280)
                    )
                }

                Text(
                    text = if (tx.amount < 0) {
                        String.format("-$%,.2f", -tx.amount)
                    } else {
                        String.format("+$%,.2f", tx.amount)
                    },
                    style = NeoFonts.BodyLarge,
                    color = if (tx.amount < 0) Color(0xFFBA1A1A) else Color(0xFF16A34A),
                    textAlign = TextAlign.End
                )
            }
        }
    }
}

// Map categories to modern Material icons
fun getCategoryIcon(category: String): ImageVector {
    return when (category) {
        "Food" -> Icons.Default.Coffee
        "Shopping" -> Icons.Default.ShoppingBag
        "Income" -> Icons.Default.Work
        "Transport" -> Icons.Default.DirectionsCar
        "Subscriptions" -> Icons.Default.Subscriptions
        else -> Icons.Default.Payments
    }
}

// Map categories to high-contrast colors
fun getCategoryColor(category: String): Color {
    return when (category) {
        "Food" -> Color(0xFFFFD700) // Secondary yellow
        "Shopping" -> Color(0xFFE2E2E2) // High-contrast grey
        "Income" -> Color(0xFFFFD700) // Secondary yellow
        "Transport" -> Color(0xFFD9DADA) // Slate blue/grey
        "Subscriptions" -> Color(0xFFC6C6C7) // Indigo/lavender
        else -> Color.White
    }
}
