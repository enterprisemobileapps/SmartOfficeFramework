package com.so.smartoffice.demo

import ae.compose.components.button.SOPrimaryButton
import ae.compose.theme.SmartOfficeTheme
import android.content.ComponentName
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

// In SmartOffice this class name is registered in ModuleClassNames.Activities.
private const val SAMPLE_MODULE_ACTIVITY = "com.so.samplemodule.SampleModuleActivity"

/** Minimal host that launches the module by class name, the same way SmartOffice does. */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SmartOfficeTheme {
                Box(Modifier.fillMaxSize().padding(24.dp), Alignment.Center) {
                    SOPrimaryButton(text = stringResource(R.string.open_module)) {
                        startActivity(
                            Intent().setComponent(ComponentName(this@MainActivity, SAMPLE_MODULE_ACTIVITY))
                        )
                    }
                }
            }
        }
    }
}
