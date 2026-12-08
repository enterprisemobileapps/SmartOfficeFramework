package com.so.samplemodule.domain

import kotlinx.coroutines.flow.Flow

data class SampleItem(val id: String, val title: String, val subtitle: String)

interface SampleRepository {
    /** Emits the items once loaded; throws on failure so the caller can show an error state. */
    fun getItems(): Flow<List<SampleItem>>
}
