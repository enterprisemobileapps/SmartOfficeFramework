package com.so.samplemodule.presentation.samplelist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.so.controller.R
import com.so.controller.UiText
import com.so.samplemodule.domain.SampleRepository
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SampleListViewModel(private val repository: SampleRepository) : ViewModel() {

    private val _state = MutableStateFlow(SampleListState())
    val state: StateFlow<SampleListState> = _state.asStateFlow()

    private val _events = Channel<SampleListEvent>(Channel.BUFFERED)
    val events: Flow<SampleListEvent> = _events.receiveAsFlow()

    init {
        loadItems()
    }

    fun onAction(action: SampleListAction) {
        when (action) {
            SampleListAction.Refresh -> loadItems()
            is SampleListAction.ItemClicked -> _events.trySend(SampleListEvent.ShowMessage(action.item.title))
        }
    }

    private fun loadItems() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            try {
                repository.getItems().collect { items ->
                    _state.update { it.copy(isLoading = false, items = items.toImmutableList()) }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _state.update { it.copy(isLoading = false, error = UiText.Res(R.string.something_went_wrong)) }
            }
        }
    }
}
