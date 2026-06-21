package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.components.NeobrutalCard
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.NeoFonts
import com.example.viewmodel.FinanceViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme(dynamicColor = false) {
                MainContainer()
            }
        }
    }
}

@Composable
fun MainContainer() {
    val viewModel: FinanceViewModel = viewModel()

    var activeTab by remember { mutableStateOf(0) }
    var ledgerTabState by remember { mutableStateOf(0) } // 0 for Ledger, 1 for Budgets segment selector

    var showNoticeDialog by remember { mutableStateOf(false) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            // Elegant Neobrutalist Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .background(Color(0xFFF9F9F9))
                    .border(
                        width = 4.dp,
                        color = Color.Black,
                        shape = RoundedCornerShape(0.dp)
                    )
                    .padding(horizontal = 20.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Avatar Block
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .background(Color(0xFFFFD700))
                            .border(2.dp, Color.Black),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Profile",
                            tint = Color.Black,
                            modifier = Modifier.size(24.dp)
                        )
                    }

                    Text(
                        text = "FINANCEFLOW",
                        style = NeoFonts.HeadlineLarge,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.Black
                    )
                }

                // Square Notification Bell
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .background(Color.White)
                        .border(2.dp, Color.Black)
                        .clickable { showNoticeDialog = true },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = "Notifications",
                        tint = Color.Black,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        },
        bottomBar = {
            // High-Contrast Neobrutalist Navigation Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .background(Color.White)
                    .border(
                        width = 4.dp,
                        color = Color.Black,
                        shape = RoundedCornerShape(0.dp)
                    )
                    .padding(vertical = 12.dp, horizontal = 12.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Tab 1: Dashboard
                NavItem(
                    label = "Dashboard",
                    icon = Icons.Default.Dashboard,
                    isActive = activeTab == 0,
                    onClick = { activeTab = 0 },
                    tag = "nav_dashboard"
                )

                // Tab 2: History (Holds Segment Toggle)
                NavItem(
                    label = "History",
                    icon = Icons.Default.History,
                    isActive = activeTab == 1,
                    onClick = { activeTab = 1 },
                    tag = "nav_history"
                )

                // Tab 3: AI Assistant
                NavItem(
                    label = "AI Assistant",
                    icon = Icons.Default.AutoAwesome,
                    isActive = activeTab == 2,
                    onClick = { activeTab = 2 },
                    tag = "nav_ai_assistant"
                )

                // Tab 4: Settings Screen
                NavItem(
                    label = "Settings",
                    icon = Icons.Default.Settings,
                    isActive = activeTab == 3,
                    onClick = { activeTab = 3 },
                    tag = "nav_settings"
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = innerPadding.calculateTopPadding())
        ) {
            when (activeTab) {
                0 -> DashboardScreen(
                    viewModel = viewModel,
                    onNavigateToTab = { index ->
                        if (index == 1) {
                            // Go to Budgets segment sub-state of History
                            activeTab = 1
                            ledgerTabState = 1 // show active budgets page immediately!
                        } else {
                            activeTab = index
                        }
                    }
                )

                1 -> {
                    // Show a gorgeous Segment Toggle inside Riwayat Transaksi tab
                    Column(modifier = Modifier.fillMaxSize()) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFFF9F9F9))
                                .padding(horizontal = 20.dp, vertical = 10.dp)
                                .border(2.dp, Color.Black)
                        ) {
                            // Segment 0: Ledger
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .background(if (ledgerTabState == 0) Color(0xFFFFD700) else Color.White)
                                    .clickable { ledgerTabState = 0 }
                                    .padding(vertical = 8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    "Transactions",
                                    style = NeoFonts.LabelBold,
                                    color = Color.Black
                                )
                            }
                            // Segment 1: Budgets
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .background(if (ledgerTabState == 1) Color(0xFFFFD700) else Color.White)
                                    .clickable { ledgerTabState = 1 }
                                    .padding(vertical = 8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    "Active Budgets",
                                    style = NeoFonts.LabelBold,
                                    color = Color.Black
                                )
                            }
                        }

                        if (ledgerTabState == 0) {
                            HistoryScreen(viewModel = viewModel)
                        } else {
                            BudgetScreen(viewModel = viewModel)
                        }
                    }
                }

                2 -> AiAssistantScreen(viewModel = viewModel)
                3 -> SettingsScreen(viewModel = viewModel)
            }
        }
    }

    // Modal Notifications Alert Notice
    if (showNoticeDialog) {
        AlertDialog(
            onDismissRequest = { showNoticeDialog = false },
            confirmButton = {},
            containerColor = Color.White,
            modifier = Modifier
                .border(3.dp, Color.Black, RoundedCornerShape(4.dp))
                .padding(16.dp),
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.ThumbUp,
                        contentDescription = "Alert Hand",
                        tint = Color.Black,
                        modifier = Modifier
                            .size(54.dp)
                            .background(Color(0xFFFFD700))
                            .border(2.dp, Color.Black)
                            .padding(8.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        "All Systems Green!",
                        style = NeoFonts.HeadlineMedium,
                        color = Color.Black,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "You have no critical notifications left. Your active budgets are healthy and you're pacing comfortably under limit!",
                        style = NeoFonts.BodyMedium,
                        color = Color.Gray,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(44.dp)
                            .background(Color(0xFFFFD700), RoundedCornerShape(4.dp))
                            .border(2.dp, Color.Black, RoundedCornerShape(4.dp))
                            .clickable { showNoticeDialog = false },
                        contentAlignment = Alignment.Center
                    ) {
                        Text("DISMISS", style = NeoFonts.LabelBold, color = Color.Black)
                    }
                }
            }
        )
    }
}

@Composable
fun RowScope.NavItem(
    label: String,
    icon: ImageVector,
    isActive: Boolean,
    onClick: () -> Unit,
    tag: String
) {
    if (isActive) {
        // High-Contrast Accentuated active block
        Box(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 4.dp)
        ) {
            NeobrutalCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag(tag),
                backgroundColor = Color(0xFFFFD700), // Primary Accent
                shadowOffset = 4.dp,
                shape = RoundedCornerShape(4.dp),
                borderWidth = 2.dp,
                onClick = onClick
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = label,
                        tint = Color.Black,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = label,
                        style = NeoFonts.LabelBold,
                        fontSize = 10.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        color = Color.Black
                    )
                }
            }
        }
    } else {
        // Flat inactive indicator which responds on hover and clicking
        Column(
            modifier = Modifier
                .weight(1f)
                .clickable { onClick() }
                .padding(vertical = 6.dp)
                .testTag(tag),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = Color.Gray,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = label,
                style = NeoFonts.LabelBold,
                fontSize = 10.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                color = Color.Gray
            )
        }
    }
}
