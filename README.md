# TRRRST Watch

**An alternative FOSS android companion app for the new Casio F-B100W**

In the contrast to the bloated adware official app, TRRRST Watch focuses on the actual watch features - simple steps, alarm, settings you need. No online account, telemtry, ads, or proprietary dependencies. The app does not even request the Android `INTERNET` permission, all works fully offline and private! 

It's a result of reverse engineering android bluetooth logs from the original app and prior work by [gshock_api](https://github.com/izivkov/gshock_api), more acknowledgemts below. 

<table>
  <tr>
    <td width="50%"><img src="images/steps.png" alt="Steps and history" width="100%"></td>
    <td width="50%"><img src="images/settings.png" alt="Watch settings" width="100%"></td>
  </tr>
</table>


## Features

- Connect to the watch and synchronize its clock
- Download today's steps, hourly activity, distance, and local daily history
- Configure alarms, one-time/snooze modes and the hourly chime 
- Set home and world time cities, DST behavior, do the swap for home/world time
- Settings options for 12/24-hour display, key sounds, power saving, backlight duration, date order, connection duration, automatic time synchronization
- Configuration for your personal options - step goal, height, weight, countdown timer
- Also when connected can ring based onthe watch's phone finder feature

## Requirements

- Android 8.0 (API 26) or newer
- Bluetooth Low Energy
- Casio F-B100W in any color should work

The app requires Bluetooth/nearby devices permission but does not need internet access at all. 

The F-B100W advertises only briefly. Tap **Connect** in the app first, then hold **C** on the watch for settings and step downloads or briefly press **D** for time sync.


## Manual time sync

Tap **Sync time** in Settings or **Connect** on the Watch tab. In Timekeeping Mode, briefly press **D** and wait for **TIME** to flash. Keep the phone nearby until the watch disconnects. See [Casio’s instructions for immediate time correction](https://support.casio.com/global/en/wat/manual/3589_en/UQIDSYrbwikdka.html).

If you already connected by holding **C**, use **Sync time** in Settings or **Sync & disconnect** on the Watch tab. The app preserves both cities and their daylight saving settings, then sends the phone’s local time. The timestamp on the steps card belongs to the last step sample.

## Install 

[Grab a signed release](https://github.com/taxmeifyoucan/trrrst-watch/releases) right here on github or wait for F-Droid to list it. 

You can also just tune it to your preference and compile it yourself! 

## Build

JDK 17 and the Android SDK (platform 35) are required.

```sh
./gradlew testDebugUnitTest assembleDebug
```

The debug APK is written to:

```text
app/build/outputs/apk/debug/app-debug.apk
```

Install it on a connected device with:

```sh
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

Or copy the produced APK. 

# Acknowledgments

TRRRST Watch builds on public reverse-engineering work by the Casio open-source community:

- [izivkov/gshock_api](https://github.com/izivkov/gshock_api) - the Casio BLE/GATT command family, transport behavior and initial F-B100W model support provided important prior art for this project.
- [taviso/casiosync](https://github.com/taviso/casiosync) — independent analysis of the Casio life log record

The following tools were also useful during protocol research:

- [jadx](https://github.com/skylot/jadx)
- [blutter](https://github.com/worawit/blutter)

## Disclaimer

This is an independent, unofficial project and is not ffiliated with CASIO. CASIO and F-B100W are trademarks of their respective owner. No Casio applicationcode, images, or audio are included.

Use at your own risk. Firmware modification and memory access are not features
of this app. When poking in memory I already soft bricked the watch once, had to take it apart and restart so be careful!  


![](/images/bricked.jpg)

![](/images/board.jpg)

![](/images/sensorwatchcompare.jpg)
