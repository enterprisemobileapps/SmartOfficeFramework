package com.so.samplemodule.presentation.samplelist

import androidx.compose.runtime.Immutable
import com.so.controller.UiText
import com.so.samplemodule.domain.SampleItem
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

@Immutable
data class SampleListState(
    val isLoading: Boolean = false,
    val items: ImmutableList<SampleItem> = persistentListOf(),
    val error: UiText? = null
)

sealed interface SampleListAction {
    data object Refresh : SampleListAction
    data class ItemClicked(val item: SampleItem) : SampleListAction
}

/** One-off effects (navigation, toasts) that must not be replayed on rotation. */
sealed interface SampleListEvent {
    data class ShowMessage(val message: String) : SampleListEvent
}
