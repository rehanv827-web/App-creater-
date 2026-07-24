package com.example.ui.components

import androidx.compose.animation.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.model.ThemeItem

@Composable
fun ThemeDetailDialog(
    theme: ThemeItem,
    downloadProgress: Float,
    isDownloading: Boolean,
    isApplying: Boolean,
    onClose: () -> Unit,
    onDownloadAndApply: () -> Unit,
    onFavoriteToggle: () -> Unit
) {
    var selectedPreviewTab by remember { mutableStateOf(0) } // 0: Lockscreen, 1: Homescreen, 2: Control Center

    Dialog(
        onDismissRequest = onClose,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .testTag("theme_detail_dialog"),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {
                // Top Header Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onClose,
                        modifier = Modifier
                            .background(MaterialTheme.colorScheme.surfaceVariant, CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Text(
                            text = "${theme.brand.name} OFFICIAL STORE PREVIEW",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }

                    IconButton(
                        onClick = onFavoriteToggle,
                        modifier = Modifier
                            .background(MaterialTheme.colorScheme.surfaceVariant, CircleShape)
                    ) {
                        Icon(
                            imageVector = if (theme.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Favorite",
                            tint = if (theme.isFavorite) Color.Red else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                // Theme Title Header
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = theme.title,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Designed by ${theme.author}  •  ${theme.sizeMb} MB  •  Oppo & Vivo Store",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Preview Screen Tabs Selector
                val tabs = listOf("🔒 Lock Screen", "📱 Home Screen", "🎛️ Control Center")
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    tabs.forEachIndexed { index, title ->
                        val isSelected = selectedPreviewTab == index
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .clickable { selectedPreviewTab = index },
                            shape = RoundedCornerShape(12.dp),
                            color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            Text(
                                text = title,
                                fontSize = 11.sp,
                                fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Medium,
                                color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(vertical = 8.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Interactive Oppo & Vivo Theme Store 3-Screen Mockup Gallery
                ThemeStoreScreenshotsGallery(
                    theme = theme,
                    selectedTab = selectedPreviewTab,
                    onTabSelected = { selectedPreviewTab = it }
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Main Info Body
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                ) {
                    // Rating & Stats Row
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                MaterialTheme.colorScheme.surfaceVariant,
                                RoundedCornerShape(16.dp)
                            )
                            .padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(text = "⭐ ${theme.rating}", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                            Text(text = "Rating", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Divider(
                            modifier = Modifier
                                .height(20.dp)
                                .width(1.dp)
                        )
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(text = "📥 ${theme.downloadsCount}", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                            Text(text = "Downloads", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Divider(
                            modifier = Modifier
                                .height(20.dp)
                                .width(1.dp)
                        )
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(text = "Android 10-16", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color(0xFF00E676))
                            Text(text = "Compatibility", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    Text(
                        text = "Theme Overview",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = theme.description,
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        lineHeight = 18.sp
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Included Customization Features",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    val features = listOf(
                        "Icon Pack Shape: ${theme.iconShape}" to Icons.Default.Apps,
                        "System Typography: ${theme.fontName}" to Icons.Default.TextFields,
                        "Lock Screen Clock: ${theme.clockStyle}" to Icons.Default.AccessTime,
                        "System Accent Color: Oppo & Vivo Dynamic Palette" to Icons.Default.ColorLens,
                        "Home Screen Grid: Fully Customizable 4x5, 5x6" to Icons.Default.GridView
                    )

                    features.forEach { (featureText, icon) ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .background(
                                        MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
                                        CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = icon,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = featureText,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Download Progress or 1-Click Apply Button
                    if (isDownloading) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "Downloading Theme Assets (${(downloadProgress * 100).toInt()}%)...",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            LinearProgressIndicator(
                                progress = downloadProgress,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(10.dp)
                                    .clip(CircleShape),
                                color = MaterialTheme.colorScheme.primary,
                                trackColor = MaterialTheme.colorScheme.surfaceVariant
                            )
                        }
                    } else if (isApplying) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(24.dp),
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = "Applying Theme to System...",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                    } else {
                        Button(
                            onClick = onDownloadAndApply,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp)
                                .testTag("download_apply_theme_button"),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (theme.isApplied) Color(0xFF00E676) else MaterialTheme.colorScheme.primary
                            )
                        ) {
                            Icon(
                                imageVector = if (theme.isApplied) Icons.Default.CheckCircle else Icons.Default.Download,
                                contentDescription = "Apply Theme",
                                tint = Color.White
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = if (theme.isApplied) "THEME CURRENTLY APPLIED" else "1-CLICK FREE DOWNLOAD & APPLY",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                }
            }
        }
    }
}

@Composable
fun ThemeStoreScreenshotsGallery(
    theme: ThemeItem,
    selectedTab: Int,
    onTabSelected: (Int) -> Unit
) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        items(3) { index ->
            PhoneScreenshotCard(
                theme = theme,
                screenIndex = index,
                isSelected = selectedTab == index,
                onClick = { onTabSelected(index) }
            )
        }
    }
}

@Composable
fun PhoneScreenshotCard(
    theme: ThemeItem,
    screenIndex: Int, // 0: Lockscreen, 1: Homescreen, 2: Control Center
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val primaryColor = Color(theme.primaryAccentColor)
    val secondaryColor = Color(theme.secondaryAccentColor)

    val titleLabel = when (screenIndex) {
        0 -> "🔒 LOCK SCREEN"
        1 -> "📱 HOME SCREEN"
        else -> "🎛️ CONTROL CENTER"
    }

    Card(
        modifier = Modifier
            .width(220.dp)
            .height(420.dp)
            .clickable { onClick() }
            .border(
                width = if (isSelected) 3.dp else 1.dp,
                color = if (isSelected) primaryColor else Color(0xFF3A3F58),
                shape = RoundedCornerShape(28.dp)
            )
            .shadow(if (isSelected) 10.dp else 4.dp, RoundedCornerShape(28.dp)),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color(theme.wallpaperGradientStart))
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Background Image or Dynamic Canvas Wallpaper
            ThemeWallpaperView(
                theme = theme,
                screenIndex = screenIndex,
                modifier = Modifier.fillMaxSize()
            )

            // Top Status Bar
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp, start = 12.dp, end = 12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "10:08", fontSize = 10.sp, color = Color.White, fontWeight = FontWeight.Bold)
                    Box(
                        modifier = Modifier
                            .width(44.dp)
                            .height(10.dp)
                            .background(Color.Black.copy(alpha = 0.8f), RoundedCornerShape(8.dp))
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                        Icon(Icons.Default.Wifi, "Wifi", tint = Color.White, modifier = Modifier.size(10.dp))
                        Icon(Icons.Default.BatteryFull, "Battery", tint = Color.White, modifier = Modifier.size(10.dp))
                    }
                }
            }

            // Screen Specific Content Overlay
            when (screenIndex) {
                0 -> {
                    // SCREEN 0: LOCK SCREEN PREVIEW
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(top = 40.dp, bottom = 16.dp, start = 12.dp, end = 12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        // Big Depth Clock
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "10:08",
                                fontSize = 48.sp,
                                fontWeight = FontWeight.Black,
                                color = primaryColor,
                                letterSpacing = (-2).sp
                            )
                            Text(
                                text = "Thu, Jul 24 • ${theme.clockStyle}",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }

                        // Notification Card Mockup
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = Color.Black.copy(alpha = 0.55f),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color.White.copy(alpha = 0.2f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(28.dp)
                                        .background(primaryColor, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(Icons.Default.Notifications, null, tint = Color.Black, modifier = Modifier.size(16.dp))
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Column {
                                    Text(text = theme.title, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.White)
                                    Text(text = "Oppo & Vivo Theme Applied", fontSize = 9.sp, color = Color.LightGray)
                                }
                            }
                        }

                        // Lockscreen Bottom Shortcuts (Flashlight & Camera)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .background(Color.Black.copy(alpha = 0.5f), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.FlashlightOn, null, tint = Color.White, modifier = Modifier.size(18.dp))
                            }

                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .background(Color.Black.copy(alpha = 0.5f), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.CameraAlt, null, tint = Color.White, modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }
                1 -> {
                    // SCREEN 1: HOME SCREEN PREVIEW
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(top = 36.dp, bottom = 12.dp, start = 10.dp, end = 10.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        // Clock Widget
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = Color.White.copy(alpha = 0.15f),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color.White.copy(alpha = 0.3f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(8.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(text = "10:08", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = primaryColor)
                                Text(text = theme.fontName, fontSize = 9.sp, color = Color.White)
                            }
                        }

                        // 3x4 Icon Grid
                        val iconShapeCorner = when (theme.iconShape) {
                            "Circle" -> CircleShape
                            "Squircle" -> RoundedCornerShape(10.dp)
                            "Rounded Square" -> RoundedCornerShape(6.dp)
                            else -> RoundedCornerShape(8.dp)
                        }

                        Column(
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            repeat(3) { row ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceEvenly
                                ) {
                                    repeat(4) { col ->
                                        val iconColors = listOf(primaryColor, secondaryColor, Color(0xFFFF9800), Color(0xFFE91E63))
                                        val c = iconColors[(row + col) % iconColors.size]
                                        Box(
                                            modifier = Modifier
                                                .size(30.dp)
                                                .background(c, iconShapeCorner)
                                                .border(1.dp, Color.White.copy(alpha = 0.4f), iconShapeCorner),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            val iconVec = when ((row * 4 + col) % 6) {
                                                0 -> Icons.Default.Phone
                                                1 -> Icons.Default.Message
                                                2 -> Icons.Default.Camera
                                                3 -> Icons.Default.MusicNote
                                                4 -> Icons.Default.Gamepad
                                                else -> Icons.Default.Settings
                                            }
                                            Icon(iconVec, null, tint = Color.White, modifier = Modifier.size(15.dp))
                                        }
                                    }
                                }
                            }
                        }

                        // Floating Dock Bar
                        Surface(
                            shape = CircleShape,
                            color = Color.Black.copy(alpha = 0.6f),
                            border = androidx.compose.foundation.BorderStroke(1.dp, primaryColor.copy(alpha = 0.5f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .padding(vertical = 6.dp, horizontal = 12.dp)
                                    .fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ) {
                                listOf(Icons.Default.Phone, Icons.Default.Message, Icons.Default.Language, Icons.Default.CameraAlt).forEach { ic ->
                                    Box(
                                        modifier = Modifier
                                            .size(24.dp)
                                            .background(primaryColor, CircleShape),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(ic, null, tint = Color.Black, modifier = Modifier.size(12.dp))
                                    }
                                }
                            }
                        }
                    }
                }
                else -> {
                    // SCREEN 2: CONTROL CENTER PREVIEW
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(top = 36.dp, bottom = 12.dp, start = 12.dp, end = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(text = "Quick Settings", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.White)

                        // 2x2 Big Toggles (Wifi, Bluetooth, Data, Flashlight)
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = primaryColor,
                                    modifier = Modifier.weight(1f).height(40.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(6.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(Icons.Default.Wifi, null, tint = Color.Black, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("Wi-Fi", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                                    }
                                }
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = secondaryColor,
                                    modifier = Modifier.weight(1f).height(40.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(6.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(Icons.Default.Bluetooth, null, tint = Color.White, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("Bluetooth", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.White)
                                    }
                                }
                            }
                        }

                        // Brightness & Volume Sliders
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(24.dp)
                                    .background(Color.White.copy(alpha = 0.2f), CircleShape)
                                    .padding(horizontal = 8.dp),
                                contentAlignment = Alignment.CenterStart
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.WbSunny, null, tint = Color.White, modifier = Modifier.size(12.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth(0.7f)
                                            .height(4.dp)
                                            .background(primaryColor, CircleShape)
                                    )
                                }
                            }

                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(24.dp)
                                    .background(Color.White.copy(alpha = 0.2f), CircleShape)
                                    .padding(horizontal = 8.dp),
                                contentAlignment = Alignment.CenterStart
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.VolumeUp, null, tint = Color.White, modifier = Modifier.size(12.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth(0.85f)
                                            .height(4.dp)
                                            .background(secondaryColor, CircleShape)
                                    )
                                }
                            }
                        }

                        // Media Player Card
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = Color.Black.copy(alpha = 0.6f),
                            border = androidx.compose.foundation.BorderStroke(1.dp, primaryColor.copy(alpha = 0.4f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(30.dp)
                                        .background(primaryColor, RoundedCornerShape(8.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(Icons.Default.MusicNote, null, tint = Color.Black, modifier = Modifier.size(16.dp))
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(text = theme.title, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.White, maxLines = 1)
                                    Text(text = "Now Playing • ${theme.brand.name}", fontSize = 8.sp, color = Color.LightGray)
                                }
                                Icon(Icons.Default.PlayArrow, null, tint = Color.White, modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }
            }

            // Bottom Label Badge
            Surface(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .height(26.dp),
                color = Color.Black.copy(alpha = 0.75f)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = titleLabel,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = if (isSelected) primaryColor else Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun ThemeWallpaperView(
    theme: ThemeItem,
    screenIndex: Int = 0,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier) {
        if (theme.previewImageRes != null) {
            Image(
                painter = painterResource(id = theme.previewImageRes),
                contentDescription = theme.title,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        } else {
            // Gradient Background
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                Color(theme.wallpaperGradientStart),
                                Color(theme.wallpaperGradientEnd)
                            )
                        )
                    )
            )
            // Dynamic theme canvas pattern matching character/category
            ThemeWallpaperCanvasPattern(
                theme = theme,
                modifier = Modifier.fillMaxSize()
            )
        }

        // Screen-specific Oppo & Vivo Theme Store overlay
        val overlayColors = when (screenIndex) {
            0 -> listOf(Color.Black.copy(alpha = 0.3f), Color.Transparent, Color.Black.copy(alpha = 0.5f))
            1 -> listOf(Color.Black.copy(alpha = 0.25f), Color.Black.copy(alpha = 0.15f), Color.Black.copy(alpha = 0.55f))
            else -> listOf(Color.Black.copy(alpha = 0.75f), Color.Black.copy(alpha = 0.85f), Color.Black.copy(alpha = 0.95f))
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(overlayColors))
        )
    }
}

@Composable
fun ThemeWallpaperCanvasPattern(
    theme: ThemeItem,
    modifier: Modifier = Modifier
) {
    val primary = Color(theme.primaryAccentColor)
    val secondary = Color(theme.secondaryAccentColor)

    androidx.compose.foundation.Canvas(modifier = modifier) {
        val width = size.width
        val height = size.height

        when (theme.category) {
            com.example.model.ThemeCategory.ANIME -> {
                // Energy circles & glowing slash aura lines
                drawCircle(
                    color = primary.copy(alpha = 0.35f),
                    radius = width * 0.45f,
                    center = androidx.compose.ui.geometry.Offset(width * 0.5f, height * 0.35f)
                )
                drawCircle(
                    color = secondary.copy(alpha = 0.25f),
                    radius = width * 0.3f,
                    center = androidx.compose.ui.geometry.Offset(width * 0.5f, height * 0.35f)
                )
                drawLine(
                    color = primary.copy(alpha = 0.6f),
                    start = androidx.compose.ui.geometry.Offset(width * 0.1f, height * 0.15f),
                    end = androidx.compose.ui.geometry.Offset(width * 0.9f, height * 0.55f),
                    strokeWidth = 6f
                )
                drawLine(
                    color = secondary.copy(alpha = 0.5f),
                    start = androidx.compose.ui.geometry.Offset(width * 0.85f, height * 0.2f),
                    end = androidx.compose.ui.geometry.Offset(width * 0.15f, height * 0.7f),
                    strokeWidth = 4f
                )
            }
            com.example.model.ThemeCategory.GAMING -> {
                // HUD crosshairs and gamer grid lines
                drawCircle(
                    color = primary.copy(alpha = 0.35f),
                    radius = width * 0.4f,
                    center = androidx.compose.ui.geometry.Offset(width * 0.5f, height * 0.4f)
                )
                for (i in 0..5) {
                    val yPos = height * (0.15f + i * 0.14f)
                    drawLine(
                        color = secondary.copy(alpha = 0.35f),
                        start = androidx.compose.ui.geometry.Offset(0f, yPos),
                        end = androidx.compose.ui.geometry.Offset(width, yPos - height * 0.1f),
                        strokeWidth = 3f
                    )
                }
            }
            com.example.model.ThemeCategory.HACKER -> {
                // Matrix terminal grid vertical lines
                for (col in 0..6) {
                    val xPos = width * (col / 6f)
                    drawLine(
                        color = primary.copy(alpha = 0.25f),
                        start = androidx.compose.ui.geometry.Offset(xPos, 0f),
                        end = androidx.compose.ui.geometry.Offset(xPos, height),
                        strokeWidth = 2f
                    )
                }
                drawCircle(
                    color = primary.copy(alpha = 0.45f),
                    radius = width * 0.25f,
                    center = androidx.compose.ui.geometry.Offset(width * 0.5f, height * 0.45f)
                )
            }
            com.example.model.ThemeCategory.IPHONE -> {
                // iOS 18 glass floating spheres
                drawCircle(
                    color = primary.copy(alpha = 0.4f),
                    radius = width * 0.42f,
                    center = androidx.compose.ui.geometry.Offset(width * 0.3f, height * 0.28f)
                )
                drawCircle(
                    color = secondary.copy(alpha = 0.35f),
                    radius = width * 0.38f,
                    center = androidx.compose.ui.geometry.Offset(width * 0.72f, height * 0.58f)
                )
            }
            com.example.model.ThemeCategory.SUPERCAR -> {
                // Racing stripes and speed accents
                drawLine(
                    color = primary.copy(alpha = 0.7f),
                    start = androidx.compose.ui.geometry.Offset(width * 0.4f, 0f),
                    end = androidx.compose.ui.geometry.Offset(width * 0.4f, height),
                    strokeWidth = 14f
                )
                drawLine(
                    color = secondary.copy(alpha = 0.7f),
                    start = androidx.compose.ui.geometry.Offset(width * 0.52f, 0f),
                    end = androidx.compose.ui.geometry.Offset(width * 0.52f, height),
                    strokeWidth = 8f
                )
            }
            else -> {
                // Ambient organic circles
                drawCircle(
                    color = primary.copy(alpha = 0.35f),
                    radius = width * 0.45f,
                    center = androidx.compose.ui.geometry.Offset(width * 0.3f, height * 0.3f)
                )
                drawCircle(
                    color = secondary.copy(alpha = 0.3f),
                    radius = width * 0.4f,
                    center = androidx.compose.ui.geometry.Offset(width * 0.7f, height * 0.65f)
                )
            }
        }
    }
}

