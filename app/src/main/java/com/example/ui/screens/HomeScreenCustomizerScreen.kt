package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.HomeScreenConfigEntity
import com.example.ui.ThemeStoreUiState
import com.example.ui.ThemeStoreViewModel
import com.example.ui.components.LiveMobileVisualizer

@Composable
fun HomeScreenCustomizerScreen(
    viewModel: ThemeStoreViewModel,
    uiState: ThemeStoreUiState,
    savedConfig: HomeScreenConfigEntity
) {
    var gridCols by remember(savedConfig) { mutableStateOf(savedConfig.gridColumns) }
    var gridRows by remember(savedConfig) { mutableStateOf(savedConfig.gridRows) }
    var dockStyle by remember(savedConfig) { mutableStateOf(savedConfig.dockStyle) }
    var searchPos by remember(savedConfig) { mutableStateOf(savedConfig.searchBarPosition) }
    var iconSizeDp by remember(savedConfig) { mutableStateOf(savedConfig.iconSizeDp) }
    var iconShape by remember(savedConfig) { mutableStateOf(savedConfig.iconShape) }
    var showAppLabels by remember(savedConfig) { mutableStateOf(savedConfig.showAppLabels) }
    var clockStyle by remember(savedConfig) { mutableStateOf(savedConfig.widgetClockStyle) }
    var blurEffect by remember(savedConfig) { mutableStateOf(savedConfig.blurEffect) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
            .testTag("home_screen_customizer_screen")
    ) {
        Text(
            text = "Home Screen Layout & Dock Customizer",
            fontSize = 20.sp,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = "Fine-tune Oppo ColorOS & Vivo OriginOS launcher grid, dock, and search bar settings.",
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Live Real-Time Mobile Visualizer Preview
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            contentAlignment = Alignment.Center
        ) {
            LiveMobileVisualizer(
                title = "Home Screen Layout Preview",
                primaryColor = uiState.activePrimaryColor,
                secondaryColor = uiState.activeSecondaryColor,
                bgStartColor = 0xFF0D1B2A,
                bgEndColor = 0xFF1B263B,
                iconShape = iconShape,
                fontName = uiState.activeFontName,
                clockStyle = clockStyle,
                gridColumns = gridCols,
                showDock = dockStyle != "Hidden",
                dockStyle = dockStyle,
                searchPosition = searchPos
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Customization Controls
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                // Grid Size Selector
                Text(text = "Desktop Grid Size", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(modifier = Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    val gridOptions = listOf(4 to 5, 4 to 6, 5 to 5, 5 to 6)
                    gridOptions.forEach { (cols, rows) ->
                        val isSel = gridCols == cols && gridRows == rows
                        FilterChip(
                            selected = isSel,
                            onClick = {
                                gridCols = cols
                                gridRows = rows
                            },
                            label = { Text("${cols}x${rows}") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = Color.Black
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Dock Style Selector
                Text(text = "Dock Style", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(modifier = Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    val docks = listOf("Glass Floating Pill", "Translucent Bar", "Hidden")
                    docks.forEach { d ->
                        val isSel = dockStyle == d
                        FilterChip(
                            selected = isSel,
                            onClick = { dockStyle = d },
                            label = { Text(d) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.secondary,
                                selectedLabelColor = Color.Black
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Search Bar Position
                Text(text = "Search Bar Position", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(modifier = Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    val positions = listOf("Top", "Bottom Floating", "Hidden")
                    positions.forEach { pos ->
                        val isSel = searchPos == pos
                        FilterChip(
                            selected = isSel,
                            onClick = { searchPos = pos },
                            label = { Text(pos) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = Color.Black
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Clock Widget Style
                Text(text = "Widget Clock Style", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(modifier = Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    val clocks = listOf("Origin Atomic Dual", "ColorOS Aqua Clock", "Cyber Digital Neon")
                    clocks.forEach { clk ->
                        val isSel = clockStyle == clk
                        FilterChip(
                            selected = isSel,
                            onClick = { clockStyle = clk },
                            label = { Text(clk) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.secondary,
                                selectedLabelColor = Color.Black
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Icon Size Slider
                Text(text = "Icon Size: $iconSizeDp dp", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Slider(
                    value = iconSizeDp.toFloat(),
                    onValueChange = { iconSizeDp = it.toInt() },
                    valueRange = 44f..68f,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Show App Labels Switch
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Show App Icon Labels", fontWeight = FontWeight.Medium, fontSize = 14.sp)
                    Switch(
                        checked = showAppLabels,
                        onCheckedChange = { showAppLabels = it }
                    )
                }

                // Blur Effect Switch
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Glassmorphic Blur Effect", fontWeight = FontWeight.Medium, fontSize = 14.sp)
                    Switch(
                        checked = blurEffect,
                        onCheckedChange = { blurEffect = it }
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Save Button
                Button(
                    onClick = {
                        viewModel.saveHomeScreenConfig(
                            columns = gridCols,
                            rows = gridRows,
                            dockStyle = dockStyle,
                            searchPos = searchPos,
                            iconSize = iconSizeDp,
                            iconShape = iconShape,
                            showLabels = showAppLabels,
                            clockStyle = clockStyle,
                            blur = blurEffect
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("save_layout_config_button"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                ) {
                    Icon(Icons.Default.Save, contentDescription = "Save Settings", tint = Color.Black)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "SAVE LAYOUT CONFIGURATION",
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))
    }
}
