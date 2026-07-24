package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.local.CustomThemeEntity
import com.example.data.local.FavoriteItemEntity
import com.example.data.local.HomeScreenConfigEntity
import com.example.data.repository.ThemeRepository
import com.example.model.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class ThemeStoreUiState(
    val selectedNavTab: Int = 0, // 0: Themes, 1: Icons, 2: Fonts, 3: Layout Settings, 4: Custom Studio, 5: Downloads
    val selectedBrand: ThemeBrand = ThemeBrand.UNIVERSAL, // UNIVERSAL means All/Any
    val selectedCategory: ThemeCategory = ThemeCategory.ALL,
    val searchQuery: String = "",
    val activeThemeId: String = "theme_origin_ocean",
    val activeThemeTitle: String = "OriginOS 4 Ocean Atomic",
    val downloadingThemeId: String? = null,
    val downloadProgress: Float = 0f,
    val isApplyingTheme: Boolean = false,
    val selectedThemeDetail: ThemeItem? = null,
    val selectedIconPackDetail: IconPackItem? = null,
    val selectedFontDetail: FontItem? = null,
    val activeFontName: String = "Oppo Sans Pro",
    val activeIconShape: String = "Squircle",
    val activePrimaryColor: Long = 0xFF00E676,
    val activeSecondaryColor: Long = 0xFF00B0FF,
    val activeClockStyle: String = "Origin Atomic Dual",
    val toastMessage: String? = null
)

class ThemeStoreViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application)
    private val repository = ThemeRepository(db.themeDao())

    init {
        viewModelScope.launch {
            repository.seedDatabaseIfEmpty()
        }
    }

    private val _uiState = MutableStateFlow(ThemeStoreUiState())
    val uiState: StateFlow<ThemeStoreUiState> = _uiState.asStateFlow()

    val themes: StateFlow<List<ThemeItem>> = repository.getThemesFlow()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), repository.catalogThemes)

    val customThemes: StateFlow<List<CustomThemeEntity>> = repository.getCustomThemesFlow()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val favorites: StateFlow<List<FavoriteItemEntity>> = repository.getFavoritesFlow()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val homeConfig: StateFlow<HomeScreenConfigEntity> = repository.getHomeScreenConfig()
        .map { entity ->
            entity ?: HomeScreenConfigEntity()
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), HomeScreenConfigEntity())

    val iconPacks = repository.catalogIconPacks
    val fonts = repository.catalogFonts

    // Custom Theme Builder State
    var builderTitle = MutableStateFlow("My Custom Theme 1")
    var builderGradientStart = MutableStateFlow(0xFF1E1E2C)
    var builderGradientEnd = MutableStateFlow(0xFF2D1B4E)
    var builderPrimaryColor = MutableStateFlow(0xFF00E676)
    var builderSecondaryColor = MutableStateFlow(0xFF00B0FF)
    var builderIconShape = MutableStateFlow("Squircle")
    var builderFontName = MutableStateFlow("Oppo Sans Pro")
    var builderClockStyle = MutableStateFlow("Origin Atomic Dual")

    fun selectNavTab(index: Int) {
        _uiState.update { it.copy(selectedNavTab = index) }
    }

    fun selectBrand(brand: ThemeBrand) {
        _uiState.update { it.copy(selectedBrand = brand) }
    }

    fun selectCategory(category: ThemeCategory) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun openThemeDetail(theme: ThemeItem) {
        _uiState.update { it.copy(selectedThemeDetail = theme) }
    }

    fun closeThemeDetail() {
        _uiState.update { it.copy(selectedThemeDetail = null) }
    }

    fun openIconPackDetail(iconPack: IconPackItem) {
        _uiState.update { it.copy(selectedIconPackDetail = iconPack) }
    }

    fun closeIconPackDetail() {
        _uiState.update { it.copy(selectedIconPackDetail = null) }
    }

    fun openFontDetail(font: FontItem) {
        _uiState.update { it.copy(selectedFontDetail = font) }
    }

    fun closeFontDetail() {
        _uiState.update { it.copy(selectedFontDetail = null) }
    }

    fun toggleFavorite(itemId: String, type: String, currentIsFav: Boolean) {
        viewModelScope.launch {
            repository.toggleFavorite(itemId, type, currentIsFav)
            val actionStr = if (currentIsFav) "Removed from Favorites" else "Added to Favorites"
            showToast(actionStr)
        }
    }

    fun startDownloadAndApplyTheme(theme: ThemeItem) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    downloadingThemeId = theme.id,
                    downloadProgress = 0f
                )
            }

            // Simulate 1-click theme download progress
            for (p in 1..10) {
                delay(120)
                _uiState.update { it.copy(downloadProgress = p * 0.1f) }
            }

            repository.markThemeDownloaded(theme.id, theme.title, theme.brand.name)

            _uiState.update {
                it.copy(
                    downloadingThemeId = null,
                    downloadProgress = 1f,
                    isApplyingTheme = true
                )
            }

            // Simulate applying engine (Android 10 - 16 theme installer simulation)
            delay(800)

            _uiState.update {
                it.copy(
                    isApplyingTheme = false,
                    activeThemeId = theme.id,
                    activeThemeTitle = theme.title,
                    activeIconShape = theme.iconShape,
                    activeFontName = theme.fontName,
                    activePrimaryColor = theme.primaryAccentColor,
                    activeSecondaryColor = theme.secondaryAccentColor,
                    activeClockStyle = theme.clockStyle,
                    toastMessage = "Theme '${theme.title}' applied successfully on Android system!"
                )
            }
        }
    }

    fun applyIconPack(iconPack: IconPackItem) {
        viewModelScope.launch {
            showToast("Icon Pack '${iconPack.title}' applied successfully!")
            _uiState.update {
                it.copy(
                    activeIconShape = when (iconPack.id) {
                        "icon_origin_atomic" -> "Squircle"
                        "icon_coloros_aqua" -> "Rounded Square"
                        "icon_neon_pulse" -> "Diamond"
                        "icon_minimal_line" -> "Circle"
                        else -> "Squircle"
                    }
                )
            }
        }
    }

    fun applyFont(font: FontItem) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    activeFontName = font.title,
                    toastMessage = "System font changed to '${font.title}'!"
                )
            }
        }
    }

    fun saveHomeScreenConfig(
        columns: Int,
        rows: Int,
        dockStyle: String,
        searchPos: String,
        iconSize: Int,
        iconShape: String,
        showLabels: Boolean,
        clockStyle: String,
        blur: Boolean
    ) {
        viewModelScope.launch {
            val newEntity = HomeScreenConfigEntity(
                id = 1,
                gridColumns = columns,
                gridRows = rows,
                dockStyle = dockStyle,
                searchBarPosition = searchPos,
                iconSizeDp = iconSize,
                iconShape = iconShape,
                showAppLabels = showLabels,
                widgetClockStyle = clockStyle,
                blurEffect = blur
            )
            repository.saveHomeScreenConfig(newEntity)
            showToast("Home screen layout settings saved!")
        }
    }

    fun importThemeFile(fileName: String, fileExtension: String = "") {
        viewModelScope.launch {
            val ext = fileExtension.lowercase().ifBlank {
                when {
                    fileName.endsWith(".theme", ignoreCase = true) -> "theme"
                    fileName.endsWith(".itz", ignoreCase = true) -> "itz"
                    fileName.endsWith(".mtz", ignoreCase = true) -> "mtz"
                    fileName.endsWith(".zip", ignoreCase = true) -> "zip"
                    else -> "theme"
                }
            }

            val cleanedTitle = fileName.substringBeforeLast(".")
                .replace("_", " ")
                .replace("-", " ")
                .trim()
                .ifBlank { "Imported $ext Theme" }

            val targetBrand = when (ext) {
                "theme" -> "Oppo ColorOS (.theme)"
                "itz" -> "Vivo OriginOS (.itz)"
                "mtz" -> "Xiaomi HyperOS (.mtz)"
                "zip" -> "Universal Theme Pack (.zip)"
                else -> "Oppo/Vivo Theme Engine"
            }

            val primaryColor = when (ext) {
                "theme" -> 0xFF00E5FF
                "itz" -> 0xFF00B0FF
                "mtz" -> 0xFFFF5722
                else -> 0xFF4F46E5
            }

            val customEntity = CustomThemeEntity(
                title = "$cleanedTitle [.$ext]",
                brandName = targetBrand,
                primaryColorHex = String.format("#%08X", primaryColor),
                secondaryColorHex = "#9333EA",
                backgroundColorHex = "#0F111A",
                iconShape = if (ext == "itz") "Squircle" else "Rounded Square",
                fontName = if (ext == "theme") "Oppo Sans Pro" else "Vivo Harmony Sans",
                clockStyle = if (ext == "mtz") "HyperOS Depth Clock" else "ColorOS Aquamorphic Clock",
                lockScreenStyle = "Custom Lock Screen",
                isApplied = true
            )

            val newId = repository.saveCustomTheme(customEntity)
            repository.setAppliedCustomTheme(newId)

            _uiState.update {
                it.copy(
                    activeThemeId = "imported_$newId",
                    activeThemeTitle = customEntity.title,
                    activeIconShape = customEntity.iconShape,
                    activeFontName = customEntity.fontName,
                    activePrimaryColor = primaryColor,
                    activeSecondaryColor = 0xFF9333EA,
                    activeClockStyle = customEntity.clockStyle,
                    toastMessage = "✅ Successfully imported & installed '$fileName' ($targetBrand)!"
                )
            }
        }
    }

    fun saveCustomCreatedTheme() {
        viewModelScope.launch {
            val customEntity = CustomThemeEntity(
                title = builderTitle.value.ifBlank { "My Custom Theme" },
                brandName = "Custom Studio",
                primaryColorHex = String.format("#%08X", builderPrimaryColor.value),
                secondaryColorHex = String.format("#%08X", builderSecondaryColor.value),
                backgroundColorHex = String.format("#%08X", builderGradientStart.value),
                iconShape = builderIconShape.value,
                fontName = builderFontName.value,
                clockStyle = builderClockStyle.value,
                lockScreenStyle = "Minimal Neon Lock",
                isApplied = true
            )
            val newId = repository.saveCustomTheme(customEntity)
            repository.setAppliedCustomTheme(newId)

            _uiState.update {
                it.copy(
                    activeThemeId = "custom_$newId",
                    activeThemeTitle = customEntity.title,
                    activeIconShape = customEntity.iconShape,
                    activeFontName = customEntity.fontName,
                    activePrimaryColor = builderPrimaryColor.value,
                    activeSecondaryColor = builderSecondaryColor.value,
                    activeClockStyle = customEntity.clockStyle,
                    toastMessage = "Custom Theme '${customEntity.title}' saved and applied!"
                )
            }
        }
    }

    fun applyCustomTheme(customTheme: CustomThemeEntity) {
        viewModelScope.launch {
            repository.setAppliedCustomTheme(customTheme.id)
            val pColor = try {
                android.graphics.Color.parseColor(customTheme.primaryColorHex).toLong() and 0xFFFFFFFFL
            } catch (e: Exception) { 0xFF00E676 }

            val sColor = try {
                android.graphics.Color.parseColor(customTheme.secondaryColorHex).toLong() and 0xFFFFFFFFL
            } catch (e: Exception) { 0xFF00B0FF }

            _uiState.update {
                it.copy(
                    activeThemeId = "custom_${customTheme.id}",
                    activeThemeTitle = customTheme.title,
                    activeIconShape = customTheme.iconShape,
                    activeFontName = customTheme.fontName,
                    activePrimaryColor = pColor,
                    activeSecondaryColor = sColor,
                    activeClockStyle = customTheme.clockStyle,
                    toastMessage = "Custom Theme '${customTheme.title}' applied!"
                )
            }
        }
    }

    fun deleteCustomTheme(id: Long) {
        viewModelScope.launch {
            repository.deleteCustomTheme(id)
            showToast("Custom Theme deleted")
        }
    }

    fun clearToast() {
        _uiState.update { it.copy(toastMessage = null) }
    }

    private fun showToast(msg: String) {
        _uiState.update { it.copy(toastMessage = msg) }
    }
}
