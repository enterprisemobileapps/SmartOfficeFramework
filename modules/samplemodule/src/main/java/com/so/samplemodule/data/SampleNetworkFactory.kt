package com.so.samplemodule.data

import com.reusable.network.RetrofitInstance

/**
 * Example of creating a service with the shared network engine (OkHttp setup, logging, token handling, SSL rules).
 * The base URL is supplied by the SmartOffice team at integration time; never hardcode it here.
 */
object SampleNetworkFactory {
    fun createApi(baseUrl: String): SampleApi = RetrofitInstance.getRetrofitInstanceAPI<SampleApi>(baseUrl)
}

/**
 * Example repository using the shared network engine: [networkResources] checks connectivity, maps HTTP/IO errors,
 * logs KPI errors and emits Resource.Loading / Success / Error. Use networkWithToken / networkBoundResourceToken
 * for token-protected APIs (the host app provides the session).
 */
class SampleRemoteRepository(private val context: android.content.Context, private val api: SampleApi) {
    fun items(): kotlinx.coroutines.flow.Flow<com.reusable.network.api.Resource<List<SampleItemDto>>> =
        com.reusable.network.networkResources(
            context = context,
            fetch = { api.getItems() },
            onFetchSuccess = {},
            onFetchFailed = {}
        )
}
