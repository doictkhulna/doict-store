package com.doict.storeledger

/**
 * App configuration.
 *
 * IMPORTANT: change BASE_URL below to point at your actual server before
 * building a release version of this app.
 *
 *   - Android Emulator, testing against XAMPP on your own PC:
 *       "http://10.0.2.2/store_management/"
 *       (10.0.2.2 is the emulator's special alias for your computer's localhost)
 *
 *   - Physical phone, same Wi-Fi as your PC, testing against XAMPP:
 *       "http://<your-pc-lan-ip>/store_management/"
 *       e.g. "http://192.168.1.42/store_management/"
 *       (Also add that IP to network_security_config.xml — see the comment there.)
 *
 *   - Real deployment on a live web server:
 *       "https://yourdomain.com/store_management/"
 *       (Recommended: serve over HTTPS once it's public.)
 */
object Config {
    const val BASE_URL = "http://10.0.2.2/store_management/"
}
