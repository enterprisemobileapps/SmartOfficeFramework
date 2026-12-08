package com.so.samplemodule.presentation.gallery

import ae.compose.components.badge.RoundedBadgeWithCount
import ae.compose.components.badge.SOTextBadge
import ae.compose.components.bottomsheet.ConfirmDialogBottomSheet
import ae.compose.components.bottomsheet.SOBottomSheet
import ae.compose.components.bottomsheet.alerts.SOBottomSheetAlert
import ae.compose.components.bottomsheet.alerts.SOSingleButtonBottomSheetAlert
import ae.compose.components.alerts.AlertBottomSheet
import ae.compose.components.button.SOCancelButton
import ae.compose.components.button.SOOutlinedButton
import ae.compose.components.button.SOPrimaryButton
import ae.compose.components.button.SORejectButton
import ae.compose.components.cards.SOFilledCard
import ae.compose.components.cards.SOMaterialCard
import ae.compose.components.checkbox.SOCheckBox
import ae.compose.components.chips.ClickableChipModel
import ae.compose.components.chips.SOChip
import ae.compose.components.chips.WrappedChipsList
import ae.compose.components.datepicker.DatePickerField
import ae.compose.components.emptydata.EmptyDataView
import ae.compose.components.headerlabel.HeaderLabel
import ae.compose.components.inputfield.SOEditText
import ae.compose.components.labelfield.SimpleLabelField
import ae.compose.components.listitems.SimpleListItem
import ae.compose.components.progress.SOCircularProgressIndicator
import ae.compose.components.progress.SOLineProgressBar
import ae.compose.components.radiogroup.RadioButtonData
import ae.compose.components.radiogroup.RadioGroup
import ae.compose.components.rating.RatingBar
import ae.compose.components.screen.BaseScreenContainer
import ae.compose.components.search.SearchBox
import ae.compose.components.separator.BlockSeparator
import ae.compose.components.separator.SoDivider
import ae.compose.components.timepicker.TimePickerField
import ae.compose.components.toggle.SequentialToggle
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.so.controller.utils.KPIGeneralConstants.KPIOperationKey
import com.so.samplemodule.R
import com.so.samplemodule.kpi.SampleModuleKpi

/**
 * Component gallery: one working example of every reusable SmartOffice component shipped in controller-core.
 * Copy the snippet you need. Demo labels are plain text for readability; real screens must use string resources.
 */
@Composable
fun ComponentGalleryScreen(onBack: () -> Unit) {
    BaseScreenContainer(title = stringResource(R.string.samplemodule_gallery_title), onBackPressed = onBack) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ButtonsSection()
            InputsSection()
            SelectionSection()
            FeedbackSection()
            LayoutSection()
            PickersSection()
            SheetsSection()
            UiStateSection()
            ScreenComponentsSection()
            DialogsAndStorageSection()
            ServicesSection()
        }
    }
}

@Composable
internal fun Section(title: String, content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        BlockSeparator(blockTitle = title)
        content()
    }
}

@Composable
private fun ButtonsSection() = Section("Buttons") {
    val context = LocalContext.current
    val click = { Toast.makeText(context, "Clicked", Toast.LENGTH_SHORT).show() }
    SOPrimaryButton(modifier = Modifier.fillMaxWidth(), text = "Primary", onClick = click)
    SOPrimaryButton(modifier = Modifier.fillMaxWidth(), text = "Primary disabled", enabled = false, onClick = click)
    SOOutlinedButton(modifier = Modifier.fillMaxWidth(), text = "Outlined", onClick = click)
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        // Both buttons fill the width by default; give each a weight so they share the row.
        SOCancelButton(modifier = Modifier.weight(1f), text = "Cancel", onClick = click)
        SORejectButton(modifier = Modifier.weight(1f), text = "Reject", onClick = click)
    }
}

@Composable
private fun InputsSection() = Section("Inputs") {
    var text by remember { mutableStateOf("") }
    var search by remember { mutableStateOf("") }
    SOEditText(modifier = Modifier.fillMaxWidth(), text = text, onTextChange = { text = it }, labelText = "Name")
    SOEditText(
        modifier = Modifier.fillMaxWidth(),
        text = text,
        onTextChange = { text = it },
        labelText = "With error",
        isError = text.isBlank(),
        errorText = "Required"
    )
    SearchBox(
        modifier = Modifier.fillMaxWidth(),
        text = search,
        placeHolderText = "Search",
        onTextChange = { search = it },
        onCloseClicked = { search = "" },
        onSearchClicked = {}
    )
}

@OptIn(ExperimentalMaterialApi::class)
@Composable
private fun SelectionSection() = Section("Selection") {
    val checked = remember { mutableStateOf<Boolean?>(false) }
    var toggle by remember { mutableStateOf(true) }
    var chip by remember { mutableIntStateOf(0) }
    val options = remember { listOf(RadioButtonData("Option A", 0, "a"), RadioButtonData("Option B", 1, "b")) }
    var radio by remember { mutableStateOf<RadioButtonData?>(options.first()) }

    SOCheckBox(modifier = Modifier.fillMaxWidth(), text = "Check box", isCheckedState = checked, onCheckChange = { checked.value = it })
    Row { SequentialToggle(enabled = toggle, onToggle = { toggle = it }) }
    RadioGroup(optionsList = options, selectedOption = radio, onOptionSelected = { radio = it })
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        listOf("All", "Open", "Closed").forEachIndexed { index, label ->
            SOChip(
                modifier = Modifier,
                text = label,
                selectedChipIndex = chip,
                index = index,
                isSelected = chip == index,
                onSelectionChanged = { _, i -> chip = i }
            )
        }
    }
    WrappedChipsList(chips = listOf(ClickableChipModel("Tag 1"), ClickableChipModel("Tag 2"), ClickableChipModel("Tag 3")))
}

@Composable
private fun FeedbackSection() = Section("Progress, rating, badges, empty state") {
    var rating by remember { mutableIntStateOf(3) }
    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        SOCircularProgressIndicator()
        RoundedBadgeWithCount(count = 5, badgeColor = MaterialTheme.colorScheme.primary)
        SOTextBadge(text = "New")
    }
    SOLineProgressBar(modifier = Modifier.fillMaxWidth(), currentProgress = 60, maxProgress = 100)
    RatingBar(initialRating = rating, onRatingChanged = { rating = it })
    // EmptyDataView scrolls itself: give it a bounded height when placed inside another scrolling container.
    EmptyDataView(modifier = Modifier.fillMaxWidth().height(160.dp), text = "Nothing to show")
}

@Composable
private fun LayoutSection() = Section("Cards, lists, labels") {
    HeaderLabel(headerTitle = "Header label")
    SimpleLabelField(label = "Label", value = "Value")
    SoDivider()
    SOFilledCard(modifier = Modifier.fillMaxWidth()) { Text("Filled card", modifier = Modifier.padding(16.dp)) }
    SOMaterialCard(modifier = Modifier.fillMaxWidth()) { Text("Material card", modifier = Modifier.padding(16.dp)) }
    SimpleListItem(title = "List item", subTitle = "Subtitle", dateText = "08 Dec 2026")
}

@Composable
private fun PickersSection() = Section("Date and time pickers") {
    var date by remember { mutableStateOf("") }
    var time by remember { mutableStateOf("") }
    DatePickerField(label = "Date", modifier = Modifier.fillMaxWidth(), value = date, onValueChange = { date = it })
    TimePickerField(label = "Time", modifier = Modifier.fillMaxWidth(), value = time, onValueChange = { time = it })
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SheetsSection() = Section("Bottom sheets and alerts") {
    var shown by remember { mutableStateOf<String?>(null) }
    val close = { shown = null }
    listOf("Generic", "Confirm", "Alert", "Single button", "Info").forEach { name ->
        SOOutlinedButton(modifier = Modifier.fillMaxWidth(), text = name, onClick = { shown = name })
    }
    when (shown) {
        "Generic" -> SOBottomSheet(onDismiss = close) { Text("Any content", modifier = Modifier.padding(24.dp)) }
        "Confirm" -> ConfirmDialogBottomSheet(
            title = "Confirm", description = "Are you sure?", onDismiss = close, onConfirm = close, onCancel = close
        )
        "Alert" -> SOBottomSheetAlert(title = "Alert", description = "Do you want to continue?", onDismiss = close, onSuccess = close, onCancel = close)
        "Single button" -> SOSingleButtonBottomSheetAlert(title = "Done", description = "Saved", onDismiss = close, onButtonClick = close)
        "Info" -> AlertBottomSheet(titleText = "Info", descriptionMsg = "Information message", onSheetClosed = close, onButtonClick = close)
    }
}

@Composable
private fun ServicesSection() = Section("Services (see code)") {
    val context = LocalContext.current
    SOOutlinedButton(
        modifier = Modifier.fillMaxWidth(),
        text = "Log KPI",
        onClick = {
            // KPI logging: screen / action / error helpers from com.so.kpi.
            SampleModuleKpi.action(context, KPIOperationKey.VIEW, SampleModuleKpi.ITEM_SELECTED)
            Toast.makeText(context, "KPI logged", Toast.LENGTH_SHORT).show()
        }
    )
    Text(
        text = "Network: see data/SampleApi + SampleRepositoryImpl (Retrofit + Flow).\n" +
            "Preferences: see data/SamplePreferences (DataStore).\n" +
            "Dialogs: com.so.dialogs.DialogUtils / GeneralSnackBar.",
        style = MaterialTheme.typography.bodySmall
    )
}
