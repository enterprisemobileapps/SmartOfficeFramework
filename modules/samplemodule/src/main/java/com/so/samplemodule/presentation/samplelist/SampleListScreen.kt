package com.so.samplemodule.presentation.samplelist

import ae.compose.components.button.SOPrimaryButton
import ae.compose.components.emptydata.EmptyDataView
import ae.compose.components.inputfield.SOEditText
import ae.compose.components.listitems.SimpleListItem
import ae.compose.components.progress.SOCenterScreenProgress
import ae.compose.components.screen.BaseScreenContainer
import ae.compose.events.ObserveAsEvents
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.so.controller.R as ControllerR
import com.so.controller.utils.KPIGeneralConstants.KPIOperationKey
import com.so.samplemodule.R
import com.so.samplemodule.kpi.SampleModuleKpi
import org.koin.androidx.compose.koinViewModel

/** Stateful entry: connects the ViewModel, one-off events and KPI logging to the stateless screen. */
@Composable
fun SampleListRoute(onBack: () -> Unit, onOpenGallery: () -> Unit = {}, viewModel: SampleListViewModel = koinViewModel()) {
    val context = LocalContext.current
    val state by viewModel.state.collectAsStateWithLifecycle()

    // ObserveAsEvents (controller) collects one-off events only while the screen is STARTED.
    ObserveAsEvents(viewModel.events) { event ->
        when (event) {
            is SampleListEvent.ShowMessage -> {
                SampleModuleKpi.action(context, KPIOperationKey.INFO, SampleModuleKpi.ITEM_SELECTED)
                Toast.makeText(context, event.message, Toast.LENGTH_SHORT).show()
            }
        }
    }
    LaunchedEffect(state.error) {
        if (state.error != null) SampleModuleKpi.error(context, KPIOperationKey.INFO, SampleModuleKpi.LOAD_FAILED)
    }

    SampleListScreen(
        state = state,
        onBack = onBack,
        onOpenGallery = onOpenGallery,
        onAction = { action ->
            if (action == SampleListAction.Refresh) {
                SampleModuleKpi.action(context, KPIOperationKey.VIEW, SampleModuleKpi.LIST_REFRESHED)
            }
            viewModel.onAction(action)
        }
    )
}

/**
 * Stateless screen. [BaseScreenContainer] is the standard SmartOffice screen shell: themed toolbar with back
 * button and actions, system-bar/cutout/IME insets, background colour and pull-to-refresh.
 */
@Composable
fun SampleListScreen(
    state: SampleListState,
    onBack: () -> Unit,
    onAction: (SampleListAction) -> Unit,
    modifier: Modifier = Modifier,
    onOpenGallery: () -> Unit = {}
) {
    val refreshing = rememberUpdatedState(state.isLoading && state.items.isNotEmpty())
    BaseScreenContainer(
        modifier = modifier,
        title = stringResource(R.string.samplemodule_title),
        showSwipeRefresh = true,
        loaderState = refreshing,
        onRefresh = { onAction(SampleListAction.Refresh) },
        onBackPressed = onBack,
        actions = {
            TextButton(onClick = onOpenGallery) { Text(stringResource(R.string.samplemodule_gallery_open)) }
        }
    ) {
        when {
            state.isLoading && state.items.isEmpty() -> SOCenterScreenProgress()

            state.error != null && state.items.isEmpty() -> Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = state.error.asString(), color = MaterialTheme.colorScheme.error)
                SOPrimaryButton(
                    modifier = Modifier.padding(top = 16.dp),
                    text = stringResource(ControllerR.string.retry),
                    onClick = { onAction(SampleListAction.Refresh) }
                )
            }

            state.items.isEmpty() -> EmptyDataView(text = stringResource(ControllerR.string.no_data_available))

            else -> Column(Modifier.fillMaxSize()) {
                var query by remember { mutableStateOf("") }
                SOEditText(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    text = query,
                    onTextChange = { query = it },
                    labelText = stringResource(R.string.samplemodule_search)
                )
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(items = state.items.filter { it.title.contains(query, ignoreCase = true) }, key = { it.id }) { item ->
                        SimpleListItem(
                            modifier = Modifier.clickable { onAction(SampleListAction.ItemClicked(item)) },
                            title = item.title,
                            subTitle = item.subtitle
                        )
                    }
                }
            }
        }
    }
}
