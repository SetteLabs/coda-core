package com.codamusic.core

import platform.Foundation.NSProcessInfo
import kotlin.experimental.ExperimentalNativeApi

/**
 * This implementation is shared by all Apple targets
 * (iosArm64, iosSimulatorArm64, watchosArm64, watchosSimulatorArm64).
 */
@OptIn(ExperimentalNativeApi::class)
class ApplePlatform : Platform {
    override val name: String = "Apple " + NSProcessInfo.processInfo.operatingSystemVersionString
}

actual fun getPlatform(): Platform = ApplePlatform()
