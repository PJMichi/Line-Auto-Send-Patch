# LINE Morphe Patches

Morphe patches for **LINE (jp.naver.line.android)**. Verified target: **26.19.1** (versionCode 261910181, arm64-v8a, APKMirror `.apkm`).

## Patches

### Enable scheduled messages (予約送信)
LINE 26.19.1 already ships a complete scheduled-message feature (local DB, server API, UI, notifications),
but it is hidden behind server-side flags. This patch forces three client-side checks to `true`:

| Class (26.19.1)  | Method | Meaning |
|------------------|--------|---------|
| `nh5/k1`         | `e0()` | service config `function.premium.common.chat.message_scheduling` |
| `nh5/y0`         | `f()`  | LINE Labs master switch (`isEnabled`) |
| `nh5/y0`         | `j()`  | LINE Labs `isScheduledMessageEnabled` |

Classes are found through their `toString()` string constants, so only the getter and field names
(`e0`/`Y`, `f`/`a`, `j`/`k`) are version-pinned. If a different version is patched, the fingerprint
fails to match and the patch aborts instead of patching the wrong method.

### LINE Labs feature patches (all optional, off by default)
LINE Labs flags are free beta features that the server enables per account. Each patch flips the client-side
availability flag in `nh5/y0` (LabConfiguration); the feature then appears in LINE Labs where you still have to
switch it on. Features that depend on the server may not work on accounts the server does not allow.

| Patch | LabConfiguration getter (26.19.1) |
|-------|-----------------------------------|
| Enable message edit (Labs) | `e()` -> field `g` |
| Enable manual read receipts (Labs) | `h()` -> field `h` |
| Enable silent messages (Labs) | `l()` -> field `b` |
| Enable chat folders (Labs) | `d()` -> field `e` |
| Enable message refine (Labs) | `i()` -> field `d` |

All of them depend on a hidden internal patch that forces the Labs master switch (`f()` -> field `a`).

### Deliberately not included
The `function.premium.common.*` service flags (mute message, sub profiles, "added you", premium block, ...) are only
used while the account is a paying LINE Premium subscriber (`el3.b.y()`), so enabling them would require faking
the subscription state. That is not done here.

**Limitations**
- Scheduled messages are registered on LINE's server. If the server refuses the account, scheduling will fail
  even though the UI is visible. This is not something a client patch can fix.
- After patching, look for the scheduled-message toggle in LINE Labs (設定 → LINE Labs). Menu names are not verified on a device.
- The patched app is re-signed, so it cannot be installed over the official one and Google/LINE sign-in
  integrity checks may behave differently. Using a modified client may violate LINE's terms of service.

## Build the .mpp (no local setup)
1. Create a new GitHub repository and upload the contents of this folder (including the hidden `.github` folder).
2. Open the **Actions** tab, pick **Build .mpp**, and run it (it also runs on every push).
3. When it finishes, download the `line-patches-mpp` artifact. It contains `patches-1.0.0.mpp`.
4. Load that file in Morphe Manager as a local patch bundle.

The workflow authenticates to GitHub Packages with the built-in `GITHUB_TOKEN`, so no personal access token is needed.
To build locally instead, you need a GitHub PAT with `read:packages` (see the Morphe docs) and run
`./gradlew :patches:buildAndroid`.

> Not compiled or run on a device yet: written against morphe-patcher 2.8.2 and checked statically
> (fingerprints were verified against the real `classes10.dex`). If the first CI run reports a compile error,
> send me the log and I will fix it.
