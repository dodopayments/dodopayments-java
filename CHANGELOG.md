# Changelog

## [1.135.0](https://github.com/dodopayments/dodopayments-java/compare/v1.134.3...v1.135.0) (2027-01-02)


### Features

* **api:** list, attach and detach the customers of a discount, with discounts().customers() ([bba90f8](https://github.com/dodopayments/dodopayments-java/commit/bba90f8b826fa7aae23af1f69151356421f89971))
* **client:** DodoPaymentsServiceException has code(), the error code of the API, for example PREVIOUS_PAYMENT_PENDING. It is empty when the response has none ([bba90f8](https://github.com/dodopayments/dodopayments-java/commit/bba90f8b826fa7aae23af1f69151356421f89971))


### Bug Fixes

* **docs:** the samples in the README compile on Java 8, and CI checks them ([bba90f8](https://github.com/dodopayments/dodopayments-java/commit/bba90f8b826fa7aae23af1f69151356421f89971))

## [1.134.3](https://github.com/dodopayments/dodopayments-java/compare/v1.134.2...v1.134.3) (2027-01-01)


### Bug Fixes

* **client:** an empty ID, "." and ".." in a path throw IllegalStateException before a request is sent ([46c2c8f](https://github.com/dodopayments/dodopayments-java/commit/46c2c8f71637f810168cffba0017772506804018))
* **client:** the async client retries connection errors and timeouts. To limit the whole call, set the retries to 0 ([46c2c8f](https://github.com/dodopayments/dodopayments-java/commit/46c2c8f71637f810168cffba0017772506804018))
* **client:** the text form of Headers and UnwrapWebhookParams no longer contains keys and tokens ([46c2c8f](https://github.com/dodopayments/dodopayments-java/commit/46c2c8f71637f810168cffba0017772506804018))
* **client:** use a Retry-After header only from 0 to 60 seconds, and the normal back-off otherwise ([46c2c8f](https://github.com/dodopayments/dodopayments-java/commit/46c2c8f71637f810168cffba0017772506804018))
* **client:** with workload identity, a request that is sent again after a 401 keeps its idempotency key ([46c2c8f](https://github.com/dodopayments/dodopayments-java/commit/46c2c8f71637f810168cffba0017772506804018))
* **webhooks:** a webhook key that is not valid throws DodoPaymentsWebhookException. Code that catches IllegalArgumentException for this must change ([46c2c8f](https://github.com/dodopayments/dodopayments-java/commit/46c2c8f71637f810168cffba0017772506804018))
* **webhooks:** unwrap accepts a signature header that a proxy split or joined with commas ([46c2c8f](https://github.com/dodopayments/dodopayments-java/commit/46c2c8f71637f810168cffba0017772506804018))

## [1.134.2](https://github.com/dodopayments/dodopayments-java/compare/v1.134.1...v1.134.2) (2027-01-01)


### Bug Fixes

* **deps:** update Jackson to 2.23.1, which has security fixes, OkHttp to 5.5.1 and standardwebhooks to 1.3.0 ([e0256f0](https://github.com/dodopayments/dodopayments-java/commit/e0256f026bd053c1b38523e1116e30be6cd3575a))
* keep the original read error as the cause of an invalid data exception ([e0256f0](https://github.com/dodopayments/dodopayments-java/commit/e0256f026bd053c1b38523e1116e30be6cd3575a))

## [1.134.1](https://github.com/dodopayments/dodopayments-java/compare/v1.134.0...v1.134.1) (2027-01-01)


### Bug Fixes

* **webhooks:** unwrap(UnwrapWebhookParams) always verifies the signature, and throws when the headers or the key are missing or empty. Use unwrap(String) to read an event without the check ([51648a8](https://github.com/dodopayments/dodopayments-java/commit/51648a8e4ab5362aad855f47ec725d005192cf91))


### Documentation

* name security@dodopayments.com in SECURITY.md ([51648a8](https://github.com/dodopayments/dodopayments-java/commit/51648a8e4ab5362aad855f47ec725d005192cf91))

## [1.134.0](https://github.com/dodopayments/dodopayments-java/compare/v1.133.0...v1.134.0) (2026-12-31)


### Features

* **api:** trial dates on subscriptions, dispute list filters and network details, Google Pay button style; sync spec to prod 1.129.15 ([b6f0e92](https://github.com/dodopayments/dodopayments-java/commit/b6f0e92ca3631da044960abc8073b713936651bb))

## [1.133.0](https://github.com/dodopayments/dodopayments-java/compare/v1.132.0...v1.133.0) (2026-12-31)


### Features

* **api:** dispute challenge, accept and evidences; stop auto-pagination from skipping the second page ([32e14e7](https://github.com/dodopayments/dodopayments-java/commit/32e14e7af291395295d21a39fa3b1818d6c5ac86))


### Bug Fixes

* **java,kotlin:** format the re-sealed WebhookPayload.kt so lintKotlin passes ([5cf235d](https://github.com/dodopayments/dodopayments-java/commit/5cf235d6e36b06c46d47811a7361ae557795c13e))
* **java,kotlin:** format the re-sealed WebhookPayload.kt so lintKotlin passes ([e641b8d](https://github.com/dodopayments/dodopayments-java/commit/e641b8db81eecf0f5e945ef23d1c1c8c52b00722))

## [1.132.0](https://github.com/dodopayments/dodopayments-java/compare/v1.131.0...v1.132.0) (2026-12-21)


### Features

* **api:** list search, sort and filters, dispute and refund fees; sync spec to prod 1.128.10 ([f2c38f7](https://github.com/dodopayments/dodopayments-java/commit/f2c38f745c5703685fc7b74f15767e2cecaf63e6))
* **api:** list search, sort and filters, dispute and refund fees; sync spec to prod 1.128.10 ([1c0762b](https://github.com/dodopayments/dodopayments-java/commit/1c0762bb021319f6d74254e07eeeedd67bb1b882))

## [1.131.0](https://github.com/dodopayments/dodopayments-java/compare/v1.130.0...v1.131.0) (2026-12-18)


### Features

* **api:** credit auto top-up, manual entitlement grants and usage thresholds; sync spec to prod 1.128.8 ([a2824b9](https://github.com/dodopayments/dodopayments-java/commit/a2824b9d6185a7f77344e656e0dcf0a6a6cf676c))

## [1.130.0](https://github.com/dodopayments/dodopayments-java/compare/v1.129.0...v1.130.0) (2026-12-13)


### Features

* expose GET /me as client.me.retrieve() ([3a41d40](https://github.com/dodopayments/dodopayments-java/commit/3a41d407c61e15aed6341323d9b67bc7061c9a88))
* expose GET /me as client.me.retrieve() ([5541efb](https://github.com/dodopayments/dodopayments-java/commit/5541efbdf9a2ccb2cd77aa54a0a41a6446007f03))

## [1.129.0](https://github.com/dodopayments/dodopayments-java/compare/v1.128.0...v1.129.0) (2026-12-08)


### Features

* **api:** audit logs, catalog translations, brand policies and Ethoca refunds; list query filters sent as repeated keys ([3a322d3](https://github.com/dodopayments/dodopayments-java/commit/3a322d3c22169b31d052a896aa0409e2271d66a9))
* **api:** audit logs, catalog translations, brand policies and Ethoca refunds; list query filters sent as repeated keys ([860d764](https://github.com/dodopayments/dodopayments-java/commit/860d764e3d162dd380a15f6c57e750e994f43377))

## [1.128.0](https://github.com/dodopayments/dodopayments-java/compare/v1.127.2...v1.128.0) (2026-12-08)


### Features

* **client:** send an X-Idempotency-Key with each call that is not a GET ([c22053f](https://github.com/dodopayments/dodopayments-java/commit/c22053f4109d406eb377d3202705c01abd682221))
* **client:** send an X-Idempotency-Key with each call that is not a GET ([c079d56](https://github.com/dodopayments/dodopayments-java/commit/c079d565fac7bd233f8cc8489be4a44f8924c6e9))

## [1.127.2](https://github.com/dodopayments/dodopayments-java/compare/v1.127.1...v1.127.2) (2026-11-16)


### Chores

* **build:** remove the Maven Central publish settings and show the JitPack badge ([89953cb](https://github.com/dodopayments/dodopayments-java/commit/89953cbac632e74070b6a730c88a84af18098897))
* **build:** remove the Maven Central publish settings and show the JitPack badge ([68024ab](https://github.com/dodopayments/dodopayments-java/commit/68024ab51de08e5cd746747ddf62716ab43662ad))


### Documentation

* **readme:** remove the javadoc.io badge and link ([7e78c11](https://github.com/dodopayments/dodopayments-java/commit/7e78c11acbd363fd79682b39b6987181d1641c6c))
* **readme:** use the generated JitPack note ([9b57370](https://github.com/dodopayments/dodopayments-java/commit/9b573706ab14d4693c529eb2e27d90fd0f047131))

## [1.127.1](https://github.com/dodopayments/dodopayments-java/compare/v1.127.0...v1.127.1) (2026-11-16)


### Bug Fixes

* **build:** build and publish the SDK on JitPack ([3de7e98](https://github.com/dodopayments/dodopayments-java/commit/3de7e98e5fc5a11b3fafc89a73755a5f61b2a56c))
* **build:** check that the downloaded JitPack JAR files are complete ([8e09ff8](https://github.com/dodopayments/dodopayments-java/commit/8e09ff886816f0edf97f18e194392623fc42f93b))
* **build:** compile and run Dokka in separate JitPack Gradle runs ([f06e4a3](https://github.com/dodopayments/dodopayments-java/commit/f06e4a3f9df4b33159f32c8bac382375d89187f9))
* **build:** distribute the SDK on JitPack instead of Maven Central ([f8416ee](https://github.com/dodopayments/dodopayments-java/commit/f8416eeae0719a4b9a36b2d5dcfbf20c78539646))
* **build:** publish an empty javadoc JAR in the JitPack build ([3fe5583](https://github.com/dodopayments/dodopayments-java/commit/3fe55837ec1076280f7cd4c73655b2056f346f1f))
* **build:** publish releases on JitPack instead of Maven Central ([9a4175e](https://github.com/dodopayments/dodopayments-java/commit/9a4175ee5e6c45bad2d20c4d708784384b73e09d))

## [1.127.0](https://github.com/dodopayments/dodopayments-java/compare/v1.126.0...v1.127.0) (2026-11-16)


### Features

* **api:** trial subscriptions and app installation settings; sync spec to prod 1.124.0 ([a24b360](https://github.com/dodopayments/dodopayments-java/commit/a24b360ceb7f48208726863eb9bc0a8ebd088ec4))
* **api:** trial subscriptions and app installation settings; sync spec to prod 1.124.0 ([2b0a4e7](https://github.com/dodopayments/dodopayments-java/commit/2b0a4e7dafcd156e0c22b60c447687953110c499))

## [1.126.0](https://github.com/dodopayments/dodopayments-java/compare/v1.125.0...v1.126.0) (2026-11-10)


### Features

* **api:** billing invoices and upcoming invoice; sync spec to prod 1.122.7 ([a28da4d](https://github.com/dodopayments/dodopayments-java/commit/a28da4d1418d3c06730059bdb8c6dd285d251c82))
* **api:** billing invoices and upcoming invoice; sync spec to prod 1.122.7 ([6f3bc30](https://github.com/dodopayments/dodopayments-java/commit/6f3bc3040f70253e95f18f688e2b9c0ed783cf05))
* **api:** regenerate SDK from latest OpenAPI spec ([3840926](https://github.com/dodopayments/dodopayments-java/commit/3840926dbc30af34427023b78fefb857ff2cfe50))
* **api:** regenerate SDK from latest OpenAPI spec ([fc92d75](https://github.com/dodopayments/dodopayments-java/commit/fc92d75648cc5943f48c3e6b6567b0b7bdfb56e5))

## [1.125.0](https://github.com/dodopayments/dodopayments-java/compare/v1.124.0...v1.125.0) (2026-10-28)


### Features

* **api:** regenerate SDK from latest OpenAPI spec ([a403b36](https://github.com/dodopayments/dodopayments-java/commit/a403b3670cb712d1f84a9415a5c144e2907a0f1d))
* **api:** regenerate SDK from latest OpenAPI spec ([2769099](https://github.com/dodopayments/dodopayments-java/commit/27690996961343344a4c4f4dfda3f5ea41879b51))

## [1.124.0](https://github.com/dodopayments/dodopayments-java/compare/v1.123.1...v1.124.0) (2026-10-28)


### Features

* **api:** regenerate SDK from latest OpenAPI spec ([efc9d03](https://github.com/dodopayments/dodopayments-java/commit/efc9d0323579ecc71d56b1a93cdde6dfa7d833c7))
* **api:** regenerate SDK from latest OpenAPI spec ([f158aaa](https://github.com/dodopayments/dodopayments-java/commit/f158aaad0b07756b28b27482d5de219f8f856759))
* **api:** regenerate SDK from latest OpenAPI spec ([bcaa9c8](https://github.com/dodopayments/dodopayments-java/commit/bcaa9c8879b90ad5c6971620682dfc845b878581))

## [1.123.1](https://github.com/dodopayments/dodopayments-java/compare/v1.123.0...v1.123.1) (2026-10-25)


### Chores

* sync generated version strings with the latest release ([502fe3e](https://github.com/dodopayments/dodopayments-java/commit/502fe3ea63c9f71d79fe5b6ff80ab8982bf0e44d))
* sync generated version strings with the latest release ([5297fcf](https://github.com/dodopayments/dodopayments-java/commit/5297fcf3705c6f16e66a9e152ca850badf7bd457))

## [1.123.0](https://github.com/dodopayments/dodopayments-java/compare/v1.122.0...v1.123.0) (2026-10-24)


### Features

* **api:** translations and locales, addon delete/unarchive, meter update, 3DS payment details ([f885933](https://github.com/dodopayments/dodopayments-java/commit/f88593396edfee704e16fa20d081e4a6a081e500))
* **api:** translations and locales, addon delete/unarchive, meter update, 3DS payment details ([82fa7f3](https://github.com/dodopayments/dodopayments-java/commit/82fa7f3bb1eb5975208fc661fb7ab7ede5f3d2b4))

## [1.122.0](https://github.com/dodopayments/dodopayments-java/compare/v1.121.0...v1.122.0) (2026-10-21)


### Features

* **api:** payment charge type, usage flag and card details, signed invoice link tokens ([a27ad11](https://github.com/dodopayments/dodopayments-java/commit/a27ad11ad9934267a6ac9934dc8d9fee16c6d658))
* **api:** payment charge type, usage flag and card details, signed invoice link tokens ([8a5d769](https://github.com/dodopayments/dodopayments-java/commit/8a5d76915803104e7b44555c8e7979de8b466644))

## [1.121.0](https://github.com/dodopayments/dodopayments-java/compare/v1.120.2...v1.121.0) (2026-10-14)


### Features

* **api:** payment service periods, retry attempts and subscription renewal payment_id ([8d73e22](https://github.com/dodopayments/dodopayments-java/commit/8d73e22419afd88c7c500b7974d3b8e6abe0b4d8))
* **api:** payment service periods, retry attempts and subscription renewal payment_id ([bcbc56c](https://github.com/dodopayments/dodopayments-java/commit/bcbc56c26ff12df9d56110e4a7f0b68e0d894b96))

## [1.120.2](https://github.com/dodopayments/dodopayments-java/compare/v1.120.1...v1.120.2) (2026-10-09)


### Bug Fixes

* **java:** sign Maven Central publications with the Gradle-property signing key ([edf460b](https://github.com/dodopayments/dodopayments-java/commit/edf460bad4506e95a03e5543a5a6b8266dd8f6e8))
* **java:** sign Maven Central publications with the Gradle-property signing key ([01a4da3](https://github.com/dodopayments/dodopayments-java/commit/01a4da36d793b9837f9f1b57424e23622a414c6f))

## [1.120.1](https://github.com/dodopayments/dodopayments-java/compare/v1.120.0...v1.120.1) (2026-10-09)


### Bug Fixes

* **deps:** upgrade SDK toolchains (pnpm, uv, TypeScript 7, Gradle 9, okhttp 5, zod 4) and stop cursor pagination on done ([6aa8840](https://github.com/dodopayments/dodopayments-java/commit/6aa88407d7c6c574a0cd8e027afa096651d45296))
* **deps:** upgrade SDK toolchains (pnpm, uv, TypeScript 7, Gradle 9, okhttp 5, zod 4) and stop cursor pagination on done ([ed9705b](https://github.com/dodopayments/dodopayments-java/commit/ed9705b57a726f5a4eed720d0fc9005c2a84d735))

## [1.120.0](https://github.com/dodopayments/dodopayments-java/compare/v1.119.0...v1.120.0) (2026-10-06)


### Features

* **api:** change-plan cancel_older_payment_link and return_url ([ad57a1b](https://github.com/dodopayments/dodopayments-java/commit/ad57a1b2cc77f00ccad320a7ff96ddc2ea1822bc))
* **api:** change-plan cancel_older_payment_link and return_url ([387a828](https://github.com/dodopayments/dodopayments-java/commit/387a828b09b4c820972953fdc881cf29fba50721))

## [1.119.0](https://github.com/dodopayments/dodopayments-java/compare/v1.118.0...v1.119.0) (2026-10-05)


### Features

* **api:** regenerate SDK from latest OpenAPI spec ([d4d06ce](https://github.com/dodopayments/dodopayments-java/commit/d4d06ce695f27e0c9bd8b3c683020739f4e56d12))
* **api:** regenerate SDK from latest OpenAPI spec ([9b249da](https://github.com/dodopayments/dodopayments-java/commit/9b249daa0f2cc658ec6a53a114722df446b25c57))

## [1.118.0](https://github.com/dodopayments/dodopayments-java/compare/v1.117.0...v1.118.0) (2026-09-25)


### Features

* **api:** regenerate SDK from latest OpenAPI spec ([7d66869](https://github.com/dodopayments/dodopayments-java/commit/7d668695981f00816b33298a152750fd58592d3f))
* **api:** regenerate SDK from latest OpenAPI spec ([8e26f57](https://github.com/dodopayments/dodopayments-java/commit/8e26f571ce307368b5cfd391b770be81cc8b6796))

## [1.117.0](https://github.com/dodopayments/dodopayments-java/compare/v1.116.0...v1.117.0) (2026-09-18)


### Features

* **api:** tax id checkout flag, ledger event types, email policy fields ([d828c84](https://github.com/dodopayments/dodopayments-java/commit/d828c84a7fb414182d3eab225e03d1ba5866a73e))
* **api:** tax id checkout flag, ledger event types, email policy fields ([91ebe6a](https://github.com/dodopayments/dodopayments-java/commit/91ebe6a23be57bea121fc4e6d359cbd2149d391c))


### Chores

* add Dependabot config for GitHub Actions ([804ca71](https://github.com/dodopayments/dodopayments-java/commit/804ca713ae479fe02a7a0e95dc31515dd469b4ea))

## [1.116.0](https://github.com/dodopayments/dodopayments-java/compare/v1.115.0...v1.116.0) (2026-09-10)


### Features

* **api:** add customer email logs ([9ceaaff](https://github.com/dodopayments/dodopayments-java/commit/9ceaaff5252fa0c58b3cb3da29cb3b7308fae982))
* **api:** add customer email logs ([108a58e](https://github.com/dodopayments/dodopayments-java/commit/108a58eea4dfe1c49d1d737eaef0c92f2bbb9225))

## [1.115.0](https://github.com/dodopayments/dodopayments-java/compare/v1.114.0...v1.115.0) (2026-09-01)


### Features

* **api:** add customer blocklist and manual payment retry ([585359e](https://github.com/dodopayments/dodopayments-java/commit/585359e3dfdf08056b5d89e0abcbeab22c771012))
* **api:** add customer blocklist and manual payment retry ([38ac32f](https://github.com/dodopayments/dodopayments-java/commit/38ac32fb23befb1cc2dc55c61c9931e64219dec1))

## [1.114.0](https://github.com/dodopayments/dodopayments-java/compare/v1.113.0...v1.114.0) (2026-08-24)


### Features

* **api:** return checkout handles from subscription change-plan ([e7bcdd7](https://github.com/dodopayments/dodopayments-java/commit/e7bcdd7174c40d9027036fffa4eb3fed5a5f412c))
* **api:** return checkout handles from subscription change-plan ([4c49a29](https://github.com/dodopayments/dodopayments-java/commit/4c49a2955b280cb0a515e8bf27bd6aeee63ceec3))

## [1.113.0](https://github.com/dodopayments/dodopayments-java/compare/v1.112.0...v1.113.0) (2026-08-17)


### Features

* **api:** add brand archive endpoint ([c2029cf](https://github.com/dodopayments/dodopayments-java/commit/c2029cfa48749ded53715af1e4ced18fc3f46642))
* **api:** add brand archive endpoint ([152df85](https://github.com/dodopayments/dodopayments-java/commit/152df85809668cf4a36874fefa48cdc75b715c3c))

## [1.112.0](https://github.com/dodopayments/dodopayments-java/compare/v1.111.0...v1.112.0) (2026-08-13)


### Features

* **api:** add subscription pause/unpause ([a7bec88](https://github.com/dodopayments/dodopayments-java/commit/a7bec888f31f7861ca8ca6ad1226e7dc67303982))
* **api:** add subscription pause/unpause ([19c68c6](https://github.com/dodopayments/dodopayments-java/commit/19c68c681672be79c08a425ad5ea43acf6cc365d))

## [1.111.0](https://github.com/dodopayments/dodopayments-java/compare/v1.110.0...v1.111.0) (2026-08-05)


### Features

* **api:** add addon single_quantity_price and live_tutoring tax category ([e0726c2](https://github.com/dodopayments/dodopayments-java/commit/e0726c23c36fabc6263ba69dc2a6e7ea131fcce0))
* **api:** add addon single_quantity_price and live_tutoring tax category ([1a2a171](https://github.com/dodopayments/dodopayments-java/commit/1a2a17140540cab232386990ae565509ec272649))

## [1.110.0](https://github.com/dodopayments/dodopayments-java/compare/v1.109.0...v1.110.0) (2026-07-31)


### Features

* **api:** add payout webhook events and remove payment failure_details ([012861c](https://github.com/dodopayments/dodopayments-java/commit/012861c38eb49f741c4567cebd952b6b5c27771b))
* **api:** add payout webhook events and remove payment failure_details ([5a9b4e4](https://github.com/dodopayments/dodopayments-java/commit/5a9b4e492e6e7f3df1ef3d62610585a239f43cac))

## [1.109.0](https://github.com/dodopayments/dodopayments-java/compare/v1.108.1...v1.109.0) (2026-07-24)


### Features

* **api:** add discount customers endpoints, trial support, currency options, and failure details ([6c612c3](https://github.com/dodopayments/dodopayments-java/commit/6c612c3a4554ea33d6a06503a2cbff0b97f86ac3))
* **api:** add discount customers endpoints, trial support, currency options, and failure details ([8166ef9](https://github.com/dodopayments/dodopayments-java/commit/8166ef9068618f22708d6287a7861f51dd1f5031))
* **api:** add discount customers endpoints, trial support, currency options, and failure details ([310b7a4](https://github.com/dodopayments/dodopayments-java/commit/310b7a4bc85cde9cf13085bc4a9208e3d5c1e2c7))
* **api:** add discount customers endpoints, trial support, currency options, and failure details ([837dbdf](https://github.com/dodopayments/dodopayments-java/commit/837dbdfcbcadfe4cd548431629abb7de6b1a7adb))

## [1.108.1](https://github.com/dodopayments/dodopayments-java/compare/v1.108.0...v1.108.1) (2026-07-09)


### Bug Fixes

* **api:** add subscription.update_payment_method webhook and payment-method fields ([5b1d118](https://github.com/dodopayments/dodopayments-java/commit/5b1d11895866d84f5c24ebc0eb349447e8213477))
* **api:** add subscription.update_payment_method webhook and payment-method fields ([d0ad931](https://github.com/dodopayments/dodopayments-java/commit/d0ad93153ce00dec63805b205af12b807100f252))

## [1.108.0](https://github.com/dodopayments/dodopayments-java/compare/v1.107.0...v1.108.0) (2026-07-06)


### Features

* **api:** add subscription period override fields to subscription update ([9c322d9](https://github.com/dodopayments/dodopayments-java/commit/9c322d9124906914ba72f6abdb771ad3286f0c8a))
* **api:** add subscription period override fields to subscription update ([def4bcb](https://github.com/dodopayments/dodopayments-java/commit/def4bcb4e37bfa111b8fa9c673219d6fe878416e))

## [1.107.0](https://github.com/dodopayments/dodopayments-java/compare/v1.106.1...v1.107.0) (2026-07-04)


### Features

* **api:** register Feature/FeatureType models and expose customer entitlement-grants list endpoint ([4592662](https://github.com/dodopayments/dodopayments-java/commit/459266233bab28933acbea3bf318bd246fe0da33))
* **api:** register Feature/FeatureType models and expose customer entitlement-grants list endpoint ([3eb5200](https://github.com/dodopayments/dodopayments-java/commit/3eb5200413a483a355215fa5be490cb4cce2fdc8))

## [1.106.1](https://github.com/dodopayments/dodopayments-java/compare/v1.106.0...v1.106.1) (2026-06-27)


### Bug Fixes

* **api:** add allow_editing_addons checkout flag and refine schema descriptions ([0d260a8](https://github.com/dodopayments/dodopayments-java/commit/0d260a8383a0b58d06fa4eaaf6dd0ca5b2002c35))
* **api:** add allow_editing_addons checkout flag and refine schema descriptions ([c5c8ae9](https://github.com/dodopayments/dodopayments-java/commit/c5c8ae9365635ceff6a42a967e13c7cf4d3502ca))

## [1.106.0](https://github.com/dodopayments/dodopayments-java/compare/v1.105.1...v1.106.0) (2026-06-23)


### Features

* **api:** regenerate SDK from latest OpenAPI spec ([760ddd9](https://github.com/dodopayments/dodopayments-java/commit/760ddd9a1c3c012fa178eba8c907750795965d79))
* **api:** regenerate SDK from latest OpenAPI spec ([b9f1483](https://github.com/dodopayments/dodopayments-java/commit/b9f148396f554da72dbb4e880c01a0ee59038ba3))

## [1.105.1](https://github.com/dodopayments/dodopayments-java/compare/v1.105.0...v1.105.1) (2026-06-17)


### Chores

* restore release-please-owned files from main ([e1ceb68](https://github.com/dodopayments/dodopayments-java/commit/e1ceb6892094ba253e8724668979906d7a0a93e9))

## [1.105.0](https://github.com/dodopayments/dodopayments-java/compare/v1.104.0...v1.105.0) (2026-06-16)


### Features

* **api:** regenerate SDK from latest OpenAPI spec ([366709f](https://github.com/dodopayments/dodopayments-java/commit/366709ff80450da58273424b9286dcbb1e8c9611))

## [1.103.0](https://github.com/dodopayments/dodopayments-java/compare/v1.102.1...v1.103.0) (2026-06-12)


### Features

* **api:** regenerate SDK from latest OpenAPI spec ([d521f0e](https://github.com/dodopayments/dodopayments-java/commit/d521f0eab458a8a9c3a8ff9585a4cef650ca8106))
* **api:** regenerate SDK from latest OpenAPI spec ([8a9748c](https://github.com/dodopayments/dodopayments-java/commit/8a9748c2c36902fb0613dfea61c69279e1dc1016))
* **api:** regenerate SDK from OpenAPI spec 1.104.0 ([816be7e](https://github.com/dodopayments/dodopayments-java/commit/816be7ebc557e4c2468b173cf12c9ef9c7417fb9))


### Chores

* integrate 1.104.0 custom-code seal into main ancestry (tree-neutral) ([792382d](https://github.com/dodopayments/dodopayments-java/commit/792382d4ea91c7aa1ab888c308ef81647405b762))
* **seal:** re-establish ancestry to released main [skip ci] ([daae000](https://github.com/dodopayments/dodopayments-java/commit/daae000affe07a76fde55187f167830a42c79403))
