package app.line.patches.scheduledmessage

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.fieldAccess
import com.android.tools.smali.dexlib2.Opcode

/*
 * Verified against LINE 26.19.1 (versionCode 261910181).
 *
 * Classes are located through the string constants of their (data class) toString(),
 * so obfuscated class names (nh5/k1, nh5/y0 in 26.19.1) are never hard coded.
 *
 * The only obfuscated names that are pinned are the getter names and the backing field names.
 * Every getter fingerprint also requires the exact field read, so if a future version
 * renames something the patch fails to match rather than patching a different flag.
 */

// ---------------------------------------------------------------------------------------------
// Server driven "premium" service configuration (nh5/k1 in 26.19.1).
//
// Parsed from the key "function.premium.common.chat.message_scheduling".
// ---------------------------------------------------------------------------------------------

/** toString() of the service configuration class. Only this class has both strings. */
internal object ServiceConfigToStringFingerprint : Fingerprint(
    name = "toString",
    returnType = "Ljava/lang/String;",
    parameters = listOf(),
    strings = listOf(
        ", isScheduledMessageEnabled=",
        ", minScheduledMessageLeadTimeMinutes="
    )
)

/** `boolean e0() { return this.Y; }` -> isScheduledMessageEnabled */
internal object ServiceConfigScheduledMessageFingerprint : Fingerprint(
    classFingerprint = ServiceConfigToStringFingerprint,
    name = "e0",
    returnType = "Z",
    parameters = listOf(),
    filters = listOf(
        fieldAccess(
            opcode = Opcode.IGET_BOOLEAN,
            definingClass = "this",
            name = "Y"
        )
    )
)

// ---------------------------------------------------------------------------------------------
// LINE Labs configuration (nh5/y0 "LabConfiguration" in 26.19.1).
// ---------------------------------------------------------------------------------------------

/** toString() of LabConfiguration. */
internal object LabConfigToStringFingerprint : Fingerprint(
    name = "toString",
    returnType = "Ljava/lang/String;",
    parameters = listOf(),
    strings = listOf(
        "LabConfiguration(isEnabled=",
        ", isScheduledMessageEnabled="
    )
)

/** `boolean f() { return this.a; }` -> isEnabled (master switch of LINE Labs) */
internal object LabConfigEnabledFingerprint : Fingerprint(
    classFingerprint = LabConfigToStringFingerprint,
    name = "f",
    returnType = "Z",
    parameters = listOf(),
    filters = listOf(
        fieldAccess(
            opcode = Opcode.IGET_BOOLEAN,
            definingClass = "this",
            name = "a"
        )
    )
)

/** `boolean j() { return this.k; }` -> isScheduledMessageEnabled */
internal object LabConfigScheduledMessageFingerprint : Fingerprint(
    classFingerprint = LabConfigToStringFingerprint,
    name = "j",
    returnType = "Z",
    parameters = listOf(),
    filters = listOf(
        fieldAccess(
            opcode = Opcode.IGET_BOOLEAN,
            definingClass = "this",
            name = "k"
        )
    )
)

/**
 * Builds a fingerprint for a boolean getter of LabConfiguration that returns the given backing field.
 * Verified against 26.19.1: getter -> field is e=g, h=h, l=b, d=e, i=d.
 */
internal fun labConfigGetter(getter: String, field: String) = Fingerprint(
    classFingerprint = LabConfigToStringFingerprint,
    name = getter,
    returnType = "Z",
    parameters = listOf(),
    filters = listOf(
        fieldAccess(
            opcode = Opcode.IGET_BOOLEAN,
            definingClass = "this",
            name = field
        )
    )
)
