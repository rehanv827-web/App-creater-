package com.example.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface ThemeDao {
    @Query("SELECT * FROM available_themes")
    fun getAllAvailableThemes(): Flow<List<ThemeEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAvailableThemes(themes: List<ThemeEntity>)

    @Query("SELECT COUNT(*) FROM available_themes")
    suspend fun getAvailableThemesCount(): Int

    @Query("SELECT * FROM custom_themes ORDER BY createdAt DESC")
    fun getAllCustomThemes(): Flow<List<CustomThemeEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCustomTheme(theme: CustomThemeEntity): Long

    @Query("DELETE FROM custom_themes WHERE id = :id")
    suspend fun deleteCustomTheme(id: Long)

    @Query("UPDATE custom_themes SET isApplied = (CASE WHEN id = :appliedId THEN 1 ELSE 0 END)")
    suspend fun setAppliedCustomTheme(appliedId: Long)

    @Query("SELECT * FROM downloaded_themes")
    fun getAllDownloadedThemes(): Flow<List<DownloadedThemeEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDownloadedTheme(theme: DownloadedThemeEntity)

    @Query("DELETE FROM downloaded_themes WHERE themeId = :themeId")
    suspend fun removeDownloadedTheme(themeId: String)

    @Query("SELECT * FROM favorites")
    fun getAllFavorites(): Flow<List<FavoriteItemEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavorite(favorite: FavoriteItemEntity)

    @Query("DELETE FROM favorites WHERE itemId = :itemId")
    suspend fun removeFavorite(itemId: String)

    @Query("SELECT * FROM home_config WHERE id = 1 LIMIT 1")
    fun getHomeScreenConfig(): Flow<HomeScreenConfigEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveHomeScreenConfig(config: HomeScreenConfigEntity)
}
