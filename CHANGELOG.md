# Changelog

## [2.1.0](https://github.com/shortcuts/pgpemu/compare/v2.0.0...v2.1.0) (2026-12-10)


### Features

* **companion:** import extractor JSON and default secrets name ([7323ed7](https://github.com/shortcuts/pgpemu/commit/7323ed7d944ad34e8b86e9008cdc3b25d21d672e))

## [2.0.0](https://github.com/shortcuts/pgpemu/compare/v1.0.1...v2.0.0) (2026-11-16)


### ⚠ BREAKING CHANGES

* **control:** provisioning mode, upload secrets from the app
* **control:** auto-save every setting change, drop Save to device
* **firmware:** dedicated secrets partition and OTA slots
* the USB serial command menu no longer exists. Configuration and diagnostics require the Companion App over BLE. Log output over USB console is unaffected.

### Features

* add Control Service GATT layout and opcode wire protocol ([4f264f8](https://github.com/shortcuts/pgpemu/commit/4f264f8e8fab5eaddadb208cf4dcc8cc3b168e5c))
* add Hilt DI, DeviceScreen, and BLE repository test fake ([72d6921](https://github.com/shortcuts/pgpemu/commit/72d692196fb803215a64cee1829acb0857ec5281))
* add optional battery monitoring ([c0e8579](https://github.com/shortcuts/pgpemu/commit/c0e8579ac8335f23f1c4e8115a9b5e6a0bebf908))
* **app:** accessibility pass: 48 dp targets, roles, 12 sp text, press feedback ([82deb95](https://github.com/shortcuts/pgpemu/commit/82deb95e77d0811fe1189a8e92d04af434115aa3))
* **app:** add French translation and per-app language row ([228bbdc](https://github.com/shortcuts/pgpemu/commit/228bbdc6b30e64b4e727b5dcedd962c1ae0bdf6d))
* **app:** add launcher icon, app name and day-night startup theme ([98dc8d4](https://github.com/shortcuts/pgpemu/commit/98dc8d4bf4d737078e6bf60fa014280feeaa4bd9))
* **app:** add theme picker (system, light, dark) in About ([079920b](https://github.com/shortcuts/pgpemu/commit/079920b0c164eb36f69ece291a27158176b8ef11))
* **app:** name profile cards after the phone and number them 1 to 4 ([0dc64c4](https://github.com/shortcuts/pgpemu/commit/0dc64c46d46eabf2f7836b7a4bd8eec6f65eb0fc))
* **app:** offer Turn on Bluetooth and Open app settings when scan is blocked ([e910d1d](https://github.com/shortcuts/pgpemu/commit/e910d1d51fd7e8831e74e2cc9de3de15348acf33))
* **app:** opt-in game monitor alerts from the Pokémon GO notification ([886d822](https://github.com/shortcuts/pgpemu/commit/886d822ce58fd4bf9b4352123ee0d03fbeaeb7e9))
* **app:** reconnect to the last device on launch and after a drop ([c4ff59a](https://github.com/shortcuts/pgpemu/commit/c4ff59a00d8f809023176d82805c8de6187146bb))
* **app:** share diagnostics as one redacted report ([aad5396](https://github.com/shortcuts/pgpemu/commit/aad5396fa24a696062b905b9a8b6b4a69d4fc636))
* **app:** show what's new once after an app update ([89b95ae](https://github.com/shortcuts/pgpemu/commit/89b95ae6604856d24bea821920809127bb378ace))
* **app:** split device screen into Dashboard, Settings, Diagnostics and About tabs ([0c0d808](https://github.com/shortcuts/pgpemu/commit/0c0d808d2a1545cd73a432f9443ab69adf67135b))
* **app:** update device firmware over Bluetooth ([3c0f72e](https://github.com/shortcuts/pgpemu/commit/3c0f72ecf269df03ace269bf01827160058f2c3a))
* **app:** update-available notice for app and firmware ([e259e61](https://github.com/shortcuts/pgpemu/commit/e259e61bd08ff60c4a76a483dff78c8c644620aa))
* attribute runtime stats to device profile slots ([7dc5f02](https://github.com/shortcuts/pgpemu/commit/7dc5f02dfb9f44330866152b772d20d5c41192d6))
* **ble:** add GET_CLIENT_SUMMARY binary opcode ([81d2db0](https://github.com/shortcuts/pgpemu/commit/81d2db08ab9fb32dbd6efc2c4f4f0e04c2b47494))
* build full DeviceScreen with command coverage ([98bf6b6](https://github.com/shortcuts/pgpemu/commit/98bf6b64e926d6171607a25e0588fe88c4c408a2))
* button press toggle advertise ([f7536bd](https://github.com/shortcuts/pgpemu/commit/f7536bd3e3b4539bec241614d43edc3e011d7b24))
* button press toggle advertise ([#10](https://github.com/shortcuts/pgpemu/issues/10)) ([43bf5e7](https://github.com/shortcuts/pgpemu/commit/43bf5e7607899742229b059046d0980469e43fee))
* **catch:** pick off, new only or all catch mode per profile ([77699a2](https://github.com/shortcuts/pgpemu/commit/77699a29fbced9802b47bf340d83ecb1626b1604))
* **companion:** add HardcodedComposeString lint rule ([85c4514](https://github.com/shortcuts/pgpemu/commit/85c451477124fe94fbc509333423f060114f2751))
* **companion:** add pairing assistant that skips the Bluetooth pairing dialog ([10d707e](https://github.com/shortcuts/pgpemu/commit/10d707e43999a8b9197848dc4ddc16d202b1c39b))
* **companion:** list discovered devices instead of single Connect button ([1ec5998](https://github.com/shortcuts/pgpemu/commit/1ec59983e01c1506d829dce88f6402fee1ea0143))
* **companion:** lower min Android version to 9 (API 28) ([d321b09](https://github.com/shortcuts/pgpemu/commit/d321b09b6a7d94e62a2e77f2ed2202d10c53c4ca))
* **companion:** show human-readable BLE connect errors ([198c00f](https://github.com/shortcuts/pgpemu/commit/198c00f12a8414144bb0bbb989879d7646a85d20))
* **control:** add GET_DEVICE_INFO opcode and app firmware check ([51ce6fe](https://github.com/shortcuts/pgpemu/commit/51ce6febf660b73f3d2b89f2c253020a4c96409d))
* **control:** add idempotent SET_AUTOSPIN, SET_AUTOCATCH, SET_LOG_LEVEL opcodes ([2ca457f](https://github.com/shortcuts/pgpemu/commit/2ca457f14101894d0823ac2fe7c2d176a1da05ec))
* **control:** auto-save every setting change, drop Save to device ([e8fad39](https://github.com/shortcuts/pgpemu/commit/e8fad3988b05a7575939d48b94d7e037b7de5795))
* **control:** forget all pairings, keeping secrets ([7009863](https://github.com/shortcuts/pgpemu/commit/700986385439f46023f576a9b8fc98d23a14a838))
* **control:** provisioning mode, upload secrets from the app ([1113cb7](https://github.com/shortcuts/pgpemu/commit/1113cb7fb76b9cea45589e5ede608e4d7c90779d))
* **crash-report:** read the last panic from the app ([8a1c043](https://github.com/shortcuts/pgpemu/commit/8a1c043fc5d11762fc8646734a4d869da25f1541))
* **events:** push device events to an app activity feed ([9e21dd8](https://github.com/shortcuts/pgpemu/commit/9e21dd870a086519e130e3a4c662d6321f8eebb7))
* **firmware:** dedicated secrets partition and OTA slots ([75a6aa0](https://github.com/shortcuts/pgpemu/commit/75a6aa0fd0d05aa73a3aab2518f76a46a38432d8))
* full build/flash/monitor pipeline via make, matching the VSCode extension's JTAG method ([64d1ede](https://github.com/shortcuts/pgpemu/commit/64d1edefbf2c7ef1938e63f36e8d3366155f1ff7))
* **known-devices:** list, rename and forget paired phones ([3ae8323](https://github.com/shortcuts/pgpemu/commit/3ae83238f9e17538056c4ee09df85ae41a161901))
* **led:** show bag full, box full and no balls per profile ([affda7c](https://github.com/shortcuts/pgpemu/commit/affda7cc7b7d8fb5860f4020c75b3b864f934eb0))
* **led:** show device state on the status LED with a stealth switch ([e892c9d](https://github.com/shortcuts/pgpemu/commit/e892c9d0f28044e58a2dd019005d49cceea181e7))
* load per-profile autospin/autocatch on device connect ([7e0f578](https://github.com/shortcuts/pgpemu/commit/7e0f578e7a3e18babeaaeb775d9add8240eff503))
* local CLI build tooling, drop VSCode extension workflow ([8395ceb](https://github.com/shortcuts/pgpemu/commit/8395ceb834d0a7c99359e24199c6010a6baf12f4))
* **ota:** firmware update over the Control Service ([3e55762](https://github.com/shortcuts/pgpemu/commit/3e55762cad0dbdcdc69949fd864521df1ea00fdc))
* redesign companion app UI, fix BLE permission and status-bar overlap ([8d1bdab](https://github.com/shortcuts/pgpemu/commit/8d1bdab3f3651eadb4e0e084d6a91b3f6047996f))
* remove UART serial menu, cut over to Companion App ([d226f3c](https://github.com/shortcuts/pgpemu/commit/d226f3ca47aa3e29ac13aaaccc0b79619f36fb17))
* scaffold companion-app Gradle project and ble/ repository ([93a4bba](https://github.com/shortcuts/pgpemu/commit/93a4bba9fa676f6463e447b2de6f321e6158f6fd))
* **stats:** keep lifetime counters per known device ([dce2e43](https://github.com/shortcuts/pgpemu/commit/dce2e43bd724ef219bdfa2df89cd9a63a9f5668f))
* toggle led on advertising toggle ([c4e5e94](https://github.com/shortcuts/pgpemu/commit/c4e5e9406692577ae8306f0823493231ee752779))
* verify NordicBleControlRepository BLE skeleton and add companion-app build ([6230774](https://github.com/shortcuts/pgpemu/commit/6230774a2eca1b9789ae53b7ab1332e76fd9f18e))
* **wiki:** add install and update page with browser flasher ([789c37a](https://github.com/shortcuts/pgpemu/commit/789c37a367845c1327d738fba889c718a3c37740))
* **wiki:** add make screenshot for 540x955 app shots ([0442932](https://github.com/shortcuts/pgpemu/commit/04429323cc3e2d0ce9b15deed3f0895885e57cb4))
* **wiki:** port locationjoystick page shell and landing hero ([7bd7369](https://github.com/shortcuts/pgpemu/commit/7bd73698150ad4a9798f3ffe71abd8fe007302cf))


### Bug Fixes

* **app:** decode response payloads with size checks ([f5c4b76](https://github.com/shortcuts/pgpemu/commit/f5c4b767b1fc1501f4687de0dc82f3a65d4060a8))
* **app:** move hardcoded UI text to resources and close lint gaps ([5de1902](https://github.com/shortcuts/pgpemu/commit/5de1902624bc6eecd784f615e7e8f73905d70f1a))
* **app:** poll status only while the screen is started ([9aa8ab2](https://github.com/shortcuts/pgpemu/commit/9aa8ab226226ba99f7e905e65ba677c754aef5b9))
* **app:** queue user commands and match responses by opcode ([5c80cab](https://github.com/shortcuts/pgpemu/commit/5c80cab7d6502fa15072c0da1fa84b9752d56b60))
* **app:** remove stale bond via CompanionDeviceManager on Android 16+ ([45b1fd4](https://github.com/shortcuts/pgpemu/commit/45b1fd483f128786b90d7d7643702cc33c062055))
* **app:** show errors and save confirmation on the dashboard ([e554daa](https://github.com/shortcuts/pgpemu/commit/e554daa5968e2eb1aa8d0127621c626f0fa355a1))
* **autobutton:** fire each press on its own timer, never block BTC ([8eb0ad9](https://github.com/shortcuts/pgpemu/commit/8eb0ad9997a82c1dacdac1a6c2aa6712b238a44c))
* **ble:** answer cert reads from the reading connection's buffer ([d4bf908](https://github.com/shortcuts/pgpemu/commit/d4bf9080460db57731f06d16acaac0ac5d319ee3))
* **ble:** bump BTC_TASK stack, fixes save-to-device crash ([441642a](https://github.com/shortcuts/pgpemu/commit/441642ad2bc7df863298ae544558a26ef61d641d))
* **ble:** drop malloc/free from pgp_gap_is_bonded ([7bbdec7](https://github.com/shortcuts/pgpemu/commit/7bbdec72902153016ba2fc3f4dc0d02f19f84a81))
* **ble:** keep bond-device array off pgp_gap_is_bonded's stack frame ([9fcb492](https://github.com/shortcuts/pgpemu/commit/9fcb4927f71d11d67bd4527a2797be7d856a2e78))
* **ble:** keep saved autospin/autocatch on reconnect ([997f3e1](https://github.com/shortcuts/pgpemu/commit/997f3e172234e001f1233a44676e8023af832287))
* **ble:** make advertising one flag plus an explicit radio state ([05d01ef](https://github.com/shortcuts/pgpemu/commit/05d01ef41f3a561cee928c13dbaadc5bd183a8bb))
* **ble:** only remove bond on first-time auth failure ([650fb6b](https://github.com/shortcuts/pgpemu/commit/650fb6b7068d17c784397c1928290c8090d72f5b))
* **ble:** re-arm advertising on every GATT connect, not just handshake completion ([f4366fa](https://github.com/shortcuts/pgpemu/commit/f4366fa3b1f19f037ce26c0e1f79c89e07edc16b))
* **ble:** reject GATT writes shorter than the bytes handlers read ([7dfe9ac](https://github.com/shortcuts/pgpemu/commit/7dfe9acfeb50475189abc3debd4b487fc73ea1e5))
* **ble:** reject prepared writes with REQ_NOT_SUPPORTED ([4cf4426](https://github.com/shortcuts/pgpemu/commit/4cf4426602d858edcf425e7e1ba2f15b3eb61256))
* **ble:** request encryption based on real BLE bond, not PGP cache ([c895ed9](https://github.com/shortcuts/pgpemu/commit/c895ed9880f9360324e1a3e45db6f769f08a987a))
* **ble:** request max MTU on connect, was truncating indications ([f5e834b](https://github.com/shortcuts/pgpemu/commit/f5e834bdf1cf5378a5929887d7640fa2284cf966))
* **ble:** retry advertising start on transient failure ([a4f6498](https://github.com/shortcuts/pgpemu/commit/a4f64981943a0f410fed5cf106ccb66ac9229038))
* bond before encrypted BLE writes to fix status-8 stall ([6fc260d](https://github.com/shortcuts/pgpemu/commit/6fc260d208847d336a7daf1d884a9a5375607e43))
* ci ([7b53ea5](https://github.com/shortcuts/pgpemu/commit/7b53ea53bf6ab12db65247d7f572d88843089437))
* **ci:** raise gradle JVM heap, fixes D8 OOM in companion-app-build ([280a388](https://github.com/shortcuts/pgpemu/commit/280a388cbde6a1af2e8d7af323c6577a89591a2f))
* **companion:** disconnect when the app leaves the foreground ([803c1ea](https://github.com/shortcuts/pgpemu/commit/803c1ea48ebdd9c183de8be88719b90387e29b79))
* **companion:** poll device status every 5s while connected ([31ce9df](https://github.com/shortcuts/pgpemu/commit/31ce9df7da1eefb8798d9eb858cc4613197d0675))
* **companion:** sequence post-connect state fetch, was silently dropping 2 of 3 GETs ([1c93e28](https://github.com/shortcuts/pgpemu/commit/1c93e28626dd9498a8890be4b86f103aeb1cc245))
* **companion:** show only connected device profiles, capped at max connections ([18ea625](https://github.com/shortcuts/pgpemu/commit/18ea62508aeb93104a386bbed28938177423c478))
* **config:** align secrets example and README with keys firmware reads ([0adae38](https://github.com/shortcuts/pgpemu/commit/0adae382a12ba39162651b42e7df88d6a3636f10))
* **control:** send confirmed indications, one in flight per connection ([c6a389d](https://github.com/shortcuts/pgpemu/commit/c6a389d1d593e64cb9455b0f8339b3523df7aff4))
* **control:** show only handshaken links as Device Profiles ([72065b8](https://github.com/shortcuts/pgpemu/commit/72065b8ffc5dbfbfc4840dcd8d4fa9c8754d8f97))
* fall back to Error state when BLE connect() throws without onDeviceFailedToConnect ([294b011](https://github.com/shortcuts/pgpemu/commit/294b011ec841a1d195efbb0bcc54b4bf008af0ff))
* **firmware:** reboot on panic and save core dump to flash ([d3ef583](https://github.com/shortcuts/pgpemu/commit/d3ef583232c4db36a7b8d6af5a915926b844ba63))
* **handshake:** clear stale session cache by reconnect state, not 5 s timer ([9b72808](https://github.com/shortcuts/pgpemu/commit/9b728080738379d46883fdc287ed217c68ccce58))
* **handshake:** embed DeviceSettings in client slots, create mutex once ([b854ec3](https://github.com/shortcuts/pgpemu/commit/b854ec31a4f3cc7694c526ecbc3a881f04992439))
* **handshake:** guard active_connections decrement with counted state ([99cf618](https://github.com/shortcuts/pgpemu/commit/99cf618b0db30d6dde5bbdafef82c565864a7097))
* indicate real response frame, not fixed 0x01 byte ([20d61d3](https://github.com/shortcuts/pgpemu/commit/20d61d3436b5846c0e9b56fbf9a9f6247a4966ce))
* move advertise_if_needed() call after Bluetooth init ([53b0214](https://github.com/shortcuts/pgpemu/commit/53b0214f06b1273bb9f4fc7e17bbce6f1e6a541e))
* prevent UART deadlock by adding timeout to get_setting_uint8() ([cf0b807](https://github.com/shortcuts/pgpemu/commit/cf0b807a238363d7a93c46dae55a09bbe0629b97))
* reconnect ([cc4a1e8](https://github.com/shortcuts/pgpemu/commit/cc4a1e8c96117f925b2e7d6b93ab2fc6d2abce4c))
* remove premature advertising stop, add correct logic to connection_start() ([5a353d1](https://github.com/shortcuts/pgpemu/commit/5a353d189fa44b95444a0f14d56937f5ffb20663))
* replace placeholder UUID strings in NordicBleControlRepository ([d0f64f0](https://github.com/shortcuts/pgpemu/commit/d0f64f0b50e6e755a83ee7b672f9c7fb35f1de9b))
* resolve boot-time mutex deadlock causing LED off, UART hang, and maxcon=0 ([3276bcc](https://github.com/shortcuts/pgpemu/commit/3276bcc217552d26018597ba1a53054f1223bb05))
* resolve LED boot state issue - use GPIO2 instead of GPIO8 ([4c135a0](https://github.com/shortcuts/pgpemu/commit/4c135a0e446636e4e43c33dca9ce499737d16ac5))
* restore LED to ON state at boot with diagnostic logging ([44dde91](https://github.com/shortcuts/pgpemu/commit/44dde91d9ad2b01314c87aeaa2eddf92ed3809c9))
* revert LED to GPIO8 - GPIO2 is strapping pin ([e95e44c](https://github.com/shortcuts/pgpemu/commit/e95e44cbd41ce962aa88c27add7d27e2be7eba82))
* **stats:** clear a slot's counters when its connection stops ([f870033](https://github.com/shortcuts/pgpemu/commit/f870033ede84a8b824cfb6020047df614efc74f3))
* stop advertising when target connections reached ([673fbdf](https://github.com/shortcuts/pgpemu/commit/673fbdf60c1ea1060c1526d2448c12796f36720a))
* unit tests ([004d95c](https://github.com/shortcuts/pgpemu/commit/004d95c084b9ef6ad54f551e5f8a224bb6e65652))
* **wiki:** keep screenshot aspect ratio ([a15aef8](https://github.com/shortcuts/pgpemu/commit/a15aef89647aacc029d7bb007f4df890c68bb2d8))

## [1.0.1](https://github.com/shortcuts/pgpemu/compare/v1.0.0...v1.0.1) (2026-02-18)


### Bug Fixes

* npe ([9fbfffb](https://github.com/shortcuts/pgpemu/commit/9fbfffbab83bf2154517dbe80bdd339f179d2ce5))
* remove retoggle and probability feature ([#8](https://github.com/shortcuts/pgpemu/issues/8)) ([d9328e1](https://github.com/shortcuts/pgpemu/commit/d9328e1efb79c4e0522e7a2203f6648d8095b8d0))
* remove retoggle feature ([54ca65a](https://github.com/shortcuts/pgpemu/commit/54ca65a6af464164436e82c00f5b769fb163d04d))
* stalled queue ([7cb1d07](https://github.com/shortcuts/pgpemu/commit/7cb1d07870cb6fcf745b7a82856f40b3413618a5))

## 1.0.0 (2026-02-01)


### Features

* add log levels ([099a1a2](https://github.com/shortcuts/pgpemu/commit/099a1a29549e3dd1f151d191bc517b269c639358))
* add passkey for pairing ([5c324e1](https://github.com/shortcuts/pgpemu/commit/5c324e18ad9b8b4b2fe616fd1997f8c266496202))
* add reset every conns ([4e7a184](https://github.com/shortcuts/pgpemu/commit/4e7a184bfbcbc27ea8a0be129171ed195d8aa30b))
* add spin probability ([ab2bdfc](https://github.com/shortcuts/pgpemu/commit/ab2bdfc15f4c5cbb0c7f2819de4b6d3d2ef32336))
* align with repo example ([b0d5182](https://github.com/shortcuts/pgpemu/commit/b0d5182c03f7ca8cff7604a2e4c7783c91e9213d))
* always restore settings on new connections ([e8918b9](https://github.com/shortcuts/pgpemu/commit/e8918b9ca8cd73f7b05d2c15ba9bd26b2ffbb08a))
* caught, fled and spin counter ([11cac89](https://github.com/shortcuts/pgpemu/commit/11cac89e7132ceaab3c306a3ac670541478aa47f))
* continue on fail write ([5665298](https://github.com/shortcuts/pgpemu/commit/566529830ed931b363f2ceef663a4ccb3f16a383))
* disable spin when bag is full, queue re-enabling ([a0d2081](https://github.com/shortcuts/pgpemu/commit/a0d2081767c5e4b5ff66ecb448cfb09e625ca893))
* enable autospin and autocatch on device connection ([39dbcf3](https://github.com/shortcuts/pgpemu/commit/39dbcf3f9d181b017239ff3565a651403a5fdfb5))
* improve session reconnect ([#7](https://github.com/shortcuts/pgpemu/issues/7)) ([e122906](https://github.com/shortcuts/pgpemu/commit/e12290684eac167557faa9855369bd6410ead054))
* per-device settings, smart box/bag manage, better handshake ([#5](https://github.com/shortcuts/pgpemu/issues/5)) ([1db8713](https://github.com/shortcuts/pgpemu/commit/1db871342eddd933ab7c680e89c052b00729ebf7))
* pgp autosetting to disable when bag/box full ([f5b2dd3](https://github.com/shortcuts/pgpemu/commit/f5b2dd3c60c933479dbaa70aec02f6e50084e5b3))
* reconnect ([7f07132](https://github.com/shortcuts/pgpemu/commit/7f07132fba3bcec2432de43edc406a4a2d808502))
* static secret loading ([026da65](https://github.com/shortcuts/pgpemu/commit/026da6584a1a69c776d07862ecd8c01b2f8a30f3))


### Bug Fixes

* conns and reconns ([62d1488](https://github.com/shortcuts/pgpemu/commit/62d1488aca517b26b1f6b72c7704b79589823ce0))
* ignore binary ([594cca6](https://github.com/shortcuts/pgpemu/commit/594cca69a08b6a9945f3dda67c3e8865328d4b14))
* missing breaks ([c2f6923](https://github.com/shortcuts/pgpemu/commit/c2f69232986aa7b76ca3ef4c8ba86dab7b2512e3))
* monitor cmd ([5f9c21d](https://github.com/shortcuts/pgpemu/commit/5f9c21d411cf244941316b2a0fb093a5a5bf5a5f))
* only toggle if false ([48df0e5](https://github.com/shortcuts/pgpemu/commit/48df0e5134a6b7f654e067b533e5771db1b1b046))
* passkey ([0af1d7d](https://github.com/shortcuts/pgpemu/commit/0af1d7d07a3309e9ca888bed379b4872e0a86def))
* prevent double-incrementing active_connections on reconnection ([8635e22](https://github.com/shortcuts/pgpemu/commit/8635e220960157203e468c0e84f3dcadb76d11cf))
* probability ([7c62590](https://github.com/shortcuts/pgpemu/commit/7c625905ee57f650d49eb3dacb2ace8361638ec7))
* properly track active_connections for reconnections ([197ffed](https://github.com/shortcuts/pgpemu/commit/197ffed4f34b3cdbafebe90766cb53870491b23b))
* readme ([a792c61](https://github.com/shortcuts/pgpemu/commit/a792c61b81c069708cefc2f65e43d19bce388979))
* Remove explicit encryption request to avoid passkey prompts ([b9e0cf8](https://github.com/shortcuts/pgpemu/commit/b9e0cf8e8798c48e39052f45d6c5b023ea17dea7))
* Remove MITM requirement for encryption to avoid passkey prompts on reconnect ([49d25a5](https://github.com/shortcuts/pgpemu/commit/49d25a5ea74d6bea836d6c28390437927bcc0cc5))
* remove wifi portal ([372086d](https://github.com/shortcuts/pgpemu/commit/372086d566554e48dcbf01d1a3101370ffeb0200))
* Replace snprintf hex formatting with manual conversion ([cf2f355](https://github.com/shortcuts/pgpemu/commit/cf2f355e610c40ca3f26944d35f54766feae9e13))
* Resolve critical bugs and improve code safety ([a842835](https://github.com/shortcuts/pgpemu/commit/a842835b506bcd6338088c97e29562d1388d38db))
* restart advertising after reconnection completes ([4e269dd](https://github.com/shortcuts/pgpemu/commit/4e269ddbffca9685bdd1113d80bb1995b968af1c))
* retoggle of settings ([e532570](https://github.com/shortcuts/pgpemu/commit/e53257022680436b6d75da50a5196916890309a3))
* sdkconfig ([2dacfe8](https://github.com/shortcuts/pgpemu/commit/2dacfe84d6878d0117ce33abee2da3ca5edf957b))
