package com.so.samplemodule.di

import com.so.samplemodule.data.FakeSampleApi
import com.so.samplemodule.data.SampleApi
import com.so.samplemodule.data.SampleRepositoryImpl
import com.so.samplemodule.domain.SampleRepository
import com.so.samplemodule.presentation.samplelist.SampleListViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

/**
 * Koin module of this feature, loaded by the entry activity. In SmartOffice the real Retrofit
 * instance is provided by :controller; replace [FakeSampleApi] with it during integration.
 */
val sampleModule = module {
    single<SampleApi> { FakeSampleApi() }
    single<SampleRepository> { SampleRepositoryImpl(get()) }
    viewModel { SampleListViewModel(get()) }
}
