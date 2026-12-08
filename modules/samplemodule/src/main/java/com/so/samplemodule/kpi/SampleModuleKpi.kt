package com.so.samplemodule.kpi

import android.content.Context
import com.so.kpi.logActionKpi
import com.so.kpi.logErrorKpi
import com.so.kpi.logScreenKpi

/** Every screen view, user action and error of the module must be logged through here. */
object SampleModuleKpi {
    /** Placeholder: DEWA registers the real key in KPIGeneralConstants.KPIModuleKey when merging. */
    const val MODULE_KEY = "SAMPLE_MODULE"

    const val MODULE_OPENED = "Sample module opened"
    const val LIST_REFRESHED = "Sample list refreshed"
    const val ITEM_SELECTED = "Sample item selected"
    const val LOAD_FAILED = "Sample list load failed"

    fun screen(context: Context, operationKey: String, remarks: String) =
        context.logScreenKpi(MODULE_KEY, operationKey, remarks)

    fun action(context: Context, operationKey: String, remarks: String) =
        context.logActionKpi(MODULE_KEY, operationKey, remarks)

    fun error(context: Context, operationKey: String, remarks: String) =
        context.logErrorKpi(MODULE_KEY, operationKey, remarks)
}
