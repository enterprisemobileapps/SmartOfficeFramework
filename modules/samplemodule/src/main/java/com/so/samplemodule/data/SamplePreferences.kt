package com.so.samplemodule.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import com.so.storagehandler.datastore.PreferenceDataStoreHelper
import kotlinx.coroutines.flow.Flow

/**
 * Example of the shared DataStore wrapper. Use module-prefixed keys so they never clash with other modules.
 */
class SamplePreferences(context: Context) {
    private val store = PreferenceDataStoreHelper(context)

    suspend fun observeOnboardingDone(): Flow<Boolean> = store.getPreference(ONBOARDING_DONE, false)

    suspend fun setOnboardingDone(done: Boolean) = store.putPreference(ONBOARDING_DONE, done)

    private companion object {
        val ONBOARDING_DONE = booleanPreferencesKey("samplemodule_onboarding_done")
    }
}
