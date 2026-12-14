# ATA SmartConnect — Android foundation 0.1.0

This repository is the first buildable Android shell for ATA SmartConnect.

## Locked product decisions
- Android 11+ target device; Xiaomi/MIUI compatibility is a required test target.
- Intended scope: all device traffic.
- Automatic operation after the user grants Android VPN permission, with manual route selection.
- If every configured route fails, return to direct internet.
- Do not store browsing history, destination domains, URLs, or DNS query logs.

## Important current limitation
This first APK is only the UI/build foundation. It does **not** yet create a VPN tunnel or route packets. It must not be presented as a working VPN. The next implementation phase must add one Android `VpnService` and integrate a real packet-forwarding engine (initially sing-box), then test IPv4, IPv6, DNS, UDP/QUIC, reconnects, and fail-open behavior.

## Build
GitHub Actions workflow: `.github/workflows/android-apk.yml`.

The workflow generates the Gradle wrapper, builds a debug APK, and publishes it as an Actions artifact.

## Privacy architecture
- No domain or URL history.
- No analytics SDK or advertising SDK.
- Diagnostics should retain only aggregate route status, latency buckets, and error codes, stored locally and optionally cleared by the user.
- Never bundle public proxy credentials or hard-code third-party servers.
- Direct fallback is the explicitly selected policy; warn that traffic becomes un-tunneled when all routes fail.

## Required next engineering milestone
Implement `VpnService` with a single TUN interface and a single embedded routing engine. Do not start multiple independent VPN apps: Android permits only one active VPN service per user/profile.
