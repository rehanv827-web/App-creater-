package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ThemeBrand
import com.example.model.ThemeCategory
import com.example.model.ThemeItem
import com.example.ui.ThemeStoreUiState
import com.example.ui.ThemeStoreViewModel
import com.example.ui.components.*

@Composable
fun ThemesCatalogScreen(
    viewModel: ThemeStoreViewModel,
    uiState: ThemeStoreUiState,
    themes: List<ThemeItem>
) {
    // Filter themes based on search, brand, category
    val filteredThemes = remember(themes, uiState.searchQuery, uiState.selectedBrand, uiState.selectedCategory) {
        themes.filter { theme ->
            val matchesSearch = uiState.searchQuery.isBlank() ||
                    theme.title.contains(uiState.searchQuery, ignoreCase = true) ||
                    theme.author.contains(uiState.searchQuery, ignoreCase = true) ||
                    theme.description.contains(uiState.searchQuery, ignoreCase = true)

            val matchesBrand = uiState.selectedBrand == ThemeBrand.UNIVERSAL || theme.brand == uiState.selectedBrand
            val matchesCategory = uiState.selectedCategory == ThemeCategory.ALL || theme.category == uiState.selectedCategory

            matchesSearch && matchesBrand && matchesCategory
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .testTag("themes_catalog_screen")
    ) {
        // Search Bar
        OutlinedTextField(
            value = uiState.searchQuery,
            onValueChange = { viewModel.updateSearchQuery(it) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .testTag("theme_search_input"),
            placeholder = { Text("Search Oppo, Vivo, Cyberpunk, iOS Themes...") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search") },
            trailingIcon = {
                if (uiState.searchQuery.isNotEmpty()) {
                    IconButton(onClick = { viewModel.updateSearchQuery("") }) {
                        Icon(Icons.Default.Clear, contentDescription = "Clear")
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(24.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        )

        // Hero Banner
        if (uiState.searchQuery.isBlank() && filteredThemes.isNotEmpty()) {
            HeroBannerCarousel(
                onBannerClick = { viewModel.openThemeDetail(it) },
                featuredTheme = filteredThemes.first()
            )
        }

        // Brand & Category Selectors
        BrandFilterRow(
            selectedBrand = uiState.selectedBrand,
            onBrandSelected = { viewModel.selectBrand(it) }
        )

        CategoryFilterRow(
            selectedCategory = uiState.selectedCategory,
            onCategorySelected = { viewModel.selectCategory(it) }
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Themes Grid
        if (filteredThemes.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "🎨 No themes found",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Try changing search terms or filters",
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(filteredThemes) { theme ->
                    ThemeGridItemCard(
                        theme = theme,
                        onClick = { viewModel.openThemeDetail(theme) },
                        onFavoriteToggle = {
                            viewModel.toggleFavorite(theme.id, "THEME", theme.isFavorite)
                        }
                    )
                }
            }
        }
    }

    // Modal Theme Detail Sheet
    uiState.selectedThemeDetail?.let { themeDetail ->
        ThemeDetailDialog(
            theme = themeDetail,
            downloadProgress = uiState.downloadProgress,
            isDownloading = uiState.downloadingThemeId == themeDetail.id,
            isApplying = uiState.isApplyingTheme,
            onClose = { viewModel.closeThemeDetail() },
            onDownloadAndApply = { viewModel.startDownloadAndApplyTheme(themeDetail) },
            onFavoriteToggle = {
                viewModel.toggleFavorite(themeDetail.id, "THEME", themeDetail.isFavorite)
            }
        )
    }
}
