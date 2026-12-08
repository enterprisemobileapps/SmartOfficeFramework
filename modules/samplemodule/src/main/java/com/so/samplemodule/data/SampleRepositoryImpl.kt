package com.so.samplemodule.data

import com.so.samplemodule.domain.SampleItem
import com.so.samplemodule.domain.SampleRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class SampleRepositoryImpl(private val api: SampleApi) : SampleRepository {

    override fun getItems(): Flow<List<SampleItem>> = flow {
        emit(api.getItems().mapNotNull { it.toDomain() })
    }

    // Null-safe mapping: items without an id are dropped instead of crashing.
    private fun SampleItemDto.toDomain(): SampleItem? =
        id?.let { SampleItem(id = it, title = title.orEmpty(), subtitle = subtitle.orEmpty()) }
}
