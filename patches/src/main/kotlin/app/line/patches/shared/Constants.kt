package app.line.patches.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    /**
     * LINE: Calls & Messages (Japan build, package jp.naver.line.android).
     *
     * The fingerprints in this repository rely on a few obfuscated field/method names
     * (see scheduledmessage/Fingerprints.kt), which are only verified against 26.19.1.
     * Other versions may fail to match, which makes the patch abort instead of silently
     * patching the wrong method.
     */
    val COMPATIBILITY_LINE = Compatibility(
        name = "LINE",
        packageName = "jp.naver.line.android",
        apkFileType = ApkFileType.APKM, // APKMirror ships LINE as an .apkm bundle.
        appIconColor = 0x06C755,
        targets = listOf(
            AppTarget(
                version = "26.19.1"
            )
        )
    )
}
