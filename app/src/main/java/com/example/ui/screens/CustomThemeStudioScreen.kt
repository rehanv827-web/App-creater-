package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.ThemeStoreUiState
import com.example.ui.ThemeStoreViewModel
import com.example.ui.components.LiveMobileVisualizer

data class GradientPreset(
    val start: Long,
    val end: Long,
    val name: String
)

@Composable
fun CustomThemeStudioScreen(
    viewModel: ThemeStoreViewModel,
    uiState: ThemeStoreUiState
) {
    val themeTitle by viewModel.builderTitle.collectAsState()
    val bgStart by viewModel.builderGradientStart.collectAsState()
    val bgEnd by viewModel.builderGradientEnd.collectAsState()
    val primaryColor by viewModel.builderPrimaryColor.collectAsState()
    val secondaryColor by viewModel.builderSecondaryColor.collectAsState()
    val iconShape by viewModel.builderIconShape.collectAsState()
    val fontName by viewModel.builderFontName.collectAsState()
    val clockStyle by viewModel.builderClockStyle.collectAsState()

    // Color presets for quick selection
    val primaryColorPresets = listOf(
        0xFF00E676 to "Emerald Green",
        0xFF00B0FF to "Aqua Cyber",
        0xFFFF007A to "Neon Pink",
        0xFFFFD700 to "Gold Luxury",
        0xFF9C27B0 to "Royal Purple",
        0xFFFF9800 to "Solar Orange"
    )

    val bgGradientPresets = listOf(
        GradientPreset(0xFF0F111A, 0xFF181C2B, "Ocean Dark"),
        GradientPreset(0xFF0F2027, 0xFF2C5364, "Deep Lagoon"),
        GradientPreset(0xFF1E1E2C, 0xFF2D1B4E, "Midnight Purple"),
        GradientPreset(0xFF1A0000, 0xFF4A0000, "Cyber Red"),
        GradientPreset(0xFF0D1B2A, 0xFF1B263B, "Origin Navy")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
            .testTag("custom_theme_studio_screen")
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.Brush,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(
                    text = "Custom Theme Creator (Khud Ka Theme)",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Design your own custom wallpaper gradient, icon shape, clock, and system colors.",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Live Preview Smartphone Visualizer
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            LiveMobileVisualizer(
                title = themeTitle.ifBlank { "Custom Theme" },
                primaryColor = primaryColor,
                secondaryColor = secondaryColor,
                bgStartColor = bgStart,
                bgEndColor = bgEnd,
                iconShape = iconShape,
                fontName = fontName,
                clockStyle = clockStyle
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Studio Builder Form Card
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
                // Theme Name Input
                OutlinedTextField(
                    value = themeTitle,
                    onValueChange = { viewModel.builderTitle.value = it },
                    label = { Text("Custom Theme Title") },
                    placeholder = { Text("e.g. My Cyber Emerald Theme") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("custom_theme_title_input"),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Wallpaper Gradient Preset Selection
                Text(text = "1. Background Wallpaper Canvas", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(6.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(bgGradientPresets) { preset ->
                        val isSel = bgStart == preset.start && bgEnd == preset.end
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .clickable {
                                    viewModel.builderGradientStart.value = preset.start
                                    viewModel.builderGradientEnd.value = preset.end
                                }
                                .border(
                                    2.dp,
                                    if (isSel) MaterialTheme.colorScheme.primary else Color.Transparent,
                                    RoundedCornerShape(12.dp)
                                ),
                            color = Color(preset.start)
                        ) {
                            Text(
                                text = preset.name,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Primary Accent Color Selection
                Text(text = "2. Primary System Accent Color", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(6.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(primaryColorPresets) { (cHex, name) ->
                        val isSel = primaryColor == cHex
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(Color(cHex))
                                .border(
                                    3.dp,
                                    if (isSel) Color.White else Color.Transparent,
                                    CircleShape
                                )
                                .clickable { viewModel.builderPrimaryColor.value = cHex },
                            contentAlignment = Alignment.Center
                        ) {
                            if (isSel) {
                                Icon(Icons.Default.Check, contentDescription = null, tint = Color.Black, modifier = Modifier.size(20.dp))
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Icon Shape Selection
                Text(text = "3. Icon Pack Mask Shape", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    val shapes = listOf("Squircle", "Circle", "Rounded Square", "Diamond")
                    shapes.forEach { shape ->
                        val isSel = iconShape == shape
                        FilterChip(
                            selected = isSel,
                            onClick = { viewModel.builderIconShape.value = shape },
                            label = { Text(shape) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = Color.Black
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Font Family
                Text(text = "4. Typography Font", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    val fontOptions = listOf("Oppo Sans Pro", "Vivo Harmony Sans", "Cyber Tech", "Clean Inter")
                    fontOptions.forEach { f ->
                        val isSel = fontName == f
                        FilterChip(
                            selected = isSel,
                            onClick = { viewModel.builderFontName.value = f },
                            label = { Text(f) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.secondary,
                                selectedLabelColor = Color.Black
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Clock Style
                Text(text = "5. Lock Screen & Widget Clock", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    val clocks = listOf("Origin Atomic Dual", "ColorOS Aqua Clock", "Cyber Digital Neon")
                    clocks.forEach { clk ->
                        val isSel = clockStyle == clk
                        FilterChip(
                            selected = isSel,
                            onClick = { viewModel.builderClockStyle.value = clk },
                            label = { Text(clk) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = Color.Black
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Save Custom Theme Button
                Button(
                    onClick = { viewModel.saveCustomCreatedTheme() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("save_custom_theme_button"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                ) {
                    Icon(Icons.Default.Palette, contentDescription = "Save Custom Theme", tint = Color.Black)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "SAVE & APPLY MY CUSTOM THEME",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.Black
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))
    }
}
