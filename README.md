# homage-launcher

An Android home screen that works like a Linux terminal. No icons, no widgets: type an app's name to open it, or a command that starts with a dot.

The app calls itself "term" on the phone, and its ID is `com.homage.term`.

<img src="screenshot.png" width="300" alt="The launcher showing a sum and a spinning ASCII donut in a terminal, with the prompt at the bottom">

```text
admin@s25:~$ .calc 18*1.0825
= 19.485
admin@s25:~$ .timer 10m
timer 10:00 started (it shows under the music)
```

**[Download homage-launcher-3.28.apk](https://github.com/raconcop/homage-launcher/raw/main/homage-launcher-3.28.apk)** (under 1 MB)

## Before you install

- Needs **Android 10 or newer**. It was made for a Samsung Galaxy S25 and has only been used there. Other phones should work, but a few things are Samsung-specific (see [Made for one phone](#made-for-one-phone)).
- The original source is lost. This repo has the APK and [decompiled code](decompiled) you can read, but not build.
- **Uninstalling deletes your note, to-dos, aliases and history.** There is no export or backup.

## Install

### On the phone

1. Download the APK above on your phone and open it.
2. Allow your browser to install unknown apps if Android asks.
3. Open **term**, type `.home` and choose it as your home app.

### Or from a computer

1. Turn on [USB debugging](https://developer.android.com/studio/debug/dev-options) and connect the phone.
2. Get [Android platform-tools](https://developer.android.com/tools/releases/platform-tools) and run:

```text
adb install homage-launcher-3.28.apk
adb shell cmd package set-home-activity com.homage.term
```

To check the download first, its SHA-256 should be:

```text
322c9a51910da91d705f9cbe1542adcf47242cf05e679ae286b2e9c33b678492
```

**To go back to your old home screen:** Settings > Apps > Default apps > Home app. Do this before uninstalling.

## Permissions

Everything here is optional. Without a permission, only that feature stops working. The app does **not** ask for location or Bluetooth by itself, so allow those by hand under Settings > Apps > term > Permissions.

| For | Allow |
|---|---|
| Weather | Location |
| Car mode, Bluetooth notices | Nearby devices |
| Music, Maps directions, timers on the home screen | Notification access |
| `.running`, `.screentime` | Usage access |
| `.dnd` | Do Not Disturb access |
| `.termux` | Termux permission, plus `allow-external-apps = true` in `~/.termux/termux.properties` |
| Private DNS guard | Computer only, see below |

`.music`, `.screentime` and `.dnd` open the right settings page for you. If Android says a setting is restricted, open Settings > Apps > term > ⋮ > **Allow restricted settings**, then try again.

Or set them from a computer. Run only the lines you want:

```text
adb shell pm grant com.homage.term android.permission.ACCESS_COARSE_LOCATION
adb shell pm grant com.homage.term android.permission.ACCESS_FINE_LOCATION
adb shell pm grant com.homage.term android.permission.BLUETOOTH_CONNECT
adb shell cmd notification allow_listener com.homage.term/com.homage.term.MediaListener
adb shell appops set com.homage.term GET_USAGE_STATS allow
adb shell cmd notification allow_dnd com.homage.term
```

**Private DNS guard.** Only useful if you set a private DNS provider, such as AdGuard, in Android. When a wifi network has no working internet, it switches private DNS to automatic so sign-in pages can load, and switches back when you leave that wifi. It needs a powerful permission that can change system settings, so skip it if you don't need it:

```text
adb shell pm grant com.homage.term android.permission.WRITE_SECURE_SETTINGS
```

## Using it

- **App names need no dot.** If only one app matches, it opens at once, without Enter.
- **Commands start with a dot.** They run as soon as only one matches, so `.cl` runs `.clear`.
- **Swipe up** from the top half for the app list, or from the bottom half for the keyboard.
- **Swipe left to right** for a private note, **right to left** for the camera.
- **Long-press the prompt** to bring back earlier commands.

| Command | What it does |
|---|---|
| `.help` | List every command |
| `.ls` | App list; tap to open |
| `.open` `.info` `.uninstall` + app | Open an app, show its info, or uninstall it |
| `.rename <app> = <name>` | Change how an app is shown |
| `.alias m=open maps` | Make a shortcut, used as `.m` (`.unalias m` removes it) |
| `.search` `.yt` `.maps` + text | Search DuckDuckGo, YouTube or Google Maps |
| `.settings [wifi, bt, apps, display, battery, sound, dev]` | Open a settings page |
| `.note` `.n <text>` `.todo` | Private note, add a to-do, list to-dos |
| `.timer 10m` | Start a timer (`90s`, `1h30m`, `1:30`, or minutes) |
| `.pomodoro [min]` | Focus timer that locks the launcher until you type `pomodoro` |
| `.calc` | Math: `+ - * / % ^ ( )` |
| `.weather` | Weather with an animated ASCII picture |
| `.battery` `.running` `.screentime` | Charging details, recent apps, today's screen time |
| `.ip` `.netlog` | Network details, recent wifi and Bluetooth events |
| `.car [on, off, auto]` | Bigger text and app buttons for driving |
| `.termux <cmd>` | Run a Linux command in [Termux](https://termux.dev) |
| `.theme` | `homage`, `mono` or `homage-minimal` |
| `.font` | `mono`, `phone`, `jetbrains`, `plex`, `ubuntu`, `fira`, `hack` |
| `.flash` `.dnd` `.camera` `.wallpaper` `.music` | Flashlight, do not disturb, camera, wallpaper, music |
| `.donut` | Spinning ASCII donut |

## Made for one phone

These are fixed in the app and can't be changed without the source:

- The prompt always says `admin@s25`.
- Automatic car mode looks for a Bluetooth device with "BMW" in its name. For other cars, use `.car on`.
- Car buttons are Maps, Spotify, Phone and BimmerLink. Ones you don't have are left out.
- Weather is in Fahrenheit and mph.
- `.cache` and `.wallpaper` open Samsung pages where available, and standard Android ones elsewhere.
- Timers and stopwatches show up only from the Samsung or Google Clock app.

## Known problems

- The pomodoro only runs while the launcher is on screen, so it won't buzz with the screen off or in another app.
- After a crash it says to run `crashlog`. The command is `.crashlog`.

## Privacy

- The app contacts one server itself, `api.open-meteo.com`, for weather. It sends your location rounded to about 100 m. City names come from Android's geocoder.
- Searches open in your browser or the matching app.
- Notification access lets an app see every notification. The code reads only Maps and Clock text, and which apps have ongoing notifications. None of it is sent anywhere.
- The private note is blocked from screenshots but is not encrypted.
- No ads, analytics or tracking were found in the code. You can check in [decompiled](decompiled), and in [manifest.txt](manifest.txt) for permissions.

## Files

- `homage-launcher-3.28.apk`: the app
- `decompiled/`: readable code, for looking only
- `manifest.txt`, `resources.txt`: decoded app details
- `tools/`: the scripts that made the decompiled code
- [FONTS.md](FONTS.md): licences of the bundled fonts

## License

[MIT](LICENSE). The bundled fonts keep their own licences, listed in [FONTS.md](FONTS.md).
