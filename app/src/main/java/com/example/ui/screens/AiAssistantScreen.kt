package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.NeobrutalCard
import com.example.ui.theme.NeoFonts
import com.example.viewmodel.FinanceViewModel
import com.example.viewmodel.GeminiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AiAssistantScreen(viewModel: FinanceViewModel) {
    val geminiState by viewModel.geminiState.collectAsState()
    val transactions by viewModel.transactions.collectAsState()

    var showChatArea by remember { mutableStateOf(false) }
    var chatQuery by remember { mutableStateOf("") }
    val chatHistory = remember { mutableStateListOf<Pair<String, Boolean>>() } // String to isUser

    // Compute dynamic heights for bar chart
    val foodSpent = transactions.filter { it.category == "Food" && it.amount < 0 }.sumOf { -it.amount }
    val shoppingSpent = transactions.filter { it.category == "Shopping" && it.amount < 0 }.sumOf { -it.amount }
    val transportSpent = transactions.filter { it.category == "Transport" && it.amount < 0 }.sumOf { -it.amount }
    val subsSpent = transactions.filter { it.category == "Subscriptions" && it.amount < 0 }.sumOf { -it.amount }
    val totalSpentSum = foodSpent + shoppingSpent + transportSpent + subsSpent

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF9F9F9))
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
            contentPadding = PaddingValues(top = 20.dp, bottom = 140.dp)
        ) {
            // Screen Header Title
            item {
                Text(
                    text = "Gemini AI Insights",
                    style = NeoFonts.HeadlineLarge,
                    fontStyle = FontStyle.Italic,
                    color = Color.Black,
                    modifier = Modifier
                        .background(Color(0xFFFFD700))
                        .border(2.dp, Color.Black)
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                        .testTag("gemini_title")
                )
            }

            // Chat Interface (Displays on request)
            if (showChatArea) {
                item {
                    NeobrutalCard(
                        modifier = Modifier.fillMaxWidth(),
                        backgroundColor = Color.White,
                        shadowOffset = 6.dp
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Live Assistant Chat",
                                    style = NeoFonts.HeadlineMedium,
                                    color = Color.Black
                                )
                                Text(
                                    text = "Close",
                                    style = NeoFonts.LabelBold,
                                    color = Color(0xFFBA1A1A),
                                    modifier = Modifier.clickable {
                                        showChatArea = false
                                        chatHistory.clear()
                                    }
                                )
                            }
                            Spacer(modifier = Modifier.height(14.dp))

                            // Chat scroll
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(max = 240.dp)
                                    .background(Color(0xFFF4F4F4))
                                    .border(2.dp, Color.Black)
                                    .padding(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                if (chatHistory.isEmpty()) {
                                    Box(
                                        modifier = Modifier.fillMaxSize(),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            "Ask Gemini anything about your financial health!",
                                            style = NeoFonts.BodyMedium,
                                            color = Color.Gray,
                                            textAlign = TextAlign.Center
                                        )
                                    }
                                } else {
                                    chatHistory.forEach { (text, isUser) ->
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .background(
                                                        if (isUser) Color(0xFFFFD700) else Color.White,
                                                        RoundedCornerShape(4.dp)
                                                    )
                                                    .border(2.dp, Color.Black, RoundedCornerShape(4.dp))
                                                    .padding(8.dp)
                                                    .widthIn(max = 180.dp)
                                            ) {
                                                Text(
                                                    text = text,
                                                    style = NeoFonts.LabelSmall,
                                                    fontWeight = if (isUser) FontWeight.Bold else FontWeight.Normal,
                                                    color = Color.Black
                                                )
                                            }
                                        }
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            // Dynamic loading indicator
                            if (geminiState is GeminiState.Loading) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    modifier = Modifier.padding(start = 4.dp)
                                ) {
                                    CircularProgressIndicator(
                                        color = Color.Black,
                                        modifier = Modifier.size(16.dp),
                                        strokeWidth = 2.dp
                                    )
                                    Text(
                                        "Voltage AI is logic-modeling...",
                                        style = NeoFonts.LabelSmall,
                                        color = Color.Black
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                            } else if (geminiState is GeminiState.Success) {
                                val text = (geminiState as GeminiState.Success).insight
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(Color(0xFFFFFBEB))
                                        .border(2.dp, Color.Black)
                                        .padding(10.dp)
                                ) {
                                    Text(
                                        text = text,
                                        style = NeoFonts.BodyMedium,
                                        color = Color.Black
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                            } else if (geminiState is GeminiState.Error) {
                                val err = (geminiState as GeminiState.Error).message
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(Color(0xFFFEF2F2))
                                        .border(2.dp, Color.Black)
                                        .padding(10.dp)
                                ) {
                                    Text(
                                        text = err,
                                        style = NeoFonts.BodyMedium,
                                        color = Color(0xFFBA1A1A)
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                            }

                            // Input Box Row
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                OutlinedTextField(
                                    value = chatQuery,
                                    onValueChange = { chatQuery = it },
                                    placeholder = {
                                        Text(
                                            "Ask: \"Am I spending too much?\"",
                                            style = NeoFonts.LabelSmall,
                                            color = Color.Gray
                                        )
                                    },
                                    singleLine = true,
                                    modifier = Modifier
                                        .weight(1f)
                                        .border(2.dp, Color.Black),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = Color.Transparent,
                                        unfocusedBorderColor = Color.Transparent
                                    ),
                                    textStyle = NeoFonts.BodyMedium
                                )

                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .background(Color(0xFFFFD700))
                                        .border(2.dp, Color.Black)
                                        .clickable {
                                            if (chatQuery.isNotBlank()) {
                                                chatHistory.add(chatQuery to true)
                                                viewModel.triggerGeminiInsight(chatQuery)
                                                chatQuery = ""
                                            }
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Send,
                                        contentDescription = "Send",
                                        tint = Color.Black
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 1. Weekly summary overview
            item {
                NeobrutalCard(
                    modifier = Modifier.fillMaxWidth(),
                    backgroundColor = Color.White,
                    shadowOffset = 8.dp
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "WEEKLY SUMMARY",
                            style = NeoFonts.LabelBold,
                            color = Color.Gray
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            // High spending
                            Row(
                                modifier = Modifier
                                    .weight(1f)
                                    .background(Color(0xFFFFDAD6))
                                    .border(2.dp, Color.Black)
                                    .padding(vertical = 10.dp, horizontal = 12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("Spending: High", style = NeoFonts.LabelBold, color = Color(0xFFBA1A1A))
                                Icon(Icons.Default.TrendingUp, contentDescription = "Up", tint = Color(0xFFBA1A1A))
                            }

                            // Low savings
                            Row(
                                modifier = Modifier
                                    .weight(1f)
                                    .background(Color(0xFFFFD700))
                                    .border(2.dp, Color.Black)
                                    .padding(vertical = 10.dp, horizontal = 12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("Savings: Low", style = NeoFonts.LabelBold, color = Color.Black)
                                Icon(Icons.Default.TrendingDown, contentDescription = "Down", tint = Color.Black)
                            }
                        }
                    }
                }
            }

            // 2. Spending Breakdown Visualizer
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "SPENDING BREAKDOWN",
                        style = NeoFonts.HeadlineMedium,
                        color = Color.Black
                    )

                    NeobrutalCard(
                        modifier = Modifier.fillMaxWidth(),
                        backgroundColor = Color.White,
                        shadowOffset = 6.dp
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            // Real heights proportionally calculated based on transaction spending!
                            val maxSpent = maxOf(foodSpent, shoppingSpent, transportSpent, subsSpent, 1.0)
                            val fHeight = ((foodSpent / maxSpent) * 110).coerceAtLeast(15.0)
                            val sHeight = ((shoppingSpent / maxSpent) * 110).coerceAtLeast(15.0)
                            val tHeight = ((transportSpent / maxSpent) * 110).coerceAtLeast(15.0)
                            val bHeight = ((subsSpent / maxSpent) * 110).coerceAtLeast(15.0)

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(160.dp)
                                    .padding(horizontal = 8.dp),
                                horizontalArrangement = Arrangement.spacedBy(16.dp),
                                verticalAlignment = Alignment.Bottom
                            ) {
                                // Food Bar
                                Column(
                                    modifier = Modifier.weight(1f),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text("Dining", style = NeoFonts.LabelSmall, fontWeight = FontWeight.Bold)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(fHeight.dp)
                                            .background(Color(0xFFFFD700))
                                            .border(2.dp, Color.Black)
                                    )
                                }

                                // Tech/Shopping Bar
                                Column(
                                    modifier = Modifier.weight(1f),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text("Tech", style = NeoFonts.LabelSmall, fontWeight = FontWeight.Bold)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(sHeight.dp)
                                            .background(Color.Black)
                                            .border(2.dp, Color.Black)
                                    )
                                }

                                // Travel/Transport Bar
                                Column(
                                    modifier = Modifier.weight(1f),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text("Travel", style = NeoFonts.LabelSmall, fontWeight = FontWeight.Bold)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(tHeight.dp)
                                            .background(Color(0xFF705D00)) // Accented Dark Yellow
                                            .border(2.dp, Color.Black)
                                    )
                                }

                                // Subscriptions/Other Bar
                                Column(
                                    modifier = Modifier.weight(1f),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text("Other", style = NeoFonts.LabelSmall, fontWeight = FontWeight.Bold)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(bHeight.dp)
                                            .background(Color(0xFFC6C6C7))
                                            .border(2.dp, Color.Black)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))
                            Divider(color = Color.Black, thickness = 2.dp)
                            Spacer(modifier = Modifier.height(10.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(16.dp)
                                            .background(Color(0xFFFFD700))
                                            .border(1.dp, Color.Black)
                                    )
                                    Text("80% Spent", style = NeoFonts.LabelSmall, fontWeight = FontWeight.Bold)
                                }
                                Text(
                                    text = String.format("Total: $%,.2f", totalSpentSum),
                                    style = NeoFonts.LabelBold,
                                    color = Color.Black
                                )
                            }
                        }
                    }
                }
            }

            // 3. AI Suggestions
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "AI SUGGESTIONS",
                        style = NeoFonts.HeadlineMedium,
                        color = Color.Black
                    )

                    // Suggestion Card 1
                    NeobrutalCard(
                        modifier = Modifier.fillMaxWidth(),
                        backgroundColor = Color(0xFFFFD700),
                        shadowOffset = 4.dp,
                        onClick = {
                            viewModel.triggerGeminiInsight("Give me ideas on saving on food and coffee purchases immediately")
                        }
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .background(Color.White)
                                    .border(2.dp, Color.Black),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Coffee,
                                    contentDescription = "Coffee",
                                    tint = Color.Black
                                )
                            }
                            Spacer(modifier = Modifier.width(16.dp))
                            Column {
                                Text(
                                    text = "Switch to home-brewed coffee to save Rp 500k/month",
                                    style = NeoFonts.BodyLarge,
                                    color = Color.Black
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "ACTIONABLE INSIGHT",
                                    style = NeoFonts.LabelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Black.copy(alpha = 0.8f)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    // Suggestion Card 2
                    NeobrutalCard(
                        modifier = Modifier.fillMaxWidth(),
                        backgroundColor = Color.White,
                        shadowOffset = 4.dp,
                        onClick = {
                            viewModel.triggerGeminiInsight("What behavior alert should I be mindful of this weekend?")
                        }
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .background(Color(0xFFFFD700))
                                    .border(2.dp, Color.Black),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.ShoppingBag,
                                    contentDescription = "Shopping",
                                    tint = Color.Black
                                )
                            }
                            Spacer(modifier = Modifier.width(16.dp))
                            Column {
                                Text(
                                    text = "Avoid 2nd-hand shopping this weekend",
                                    style = NeoFonts.BodyLarge,
                                    color = Color.Black
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "BEHAVIORAL ALERT",
                                    style = NeoFonts.LabelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Black.copy(alpha = 0.8f)
                                )
                            }
                        }
                    }
                }
            }

            // 4. Forecast Peak Card
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF232526)) // Ink-heavy Dark Ground
                        .border(2.dp, Color.Black)
                        .padding(20.dp),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(end = 64.dp)
                    ) {
                        Text(
                            text = "Forecast Peak",
                            style = NeoFonts.HeadlineMedium,
                            color = Color(0xFFFFD700)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Your subscription renewals are hitting next Tuesday. Aim to have Rp 2.1M ready.",
                            style = NeoFonts.BodyMedium,
                            color = Color.White
                        )
                    }

                    Icon(
                        imageVector = Icons.Default.CalendarToday,
                        contentDescription = "Forecast Calendar",
                        tint = Color.White.copy(alpha = 0.15f),
                        modifier = Modifier
                            .size(96.dp)
                            .align(Alignment.BottomEnd)
                            .offset(x = 10.dp, y = 14.dp)
                    )
                }
            }
        }

        // Floating chat badge button in bottom-right (Matches Jago Neobrutal prompt)
        if (!showChatArea) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(bottom = 96.dp, end = 20.dp)
            ) {
                NeobrutalCard(
                    modifier = Modifier.widthIn(max = 260.dp),
                    backgroundColor = Color(0xFFFFD700),
                    shadowOffset = 6.dp,
                    shape = RoundedCornerShape(4.dp),
                    onClick = {
                        showChatArea = true
                        viewModel.triggerGeminiInsight("Generate behavioral feedback analysis")
                    }
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = "Ask Gemini Spark",
                            tint = Color.Black,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = "Ask Gemini anything about your money",
                            style = NeoFonts.LabelBold,
                            color = Color.Black,
                            fontSize = 11.sp,
                            lineHeight = 14.sp
                        )
                    }
                }
            }
        }
    }
}
