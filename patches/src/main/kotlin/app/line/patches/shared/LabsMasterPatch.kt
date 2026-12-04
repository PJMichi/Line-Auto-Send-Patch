package app.line.patches.shared

import app.line.patches.scheduledmessage.LabConfigEnabledFingerprint
import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.returnEarly

/**
 * Internal patch (no name, so it is hidden in Morphe Manager).
 *
 * Forces LabConfiguration.isEnabled (the LINE Labs master switch) to true so the Labs entry is shown.
 * Each Labs feature still has its own flag, which is handled by the individual patches.
 */
val labsMasterPatch = patch {
    compatibleWith(Constants.COMPATIBILITY_LINE)

    execute {
        LabConfigEnabledFingerprint.method.returnEarly(true)
    }
}
