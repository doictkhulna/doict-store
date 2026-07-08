# Store Ledger — Android App

A native Android app that wraps your Store Ledger site (the PHP/MySQL system)
in a proper app shell: your own app icon and splash screen, persistent login
(cookies survive app restarts), pull-to-refresh, in-app back navigation, and
a clean offline screen when there's no connection.

## Getting an actual installable .apk file

I can't compile the APK myself (no Android build tools or internet access
where I run), so here are two real ways to get one — pick whichever is
easier for you.

### Option A — GitHub builds it for you, no install required (~10 minutes)

This repo already includes `.github/workflows/build-apk.yml`, which tells
GitHub to compile the app automatically. All you need is a free GitHub
account.

1. **First, set your site's URL** — this matters most since you're installing
   on a real phone, not the emulator. Edit
   `app/src/main/java/com/doict/storeledger/Config.kt` and change `BASE_URL`
   to an address your *phone* can actually reach:
   - If your site only runs locally via XAMPP on your PC: find your PC's
     LAN IP (Windows: `ipconfig`, look for "IPv4 Address") and use
     `http://<that-ip>/store_management/`, e.g. `http://192.168.1.42/store_management/`.
     Your phone must be on the **same Wi-Fi** as that PC. You also need to
     add that same IP to `app/src/main/res/xml/network_security_config.xml`
     (uncomment/edit the example `<domain>` line already in that file) —
     otherwise Android will block the plain-HTTP connection.
   - If your site is hosted somewhere public (a real domain), use
     `https://yourdomain.com/store_management/` instead — no extra config
     needed, and this is the only option that works away from home Wi-Fi.
   - See the comments inside `Config.kt` for more detail.
   - You can also skip this for now, upload everything, then edit both
     files directly on GitHub afterward (click the file → pencil icon →
     edit → **Commit changes**) — every commit triggers a fresh automatic
     rebuild.
2. Go to [github.com](https://github.com) → sign up / log in (free).
3. Click the **+** in the top-right → **New repository**. Name it anything
   (e.g. `store-ledger-app`), leave it **Public** or **Private**, don't add
   a README, click **Create repository**.
4. On the new repo's page, click **uploading an existing file**.
5. Open this `storeledger-android` folder on your computer, select
   *everything inside it* (all files and folders), and drag them into the
   GitHub upload box. Wait for the upload list to populate, then click
   **Commit changes**.
6. Click the **Actions** tab at the top of the repo. You should see a
   workflow run called "Build Debug APK" already running (or starting
   within a few seconds) — click it and wait for the green checkmark
   (2–4 minutes).
7. Once it's green, scroll down to **Artifacts** and click
   **store-ledger-debug-apk** to download a zip containing your `.apk`.
8. Transfer that `.apk` to your phone (email it to yourself, upload to
   Google Drive, or use a USB cable) and tap it on your phone to install.
   You'll need to allow "Install unknown apps" for whichever app you used
   to open it — Android will prompt you the first time.

This produces a **debug build** — perfectly installable and usable on your
own phone, just not signed for the Play Store. That's fine for personal use.

### Option B — Build it yourself in Android Studio (if you already have, or want, a dev setup)

See the "How to build it" section further down. This is the better route
if you plan to keep developing the app, or want a signed release build for
the Play Store.

## Before you build: set your site's URL

Open `app/src/main/java/com/doict/storeledger/Config.kt` and change `BASE_URL`:

```kotlin
object Config {
    const val BASE_URL = "http://10.0.2.2/store_management/"
}
```

- **Testing on the Android Emulator against XAMPP on your own PC:**
  leave it as `http://10.0.2.2/store_management/` — `10.0.2.2` is the
  emulator's special address for "your computer's localhost."
- **Testing on a real phone, same Wi-Fi as your PC:**
  use your PC's LAN IP, e.g. `http://192.168.1.42/store_management/`.
  You'll also need to add that IP to
  `app/src/main/res/xml/network_security_config.xml` (there's a commented
  example line already in that file) — Android blocks plain HTTP to
  unlisted addresses by default.
- **Once the site is live on a real domain:**
  use `https://yourdomain.com/store_management/`. HTTPS is always allowed,
  no extra config needed.

## How to build it

1. Install **Android Studio** (free, from developer.android.com) if you don't have it.
2. Open Android Studio → **Open** → select this `storeledger-android` folder.
3. Let it sync (Android Studio will download the Android Gradle Plugin, Kotlin,
   and the exact Gradle version this project needs — this requires an internet
   connection the first time). If it prompts about the Gradle wrapper, choose
   the option to let it regenerate/download it — that's expected the first
   time you open a project like this.
4. Pick a device: either a phone plugged in via USB with "USB debugging"
   enabled (Settings → About phone → tap "Build number" 7 times, then
   Settings → Developer options → USB debugging), or a virtual device via
   **Tools → Device Manager → Create Device**.
5. Click the green **Run ▶** button.

That's it — the app installs and opens straight to your site's login page.

## Building a release APK to share/install directly

**Build → Generate Signed Bundle / APK → APK**, follow the wizard to create
(or reuse) a signing key, choose **release**, and Android Studio will output
an installable `.apk` you can send to people or upload to the Play Store
(as an AAB, which the same wizard can also produce).

## What's included

```
storeledger-android/
├── app/
│   ├── build.gradle                     App-level build config
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/doict/storeledger/
│       │   ├── MainActivity.kt          WebView shell: login persistence,
│       │   │                            pull-to-refresh, back button,
│       │   │                            progress bar, offline screen
│       │   └── Config.kt                <-- site URL lives here
│       └── res/
│           ├── layout/activity_main.xml
│           ├── values/{colors,themes,strings}.xml   Matches the site's
│           │                                          ledger color palette
│           ├── drawable/                Splash logo + adaptive icon art
│           │                            (generated from your DoICT logo)
│           ├── mipmap-*/                App icon at every density
│           └── xml/network_security_config.xml
├── build.gradle, settings.gradle, gradle.properties
└── gradle/wrapper/gradle-wrapper.properties
```

## Notes

- **Login sessions persist** across app restarts (WebView's cookie jar is
  saved to disk automatically), so users won't need to sign in every time
  they open the app — same as staying logged into the site in a browser.
- **The app icon and splash screen** were generated from the same DoICT
  logo already used on the website, placed on a ledger-blue plate to match
  the site's branding.
- **File uploads** (if any page ever asks to pick a photo/file) are
  supported via the standard Android file picker.
- **External links** (anything not on your site's domain) open in the
  phone's regular browser instead of inside the app; `tel:` and `mailto:`
  links open the Phone/Email apps.
- I don't have an Android build environment in this session, so this is the
  full project source, not a compiled `.apk` — Android Studio needs to build
  it once on your machine (or a teammate's) as described above.
