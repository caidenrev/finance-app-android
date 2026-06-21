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
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.Transaction
import com.example.ui.components.NeobrutalCard
import com.example.ui.theme.NeoFonts
import com.example.viewmodel.FinanceViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(viewModel: FinanceViewModel) {
    val filteredTransactions by viewModel.filteredTransactions.collectAsState()
    val totalSpent by viewModel.totalSpentState.collectAsState()
    val cashFlow by viewModel.cashFlowIncreaseState.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedMonth by viewModel.selectedMonth.collectAsState()

    var showAddDialog by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF9F9F9))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp)
        ) {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(top = 20.dp, bottom = 120.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                // Screen Title
                item {
                    Text(
                        text = "History",
                        style = NeoFonts.HeadlineLarge,
                        color = Color.Black,
                        fontSize = 32.sp
                    )
                }

                // Stats Cards Grid
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // Total Spent
                        Box(modifier = Modifier.weight(1f)) {
                            NeobrutalCard(
                                modifier = Modifier.fillMaxWidth(),
                                backgroundColor = Color(0xFFFFD700), // Primary Yellow
                                shadowOffset = 4.dp
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(
                                        text = "Total Spent",
                                        style = NeoFonts.LabelBold,
                                        modifier = Modifier.testTag("total_spent_label"),
                                        color = Color.Black.copy(alpha = 0.8f)
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = String.format("$%,.2f", totalSpent),
                                        style = NeoFonts.HeadlineMedium,
                                        color = Color.Black
                                    )
                                }
                            }
                        }

                        // Cash Flow
                        Box(modifier = Modifier.weight(1f)) {
                            NeobrutalCard(
                                modifier = Modifier.fillMaxWidth(),
                                backgroundColor = Color.White,
                                shadowOffset = 4.dp
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(
                                        text = "Cash Flow",
                                        style = NeoFonts.LabelBold,
                                        color = Color.Black.copy(alpha = 0.8f)
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = cashFlow,
                                        style = NeoFonts.HeadlineMedium,
                                        color = Color(0xFF16A34A)
                                    )
                                }
                            }
                        }
                    }
                }

                // Search Bar
                item {
                    NeobrutalCard(
                        modifier = Modifier.fillMaxWidth(),
                        backgroundColor = Color.White,
                        shadowOffset = 2.dp,
                        shape = RoundedCornerShape(4.dp)
                    ) {
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { viewModel.updateSearchQuery(it) },
                            placeholder = {
                                Text(
                                    "Search transactions...",
                                    style = NeoFonts.BodyLarge,
                                    color = Color.Gray.copy(alpha = 0.6f)
                                )
                            },
                            trailingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Search,
                                    contentDescription = "Search",
                                    tint = Color.Black
                                )
                            },
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color.Transparent,
                                unfocusedBorderColor = Color.Transparent,
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent
                            ),
                            textStyle = NeoFonts.BodyLarge,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("transaction_search_input")
                        )
                    }
                }

                // Dropdown month + filters row
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        NeobrutalCard(
                            modifier = Modifier.weight(1f),
                            backgroundColor = Color.White,
                            shadowOffset = 4.dp,
                            shape = RoundedCornerShape(4.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 12.dp, horizontal = 16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = selectedMonth,
                                    style = NeoFonts.LabelBold,
                                    color = Color.Black
                                )
                                Icon(
                                    imageVector = Icons.Default.ExpandMore,
                                    contentDescription = "Dropdown",
                                    tint = Color.Black
                                )
                            }
                        }

                        // Tune filter button
                        NeobrutalCard(
                            modifier = Modifier.size(48.dp),
                            backgroundColor = Color.White,
                            shadowOffset = 4.dp,
                            shape = RoundedCornerShape(4.dp),
                            onClick = {
                                // Clear filter query as toggle
                                viewModel.updateSearchQuery("")
                            }
                        ) {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Tune,
                                    contentDescription = "Tune Filter",
                                    tint = Color.Black
                                )
                            }
                        }
                    }
                }

                // Group-Date Clusters & Transactions
                val grouped = filteredTransactions.groupBy { it.groupDate }

                if (grouped.isEmpty()) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 40.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "No transactions match your search.",
                                style = NeoFonts.BodyLarge,
                                color = Color.Gray,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                } else {
                    grouped.forEach { (date, items) ->
                        item {
                            Spacer(modifier = Modifier.height(8.dp))
                            // Solid Date Label Tag
                            Box(
                                modifier = Modifier
                                    .background(Color.Black, RoundedCornerShape(2.dp))
                                    .border(1.dp, Color.Black)
                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = date.uppercase(),
                                    style = NeoFonts.LabelBold,
                                    color = Color.White,
                                    fontSize = 11.sp
                                )
                            }
                        }

                        items(items) { tx ->
                            val icon = getCategoryIcon(tx.category)
                            val iconBg = getCategoryColor(tx.category)

                            NeobrutalCard(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("transaction_item_${tx.id}"),
                                backgroundColor = Color.White,
                                shadowOffset = 4.dp,
                                shape = RoundedCornerShape(4.dp),
                                onClick = {
                                    // Custom visual feature: delete on press!
                                    viewModel.deleteTransaction(tx.id)
                                }
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(40.dp)
                                            .background(iconBg)
                                            .border(2.dp, Color.Black),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = icon,
                                            contentDescription = tx.category,
                                            tint = if (iconBg == Color.Black) Color.White else Color.Black,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }

                                    Spacer(modifier = Modifier.width(16.dp))

                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = tx.title,
                                            style = NeoFonts.BodyLarge,
                                            color = Color.Black
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = "${tx.category} • ${tx.timestamp}",
                                            style = NeoFonts.LabelSmall,
                                            color = Color.Gray
                                        )
                                    }

                                    Text(
                                        text = if (tx.amount < 0) {
                                            String.format("-$%,.2f", -tx.amount)
                                        } else {
                                            String.format("+$%,.2f", tx.amount)
                                        },
                                        style = NeoFonts.HeadlineMedium,
                                        color = if (tx.amount < 0) Color(0xFFBA1A1A) else Color(0xFF16A34A),
                                        modifier = Modifier.padding(end = 4.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Float Action Button for adding transaction
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(bottom = 96.dp, end = 24.dp)
        ) {
            NeobrutalCard(
                modifier = Modifier.size(60.dp),
                backgroundColor = Color(0xFFFFD700),
                shadowOffset = 6.dp,
                shape = RoundedCornerShape(4.dp),
                onClick = { showAddDialog = true }
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add Transaction",
                        tint = Color.Black,
                        modifier = Modifier.size(32.dp)
                    )
                }
            }
        }

        // Custom Neobrutal Dialog
        if (showAddDialog) {
            AddTransactionDialog(
                onDismiss = { showAddDialog = false },
                onAdd = { title, category, amount ->
                    viewModel.addNewTransaction(title, category, amount)
                    showAddDialog = false
                }
            )
        }
    }
}

@Composable
fun AddTransactionDialog(
    onDismiss: () -> Unit,
    onAdd: (String, String, Double) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var amountText by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("Food") }

    val categories = listOf("Food", "Shopping", "Transport", "Subscriptions", "Income")

    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {}, // Custom buttons in layout container
        dismissButton = {},
        containerColor = Color.White,
        modifier = Modifier
            .border(3.dp, Color.Black, RoundedCornerShape(8.dp))
            .padding(16.dp),
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "New Transaction",
                    style = NeoFonts.HeadlineMedium,
                    color = Color.Black,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )

                // Title Input
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Title", style = NeoFonts.LabelBold, color = Color.Black)
                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(2.dp, Color.Black)
                            .testTag("dialog_title_input"),
                        textStyle = NeoFonts.BodyLarge,
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color.Transparent,
                            unfocusedBorderColor = Color.Transparent
                        )
                    )
                }

                // Amount Input
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Amount ($)", style = NeoFonts.LabelBold, color = Color.Black)
                    OutlinedTextField(
                        value = amountText,
                        onValueChange = { amountText = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(2.dp, Color.Black)
                            .testTag("dialog_amount_input"),
                        textStyle = NeoFonts.BodyLarge,
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color.Transparent,
                            unfocusedBorderColor = Color.Transparent
                        )
                    )
                }

                // Category Selection Cards
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Category", style = NeoFonts.LabelBold, color = Color.Black)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        categories.take(3).forEach { cat ->
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .background(
                                        if (selectedCategory == cat) Color(0xFFFFD700) else Color.White,
                                        RoundedCornerShape(4.dp)
                                    )
                                    .border(2.dp, Color.Black, RoundedCornerShape(4.dp))
                                    .clickable { selectedCategory = cat }
                                    .padding(vertical = 8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = cat,
                                    style = NeoFonts.LabelBold,
                                    fontSize = 11.sp,
                                    color = Color.Black
                                )
                            }
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        categories.drop(3).forEach { cat ->
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .background(
                                        if (selectedCategory == cat) Color(0xFFFFD700) else Color.White,
                                        RoundedCornerShape(4.dp)
                                    )
                                    .border(2.dp, Color.Black, RoundedCornerShape(4.dp))
                                    .clickable { selectedCategory = cat }
                                    .padding(vertical = 8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = cat,
                                    style = NeoFonts.LabelBold,
                                    fontSize = 11.sp,
                                    color = Color.Black
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Custom Action Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Cancel
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .background(Color.White, RoundedCornerShape(4.dp))
                            .border(2.dp, Color.Black, RoundedCornerShape(4.dp))
                            .clickable { onDismiss() },
                        contentAlignment = Alignment.Center
                    ) {
                        Text("CANCEL", style = NeoFonts.LabelBold, color = Color.Black)
                    }

                    // Save
                    val amt = amountText.toDoubleOrNull() ?: 0.0
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .background(
                                if (title.isNotBlank() && amt > 0) Color(0xFFFFD700) else Color.LightGray,
                                RoundedCornerShape(4.dp)
                            )
                            .border(2.dp, Color.Black, RoundedCornerShape(4.dp))
                            .clickable(enabled = title.isNotBlank() && amt > 0) {
                                onAdd(title, selectedCategory, amt)
                            }
                            .testTag("dialog_save_button"),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("SAVE", style = NeoFonts.LabelBold, color = Color.Black)
                    }
                }
            }
        }
    )
}
