package com.so.samplemodule.presentation.gallery

import ae.compose.components.button.SOOutlinedButton
import ae.compose.components.attachments.AttachmentScreen
import ae.compose.components.attachments.model.AttachmentDTO
import ae.compose.components.menu.MenuScreen
import ae.compose.components.menu.ItemModel
import ae.compose.components.progress.SOCenterScreenProgress
import ae.compose.components.searchbottomsheetlist.LookUpDto
import ae.compose.components.searchbottomsheetlist.SearchBottomSheetList
import ae.compose.components.tab.SOTabScreen
import ae.compose.components.tab.TabsDataModel
import ae.compose.state.UiState
import android.app.Activity
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import com.so.controller.R as ControllerR
import com.so.dialogs.DialogUtils
import com.so.dialogs.GeneralSnackBar
import com.so.storagehandler.preference.SPUtils

/** Extra gallery sections: screen-level components, UiState, dialogs/snack bars and shared preferences. */
@Composable
internal fun UiStateSection() = Section("UiState (loading / success / error / empty)") {
    var state by remember { mutableStateOf<UiState<String>>(UiState.Idle) }
    SOOutlinedButton(
        modifier = Modifier.fillMaxWidth(),
        text = "Next state",
        onClick = {
            state = when (state) {
                UiState.Idle -> UiState.Loading
                UiState.Loading -> UiState.Success("Loaded data")
                is UiState.Success -> UiState.Error("Something failed")
                is UiState.Error -> UiState.Empty
                UiState.Empty -> UiState.Idle
            }
        }
    )
    when (val current = state) {
        UiState.Idle -> Text("Idle")
        UiState.Loading -> Column(Modifier.height(80.dp)) { SOCenterScreenProgress() }
        is UiState.Success -> Text(current.data)
        is UiState.Error -> Text(current.message)
        UiState.Empty -> Text("Empty")
    }
}

@Composable
internal fun ScreenComponentsSection() = Section("Tabs, menu, lookup, attachments") {
    val context = LocalContext.current
    var selectedTab by remember { mutableStateOf(0) }
    var lookup by remember { mutableStateOf(LookUpDto(displayText = "Select")) }
    val attachments = remember { mutableStateListOf(AttachmentDTO(id = "1", fileName = "report.pdf", fileType = "pdf")) }

    Column(Modifier.height(200.dp)) {
        SOTabScreen(
            selectedIndex = selectedTab,
            tabList = listOf(
                TabsDataModel("one", 0, "First") { Text("First tab content", Modifier.padding(16.dp)) },
                TabsDataModel("two", 1, "Second") { Text("Second tab content", Modifier.padding(16.dp)) }
            ),
            onSelectedTabChange = { selectedTab = it }
        )
    }
    Column(Modifier.height(160.dp)) {
        MenuScreen(
            blockTitle = "Menu",
            items = mutableListOf(
                ItemModel(
                    itemName = "Menu item",
                    itemIcon = ControllerR.drawable.ic_date_picker,
                    onItemClick = { Toast.makeText(context, "Menu item", Toast.LENGTH_SHORT).show() }
                )
            )
        )
    }
    SearchBottomSheetList(
        fetchItems = { listOf(LookUpDto(displayText = "Option 1", id = 1), LookUpDto(displayText = "Option 2", id = 2)) },
        selectedItem = lookup,
        onItemSelected = { lookup = it },
        labelText = "Lookup"
    )
    AttachmentScreen(
        attachments = attachments,
        onAttachmentClick = { attachments.add(AttachmentDTO(id = "${attachments.size + 1}", fileName = "file${attachments.size + 1}.pdf", fileType = "pdf")) },
        onDeleteItemClick = { attachments.remove(it) }
    )
}

@Composable
internal fun DialogsAndStorageSection() = Section("Dialogs, snack bars, SPUtils") {
    val context = LocalContext.current
    val view = LocalView.current
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SOOutlinedButton(modifier = Modifier.fillMaxWidth(), text = "Snack bar (success)", onClick = {
            GeneralSnackBar(view).showSuccessAlert("Saved successfully")
        })
        SOOutlinedButton(modifier = Modifier.fillMaxWidth(), text = "Snack bar (critical)", onClick = {
            GeneralSnackBar(view).showCriticalAlert("Something went wrong")
        })
        SOOutlinedButton(modifier = Modifier.fillMaxWidth(), text = "Alert dialog", onClick = {
            DialogUtils.showAlert("Title", "Message", context as? Activity)
        })
        SOOutlinedButton(modifier = Modifier.fillMaxWidth(), text = "Save / read SPUtils", onClick = {
            // Use module-prefixed keys; SPUtils is the shared (encrypted) SharedPreferences wrapper.
            SPUtils.savePref(context, "samplemodule_last_opened", System.currentTimeMillis().toString())
            Toast.makeText(context, SPUtils.getPref(context, "samplemodule_last_opened"), Toast.LENGTH_SHORT).show()
        })
    }
}
