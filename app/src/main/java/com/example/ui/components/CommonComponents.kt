package com.example.ui.components

import androidx.compose.animation.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.*

@Composable
fun HeroBannerCarousel(
    onBannerClick: (ThemeItem) -> Unit,
    featuredTheme: ThemeItem
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable { onBannerClick(featuredTheme) }
            .testTag("hero_banner_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E2235)),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            featuredTheme.previewImageRes?.let { imageRes ->
                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = featuredTheme.title,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            } ?: Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.linearGradient(
                            listOf(Color(0xFF0F2027), Color(0xFF203A43), Color(0xFF2C5364))
                        )
                    )
            )

            // Dark gradient overlay for text contrast
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color.Black.copy(alpha = 0.85f)
                            )
                        )
                    )
            )

            // Top Free badge
            Surface(
                modifier = Modifier
                    .padding(12.dp)
                    .align(Alignment.TopStart),
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFF00E676)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Bolt,
                        contentDescription = "Free",
                        tint = Color.Black,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "100% FREE THEME",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }
            }

            // Bottom Info
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp)
            ) {
                Text(
                    text = featuredTheme.title,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(top = 4.dp)
                ) {
                    Text(
                        text = "⭐ ${featuredTheme.rating}  •  📥 ${featuredTheme.downloadsCount}  •  ${featuredTheme.brand.name}",
                        fontSize = 12.sp,
                        color = Color.LightGray
                    )
                }
            }
        }
    }
}

@Composable
fun BrandFilterRow(
    selectedBrand: ThemeBrand,
    onBrandSelected: (ThemeBrand) -> Unit
) {
    val brands = listOf(
        ThemeBrand.UNIVERSAL to "All Themes",
        ThemeBrand.OPPO to "Oppo ColorOS",
        ThemeBrand.VIVO to "Vivo OriginOS",
        ThemeBrand.REALME to "RealmeUI",
        ThemeBrand.CUSTOM to "Custom Created"
    )

    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.testTag("brand_filter_row")
    ) {
        items(brands) { (brand, label) ->
            val isSelected = selectedBrand == brand
            FilterChip(
                selected = isSelected,
                onClick = { onBrandSelected(brand) },
                label = {
                    Text(
                        text = label,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                    )
                },
                leadingIcon = {
                    val iconVector = when (brand) {
                        ThemeBrand.OPPO -> Icons.Default.Palette
                        ThemeBrand.VIVO -> Icons.Default.Smartphone
                        ThemeBrand.REALME -> Icons.Default.FlashOn
                        ThemeBrand.CUSTOM -> Icons.Default.Brush
                        ThemeBrand.UNIVERSAL -> Icons.Default.Apps
                    }
                    Icon(
                        imageVector = iconVector,
                        contentDescription = label,
                        modifier = Modifier.size(16.dp)
                    )
                },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                    selectedLabelColor = Color.Black,
                    selectedLeadingIconColor = Color.Black,
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                    labelColor = MaterialTheme.colorScheme.onSurface
                ),
                shape = RoundedCornerShape(16.dp)
            )
        }
    }
}

@Composable
fun CategoryFilterRow(
    selectedCategory: ThemeCategory,
    onCategorySelected: (ThemeCategory) -> Unit
) {
    val categories = listOf(
        ThemeCategory.ALL to "All Themes",
        ThemeCategory.GAMING to "🎮 Gaming Theme",
        ThemeCategory.HACKER to "💻 Hacker Theme",
        ThemeCategory.ANIME to "⚔️ Anime / Enemies",
        ThemeCategory.IPHONE to "📱 iPhone Theme",
        ThemeCategory.COLOR_OS to "Oppo ColorOS",
        ThemeCategory.ORIGIN_OS to "Vivo OriginOS",
        ThemeCategory.SUPERCAR to "🏎️ Supercars",
        ThemeCategory.CARTOON to "🎨 Cartoons",
        ThemeCategory.CYBERPUNK to "⚡ Cyberpunk"
    )

    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.testTag("category_filter_row")
    ) {
        items(categories) { (cat, name) ->
            val isSelected = selectedCategory == cat
            Surface(
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable { onCategorySelected(cat) },
                color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                shape = CircleShape
            ) {
                Text(
                    text = name,
                    fontSize = 12.sp,
                    fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Medium,
                    color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                )
            }
        }
    }
}

@Composable
fun ThemeGridItemCard(
    theme: ThemeItem,
    onClick: () -> Unit,
    onFavoriteToggle: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(240.dp)
            .clickable { onClick() }
            .testTag("theme_item_card_${theme.id}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Background Image or Dynamic Canvas Wallpaper Preview
            ThemeWallpaperView(
                theme = theme,
                screenIndex = 1,
                modifier = Modifier.fillMaxSize()
            )

            // Dark gradient overlay
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Black.copy(alpha = 0.3f),
                                Color.Transparent,
                                Color.Black.copy(alpha = 0.9f)
                            )
                        )
                    )
            )

            // Top Row: Brand Tag & Favorite
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Color.Black.copy(alpha = 0.6f)
                ) {
                    Text(
                        text = theme.brand.name,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(theme.primaryAccentColor),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }

                IconButton(
                    onClick = onFavoriteToggle,
                    modifier = Modifier
                        .size(32.dp)
                        .background(Color.Black.copy(alpha = 0.4f), CircleShape)
                ) {
                    Icon(
                        imageVector = if (theme.isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                        contentDescription = "Favorite",
                        tint = if (theme.isFavorite) Color.Red else Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            // Bottom Title, Designer & Stats
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(10.dp)
            ) {
                Text(
                    text = theme.title,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(vertical = 2.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Designer",
                        tint = Color(0xFF00E5FF),
                        modifier = Modifier.size(12.dp)
                    )
                    Spacer(modifier = Modifier.width(3.dp))
                    Text(
                        text = theme.author,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.White.copy(alpha = 0.85f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "⭐ ${theme.rating}  •  📥 ${theme.downloadsCount}",
                        fontSize = 10.sp,
                        color = Color.LightGray
                    )
                    Text(
                        text = "FREE",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF00E676)
                    )
                }
            }
        }
    }
}

@Composable
fun LiveMobileVisualizer(
    title: String,
    primaryColor: Long,
    secondaryColor: Long,
    bgStartColor: Long,
    bgEndColor: Long,
    iconShape: String,
    fontName: String,
    clockStyle: String,
    gridColumns: Int = 4,
    showDock: Boolean = true,
    dockStyle: String = "Glass Floating Pill",
    searchPosition: String = "Bottom Floating",
    modifier: Modifier = Modifier
) {
    // Smartphone Mockup Frame
    Card(
        modifier = modifier
            .width(220.dp)
            .height(420.dp)
            .border(3.dp, Color(0xFF3A3F58), RoundedCornerShape(32.dp))
            .shadow(12.dp, RoundedCornerShape(32.dp)),
        shape = RoundedCornerShape(32.dp),
        colors = CardDefaults.cardColors(containerColor = Color(bgStartColor))
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Wallpaper Gradient
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color(bgStartColor), Color(bgEndColor))
                        )
                    )
            )

            // Top Status Bar & Camera Notch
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
                            .width(50.dp)
                            .height(10.dp)
                            .background(Color.Black, RoundedCornerShape(8.dp))
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                        Icon(Icons.Default.Wifi, "Wifi", tint = Color.White, modifier = Modifier.size(10.dp))
                        Icon(Icons.Default.BatteryFull, "Battery", tint = Color.White, modifier = Modifier.size(10.dp))
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Clock Widget Preview
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Color.White.copy(alpha = 0.12f),
                            RoundedCornerShape(16.dp)
                        )
                        .border(1.dp, Color.White.copy(alpha = 0.2f), RoundedCornerShape(16.dp))
                        .padding(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "10:08",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(primaryColor)
                    )
                    Text(
                        text = "Thu, Jul 24 • $clockStyle",
                        fontSize = 9.sp,
                        color = Color.White.copy(alpha = 0.9f)
                    )
                }

                if (searchPosition == "Top") {
                    Spacer(modifier = Modifier.height(8.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(26.dp)
                            .background(Color.White.copy(alpha = 0.2f), CircleShape)
                            .padding(horizontal = 8.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Text(text = "🔍 Search Oppo / Vivo", fontSize = 9.sp, color = Color.White)
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Grid of Icons
                val iconShapeCorner = when (iconShape) {
                    "Circle" -> CircleShape
                    "Squircle" -> RoundedCornerShape(12.dp)
                    "Rounded Square" -> RoundedCornerShape(6.dp)
                    "Diamond" -> RoundedCornerShape(2.dp)
                    else -> RoundedCornerShape(10.dp)
                }

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    repeat(3) { rowIdx ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            repeat(gridColumns) { colIdx ->
                                val iconColors = listOf(
                                    Color(primaryColor),
                                    Color(secondaryColor),
                                    Color(0xFFFF9800),
                                    Color(0xFFE91E63),
                                    Color(0xFF9C27B0)
                                )
                                val c = iconColors[(rowIdx + colIdx) % iconColors.size]

                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Box(
                                        modifier = Modifier
                                            .size(28.dp)
                                            .background(c, iconShapeCorner)
                                            .border(1.dp, Color.White.copy(alpha = 0.4f), iconShapeCorner),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        val iconVector = when ((rowIdx + colIdx) % 5) {
                                            0 -> Icons.Default.Phone
                                            1 -> Icons.Default.Message
                                            2 -> Icons.Default.CameraAlt
                                            3 -> Icons.Default.MusicNote
                                            else -> Icons.Default.Settings
                                        }
                                        Icon(
                                            imageVector = iconVector,
                                            contentDescription = null,
                                            tint = Color.White,
                                            modifier = Modifier.size(14.dp)
                                        )
                                    }
                                    Text(
                                        text = fontName.take(5),
                                        fontSize = 7.sp,
                                        color = Color.White,
                                        maxLines = 1
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Bottom Search / Dock area
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(bottom = 10.dp, start = 8.dp, end = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (searchPosition == "Bottom Floating") {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(0.9f)
                            .height(24.dp)
                            .background(Color.Black.copy(alpha = 0.5f), CircleShape)
                            .border(1.dp, Color(primaryColor).copy(alpha = 0.6f), CircleShape)
                            .padding(horizontal = 8.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Text(text = "🔍 Google Search", fontSize = 9.sp, color = Color.White)
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                }

                if (showDock) {
                    val dockCorner = if (dockStyle.contains("Pill")) CircleShape else RoundedCornerShape(12.dp)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(0.92f)
                            .height(36.dp)
                            .background(Color.White.copy(alpha = 0.18f), dockCorner)
                            .border(1.dp, Color.White.copy(alpha = 0.3f), dockCorner)
                            .padding(horizontal = 8.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val dockIcons = listOf(Icons.Default.Phone, Icons.Default.Message, Icons.Default.Language, Icons.Default.Camera)
                        dockIcons.forEach { icon ->
                            Box(
                                modifier = Modifier
                                    .size(24.dp)
                                    .background(Color(primaryColor), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(icon, null, tint = Color.Black, modifier = Modifier.size(12.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}
