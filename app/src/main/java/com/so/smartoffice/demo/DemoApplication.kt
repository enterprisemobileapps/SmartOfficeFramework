package com.so.smartoffice.demo

import android.content.pm.ApplicationInfo
import com.so.controller.AppBuildConfig
import com.so.controller.AppBuildConfigProvider
import com.so.controller.AppStatusApplication
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

/**
 * Mirrors the SmartOffice host: provides the build configuration required by the controller
 * and starts Koin once. Module Koin modules are loaded by their entry activity.
 */
class DemoApplication : AppStatusApplication() {
    override fun onCreate() {
        // Must be set before super.onCreate(): the controller reads it during startup.
        AppBuildConfigProvider.instance = object : AppBuildConfig {
            override val isDebug = (applicationInfo.flags and ApplicationInfo.FLAG_DEBUGGABLE) != 0
            override val buildType = "Development"
            override val deviceType = "Android"
            override val releaseDate = ""
            override val buildDate = ""
            override val useOrigoSDK = false
        }
        super.onCreate()
        startKoin { androidContext(this@DemoApplication) }
    }
}
