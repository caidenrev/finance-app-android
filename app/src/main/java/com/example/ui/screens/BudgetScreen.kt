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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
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
fun BudgetScreen(viewModel: FinanceViewModel) {
    val budgets by viewModel.budgetsState.collectAsState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF9F9F9))
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
        contentPadding = PaddingValues(top = 20.dp, bottom = 140.dp)
    ) {
        // 1. LIMIT ALERT Panel
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFFFDAD6)) // Bright Alarm Pink
                    .border(3.dp, Color.Black)
                    .padding(16.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = "Alert Limit",
                        tint = Color(0xFFBA1A1A),
                        modifier = Modifier
                            .size(28.dp)
                            .border(1.dp, Color.Black)
                            .background(Color.White)
                            .padding(2.dp)
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "LIMIT ALERT",
                            style = NeoFonts.HeadlineMedium,
                            color = Color(0xFF93000A)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Your 'Entertainment' budget is at 92%. Slow down, champ!",
                            style = NeoFonts.BodyMedium,
                            color = Color(0xFF93000A)
                        )
                    }
                }
            }
        }

        // 2. Budget Hero Header Card
        item {
            NeobrutalCard(
                modifier = Modifier.fillMaxWidth(),
                backgroundColor = Color(0xFFFFD700), // Primary Yellow
                shadowOffset = 8.dp
            ) {
                Box(modifier = Modifier.padding(24.dp)) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(end = 50.dp)
                    ) {
                        Text(
                            text = "TOTAL MONTHLY BUDGET",
                            style = NeoFonts.LabelBold,
                            color = Color.Black.copy(alpha = 0.8f)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "$4,250.00",
                            style = NeoFonts.DisplayLarge,
                            color = Color.Black
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            // September Label
                            Box(
                                modifier = Modifier
                                    .background(Color.White)
                                    .border(2.dp, Color.Black)
                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    "SEPTEMBER 2023",
                                    style = NeoFonts.LabelBold,
                                    fontSize = 11.sp,
                                    color = Color.Black
                                )
                            }
                            // On track
                            Box(
                                modifier = Modifier
                                    .background(Color(0xFF86EFAC)) // Green accent
                                    .border(2.dp, Color.Black)
                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    "ON TRACK",
                                    style = NeoFonts.LabelBold,
                                    fontSize = 11.sp,
                                    color = Color.Black
                                )
                            }
                        }
                    }

                    // Large overlapping abstract wallet icon in background
                    Icon(
                        imageVector = Icons.Default.AccountBalanceWallet,
                        contentDescription = "Wallet Icon",
                        tint = Color.Black.copy(alpha = 0.08f),
                        modifier = Modifier
                            .size(100.dp)
                            .align(Alignment.BottomEnd)
                            .offset(x = 24.dp, y = 24.dp)
                    )
                }
            }
        }

        // 3. Active Budgets List Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Text(
                    text = "ACTIVE BUDGETS",
                    style = NeoFonts.HeadlineMedium,
                    color = Color.Black
                )
                Text(
                    text = "3 Categories",
                    style = NeoFonts.LabelBold,
                    color = Color.Gray
                )
            }
        }

        // 4. Dynamic category sliders
        budgets.forEach { budget ->
            item {
                val progressValue = (budget.spent / budget.limit).coerceIn(0.0, 1.0)
                val displayPercent = (progressValue * 100).toInt()
                val isCritical = displayPercent >= 90

                NeobrutalCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("budget_item_${budget.category}"),
                    backgroundColor = Color.White,
                    shadowOffset = 6.dp
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .background(Color(android.graphics.Color.parseColor(budget.colorHex)))
                                        .border(2.dp, Color.Black),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = getCategoryIcon(budget.category),
                                        contentDescription = budget.category,
                                        tint = Color.Black,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                                Text(
                                    text = budget.category,
                                    style = NeoFonts.HeadlineMedium,
                                    fontSize = 20.sp,
                                    color = Color.Black
                                )
                            }
                            Text(
                                text = String.format("$%d / $%d", budget.spent.toInt(), budget.limit.toInt()),
                                style = NeoFonts.LabelBold,
                                color = if (isCritical) Color(0xFFBA1A1A) else Color.Black
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Custom Hollow Progress Bar with Thick Borders
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(26.dp)
                                .background(Color(0xFFEEEEEE)) // hollow grey/white background
                                .border(3.dp, Color.Black)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .fillMaxWidth(progressValue.toFloat())
                                    .background(Color(0xFFFFD700)) // Flat primary filling
                                    .border(2.dp, Color.Black)
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Tip / critical warning tag
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (isCritical) {
                                    "CRITICAL LEVEL ($displayPercent%)"
                                } else {
                                    "$displayPercent% spent — You have \$${(budget.limit - budget.spent).toInt()} left."
                                },
                                style = NeoFonts.LabelSmall,
                                fontWeight = FontWeight.Bold,
                                color = if (isCritical) Color(0xFFBA1A1A) else Color.Gray,
                                fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                            )

                            if (isCritical) {
                                Text(
                                    text = "ADJUST",
                                    style = NeoFonts.LabelBold,
                                    color = Color.Black,
                                    modifier = Modifier
                                        .border(1.dp, Color.Black)
                                        .background(Color(0xFFFFD700))
                                        .padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // 5. Insights Bento Grid Mini Row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Bento 1: Daily Avg
                Box(modifier = Modifier.weight(1f)) {
                    NeobrutalCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(110.dp),
                        backgroundColor = Color(0xFFE2E2E2), // Slate background
                        shadowOffset = 4.dp
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Icon(
                                imageVector = Icons.Default.TrendingDown,
                                contentDescription = "Trending Down",
                                tint = Color.Black
                            )
                            Column {
                                Text(
                                    text = "Daily Avg",
                                    style = NeoFonts.LabelSmall,
                                    color = Color.Black.copy(alpha = 0.6f)
                                )
                                Text(
                                    text = "$42.50",
                                    style = NeoFonts.HeadlineMedium,
                                    color = Color.Black
                                )
                            }
                        }
                    }
                }

                // Bento 2: Projected Save
                Box(modifier = Modifier.weight(1f)) {
                    NeobrutalCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(110.dp),
                        backgroundColor = Color.White,
                        shadowOffset = 4.dp
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Icon(
                                imageVector = Icons.Default.Savings, // Piggybank/Savings Icon
                                contentDescription = "Savings",
                                tint = Color.Black
                            )
                            Column {
                                Text(
                                    text = "Projected Save",
                                    style = NeoFonts.LabelSmall,
                                    color = Color.Black.copy(alpha = 0.6f)
                                )
                                Text(
                                    text = "$840",
                                    style = NeoFonts.HeadlineMedium,
                                    color = Color(0xFF16A34A)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
