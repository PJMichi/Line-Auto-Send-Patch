package app.line.patches.labs

import app.line.patches.scheduledmessage.labConfigGetter
import app.line.patches.shared.Constants.COMPATIBILITY_LINE
import app.line.patches.shared.labsMasterPatch
import app.morphe.patcher.Fingerprint
import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.returnEarly

/*
 * LINE Labs features that are built into the app but switched off by the server for some accounts.
 *
 * These patches only flip the client-side availability flag of LabConfiguration. The feature then shows up in
 * LINE Labs, where it still has to be switched on by the user. Features that need server support
 * may not work for accounts the server does not allow.
 *
 * Intentionally NOT included:
 *  - The "function.premium.common.*" service flags (mute message, sub profiles, "added you", premium block ...).
 *    Those are only reachable while the account is a paying LINE Premium subscriber, and unlocking them would mean
 *    faking the subscription state, which these patches do not do.
 *  - Call recording, call transcription, chat AI and scheduling agent.
 */

private fun labsFeaturePatch(name: String, description: String, fingerprint: Fingerprint) = patch(
    name = name,
    description = description,
    default = false
) {
    compatibleWith(COMPATIBILITY_LINE)

    dependsOn(labsMasterPatch)

    execute {
        fingerprint.method.returnEarly(true)
    }
}

private val EditMessageFingerprint = labConfigGetter(getter = "e", field = "g")
private val ReadReceiptFingerprint = labConfigGetter(getter = "h", field = "h")
private val SilentMessageFingerprint = labConfigGetter(getter = "l", field = "b")
private val ChatFolderFingerprint = labConfigGetter(getter = "d", field = "e")
private val RefineMessageFingerprint = labConfigGetter(getter = "i", field = "d")

@Suppress("unused")
val enableLabsEditMessagePatch = labsFeaturePatch(
    name = "Enable message edit (Labs)",
    description = "Makes the LINE Labs message edit feature available.",
    fingerprint = EditMessageFingerprint
)

@Suppress("unused")
val enableLabsReadReceiptPatch = labsFeaturePatch(
    name = "Enable manual read receipts (Labs)",
    description = "Makes the LINE Labs manual read receipt feature available.",
    fingerprint = ReadReceiptFingerprint
)

@Suppress("unused")
val enableLabsSilentMessagePatch = labsFeaturePatch(
    name = "Enable silent messages (Labs)",
    description = "Makes the LINE Labs silent message feature available.",
    fingerprint = SilentMessageFingerprint
)

@Suppress("unused")
val enableLabsChatFolderPatch = labsFeaturePatch(
    name = "Enable chat folders (Labs)",
    description = "Makes the LINE Labs chat folder feature available.",
    fingerprint = ChatFolderFingerprint
)

@Suppress("unused")
val enableLabsRefineMessagePatch = labsFeaturePatch(
    name = "Enable message refine (Labs)",
    description = "Makes the LINE Labs message refine feature available.",
    fingerprint = RefineMessageFingerprint
)
