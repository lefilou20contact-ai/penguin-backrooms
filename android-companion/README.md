# PROJECT: NULL Companion (Android)

This is the first Android companion build. It stores one personal ntfy topic locally and opens it through Android's normal link handling.

## Current scope
- Android 8.0+ (API 26).
- Local topic preference only.
- Strict HTTPS allow-list: `ntfy.sh`, one simple topic path, no query, fragment or credentials.
- No file browsing, no device control, no background monitoring.
- The in-app push subscription is not implemented yet; this build is a setup companion, not a finished notification client.

## Build
The GitHub Actions workflow builds a debug APK automatically. No local Android Studio setup is required.
