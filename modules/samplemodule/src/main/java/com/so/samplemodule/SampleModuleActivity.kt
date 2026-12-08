package com.so.samplemodule

import ae.compose.theme.SmartOfficeTheme
import android.os.Bundle
import androidx.activity.compose.BackHandler
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.so.samplemodule.presentation.gallery.ComponentGalleryScreen
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.so.base.tilebase.SmartOfficeTileBaseActivity
import com.so.controller.utils.KPIGeneralConstants.KPIOperationKey
import com.so.samplemodule.di.sampleModule
import com.so.samplemodule.kpi.SampleModuleKpi
import com.so.samplemodule.presentation.samplelist.SampleListRoute
import org.koin.core.context.loadKoinModules

/** Entry point of the module. SmartOffice launches it by class name (see ModuleClassNames). */
class SampleModuleActivity : SmartOfficeTileBaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        loadKoinModules(sampleModule)
        if (savedInstanceState == null) {
            SampleModuleKpi.screen(this, KPIOperationKey.VIEW, SampleModuleKpi.MODULE_OPENED)
        }
        setContent {
            SmartOfficeTheme {
                var showGallery by rememberSaveable { mutableStateOf(false) }
                if (showGallery) {
                    BackHandler { showGallery = false }
                    ComponentGalleryScreen(onBack = { showGallery = false })
                } else {
                    SampleListRoute(
                        onBack = { onBackPressedDispatcher.onBackPressed() },
                        onOpenGallery = { showGallery = true }
                    )
                }
            }
        }
    }
}
