package com.fleaudie.novashop.data.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.SharedPreferencesMigration
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.map

private val Context.novaStore by preferencesDataStore(
    name = "nova_preferences",
    produceMigrations = { listOf(SharedPreferencesMigration(it, "nova_intro")) }
)

@Singleton
class NovaPreferences @Inject constructor(@ApplicationContext context: Context) {
    private val store = context.novaStore
    private val seen = booleanPreferencesKey("seen")
    private val theme = androidx.datastore.preferences.core.stringPreferencesKey("appearance")
    val appearance = store.data.map { com.fleaudie.novashop.domain.model.Appearance.fromStored(it[theme]) }
    suspend fun setAppearance(value: com.fleaudie.novashop.domain.model.Appearance) { store.edit { it[theme] = value.name } }
    val onboardingSeen = store.data.map { it[seen] ?: false }
    suspend fun completeOnboarding() { store.edit { it[seen] = true } }
}
