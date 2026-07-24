package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "available_themes")
data class ThemeEntity(
    @PrimaryKey val id: String,
    val title: String,
    val brand: String,
    val category: String,
    val author: String, // Designer name
    val downloadsCount: String,
    val rating: Float,
    val sizeMb: Double,
    val isFree: Boolean = true,
    val previewImageRes: Int? = null,
    val wallpaperGradientStart: Long = 0xFF1E1E2C,
    val wallpaperGradientEnd: Long = 0xFF2D1B4E,
    val primaryAccentColor: Long = 0xFF00E676,
    val secondaryAccentColor: Long = 0xFF00B0FF,
    val iconShape: String = "Squircle",
    val fontName: String = "Oppo Sans",
    val clockStyle: String = "Origin Atomic Clock",
    val description: String = ""
)

@Entity(tableName = "custom_themes")
data class CustomThemeEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val brandName: String = "Custom Studio",
    val primaryColorHex: String,
    val secondaryColorHex: String,
    val backgroundColorHex: String,
    val iconShape: String,
    val fontName: String,
    val clockStyle: String,
    val lockScreenStyle: String,
    val createdAt: Long = System.currentTimeMillis(),
    val isApplied: Boolean = false
)

@Entity(tableName = "downloaded_themes")
data class DownloadedThemeEntity(
    @PrimaryKey val themeId: String,
    val title: String,
    val brand: String,
    val downloadedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "favorites")
data class FavoriteItemEntity(
    @PrimaryKey val itemId: String,
    val itemType: String, // "THEME", "ICON_PACK", "FONT"
    val addedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "home_config")
data class HomeScreenConfigEntity(
    @PrimaryKey val id: Int = 1,
    val gridColumns: Int = 4,
    val gridRows: Int = 5,
    val dockStyle: String = "Glass Floating Pill",
    val searchBarPosition: String = "Bottom Floating",
    val iconSizeDp: Int = 56,
    val iconShape: String = "Squircle",
    val showAppLabels: Boolean = true,
    val widgetClockStyle: String = "Origin Atomic Dual",
    val blurEffect: Boolean = true
)
