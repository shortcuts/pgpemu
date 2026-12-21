---
name: verify
description: Use before committing a change, to run the checks that cover it and catch the usual mistakes.
---

# verify

Run the checks that cover the change, fastest first. Fix the first failure before you run the next check.

| Check | Command |
| --- | --- |
| Format | `make format` |
| Firmware PC tests and script tests, about 10 s | `make test` |
| One firmware test | `./run_tests.sh <name>` |
| Firmware build (ESP-IDF v5.4.1) | `make build` |
| Companion app | `cd companion-app && ./gradlew test :app:lintRelease` |

## Watch for

- A change to `protocol/` runs both the firmware tests and the companion tests: they read the same vectors.
- The companion app needs JDK 17.
- Run `make flash`, `monitor` or `smoke-test` only with the device plugged in, when the owner asks.
- `./gradlew ktlintCheck` already fails on `main` (`SecretsCsv.kt`). CI does not run it.

**Reply:** each command you ran and whether it passed.
