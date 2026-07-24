package com.example.model

import androidx.annotation.DrawableRes

enum class ThemeBrand {
    OPPO, VIVO, REALME, UNIVERSAL, CUSTOM
}

enum class ThemeCategory {
    ALL, GAMING, HACKER, ANIME, IPHONE, COLOR_OS, ORIGIN_OS, CARTOON, SUPERCAR, CYBERPUNK
}

data class ThemeItem(
    val id: String,
    val title: String,
    val brand: ThemeBrand,
    val category: ThemeCategory,
    val author: String,
    val downloadsCount: String,
    val rating: Float,
    val sizeMb: Double,
    val isFree: Boolean = true,
    @DrawableRes val previewImageRes: Int? = null,
    val wallpaperGradientStart: Long = 0xFF1E1E2C,
    val wallpaperGradientEnd: Long = 0xFF2D1B4E,
    val primaryAccentColor: Long = 0xFF00E676,
    val secondaryAccentColor: Long = 0xFF00B0FF,
    val iconShape: String = "Squircle",
    val fontName: String = "Oppo Sans",
    val clockStyle: String = "Origin Atomic Clock",
    val description: String = "",
    val isDownloaded: Boolean = false,
    val isFavorite: Boolean = false,
    val isApplied: Boolean = false
)

data class IconPackItem(
    val id: String,
    val title: String,
    val brand: ThemeBrand,
    val count: Int,
    val style: String, // e.g. "Glassmorphic 3D", "Neumorphic", "Flat Vector"
    val downloads: String,
    val isDownloaded: Boolean = false,
    val isApplied: Boolean = false
)

data class FontItem(
    val id: String,
    val title: String,
    val designer: String,
    val previewText: String = "Theme Store Pro - Oppo & Vivo Style",
    val sampleText: String = "The quick brown fox jumps over the lazy dog 1234567890",
    val category: String = "Modern Sans",
    val downloads: String,
    val isDownloaded: Boolean = false,
    val isApplied: Boolean = false
)

data class HomeScreenConfig(
    val gridColumns: Int = 4,
    val gridRows: Int = 5,
    val dockStyle: String = "Glass Floating Pill", // Glass Floating Pill, Translucent Bar, Solid Minimal, Hidden
    val searchBarPosition: String = "Bottom Floating", // Top, Bottom Floating, Widget Row, Hidden
    val iconSizeDp: Int = 56,
    val iconShape: String = "Squircle", // Circle, Squircle, Rounded Square, Diamond, Teardrop
    val showAppLabels: Boolean = true,
    val widgetClockStyle: String = "Origin Atomic Dual", // Dual Clock, Cyber Neon, Minimal Analog, Big Digital
    val blurEffect: Boolean = true
)
