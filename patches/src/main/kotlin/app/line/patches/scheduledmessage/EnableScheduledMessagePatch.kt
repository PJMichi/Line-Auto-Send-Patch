package app.line.patches.scheduledmessage

import app.line.patches.shared.Constants.COMPATIBILITY_LINE
import app.line.patches.shared.labsMasterPatch
import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.returnEarly

@Suppress("unused")
val enableScheduledMessagePatch = patch(
    name = "Enable scheduled messages",
    description = "Force-enables the scheduled message (予約送信) feature that is already " +
        "built into LINE but hidden by server-side flags. " +
        "The server may still reject scheduling for accounts that are not eligible.",
    default = true
) {
    compatibleWith(COMPATIBILITY_LINE)

    dependsOn(labsMasterPatch)

    execute {
        // Premium path: "function.premium.common.chat.message_scheduling".
        ServiceConfigScheduledMessageFingerprint.method.returnEarly(true)

        // LINE Labs path (no premium needed): the Labs scheduled message toggle.
        LabConfigScheduledMessageFingerprint.method.returnEarly(true)
    }
}
