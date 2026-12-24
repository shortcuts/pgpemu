# AGENTS.md

## Scope

This repository targets **ESP32-C3** firmware built with **ESP-IDF v5.4.1**. The device implements **Bluetooth Low Energy (BLE)** pairing and behavior compatible with **Android** clients. The firmware **emulates the Pokémon GO Plus accessory**. This is non-negotiable: if a change weakens BLE fidelity, timing, or state accuracy, do not merge it.

## Tooling

* **Editor**: neovim. Anything else is rejected.
* **Build**: use the CLI only, never the VSCode ESP-IDF extension. Run `make build` to compile and `make clean` to fullclean. Verify every change builds before calling it done.
* **Device access**: ask the maintainer once per session before you use the ESP or the phone. Without a yes, the maintainer flashes and tests on-device.
  * The maintainer performs every Pokémon GO step.
  * The serial port changes after `make flash`.
  * Never run `make smoke-test`.
* **adb (wiki screenshots)**: the maintainer allows a wiki-screenshot task to drive the attached phone for the screenshots only. Allowed commands:
  * `adb exec-out screencap -p` to capture a screen.
  * `adb shell input tap`, `swipe` and `keyevent` to move between app tabs.
  * `adb shell monkey` or `am start` to launch `com.pgpemu.companion`.
  * Method: run `make screenshot` (`scripts/screenshot_wiki.py`). It needs Pillow, the app installed and connected to a device, and the phone in the light theme with the app theme on "System default". It crops the status bar and tab bar and writes 540x955 files. Use the light theme. Remove real device addresses and other personal data before saving to `docs/wiki/screenshots/`.
  * `make companion-install` or `adb install` to put the current companion build on the phone when the app is missing.
  * After the same yes, an agent may also run `adb logcat`, `adb shell dumpsys bluetooth_manager`, `make companion-start`, `make flash` and `make monitor`.
  * Any other adb command (push, shell writes) needs a new explicit instruction.
* **Formatting**: clang-format with project config. If formatting churn obscures diffs, you did it wrong.

## Architecture Rules

* Single-responsibility modules. BLE, storage, timing, and game-protocol logic are isolated.
* No dynamic allocation in hot paths. Heap churn breaks timing.
* ISR code is minimal. If it grows, refactor.
* State machines are explicit. Implicit state is banned.

## Logging and Debug

* Logs are concise and structured.
* No logs in tight loops.
* Debug features are compile-time gated.

## Testing

* Unit tests for protocol encoding/decoding.
* Control Service wire vectors: `protocol/control_vectors.txt` feeds the firmware PC test and `ControlWireVectorsTest.kt`. Change the fixture with the Control Service.
* PC tests include the real firmware `.c`; never re-declare firmware code in a test.
* On-device integration tests for pairing and reconnection: `make smoke-test` is the maintainer's on-device pairing, reconnect and Control Service check. Agents never run it.
* Packet captures are the source of truth. If tests disagree with captures, tests are wrong.

## Code Review Bar

* BLE correctness > performance > readability.
* If you cannot explain a timing choice, remove it.
* Workarounds without root-cause analysis are rejected.

## Contribution Discipline

* Small, atomic commits.
* Commit messages state *what* and *why*.
* Breaking changes require migration notes.

## Decision Authority

* The maintainer has final say. If a change risks BLE parity or Android stability, the answer is no.

## Documentation Maintenance Policy

Work is NOT complete until affected docs are updated. These files must stay in sync with the code:

| File | Update when |
|------|-------------|
| `AGENTS.md` (this file) — Key Modules table | Adding, removing, or renaming a firmware module under `pgpemu-esp32/main/` |
| `docs/development.md` | Changing the toolchain, `secrets.csv` format, battery options, or build and flash steps |
| `docs/testing.md` | Changing how PC tests run or where fixtures live |
| `docs/architecture.md` | Changing module layering, the connection/handshake flow, or the Control Service protocol |
| `README.md` — Features | Adding or removing a user-visible feature. Keep it short and link to the wiki. |
| `docs/wiki/<page>.html` | Adding or changing any user-visible companion app or device behavior |
| `docs/wiki/changelog.html` | Any release with user-visible changes |
| `CONTEXT.md` | Introducing or renaming a domain term (Control Service, Device Profile, ...) |

Rules:

* Doc changes go in the same commit as the code change, not a follow-up.
* Deleted feature/module → remove it from every table above.
* README.md and the wiki are user-facing. Developer detail goes in `AGENTS.md`, `CONTRIBUTING.md`, or `docs/` (`architecture.md`, `development.md`, `testing.md`). Never duplicate wiki content in `README.md`.

## Pre-Commit Validation

Work is NOT complete until format, build, and tests pass. Run after every set of edits, not just at the end. The `verify` skill (`.claude/skills/verify/SKILL.md`) lists the commands.

```bash
make format
make build
make test              # PC unit tests
make companion-format  # when companion-app/ changed
make companion-test    # when companion-app/ changed
make companion-lint    # when companion-app/ changed
```

* Fix every error at its root cause. Suppress only genuine false positives, with an inline comment explaining why.
* Never batch-suppress (no file-wide suppressions).
* Never add co-authoring or "Claude-Sessions" trailers to commits.

## Key Modules

| Module | Responsibility |
|--------|----------------|
| `pgp_gatts.c` | BLE GATT server: Pokémon GO Plus services, handshake exchange, notifications |
| `pgp_gatts_debug.c` | Maps a GATT handle to its characteristic name for logs |
| `pgp_handshake_multi.c` | Up to 4 simultaneous connections: conn_id → profile map, cert/recon state, session-key cache |
| `pgp_handshake.c` / `pgp_cert.c` | Handshake crypto and certificate handling |
| `pgp_control.c` | Custom Control Service (Command/Response/Event characteristics) for the Companion App, bonded link only |
| `pgp_ota.c` | OTA firmware update over the Control Service: arm window, receive session, image validation, rollback confirm timer |
| `pgp_gap.c` / `pgp_bluetooth.c` | Advertising, pairing/bonding, BLE stack init |
| `pgp_adv_state.c` | Pure advertising state machine and retry backoff (PC-tested) |
| `pgp_led_pattern.c` / `led_output.c` | Status LED (GPIO 8): pure pattern table and priority list (PC-tested), driven by a 50 ms `esp_timer` in `led_output.c` |
| `pgp_led_handler.c` | Parses LED patterns from the game into events |
| `forget_pairings.c` | Forget Pairings: RTC flag set by the app opcode or a 10 s button hold, `nvs` erased on the next boot; secrets stay |
| `button_input.c` | BOOT button (GPIO 9) at run time: short press toggles advertising, 3 s hold arms the OTA window, 10 s hold forgets pairings |
| `setup_button.c` | Reads the BOOT button (GPIO 9) once at boot and reports whether it is held; `pgpemu.c` uses it to continue startup |
| `pgp_autobutton.c` | Per-profile autospin/autocatch button simulation |
| `known_devices.c` | Known Device index in NVS (`known_devs`, up to 15 records): touch at handshake done, least-recently-seen eviction with keys, settings and bond, rename, forget (PC-tested) |
| `config_storage.c` / `config_secrets.c` / `nvs_helper.c` / `settings.c` | NVS persistence for Global/Device Settings and Session Secrets (`config_secrets.c` also writes them for the Control Service's PROVISION_SECRETS) |
| `crash_report.c` | Crash Report: reads the last panic's core dump once at boot, keeps a compact summary in RAM for GET_CRASH_REPORT, erases it on CLEAR_CRASH_REPORT (PC-tested) |
| `battery.c` | Optional ADC battery monitor (`CONFIG_PGPEMU_BATTERY_ENABLED`, default off): percent/mV for the Battery Service and GET_BATTERY; `battery_mv_to_percent` is PC-tested |
| `lifetime_stats.c` | Lifetime Stats: per Known Device event counters in NVS, flushed in batches (every 16 events, on disconnect, before restart) |
| `stats.c` / `log_tags.c` | Runtime (session) stats and log tags |
| `buf_writer.c` | Bounds-checked string builder for debug dumps into fixed buffers; appends no-op past the end |

Architecture details: docs/architecture.md. Domain vocabulary: CONTEXT.md.

## Companion App (Kotlin/Android)

The `companion-app/` directory is a separate Kotlin/Jetpack Compose Gradle project (package `com.pgpemu.companion`). Use `make companion-*` targets (see Makefile) to build, install, format, and test it.

* Rules: [docs/companion-code-style.md](docs/companion-code-style.md), [docs/companion-testing.md](docs/companion-testing.md).
* Work is NOT complete until `make companion-test` and `make companion-lint` pass. Run it after every set of edits, not just at the end.
* User-facing Compose text must use `stringResource()`. The `HardcodedComposeString` lint rule (module `companion-app/lint/checks`) enforces it as an error.
* Fix every lint/build error before declaring done. Never suppress lint errors; if a rule is a genuine false positive, add an inline comment explaining why.
* Doc changes go in the same commit as the code change, not a follow-up.
* Never add co-authoring or "Claude-Sessions" trailers to commits.

## Website (GitHub Pages)

Static documentation site at `docs/wiki/`, served at `pgpemu.shrtcts.fr` via GitHub Pages. Deployed automatically on push to `main` by `.github/workflows/pages.yml`. Run locally with:

```bash
make wiki-serve   # http://localhost:8080
```

### Structure

| File | Purpose |
|------|---------|
| `docs/wiki/index.html` | Home page: what PGPemu is, what you need, questions |
| `docs/wiki/getting-started.html` | Setup tutorial |
| `docs/wiki/install.html` | Install and update the firmware with a browser flasher (manifest and binaries in `docs/wiki/firmware/`, generated at deploy by `pages.yml`, not committed) |
| `docs/wiki/hardware.html` | Which board to buy, wiring, power, printable case |
| `docs/wiki/tasks.html` | Guides hub. Links the goal-based how-to pages below |
| `docs/wiki/connect.html` | Pairing the companion app and the device with Pokémon GO |
| `docs/wiki/setup-device.html` | Load secrets into a device that has none |
| `docs/wiki/several-accounts.html` | Share one device between accounts |
| `docs/wiki/move-to-a-new-phone.html` | Move a device to a new phone |
| `docs/wiki/update-firmware.html` | Update the firmware from the app |
| `docs/wiki/pairing-assistant.html` | Skip the Bluetooth pairing prompt |
| `docs/wiki/game-monitor.html` | Alerts when Pokémon GO reports a problem |
| `docs/wiki/profiles.html` | Autospin / Autocatch per device profile |
| `docs/wiki/settings.html` | Advertising, max connections, log level, status light, theme, language |
| `docs/wiki/diagnostics.html` | Status, crash report, diagnostics dumps, danger zone |
| `docs/wiki/faq.html` | Staying connected, light meaning, account risk, phone compatibility |
| `docs/wiki/troubleshooting.html` | Connection and usage problems |
| `docs/wiki/changelog.html` | User-facing curated changelog |
| `docs/wiki/privacy.html` | Privacy policy |
| `docs/wiki/acknowledgements.html` | Open-source credits |
| `docs/wiki/theme.css` | Colors, fonts and line style of the whole site |
| `docs/wiki/style.css` | Layout of every page except the home page |
| `docs/wiki/home.css` | Layout of the home page |
| `docs/wiki/wiki-init.js` | Injects the sidebar nav, search, and heading anchors into every page at runtime |
| `docs/wiki/sitemap.xml` | Lists every real wiki page for search engines; add new pages here |
| `docs/wiki/robots.txt` | Allows crawling and points to `sitemap.xml` |

### Maintaining content

Follow `docs/wiki/CONTRIBUTING.md` for page structure, nav ordering, and writing style. Wiki pages are for **app and device users, not developers** — no code symbols, opcode names, firmware internals, or build/contribution instructions.

- New user-visible companion app or device behavior → update the matching wiki page. Add a new page only if the change doesn't fit any existing one, and add it to the `items` array of its group in `NAV_ITEMS` in `docs/wiki/wiki-init.js`.
- Wiki prose must pass the audience test in `docs/wiki/CONTRIBUTING.md`: could a non-technical user understand every sentence? If not, rewrite.
- No external resources beyond the DocSearch CDN script/stylesheet already in use — no other CDN fonts or JS libraries. One exception: the pinned ESP Web Tools script from unpkg, on `install.html` only.
