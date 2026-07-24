package com.example.data.repository

import com.example.R
import com.example.data.local.*
import com.example.model.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map

class ThemeRepository(private val themeDao: ThemeDao) {

    // Handcrafted featured themes with real image drawables
    private val baseCatalog = listOf(
        ThemeItem(
            id = "theme_gojo_kaisen",
            title = "Gojo Satoru Limitless Void",
            brand = ThemeBrand.UNIVERSAL,
            category = ThemeCategory.ANIME,
            author = "Jujutsu Kaisen Studio",
            downloadsCount = "8.9M",
            rating = 5.0f,
            sizeMb = 64.2,
            isFree = true,
            previewImageRes = R.drawable.img_anime_gojo_1784912271931,
            wallpaperGradientStart = 0xFF0B0E28,
            wallpaperGradientEnd = 0xFF1D2852,
            primaryAccentColor = 0xFF00E5FF,
            secondaryAccentColor = 0xFF7C4DFF,
            iconShape = "Squircle",
            fontName = "Cyber Tech",
            clockStyle = "Infinite Void Clock",
            description = "Epic Jujutsu Kaisen Gojo Satoru theme with domain expansion blue eye energy wallpaper, custom anime icons, and depth lockscreen clock."
        ),
        ThemeItem(
            id = "theme_naruto_kurama",
            title = "Naruto Kurama Nine-Tails",
            brand = ThemeBrand.UNIVERSAL,
            category = ThemeCategory.ANIME,
            author = "Konoha Shinobi",
            downloadsCount = "9.8M",
            rating = 5.0f,
            sizeMb = 54.0,
            isFree = true,
            previewImageRes = R.drawable.img_wallpaper_naruto_1784913356608,
            wallpaperGradientStart = 0xFF2A0800,
            wallpaperGradientEnd = 0xFF5A1800,
            primaryAccentColor = 0xFFFF9100,
            secondaryAccentColor = 0xFFFF3D00,
            iconShape = "Circle",
            fontName = "Vivo Harmony Sans",
            clockStyle = "Rasengan Energy Clock",
            description = "Golden Sage Mode Naruto with glowing Nine-Tails Kurama chakra wallpaper, Sharingan icon pack, and leaf village widgets."
        ),
        ThemeItem(
            id = "theme_sukuna_shrine",
            title = "Sukuna Malevolent Shrine",
            brand = ThemeBrand.UNIVERSAL,
            category = ThemeCategory.ANIME,
            author = "Jujutsu Kaisen Studio",
            downloadsCount = "8.9M",
            rating = 4.9f,
            sizeMb = 60.1,
            isFree = true,
            previewImageRes = R.drawable.img_wallpaper_sukuna_1784913372926,
            wallpaperGradientStart = 0xFF2A000A,
            wallpaperGradientEnd = 0xFF5C0016,
            primaryAccentColor = 0xFFFF0055,
            secondaryAccentColor = 0xFFD50000,
            iconShape = "Diamond",
            fontName = "Cyber Tech",
            clockStyle = "Cursed Energy Clock",
            description = "King of Curses Ryomen Sukuna theme with blood-red Malevolent Shrine domain expansion wallpaper, cursed tattoo icons, and red aura notifications."
        ),
        ThemeItem(
            id = "theme_free_fire_cobra",
            title = "Free Fire Cobra Royale 3D",
            brand = ThemeBrand.UNIVERSAL,
            category = ThemeCategory.GAMING,
            author = "Garena Gaming Lab",
            downloadsCount = "9.5M",
            rating = 4.9f,
            sizeMb = 58.0,
            isFree = true,
            previewImageRes = R.drawable.img_gaming_ff_1784912291182,
            wallpaperGradientStart = 0xFF2A0000,
            wallpaperGradientEnd = 0xFF5C0E0E,
            primaryAccentColor = 0xFFFF5722,
            secondaryAccentColor = 0xFFFFC107,
            iconShape = "Hexagon",
            fontName = "Game Burst",
            clockStyle = "Cobra Fire Clock",
            description = "Ultimate Free Fire battle royale gaming theme with fire flames wallpaper, neon golden gaming app icons, and custom victory sounds."
        ),
        ThemeItem(
            id = "theme_hacker_matrix",
            title = "Matrix Cyber Hacker Terminal",
            brand = ThemeBrand.UNIVERSAL,
            category = ThemeCategory.HACKER,
            author = "Anonymous Cyber",
            downloadsCount = "7.2M",
            rating = 4.9f,
            sizeMb = 45.6,
            isFree = true,
            previewImageRes = R.drawable.img_hacker_matrix_1784912308057,
            wallpaperGradientStart = 0xFF001100,
            wallpaperGradientEnd = 0xFF002B00,
            primaryAccentColor = 0xFF00FF66,
            secondaryAccentColor = 0xFF00E676,
            iconShape = "Terminal Square",
            fontName = "Cyber Tech",
            clockStyle = "Matrix Code Digital",
            description = "Falling green matrix code background with anonymous hacker mask wallpaper, Linux shell terminal icons, and cyber HUD widgets."
        ),
        ThemeItem(
            id = "theme_anonymous_glitch",
            title = "Anonymous Glitch Terminal",
            brand = ThemeBrand.UNIVERSAL,
            category = ThemeCategory.HACKER,
            author = "DarkWeb Cyber",
            downloadsCount = "6.8M",
            rating = 4.9f,
            sizeMb = 44.0,
            isFree = true,
            previewImageRes = R.drawable.img_wallpaper_cyberpunk_1784913388584,
            wallpaperGradientStart = 0xFF050510,
            wallpaperGradientEnd = 0xFF0F1A2A,
            primaryAccentColor = 0xFF00E5FF,
            secondaryAccentColor = 0xFF18FF6D,
            iconShape = "Terminal Square",
            fontName = "Cyber Tech",
            clockStyle = "Glitch Binary Clock",
            description = "Cyberpunk hacking interface with glitch animation background, cyan terminal icons, and encrypted stealth lockscreen."
        ),
        ThemeItem(
            id = "theme_porsche_gt3_depth",
            title = "Porsche GT3 RS Depth Clock",
            brand = ThemeBrand.UNIVERSAL,
            category = ThemeCategory.SUPERCAR,
            author = "Apex Supercars",
            downloadsCount = "6.4M",
            rating = 4.9f,
            sizeMb = 52.1,
            isFree = true,
            previewImageRes = R.drawable.img_car_depth_1784912324057,
            wallpaperGradientStart = 0xFF4A1A00,
            wallpaperGradientEnd = 0xFF883000,
            primaryAccentColor = 0xFFFF6D00,
            secondaryAccentColor = 0xFFFFD600,
            iconShape = "Rounded Square",
            fontName = "Clean Inter",
            clockStyle = "Supercar Big Font Clock",
            description = "Vibrant orange Porsche GT3 RS sports car with 3D depth clock overlapping wallpaper, minimalist automotive widgets, and high-speed engine sound effects."
        ),
        ThemeItem(
            id = "theme_ios_18_glass",
            title = "iOS 18 Dynamic Island Pro",
            brand = ThemeBrand.UNIVERSAL,
            category = ThemeCategory.IPHONE,
            author = "Cupertino Glass",
            downloadsCount = "12.1M",
            rating = 5.0f,
            sizeMb = 41.3,
            isFree = true,
            previewImageRes = R.drawable.img_hero_banner_1784911297760,
            wallpaperGradientStart = 0xFF1C1C24,
            wallpaperGradientEnd = 0xFF2D2D3A,
            primaryAccentColor = 0xFF007AFF,
            secondaryAccentColor = 0xFF5856D6,
            iconShape = "Squircle",
            fontName = "Clean Inter",
            clockStyle = "iOS Big Depth Clock",
            description = "Transform your Oppo & Vivo device into iPhone 18 Pro Max with frosted glass control center, dynamic island widgets, and iOS app icons."
        ),
        ThemeItem(
            id = "theme_coloros_14",
            title = "ColorOS 14 Aquamorphic",
            brand = ThemeBrand.OPPO,
            category = ThemeCategory.COLOR_OS,
            author = "Oppo Theme Team",
            downloadsCount = "8.1M",
            rating = 4.9f,
            sizeMb = 42.0,
            isFree = true,
            previewImageRes = R.drawable.img_coloros_theme_1784911325747,
            wallpaperGradientStart = 0xFF141E30,
            wallpaperGradientEnd = 0xFF243B55,
            primaryAccentColor = 0xFF00E5FF,
            secondaryAccentColor = 0xFF18FF6D,
            iconShape = "Rounded Square",
            fontName = "Oppo Sans Pro",
            clockStyle = "ColorOS Aqua Clock",
            description = "Natural fluid fluidic design from Oppo ColorOS 14. Responsive status bar, clean icons, and eye-soothing dark mode."
        ),
        ThemeItem(
            id = "theme_origin_ocean",
            title = "OriginOS 4 Ocean Atomic",
            brand = ThemeBrand.VIVO,
            category = ThemeCategory.ORIGIN_OS,
            author = "Vivo Design Lab",
            downloadsCount = "7.8M",
            rating = 4.9f,
            sizeMb = 48.5,
            isFree = true,
            previewImageRes = R.drawable.img_origin_theme_1784911312460,
            wallpaperGradientStart = 0xFF0D1B2A,
            wallpaperGradientEnd = 0xFF1B263B,
            primaryAccentColor = 0xFF00E676,
            secondaryAccentColor = 0xFF00B0FF,
            iconShape = "Squircle",
            fontName = "Vivo Harmony Sans",
            clockStyle = "Origin Atomic Dual",
            description = "Official Vivo OriginOS 4 experience featuring live Atomic widgets, smooth desktop grid, and responsive glassmorphism."
        )
    )

    // Generator function that expands catalog to 500+ items across all categories with UNIQUE colors and wallpapers!
    val catalogThemes: List<ThemeItem> by lazy {
        val fullList = mutableListOf<ThemeItem>()
        fullList.addAll(baseCatalog)

        // Palette definitions for anime
        val animeData = listOf(
            Triple("Demon Slayer Tanjiro Flame", 0xFF1C0A00L to 0xFF4A1800L, 0xFFFF5722L to 0xFFFFC107L),
            Triple("Attack on Titan Eren Jaeger", 0xFF0A180AL to 0xFF1E3A1EL, 0xFF76FF03L to 0xFF4CAF50L),
            Triple("Dragon Ball Ultra Instinct Goku", 0xFF001220L to 0xFF002F52L, 0xFF00E5FFL to 0xFF7C4DFFL),
            Triple("Solo Leveling Shadow Monarch", 0xFF0C001CL to 0xFF240046L, 0xFFB388FFL to 0xFF7C4DFFL),
            Triple("One Piece Gear 5 Luffy", 0xFF22222AL to 0xFF3D3D4EL, 0xFFFFFFFFL to 0xFFFFD700L),
            Triple("Bleach Bankai Ichigo", 0xFF1A0000L to 0xFF3D0000L, 0xFFFF1744L to 0xFFD50000L),
            Triple("Death Note Ryuk Cyber", 0xFF08080AL to 0xFF1A1A22L, 0xFFE0E0E0L to 0xFF9E9E9EL),
            Triple("Tokyo Ghoul Kaneki Mask", 0xFF1C0008L to 0xFF400014L, 0xFFFF0055L to 0xFF212121L),
            Triple("Chainsaw Man Pochita Neon", 0xFF260D00L to 0xFF541D00L, 0xFFFF6D00L to 0xFFFFD600L),
            Triple("Jujutsu Kaisen Megumi Fushiguro", 0xFF000F1FL to 0xFF002244L, 0xFF00B0FFL to 0xFF3D5AFEL)
        )

        // Palette definitions for gaming
        val gamingData = listOf(
            Triple("Cyberpunk 2077 Night City", 0xFF1F1B00L to 0xFF423B00L, 0xFFFFEA00L to 0xFF00E5FFL),
            Triple("Call of Duty Warzone Ghost", 0xFF0F140FL to 0xFF222E22L, 0xFFB2FF59L to 0xFFC0CA33L),
            Triple("Valorant Jett Wind", 0xFF001A24L to 0xFF00384DL, 0xFF18FF6DL to 0xFF00E5FFL),
            Triple("Minecraft Diamond Block 3D", 0xFF001C1EL to 0xFF003F44L, 0xFF00E5FFL to 0xFF00B0FFL),
            Triple("Grand Theft Auto VI Vice City", 0xFF2D001EL to 0xFF5C003DL, 0xFFFF4081L to 0xFFFF9100L),
            Triple("Genshin Impact Raiden Shogun", 0xFF12002BL to 0xFF2B0066L, 0xFFE040FBL to 0xFF7C4DFFL),
            Triple("Apex Legends Wraith Void", 0xFF001529L to 0xFF002E59L, 0xFF00B0FFL to 0xFF651FFFL),
            Triple("God of War Ragnarok Kratos", 0xFF290000L to 0xFF590000L, 0xFFFF1744L to 0xFFFF9100L),
            Triple("Elden Ring Tarnished Gold", 0xFF241C00L to 0xFF524000L, 0xFFFFD700L to 0xFFFFAB00L),
            Triple("Fortnite Victory Royale", 0xFF001830L to 0xFF003666L, 0xFF00E5FFL to 0xFFFF4081L)
        )

        // Palette definitions for hacker
        val hackerData = listOf(
            Triple("Linux Kali Cyber Security", 0xFF001205L to 0xFF002B0CL, 0xFF00FF66L to 0xFF00E676L),
            Triple("Dark Web Encrypted Shell", 0xFF050505L to 0xFF141414L, 0xFF18FF6DL to 0xFF00E5FFL),
            Triple("Binary Code Cyberpunk 2088", 0xFF001A0FL to 0xFF003820L, 0xFF00FF66L to 0xFF64DD17L),
            Triple("Neumorphic Hacker Terminal", 0xFF0F1318L to 0xFF1F2833L, 0xFF66FCF1L to 0xFF45A29EL),
            Triple("Glitch Malware Matrix Pro", 0xFF1C0005L to 0xFF38000AL, 0xFFFF0055L to 0xFF00FF66L),
            Triple("Cyber Samurai Anonymity", 0xFF10002BL to 0xFF240046L, 0xFFE040FBL to 0xFF00E5FFL),
            Triple("Quantum Encryption Mesh", 0xFF001229L to 0xFF002A5CL, 0xFF00E5FFL to 0xFF2979FFL),
            Triple("Ghost Shell Hacker Zero", 0xFF080D1AL to 0xFF132038L, 0xFF18FF6DL to 0xFF00E5FFL),
            Triple("Deep Web Stealth Shield", 0xFF0A001AL to 0xFF1D0047L, 0xFFD500F9L to 0xFF651FFFL),
            Triple("Root Access Command Line", 0xFF001208L to 0xFF002611L, 0xFF76FF03L to 0xFF00FF66L)
        )

        // Palette definitions for iphone
        val iphoneData = listOf(
            Triple("iOS 18 Pro Gold Depth", 0xFF241C10L to 0xFF42331CL, 0xFFFFD700L to 0xFFFFAB00L),
            Triple("iPhone Dynamic Island Titanium", 0xFF181C24L to 0xFF2C3240L, 0xFF007AFFL to 0xFF5856D6L),
            Triple("iOS Lockscreen Big Font Clock", 0xFF2B0017L to 0xFF52002DL, 0xFFFF2D55L to 0xFFFF9500L),
            Triple("Apple Frosted Glass Minimal", 0xFF121218L to 0xFF22222EL, 0xFFE5E5EAL to 0xFF0A84FFL),
            Triple("iOS Sonoma Desktop Widget", 0xFF001F3FL to 0xFF003870L, 0xFF30D158L to 0xFF64D2FFL),
            Triple("iPhone 16 Pro Desert Titanium", 0xFF211A13L to 0xFF3D3124L, 0xFFFF9F0AL to 0xFFFFD60AL),
            Triple("iOS Neon Glass Dark", 0xFF1C0028L to 0xFF380052L, 0xFFBF5AF2L to 0xFF5E5CE6L),
            Triple("Apple Cyber Minimal White", 0xFF1F2421L to 0xFF323B37L, 0xFF30D158L to 0xFF64D2FFL),
            Triple("iOS Custom Widget Studio", 0xFF0A1828L to 0xFF162D4AL, 0xFF0A84FFL to 0xFF5E5CE6L),
            Triple("iPhone Liquid Retina HD", 0xFF00222AL to 0xFF004454L, 0xFF64D2FFL to 0xFF30D158L)
        )

        // Palette definitions for car
        val carData = listOf(
            Triple("Lamborghini Aventador SVJ Neon", 0xFF101C00L to 0xFF264200L, 0xFFAEEA00L to 0xFF76FF03L),
            Triple("Ferrari SF90 Stradale Red", 0xFF2A0000L to 0xFF5C0000L, 0xFFFF1744L to 0xFFFF5252L),
            Triple("Nissan GT-R Nismo Cyber", 0xFF001224L to 0xFF002B52L, 0xFF00B0FFL to 0xFF2979FFL),
            Triple("BMW M4 Competition Frozen", 0xFF00101CL to 0xFF002238L, 0xFF00E5FFL to 0xFF3D5AFEL),
            Triple("Bugatti Chiron Super Sport", 0xFF0A001AL to 0xFF1A0042L, 0xFF7C4DFFL to 0xFF651FFFL),
            Triple("McLaren 720S Velocity", 0xFF2B0A00L to 0xFF5E1700L, 0xFFFF6D00L to 0xFFFFAB00L),
            Triple("Porsche 911 GT3 Orange", 0xFF2A1000L to 0xFF5A2200L, 0xFFFF9100L to 0xFFFFD600L),
            Triple("Audi R8 V10 Performance", 0xFF121820L to 0xFF222D3CL, 0xFF00E5FFL to 0xFF00E676L),
            Triple("Dodge Demon SRT Muscle", 0xFF29000AL to 0xFF540015L, 0xFFFF0055L to 0xFFFF3D00L),
            Triple("Tesla Cybertruck Stainless", 0xFF1A1D20L to 0xFF2C3238L, 0xFFE0E0E0L to 0xFF00E5FFL)
        )

        val animeDrawables = listOf(
            R.drawable.img_anime_gojo_1784912271931,
            R.drawable.img_wallpaper_naruto_1784913356608,
            R.drawable.img_wallpaper_sukuna_1784913372926,
            null
        )

        val gamingDrawables = listOf(
            R.drawable.img_gaming_ff_1784912291182,
            R.drawable.img_wallpaper_cyberpunk_1784913388584,
            null
        )

        val hackerDrawables = listOf(
            R.drawable.img_hacker_matrix_1784912308057,
            R.drawable.img_wallpaper_cyberpunk_1784913388584,
            null
        )

        val iphoneDrawables = listOf(
            R.drawable.img_hero_banner_1784911297760,
            null
        )

        val carDrawables = listOf(
            R.drawable.img_car_depth_1784912324057,
            null
        )

        val iconShapes = listOf("Squircle", "Circle", "Rounded Square", "Hexagon", "Diamond")
        val fonts = listOf("Oppo Sans Pro", "Vivo Harmony Sans", "Cyber Tech", "Clean Inter", "Game Burst")
        val clockStyles = listOf("Big Font Depth", "Atomic Dual Clock", "Cyber Neon HUD", "Minimal Analog", "Glitch Code Clock")

        var idCounter = 100
        for (i in 0 until 100) {
            // Anime Item
            val (aTitle, aGrad, aAcc) = animeData[i % animeData.size]
            fullList.add(
                ThemeItem(
                    id = "gen_anime_$idCounter",
                    title = "$aTitle Vol.${(i / animeData.size) + 1}",
                    brand = if (i % 2 == 0) ThemeBrand.OPPO else ThemeBrand.VIVO,
                    category = ThemeCategory.ANIME,
                    author = "Anime Studio Pro",
                    downloadsCount = "${(i * 12 + 10)}K",
                    rating = 4.8f,
                    sizeMb = 45.0 + (i % 15),
                    isFree = true,
                    previewImageRes = animeDrawables[i % animeDrawables.size],
                    wallpaperGradientStart = aGrad.first,
                    wallpaperGradientEnd = aGrad.second,
                    primaryAccentColor = aAcc.first,
                    secondaryAccentColor = aAcc.second,
                    iconShape = iconShapes[i % iconShapes.size],
                    fontName = fonts[i % fonts.size],
                    clockStyle = clockStyles[i % clockStyles.size],
                    description = "Ultra HD $aTitle theme with unique anime lockscreen wallpaper, custom anime app icons, and Oppo/Vivo dynamic colors."
                )
            )
            idCounter++

            // Gaming Item
            val (gTitle, gGrad, gAcc) = gamingData[i % gamingData.size]
            fullList.add(
                ThemeItem(
                    id = "gen_gaming_$idCounter",
                    title = "$gTitle Vol.${(i / gamingData.size) + 1}",
                    brand = ThemeBrand.UNIVERSAL,
                    category = ThemeCategory.GAMING,
                    author = "Gaming Vault",
                    downloadsCount = "${(i * 15 + 20)}K",
                    rating = 4.9f,
                    sizeMb = 50.0 + (i % 20),
                    isFree = true,
                    previewImageRes = gamingDrawables[i % gamingDrawables.size],
                    wallpaperGradientStart = gGrad.first,
                    wallpaperGradientEnd = gGrad.second,
                    primaryAccentColor = gAcc.first,
                    secondaryAccentColor = gAcc.second,
                    iconShape = iconShapes[(i + 1) % iconShapes.size],
                    fontName = fonts[(i + 1) % fonts.size],
                    clockStyle = clockStyles[(i + 1) % clockStyles.size],
                    description = "High FPS gaming theme $gTitle with custom HUD control icons and intense gaming background."
                )
            )
            idCounter++

            // Hacker Item
            val (hTitle, hGrad, hAcc) = hackerData[i % hackerData.size]
            fullList.add(
                ThemeItem(
                    id = "gen_hacker_$idCounter",
                    title = "$hTitle Vol.${(i / hackerData.size) + 1}",
                    brand = ThemeBrand.UNIVERSAL,
                    category = ThemeCategory.HACKER,
                    author = "Cyber Security Lab",
                    downloadsCount = "${(i * 11 + 5)}K",
                    rating = 4.8f,
                    sizeMb = 38.0 + (i % 10),
                    isFree = true,
                    previewImageRes = hackerDrawables[i % hackerDrawables.size],
                    wallpaperGradientStart = hGrad.first,
                    wallpaperGradientEnd = hGrad.second,
                    primaryAccentColor = hAcc.first,
                    secondaryAccentColor = hAcc.second,
                    iconShape = "Terminal Square",
                    fontName = "Cyber Tech",
                    clockStyle = "Glitch Code Clock",
                    description = "Secure encrypted $hTitle interface with neon matrix code style and hacker HUD elements."
                )
            )
            idCounter++

            // iPhone Item
            val (ipTitle, ipGrad, ipAcc) = iphoneData[i % iphoneData.size]
            fullList.add(
                ThemeItem(
                    id = "gen_iphone_$idCounter",
                    title = "$ipTitle Vol.${(i / iphoneData.size) + 1}",
                    brand = ThemeBrand.UNIVERSAL,
                    category = ThemeCategory.IPHONE,
                    author = "AppleStyle Lab",
                    downloadsCount = "${(i * 18 + 30)}K",
                    rating = 4.9f,
                    sizeMb = 40.0 + (i % 12),
                    isFree = true,
                    previewImageRes = iphoneDrawables[i % iphoneDrawables.size],
                    wallpaperGradientStart = ipGrad.first,
                    wallpaperGradientEnd = ipGrad.second,
                    primaryAccentColor = ipAcc.first,
                    secondaryAccentColor = ipAcc.second,
                    iconShape = "Squircle",
                    fontName = "Clean Inter",
                    clockStyle = "iOS Big Depth Clock",
                    description = "iOS 18 experience $ipTitle with frosted glass widgets, dynamic island, and Apple icons."
                )
            )
            idCounter++

            // Car Item
            val (cTitle, cGrad, cAcc) = carData[i % carData.size]
            fullList.add(
                ThemeItem(
                    id = "gen_car_$idCounter",
                    title = "$cTitle Vol.${(i / carData.size) + 1}",
                    brand = ThemeBrand.OPPO,
                    category = ThemeCategory.SUPERCAR,
                    author = "Apex Motors",
                    downloadsCount = "${(i * 9 + 8)}K",
                    rating = 4.8f,
                    sizeMb = 48.0 + (i % 14),
                    isFree = true,
                    previewImageRes = carDrawables[i % carDrawables.size],
                    wallpaperGradientStart = cGrad.first,
                    wallpaperGradientEnd = cGrad.second,
                    primaryAccentColor = cAcc.first,
                    secondaryAccentColor = cAcc.second,
                    iconShape = "Rounded Square",
                    fontName = "Clean Inter",
                    clockStyle = "Supercar Big Font Clock",
                    description = "High octane supercar wallpaper $cTitle with depth clock style and sports car widgets."
                )
            )
            idCounter++
        }
        fullList
    }

    val catalogIconPacks = listOf(
        IconPackItem("icon_origin_atomic", "Origin Atomic Icons", ThemeBrand.VIVO, 1200, "Glassmorphic Squircle", "1.5M"),
        IconPackItem("icon_coloros_aqua", "ColorOS Aquamorphic Pack", ThemeBrand.OPPO, 1500, "Fluid Soft Vector", "1.2M"),
        IconPackItem("icon_neon_pulse", "Neon Cyber Glow 3D", ThemeBrand.UNIVERSAL, 980, "3D Glowing Neon", "2.1M"),
        IconPackItem("icon_ios_glass", "iOS Frosted Glass Pack", ThemeBrand.UNIVERSAL, 1800, "Translucent iOS Style", "3.4M"),
        IconPackItem("icon_minimal_line", "Minimal Line Outline", ThemeBrand.UNIVERSAL, 1100, "White Vector Line", "950K"),
        IconPackItem("icon_material_you", "Material You Dynamic Tint", ThemeBrand.UNIVERSAL, 2000, "Adaptive System Color", "2.8M")
    )

    val catalogFonts = listOf(
        FontItem("font_oppo_sans", "Oppo Sans Pro", "Oppo Typography Team", "Themes & Fonts Free", "The quick brown fox jumps over the lazy dog", "Modern Sans", "2.4M"),
        FontItem("font_vivo_harmony", "Vivo Harmony Sans", "Vivo Design Lab", "OriginOS Dynamic Layout", "Pack my box with five dozen liquor jugs 123456789", "Geometric Sans", "1.9M"),
        FontItem("font_aesthetic_script", "Aesthetic Calligraphy", "Studio Script", "Stylish Handwriting Style", "Beautiful curves and elegant flow for lockscreen", "Decorative Script", "1.1M"),
        FontItem("font_cyber_tech", "Cyber Tech Display", "Neon Font Studio", "FUTURISTIC MATRIX 2026", "HIGH TECH SYSTEM FONT FOR CYBERPUNK THEMES", "Tech Display", "850K"),
        FontItem("font_clean_inter", "Clean Inter Display", "Rasmus Andersson", "Minimalist Clean Precision", "Versatile legibility across all screen sizes", "Clean Modern", "3.1M")
    )

    suspend fun seedDatabaseIfEmpty() {
        if (themeDao.getAvailableThemesCount() == 0) {
            val entities = catalogThemes.map { it.toEntity() }
            themeDao.insertAvailableThemes(entities)
        }
    }

    // Flow of all themes combining available Room DB themes + downloaded/favorite status
    fun getThemesFlow(): Flow<List<ThemeItem>> {
        val availableThemesFlow = themeDao.getAllAvailableThemes()
        val downloadedFlow = themeDao.getAllDownloadedThemes()
        val favoritesFlow = themeDao.getAllFavorites()

        return combine(availableThemesFlow, downloadedFlow, favoritesFlow) { availableEntities, downloadedList, favList ->
            val downloadedIds = downloadedList.map { it.themeId }.toSet()
            val favIds = favList.map { it.itemId }.toSet()

            val sourceList = if (availableEntities.isEmpty()) {
                catalogThemes
            } else {
                availableEntities.map { entity ->
                    entity.toDomainModel(
                        isDownloaded = downloadedIds.contains(entity.id),
                        isFavorite = favIds.contains(entity.id)
                    )
                }
            }

            sourceList.map { theme ->
                theme.copy(
                    isDownloaded = downloadedIds.contains(theme.id),
                    isFavorite = favIds.contains(theme.id)
                )
            }
        }
    }

    fun getCustomThemesFlow(): Flow<List<CustomThemeEntity>> {
        return themeDao.getAllCustomThemes()
    }

    fun getFavoritesFlow(): Flow<List<FavoriteItemEntity>> {
        return themeDao.getAllFavorites()
    }

    suspend fun markThemeDownloaded(themeId: String, title: String, brand: String) {
        themeDao.insertDownloadedTheme(DownloadedThemeEntity(themeId, title, brand))
    }

    suspend fun toggleFavorite(itemId: String, type: String, currentIsFav: Boolean) {
        if (currentIsFav) {
            themeDao.removeFavorite(itemId)
        } else {
            themeDao.addFavorite(FavoriteItemEntity(itemId, type))
        }
    }

    suspend fun saveCustomTheme(theme: CustomThemeEntity): Long {
        return themeDao.insertCustomTheme(theme)
    }

    suspend fun deleteCustomTheme(id: Long) {
        themeDao.deleteCustomTheme(id)
    }

    suspend fun setAppliedCustomTheme(id: Long) {
        themeDao.setAppliedCustomTheme(id)
    }

    fun getHomeScreenConfig(): Flow<HomeScreenConfigEntity?> {
        return themeDao.getHomeScreenConfig()
    }

    suspend fun saveHomeScreenConfig(config: HomeScreenConfigEntity) {
        themeDao.saveHomeScreenConfig(config)
    }
}

fun ThemeItem.toEntity(): ThemeEntity {
    return ThemeEntity(
        id = id,
        title = title,
        brand = brand.name,
        category = category.name,
        author = author,
        downloadsCount = downloadsCount,
        rating = rating,
        sizeMb = sizeMb,
        isFree = isFree,
        previewImageRes = previewImageRes,
        wallpaperGradientStart = wallpaperGradientStart,
        wallpaperGradientEnd = wallpaperGradientEnd,
        primaryAccentColor = primaryAccentColor,
        secondaryAccentColor = secondaryAccentColor,
        iconShape = iconShape,
        fontName = fontName,
        clockStyle = clockStyle,
        description = description
    )
}

fun ThemeEntity.toDomainModel(isDownloaded: Boolean = false, isFavorite: Boolean = false): ThemeItem {
    return ThemeItem(
        id = id,
        title = title,
        brand = try { ThemeBrand.valueOf(brand) } catch (e: Exception) { ThemeBrand.UNIVERSAL },
        category = try { ThemeCategory.valueOf(category) } catch (e: Exception) { ThemeCategory.ALL },
        author = author,
        downloadsCount = downloadsCount,
        rating = rating,
        sizeMb = sizeMb,
        isFree = isFree,
        previewImageRes = previewImageRes,
        wallpaperGradientStart = wallpaperGradientStart,
        wallpaperGradientEnd = wallpaperGradientEnd,
        primaryAccentColor = primaryAccentColor,
        secondaryAccentColor = secondaryAccentColor,
        iconShape = iconShape,
        fontName = fontName,
        clockStyle = clockStyle,
        description = description,
        isDownloaded = isDownloaded,
        isFavorite = isFavorite
    )
}
