package com.so.samplemodule.data

import kotlinx.coroutines.delay
import retrofit2.http.GET

data class SampleItemDto(val id: String?, val title: String?, val subtitle: String?)

/**
 * Retrofit service. The real base URL, endpoints and RSA encryption of sensitive fields are
 * provided by DEWA during integration; never hardcode them.
 */
interface SampleApi {
    @GET("samples")
    suspend fun getItems(): List<SampleItemDto>
}

/** Offline stand-in used by the demo app so the template runs without a backend. */
class FakeSampleApi : SampleApi {
    override suspend fun getItems(): List<SampleItemDto> {
        delay(FAKE_LATENCY_MS)
        return List(FAKE_ITEM_COUNT) { index ->
            SampleItemDto(id = "$index", title = "Sample item ${index + 1}", subtitle = "Replace with real data")
        }
    }

    private companion object {
        const val FAKE_LATENCY_MS = 500L
        const val FAKE_ITEM_COUNT = 5
    }
}
