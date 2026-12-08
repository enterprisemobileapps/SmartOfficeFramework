package com.so.samplemodule.presentation.samplelist

import com.so.samplemodule.domain.SampleItem
import com.so.samplemodule.domain.SampleRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SampleListViewModelTest {

    private val dispatcher = StandardTestDispatcher()

    @Before
    fun setUp() = Dispatchers.setMain(dispatcher)

    @After
    fun tearDown() = Dispatchers.resetMain()

    private class FakeRepository(private val result: () -> List<SampleItem>) : SampleRepository {
        override fun getItems(): Flow<List<SampleItem>> = flow { emit(result()) }
    }

    @Test
    fun `loads items on start`() = runTest(dispatcher) {
        val items = listOf(SampleItem("1", "Title", "Subtitle"))
        val viewModel = SampleListViewModel(FakeRepository { items })
        advanceUntilIdle()

        assertEquals(items, viewModel.state.value.items)
        assertEquals(false, viewModel.state.value.isLoading)
        assertNull(viewModel.state.value.error)
    }

    @Test
    fun `exposes error instead of crashing when loading fails`() = runTest(dispatcher) {
        val viewModel = SampleListViewModel(FakeRepository { error("boom") })
        advanceUntilIdle()

        assertNotNull(viewModel.state.value.error)
        assertEquals(false, viewModel.state.value.isLoading)
    }
}
