# Changelog

## [8.11.0](https://github.com/Finch-API/finch-api-java/compare/v8.10.0...v8.11.0) (2026-12-17)


### Features

* **benefits:** don't reuse an unenroll task when the stop date changes - DDR-1360 ([bfef801](https://github.com/Finch-API/finch-api-java/commit/bfef80137abc5a896a4487cae34f30f283106398))

## [8.10.0](https://github.com/Finch-API/finch-api-java/compare/v8.9.2...v8.10.0) (2026-12-11)


### Features

* **benefit-plan-admin:** accept coverage date, individual and plan filters on the list endpoints [DDR-1177] ([24d04b7](https://github.com/Finch-API/finch-api-java/commit/24d04b749dd612ac48b4efd871cc09005b3c6467))
* **benefits:** report pending employer approval on Paycom deduction jobs ([6d09946](https://github.com/Finch-API/finch-api-java/commit/6d09946ccf8793d2ea53a8d9d375115640969e62))
* **benefits:** return 422 when no payroll codes are mapped on benefits read [DDR-1016] ([1516006](https://github.com/Finch-API/finch-api-java/commit/15160061a0431506094eeec945c4315b6668c49d))
* **manual_task:** expose sla_deadline on GET /jobs/manual/{job_id} [DDR-705] ([c0a910a](https://github.com/Finch-API/finch-api-java/commit/c0a910aff770842ce84003dcea92879c7d436700))


### Bug Fixes

* **connect:** only auto-pick auth methods enabled for the application - DDR-1232 ([7e13d14](https://github.com/Finch-API/finch-api-java/commit/7e13d146b2952aa683aca96458d7e3bd677b4364))
* **connect:** treat allow_multi_account_connections as always true ([a1420e7](https://github.com/Finch-API/finch-api-java/commit/a1420e720caac25a1135235dfa2be2dcb6d5ae56))


### Chores

* **codeowners:** DEVOPS-390 Transfer SDK ownership to Data Delivery ([#3](https://github.com/Finch-API/finch-api-java/issues/3)) ([90bbb61](https://github.com/Finch-API/finch-api-java/commit/90bbb618e441f3b3978fe8e3d99132399be222b1))
* **codeowners:** DEVOPS-390 Transfer SDK ownership to Data Delivery ([#596](https://github.com/Finch-API/finch-api-java/issues/596)) ([207dc82](https://github.com/Finch-API/finch-api-java/commit/207dc820a879f012f7684c243569c4ee6cfecafa))
* **codeowners:** transfer ownership to data delivery ([207dc82](https://github.com/Finch-API/finch-api-java/commit/207dc820a879f012f7684c243569c4ee6cfecafa))
* **codeowners:** transfer ownership to data delivery ([90bbb61](https://github.com/Finch-API/finch-api-java/commit/90bbb618e441f3b3978fe8e3d99132399be222b1))


### Documentation

* **ben-admin:** publish dependent coverage start_date, end_date and status [DDR-1297] ([82523de](https://github.com/Finch-API/finch-api-java/commit/82523de6817bb40f2cb3ae8ef50f9a94d2d6f683))
* pending employer approval on the manual job ([396d499](https://github.com/Finch-API/finch-api-java/commit/396d499c7436903b8f6ee654853a42cb911942d1))
* **spec:** document entity_ids on job-status, forward and sandbox endpoints [DDR-1244] ([d8df7e1](https://github.com/Finch-API/finch-api-java/commit/d8df7e16598f05320fa3959571a9534382c5dca6))

## [8.9.2](https://github.com/Finch-API/finch-api-java/compare/v8.9.1...v8.9.2) (2026-10-30)


### Documentation

* **spec:** fix OpenAPI lint errors flagged by Unum's Spectral review [DDR-984] ([a060975](https://github.com/Finch-API/finch-api-java/commit/a0609756fa0a11ec04f8608096a53ee08d0decc3))

## [8.9.1](https://github.com/Finch-API/finch-api-java/compare/v8.9.0...v8.9.1) (2026-10-22)


### Documentation

* **spec:** clarify redirect_uri requirement on connect and token endpoints [DDR-1050] ([dd485cf](https://github.com/Finch-API/finch-api-java/commit/dd485cff9ae9960eed61e9e2cf6521c9b339b860))
* **spec:** document missing entity_ids error for multi-entity connections [DDR-1051] ([a73c0de](https://github.com/Finch-API/finch-api-java/commit/a73c0dec8539da4ef811ff58b72ce1c9b735cbdf))

## [8.9.0](https://github.com/Finch-API/finch-api-java/compare/v8.8.3...v8.9.0) (2026-10-13)


### Features

* **employment:** expose benefit_eligibility_class on the API surface [INT-4092] ([2f23ba3](https://github.com/Finch-API/finch-api-java/commit/2f23ba38d04f1ef48f7c57ac348215a270219d14))

## [8.8.3](https://github.com/Finch-API/finch-api-java/compare/v8.8.2...v8.8.3) (2026-10-01)


### Documentation

* **spec:** document phone number format on individual phone_numbers ([fe14526](https://github.com/Finch-API/finch-api-java/commit/fe14526225b9f62145bbd82dc391d49f7db632da))

## [8.8.2](https://github.com/Finch-API/finch-api-java/compare/v8.8.1...v8.8.2) (2026-09-15)


### Bug Fixes

* **sdk:** restore basic authentication for providers ([de6c5f0](https://github.com/Finch-API/finch-api-java/commit/de6c5f03bd9660d6d4d04e78d3ea08e2dde97179))

## [8.8.1](https://github.com/Finch-API/finch-api-java/compare/v8.8.0...v8.8.1) (2026-08-21)


### Bug Fixes

* **stainless:** prevent codegen release deadlock - PLAT-3989 ([3054c51](https://github.com/Finch-API/finch-api-java/commit/3054c51ebb575bfa414a597d0f816e6bcdf30587))

## [8.8.0](https://github.com/Finch-API/finch-api-java/compare/v8.7.0...v8.8.0) (2026-08-20)


### Features

* **stainless:** migrate SDK generation from Stainless SaaS to self-hosted stlc - PLAT-3989 ([5e769ca](https://github.com/Finch-API/finch-api-java/commit/5e769ca6784c45cdadcd2e819850603351d4dd1c))

## 8.7.0 (2026-08-07)

Full Changelog: [v8.6.0...v8.7.0](https://github.com/Finch-API/finch-api-java/compare/v8.6.0...v8.7.0)

### Features

* **api:** api update ([e240d80](https://github.com/Finch-API/finch-api-java/commit/e240d80e9ac01be02718f71f2510d3498af1d22f))

## 8.6.0 (2026-08-07)

Full Changelog: [v8.5.0...v8.6.0](https://github.com/Finch-API/finch-api-java/compare/v8.5.0...v8.6.0)

### Features

* **api:** api update ([4a27c04](https://github.com/Finch-API/finch-api-java/commit/4a27c042ff5ac35bb2640fedca93d104acafb397))

## 8.5.0 (2026-08-03)

Full Changelog: [v8.4.0...v8.5.0](https://github.com/Finch-API/finch-api-java/compare/v8.4.0...v8.5.0)

### Features

* **api:** api update ([6eee981](https://github.com/Finch-API/finch-api-java/commit/6eee9817f8895550f8479268982d92e67bc3ddad))


### Chores

* **internal:** codegen related update ([4cf81a9](https://github.com/Finch-API/finch-api-java/commit/4cf81a95b326eb6936889eb50df8a10d346e63cd))

## 8.4.0 (2026-07-17)

Full Changelog: [v8.3.0...v8.4.0](https://github.com/Finch-API/finch-api-java/compare/v8.3.0...v8.4.0)

### Features

* **api:** api update ([831ea02](https://github.com/Finch-API/finch-api-java/commit/831ea02c3f30a075b8e897bf89ca7f961dbff228))
* **stlc:** configurable CI runner and private-production-repo support in workflow templates ([ef001e4](https://github.com/Finch-API/finch-api-java/commit/ef001e4cc000b0570e7046973969153dca2100b3))

## 8.3.0 (2026-07-15)

Full Changelog: [v8.2.0...v8.3.0](https://github.com/Finch-API/finch-api-java/compare/v8.2.0...v8.3.0)

### Features

* **api:** api update ([36c3cd0](https://github.com/Finch-API/finch-api-java/commit/36c3cd091e42c22722105b43d8a035186c4166f4))

## 8.2.0 (2026-07-13)

Full Changelog: [v8.1.0...v8.2.0](https://github.com/Finch-API/finch-api-java/compare/v8.1.0...v8.2.0)

### Features

* **api:** api update ([3de68b0](https://github.com/Finch-API/finch-api-java/commit/3de68b03ee9fe17eb3c14e26d238a74e3ffcc8fc))

## 8.1.0 (2026-07-01)

Full Changelog: [v8.0.1...v8.1.0](https://github.com/Finch-API/finch-api-java/compare/v8.0.1...v8.1.0)

### Features

* **api:** api update ([b5360c2](https://github.com/Finch-API/finch-api-java/commit/b5360c2520a35697ce4182549cbfcfaed9fb8f1f))

## 8.0.1 (2026-06-25)

Full Changelog: [v8.0.0...v8.0.1](https://github.com/Finch-API/finch-api-java/compare/v8.0.0...v8.0.1)

## 8.0.0 (2026-06-22)

Full Changelog: [v7.10.0...v8.0.0](https://github.com/Finch-API/finch-api-java/compare/v7.10.0...v8.0.0)

### Bug Fixes

* **payroll:** pay_statement_item is now a direct subresource of hris instead of company ([d5a0907](https://github.com/Finch-API/finch-api-java/commit/d5a09070b404bdd5ba5bbaf85e91d8112b094328))

## 7.10.0 (2026-06-22)

Full Changelog: [v7.9.0...v7.10.0](https://github.com/Finch-API/finch-api-java/compare/v7.9.0...v7.10.0)

### Features

* **api:** manual updates ([129e488](https://github.com/Finch-API/finch-api-java/commit/129e48802a0f06507467b20b85424e41738a3242))

## 7.9.0 (2026-06-09)

Full Changelog: [v7.8.1...v7.9.0](https://github.com/Finch-API/finch-api-java/compare/v7.8.1...v7.9.0)

### Features

* **api:** api update ([2c7a1f3](https://github.com/Finch-API/finch-api-java/commit/2c7a1f3e313a14ff83597edc466c9ae2d40038d3))

## 7.8.1 (2026-05-13)

Full Changelog: [v7.8.0...v7.8.1](https://github.com/Finch-API/finch-api-java/compare/v7.8.0...v7.8.1)

### Chores

* **internal:** codegen related update ([2893186](https://github.com/Finch-API/finch-api-java/commit/2893186dbe22a68d0997cf817420cb0ccc0450f4))

## 7.8.0 (2026-05-12)

Full Changelog: [v7.7.0...v7.8.0](https://github.com/Finch-API/finch-api-java/compare/v7.7.0...v7.8.0)

### Features

* **api:** add register benefits method ([6e858e5](https://github.com/Finch-API/finch-api-java/commit/6e858e5cf21cc0a006e19444192ac43a2948f781))
* **api:** manual updates ([ad2d05d](https://github.com/Finch-API/finch-api-java/commit/ad2d05dfca49f26443d904e242b7eea45a79fcb9))

## 7.7.0 (2026-05-12)

Full Changelog: [v7.6.0...v7.7.0](https://github.com/Finch-API/finch-api-java/compare/v7.6.0...v7.7.0)

### Features

* **api:** api update ([2770448](https://github.com/Finch-API/finch-api-java/commit/2770448e81bb18a11768ec07fa50741a1fd9c7d1))
* **api:** api update ([7428d26](https://github.com/Finch-API/finch-api-java/commit/7428d26b5ce8d48cc778572db6d00ea611959210))
* **api:** api update ([e79d0da](https://github.com/Finch-API/finch-api-java/commit/e79d0da99c2159e1f123aa35f1721305dd81947a))
* **api:** api update ([9a22d87](https://github.com/Finch-API/finch-api-java/commit/9a22d87cee43b9e72021f9c0f290135fdc5b0d88))
* **api:** api update ([e0941b9](https://github.com/Finch-API/finch-api-java/commit/e0941b90677171c959aef86ae567e217f7ee2280))
* **api:** api update ([b81180a](https://github.com/Finch-API/finch-api-java/commit/b81180a374d0e2d4515bbc7ced304a2155c57970))
* **api:** change auth to npm to oidc ([22cb9c3](https://github.com/Finch-API/finch-api-java/commit/22cb9c3fec88c8f8613e4333c81acaf1574873b8))
* **api:** manual updates ([f4455bb](https://github.com/Finch-API/finch-api-java/commit/f4455bb1d4d48bbd73889e2cb47ed36f3f034de6))
* **client:** add connection pooling option ([b32cb5e](https://github.com/Finch-API/finch-api-java/commit/b32cb5e30dd6c8c6e095bf12c1a35c7346adc363))
* **client:** add more convenience service method overloads ([98dfad7](https://github.com/Finch-API/finch-api-java/commit/98dfad72afb87db1f74daf8599ddd1c4ff9b8a12))
* **client:** improve logging ([45718e3](https://github.com/Finch-API/finch-api-java/commit/45718e35cfb88e46aafec5206b2b925eea6ef2a2))
* **client:** more robust error parsing ([31c1298](https://github.com/Finch-API/finch-api-java/commit/31c1298070aa84ef57221071726792bc101413fe))
* **client:** support proxy authentication ([164fca2](https://github.com/Finch-API/finch-api-java/commit/164fca2658a181686fc63bb7217a671355898912))
* support setting headers via env ([3d5f1bb](https://github.com/Finch-API/finch-api-java/commit/3d5f1bb1b67cff6fc2e6549e554e4a92e6625457))


### Bug Fixes

* **api:** remove invalid transform config ([8e955cc](https://github.com/Finch-API/finch-api-java/commit/8e955cc8ecb96538951c34e69abcc59542d56730))
* **client:** allow updating header/query affecting fields in `toBuilder()` ([a2bef27](https://github.com/Finch-API/finch-api-java/commit/a2bef2796c1853918e215e3181d98a8e85f755a0))
* **client:** incorrect `Retry-After` parsing ([184ead0](https://github.com/Finch-API/finch-api-java/commit/184ead0c155c912e8be8207a200e71b05b9928a6))
* **docs:** fix mcp installation instructions for remote servers ([2263e95](https://github.com/Finch-API/finch-api-java/commit/2263e9537df43a609878091903108ecbf216ea76))


### Performance Improvements

* **client:** create one json mapper ([fa5904f](https://github.com/Finch-API/finch-api-java/commit/fa5904fc90f522bc0685f84b0a80396ed6bb8775))


### Chores

* **api:** minor updates ([517681b](https://github.com/Finch-API/finch-api-java/commit/517681b1ab0f11cfb16e5652597a73734ed94314))
* **ci:** skip lint on metadata-only changes ([097c2e8](https://github.com/Finch-API/finch-api-java/commit/097c2e82ecee3fc1a290a09fde1e36ef63092224))
* **ci:** skip uploading artifacts on stainless-internal branches ([511e088](https://github.com/Finch-API/finch-api-java/commit/511e08806a8b10ff2f9f2646ba57c1b126e82929))
* drop apache dependency ([7e8f6e8](https://github.com/Finch-API/finch-api-java/commit/7e8f6e84b6f957bae05e2f27ba9cf2c46658adcd))
* **internal:** allow passing args to `./scripts/test` ([5a4b86a](https://github.com/Finch-API/finch-api-java/commit/5a4b86a8afa2a0940f3f751ff4927a9f7c649973))
* **internal:** codegen related update ([7e59d99](https://github.com/Finch-API/finch-api-java/commit/7e59d9979522714a8346fed5595bc77d593edcb0))
* **internal:** codegen related update ([4c0d39d](https://github.com/Finch-API/finch-api-java/commit/4c0d39d2d70f43e4b0050c37687b1c90ad307b9f))
* **internal:** codegen related update ([9390e9d](https://github.com/Finch-API/finch-api-java/commit/9390e9d48290fcf34aff35c5f934f609d2afba06))
* **internal:** expand imports ([3ee90d0](https://github.com/Finch-API/finch-api-java/commit/3ee90d078b22210aad648c55d3165b8bd225f97a))
* **internal:** make `OkHttp` constructor internal ([4817a04](https://github.com/Finch-API/finch-api-java/commit/4817a0454a026d3f46018245dcc16bd4f2b850af))
* **internal:** tweak CI branches ([0a639b6](https://github.com/Finch-API/finch-api-java/commit/0a639b6323addc4b26f69eb0b5538325a84d35fe))
* **internal:** update `TestServerExtension` comment ([4f87f8c](https://github.com/Finch-API/finch-api-java/commit/4f87f8c75e35f859abd3f6bb53b0f10d9334c43a))
* **internal:** update gitignore ([c5b3f87](https://github.com/Finch-API/finch-api-java/commit/c5b3f876b0c417adf13f12aac4eb826ff9c1cbb8))
* **internal:** update multipart form array serialization ([971b625](https://github.com/Finch-API/finch-api-java/commit/971b625704582df1c587ddfbb0134b695b49f486))
* **internal:** update retry delay tests ([74d13c9](https://github.com/Finch-API/finch-api-java/commit/74d13c9d830887e3bab570b94d54422d695377ba))
* **internal:** upgrade AssertJ ([1969203](https://github.com/Finch-API/finch-api-java/commit/196920329becccc50491e2daf3ed2dc66df36476))
* make `Properties` more resilient to `null` ([0019871](https://github.com/Finch-API/finch-api-java/commit/0019871d4b03fc59e37876ed1c6b789a26898d42))
* redact api-key headers in debug logs ([57fb214](https://github.com/Finch-API/finch-api-java/commit/57fb2149a865153d8a1096e9bd48bfb1cc674378))
* remove duplicated dokka setup ([a136d65](https://github.com/Finch-API/finch-api-java/commit/a136d65e7fe094dae7c7f21f6cc317736ea84d87))
* **tests:** bump steady to v0.19.4 ([c5bf4b6](https://github.com/Finch-API/finch-api-java/commit/c5bf4b6b4e233046700aac4d7283255987cbf15f))
* **tests:** bump steady to v0.19.5 ([c41f85e](https://github.com/Finch-API/finch-api-java/commit/c41f85ec6c0f686db96ad08c13d30f91b6f134b6))
* **tests:** bump steady to v0.19.6 ([d0696f6](https://github.com/Finch-API/finch-api-java/commit/d0696f688ef503404bd7736173af4619ac3e542e))
* **tests:** bump steady to v0.19.7 ([cc4b8a7](https://github.com/Finch-API/finch-api-java/commit/cc4b8a7db1e6b38a33b0d1e5e1d0f735dbba566d))
* **tests:** bump steady to v0.20.1 ([8ea2902](https://github.com/Finch-API/finch-api-java/commit/8ea290264cdc318aea824ee16e99452395fcd182))
* **tests:** bump steady to v0.20.2 ([62c445f](https://github.com/Finch-API/finch-api-java/commit/62c445f77dc424656b623b5317bd9bee2de78df0))
* **tests:** bump steady to v0.22.1 ([712b749](https://github.com/Finch-API/finch-api-java/commit/712b749d0a26c855a5b4b2971e1e9f57bf86a2f7))


### Documentation

* clarify forwards compat behavior ([766609c](https://github.com/Finch-API/finch-api-java/commit/766609c4199c84faf5df9dc24bb583008a4762f3))


### Refactors

* **tests:** switch from prism to steady ([153f640](https://github.com/Finch-API/finch-api-java/commit/153f6408de564c3ac6e19ef67963f6e11889f289))

## 7.6.0 (2026-01-26)

Full Changelog: [v7.5.2...v7.6.0](https://github.com/Finch-API/finch-api-java/compare/v7.5.2...v7.6.0)

### Features

* **api:** add per endpoint security ([5fafaa5](https://github.com/Finch-API/finch-api-java/commit/5fafaa534db2efd6ce6bb614f42686f3eb734290))
* **api:** api update ([d114bf8](https://github.com/Finch-API/finch-api-java/commit/d114bf8b2a9f7d1ca4d7678b3f84d4415f6de250))
* **api:** api update ([583f215](https://github.com/Finch-API/finch-api-java/commit/583f2157c9ba12c8fb2a4d3357e304a761d80d29))
* **api:** api update ([56c238b](https://github.com/Finch-API/finch-api-java/commit/56c238bc6f032873b09194c07a80fc7becaa2d19))
* **api:** api update ([c9a39db](https://github.com/Finch-API/finch-api-java/commit/c9a39dbf2bf942f09842523e2030a5fc3b4479c2))
* **api:** api update ([e963bfe](https://github.com/Finch-API/finch-api-java/commit/e963bfe49943b1627350bb453aa5e365b6a4e403))
* **api:** api update ([2814404](https://github.com/Finch-API/finch-api-java/commit/28144046563bb50e4cbcdfad70433e966cf40ac7))
* **api:** api update ([f60dbd4](https://github.com/Finch-API/finch-api-java/commit/f60dbd4306fab2c6493196679ff8be9fd0f8d008))
* **api:** api update ([f1ef890](https://github.com/Finch-API/finch-api-java/commit/f1ef890b1ead7d30f4ffb592892623f957d0a03e))
* **api:** api update ([24c0b05](https://github.com/Finch-API/finch-api-java/commit/24c0b059c00f8b0908d66301245164eaee278b7a))
* **api:** api update ([fbab0ba](https://github.com/Finch-API/finch-api-java/commit/fbab0ba5eed5e7f3c75c3c7785ab41b7acb55f19))
* **api:** api update ([3a26e4f](https://github.com/Finch-API/finch-api-java/commit/3a26e4f96315303b48f0775e781d760b50d85929))
* **api:** api update ([5c9fec8](https://github.com/Finch-API/finch-api-java/commit/5c9fec8ead298e28ee3a90309f61a734daa7ed4b))
* **api:** api update ([bc19956](https://github.com/Finch-API/finch-api-java/commit/bc19956c16b1e6fa5f0f37dfee22194da07bede6))
* **api:** api update ([19b774e](https://github.com/Finch-API/finch-api-java/commit/19b774ef845581fa543a5e9d7c540e7d58132c95))
* **api:** api update ([7eff3c6](https://github.com/Finch-API/finch-api-java/commit/7eff3c601e747085742c4560c9e333de4e245dfd))
* **api:** api update ([3503998](https://github.com/Finch-API/finch-api-java/commit/3503998e2b446f9286f5c28a79e62569325898d0))
* **api:** api update ([ea749ed](https://github.com/Finch-API/finch-api-java/commit/ea749ede27636c78c8de471f0941a0d4fb4dec02))
* **api:** api update ([84344df](https://github.com/Finch-API/finch-api-java/commit/84344df511feb9ed95c9736b81514cc4a02e6951))
* **api:** make client id, client secret optional again ([93b2777](https://github.com/Finch-API/finch-api-java/commit/93b27774e3140495ae3feddbc855758049d52fd2))
* **api:** manual updates ([4c8cbc7](https://github.com/Finch-API/finch-api-java/commit/4c8cbc73eed77c2e20e0c2d395ce7499bca43b04))
* **api:** update automated code reviewer selection ([76becaa](https://github.com/Finch-API/finch-api-java/commit/76becaa877296f48c0831fcf0d21875abcb1a44d))
* **client:** add `HttpRequest#url()` method ([b43ba30](https://github.com/Finch-API/finch-api-java/commit/b43ba309b4d56aec597de5108bea5465fceb923b))
* **client:** add convenience overloads for some methods ([28a1baf](https://github.com/Finch-API/finch-api-java/commit/28a1bafa09a4b893f15e9dc967a2df42383105bb))
* **client:** allow configuring dispatcher executor service ([0689bb4](https://github.com/Finch-API/finch-api-java/commit/0689bb4a10bb168576d848f33233545dbc7156f8))
* **client:** expose sleeper option ([5f4376b](https://github.com/Finch-API/finch-api-java/commit/5f4376b1db5e14b1fcd2b8f4e98bd266f292dae5))
* **client:** send `X-Stainless-Kotlin-Version` header ([20e5c53](https://github.com/Finch-API/finch-api-java/commit/20e5c536aa140d08151c39b9572c374642565228))


### Bug Fixes

* **ci:** use java-version 21 for publish step ([46d1d62](https://github.com/Finch-API/finch-api-java/commit/46d1d624faf831e418279de54d5e4bc4d71bf85d))
* **client:** add missing additional properties fields ([2398373](https://github.com/Finch-API/finch-api-java/commit/2398373823e712d63e0283390c90374f82023af3))
* **client:** cancel okhttp call when future cancelled ([86a5dc5](https://github.com/Finch-API/finch-api-java/commit/86a5dc52967c68f4b4d856973e4d5953d76f4af8))
* **client:** deserialization of empty objects ([592591e](https://github.com/Finch-API/finch-api-java/commit/592591e6a48cb3881e9d0588da88786057cdb6e2))
* **client:** disallow coercion from float to int ([2d0273c](https://github.com/Finch-API/finch-api-java/commit/2d0273c3989c811ac16b27abae0de81f2dceb1db))
* **client:** ensure single timer is created per client ([5f4376b](https://github.com/Finch-API/finch-api-java/commit/5f4376b1db5e14b1fcd2b8f4e98bd266f292dae5))
* **client:** fully respect max retries ([94750f2](https://github.com/Finch-API/finch-api-java/commit/94750f288e550ecd8368a725ac1a4e106b05c3b3))
* **client:** incorrect `getPackageVersion` impl ([8d2117e](https://github.com/Finch-API/finch-api-java/commit/8d2117e480463deccd487d13b4cde83a1ce7b5a4))
* **client:** multi-value header serialization ([0fb6659](https://github.com/Finch-API/finch-api-java/commit/0fb6659cae5838c594a8892906244a607a3a7715))
* **client:** preserve time zone in lenient date-time parsing ([30f0600](https://github.com/Finch-API/finch-api-java/commit/30f06008fdbb0a31227177d9903414ff6df83250))
* **client:** send retry count header for max retries 0 ([94750f2](https://github.com/Finch-API/finch-api-java/commit/94750f288e550ecd8368a725ac1a4e106b05c3b3))
* date time deserialization leniency ([fcc607b](https://github.com/Finch-API/finch-api-java/commit/fcc607ba9e5c963c75d4ac5f89c8f994e37afdec))
* fix casing issue ([9d4c016](https://github.com/Finch-API/finch-api-java/commit/9d4c016c75f6c368c9f22cb5be97f57c795d06a8))
* **java:** Resolve name collisions ([63229b5](https://github.com/Finch-API/finch-api-java/commit/63229b5783848125d03187e0b37dc61cc0cf0c79))
* **tests:** skip broken date validation test ([bb45176](https://github.com/Finch-API/finch-api-java/commit/bb451762c67f56c1c9622ec83b936d931c41adea))
* update singularization rules ([6bef352](https://github.com/Finch-API/finch-api-java/commit/6bef35297e00b64fe43687658a463b01cb471dec))


### Chores

* **ci:** reduce log noise ([b8708e5](https://github.com/Finch-API/finch-api-java/commit/b8708e571a3ccf49f5e3f7ed65de412c32d6b106))
* **ci:** upgrade `actions/github-script` ([1813964](https://github.com/Finch-API/finch-api-java/commit/1813964b2614d1ad2d1d5cde621c24f69599afad))
* **ci:** upgrade `actions/setup-java` ([7a3233e](https://github.com/Finch-API/finch-api-java/commit/7a3233eb16aba07614b96b7d05c23335d460209c))
* improve formatter performance ([fd24e7b](https://github.com/Finch-API/finch-api-java/commit/fd24e7b9636dd0b4eb8c9a413c889895c77644ab))
* **internal:** change some comment formatting ([d3b4941](https://github.com/Finch-API/finch-api-java/commit/d3b4941c3d620b181902d447e7be83d37dff2612))
* **internal:** clean up maven repo artifact script and add html documentation to repo root ([eaa7933](https://github.com/Finch-API/finch-api-java/commit/eaa793399dfdc649b9ec6b4fa05594b93310cd41))
* **internal:** codegen related update ([67b9eae](https://github.com/Finch-API/finch-api-java/commit/67b9eaef0fc3df1889daf266a546a1f570f3fb06))
* **internal:** codegen related update ([925032e](https://github.com/Finch-API/finch-api-java/commit/925032e6b2a86225914d17179124fa4247ad36e0))
* **internal:** codegen related update ([62d8e8f](https://github.com/Finch-API/finch-api-java/commit/62d8e8f8209010ff526937ffd9192e62079793ed))
* **internal:** codegen related update ([db5d4c4](https://github.com/Finch-API/finch-api-java/commit/db5d4c44ee1b70ae81f0e42efb61f6f4fc8529db))
* **internal:** correct cache invalidation for `SKIP_MOCK_TESTS` ([58f8c23](https://github.com/Finch-API/finch-api-java/commit/58f8c233b4e9ac4841f2af66db47fad5e88f67a1))
* **internal:** depend on packages directly in example ([94750f2](https://github.com/Finch-API/finch-api-java/commit/94750f288e550ecd8368a725ac1a4e106b05c3b3))
* **internal:** improve maven repo docs ([baeae07](https://github.com/Finch-API/finch-api-java/commit/baeae07eebcd08d98ff4acac2aa8cffb004c22b5))
* **internal:** support uploading Maven repo artifacts to stainless package server ([9873736](https://github.com/Finch-API/finch-api-java/commit/9873736e0a83ab0b004d59e2f0c9865c5789c145))
* **internal:** update `actions/checkout` version ([fa05bce](https://github.com/Finch-API/finch-api-java/commit/fa05bce0f3198fa3a78f2caa227b510696364589))
* **internal:** update maven repo doc to include authentication ([c6606b8](https://github.com/Finch-API/finch-api-java/commit/c6606b83d0b6673b3d4d56519038d8c0a3e57be9))
* **ownership:** move from data to platform team ([#558](https://github.com/Finch-API/finch-api-java/issues/558)) ([fcd08ea](https://github.com/Finch-API/finch-api-java/commit/fcd08ea7d032a3249b306b464aef92dfa0bd6b95))
* remove memory upper bound from publishing step ([a118c48](https://github.com/Finch-API/finch-api-java/commit/a118c48200235a49f838a719f7484fbd1a6090d7))
* test on Jackson 2.14.0 to avoid encountering FasterXML/jackson-databind[#3240](https://github.com/Finch-API/finch-api-java/issues/3240) in tests ([fcc607b](https://github.com/Finch-API/finch-api-java/commit/fcc607ba9e5c963c75d4ac5f89c8f994e37afdec))


### Documentation

* add comment for arbitrary value fields ([a1f83d6](https://github.com/Finch-API/finch-api-java/commit/a1f83d66c48ee7f1bc9f2c0fc70b3a3d52fec6ec))
* prominently feature MCP server setup in root SDK readmes ([fce4bb1](https://github.com/Finch-API/finch-api-java/commit/fce4bb19c061af82790d425778d5a44ba069b15c))
* remove `$` for better copy-pasteabality ([39ae10c](https://github.com/Finch-API/finch-api-java/commit/39ae10cac9281088b6ede4bd2106f205921b6f2e))


### Refactors

* **client:** handling of absent pagination total ([15b40fc](https://github.com/Finch-API/finch-api-java/commit/15b40fc2a69417b872dd376c93db67e68adc0478))

## 7.5.2 (2025-08-20)

Full Changelog: [v7.5.1...v7.5.2](https://github.com/Finch-API/finch-api-java/compare/v7.5.1...v7.5.2)

### Chores

* **client:** refactor closing / shutdown ([133f431](https://github.com/Finch-API/finch-api-java/commit/133f4314793c2b74f97970d257b1c9d25c9ed3de))
* **internal:** support running formatters directly ([fb89e60](https://github.com/Finch-API/finch-api-java/commit/fb89e608a0822ba5122f9ea5e3fa0fa561b1f388))

## 7.5.1 (2025-08-14)

Full Changelog: [v7.5.0...v7.5.1](https://github.com/Finch-API/finch-api-java/compare/v7.5.0...v7.5.1)

### Chores

* **ci:** add build job ([c822318](https://github.com/Finch-API/finch-api-java/commit/c822318168ff1ed0865bdcb5725b087256e40482))

## 7.5.0 (2025-08-14)

Full Changelog: [v7.4.0...v7.5.0](https://github.com/Finch-API/finch-api-java/compare/v7.4.0...v7.5.0)

### Features

* add retryable exception ([451adb3](https://github.com/Finch-API/finch-api-java/commit/451adb3fea351e5e905f4f947b96ffb0692fc381))
* **api:** api update ([e282b93](https://github.com/Finch-API/finch-api-java/commit/e282b93f4af685cb1f90e0d3f625992f2244fca7))
* **api:** api update ([21029e1](https://github.com/Finch-API/finch-api-java/commit/21029e1962110fd6394a08af08b97ae39e784e79))
* **client:** ensure compat with proguard ([56c3b0b](https://github.com/Finch-API/finch-api-java/commit/56c3b0bcad2cff10e9b412efe55230544214dfcd))


### Bug Fixes

* **client:** prioritise bearer auth ([3e8af3a](https://github.com/Finch-API/finch-api-java/commit/3e8af3ad0b7ba3f17f845da25205fcd12df9389e))
* **client:** r8 support ([700fb08](https://github.com/Finch-API/finch-api-java/commit/700fb080718f1b339860b9e384f3f359a0e6290f))


### Performance Improvements

* **internal:** make formatting faster ([6c97cb5](https://github.com/Finch-API/finch-api-java/commit/6c97cb5e79daab075eb43efb35ab992baa011770))


### Chores

* **example:** fix run example comment ([316356f](https://github.com/Finch-API/finch-api-java/commit/316356fb19963ef6ef9698102f2f66ea7111d8be))
* increase max gradle JVM heap to 8GB ([1eed053](https://github.com/Finch-API/finch-api-java/commit/1eed053bef23cc9aa82085af0d17c94adc63e225))
* **internal:** add async lock helper ([290ee95](https://github.com/Finch-API/finch-api-java/commit/290ee954c5520a181678d8472e5849a42485b1ae))
* **internal:** bump ci test timeout ([9e577c2](https://github.com/Finch-API/finch-api-java/commit/9e577c2f9c082d753abca9d7b2157f5dbc1d3536))
* **internal:** dynamically determine included projects ([a9f3ad6](https://github.com/Finch-API/finch-api-java/commit/a9f3ad61141a729a69b5482e65537af3f247fe75))
* **internal:** format identity methods ([fee1332](https://github.com/Finch-API/finch-api-java/commit/fee13320c0585e2ff8ac12e08de92619d81504e9))
* **internal:** reduce proguard ci logging ([97228cc](https://github.com/Finch-API/finch-api-java/commit/97228cca761aa1e433639279102a592877e87dca))
* **internal:** support passing arguments to test script ([ed21d5f](https://github.com/Finch-API/finch-api-java/commit/ed21d5f3060c72300e10783daa1845c2b05fb30b))
* **internal:** update comment in script ([9a58acb](https://github.com/Finch-API/finch-api-java/commit/9a58acbb6d50ac2c08c2a00243fc547d8f6193fe))
* update @stainless-api/prism-cli to v5.15.0 ([9338715](https://github.com/Finch-API/finch-api-java/commit/93387157cbd7f20a97e713952ae8eacd34a6129f))

## 7.4.0 (2025-07-24)

Full Changelog: [v7.3.1...v7.4.0](https://github.com/Finch-API/finch-api-java/compare/v7.3.1...v7.4.0)

### Features

* **api:** api update ([f1f21d9](https://github.com/Finch-API/finch-api-java/commit/f1f21d90ad56582d33c0e1f8b7248cba3ccf381a))
* **api:** api update ([21939b3](https://github.com/Finch-API/finch-api-java/commit/21939b3e793ae932cfe333a50e4996388900464f))
* **client:** add `{QueryParams,Headers}#put(String, JsonValue)` methods ([c85d73a](https://github.com/Finch-API/finch-api-java/commit/c85d73ace557d4a52fadccbfca80ebf81a63c15d))
* **client:** add https config options ([4ae1b1a](https://github.com/Finch-API/finch-api-java/commit/4ae1b1ad7b9ba3f76f027ae32e5bee6525706dd5))
* **client:** allow configuring env via system properties ([acdb059](https://github.com/Finch-API/finch-api-java/commit/acdb059e62754399064125ff41c1d5a2ac1305ab))


### Bug Fixes

* **client:** accidental mutability of some classes ([f1e80c0](https://github.com/Finch-API/finch-api-java/commit/f1e80c04aca7aa069e3a653252705e1e32d3d018))
* **client:** ensure error handling always occurs ([98e72bc](https://github.com/Finch-API/finch-api-java/commit/98e72bc3ee2085f94175a8326f2bc75c11dca281))
* **internal:** fix error handlers on ClientImpl ([8cfda8e](https://github.com/Finch-API/finch-api-java/commit/8cfda8eb135f79e051f882b23eeb61e18367da5b))
* use errorHandler ([f1f1119](https://github.com/Finch-API/finch-api-java/commit/f1f11199de44aa3277553ffdfa35715e966bc13c))


### Chores

* **ci:** bump `actions/setup-java` to v4 ([a15c7b6](https://github.com/Finch-API/finch-api-java/commit/a15c7b62eedd8278ea6f4cc65dc1211b3d2c92da))
* **internal:** allow running specific example from cli ([c1eebc5](https://github.com/Finch-API/finch-api-java/commit/c1eebc5989312477b4c60d26e21e7b59e43a6c1d))
* **internal:** refactor delegating from client to options ([e9e1c40](https://github.com/Finch-API/finch-api-java/commit/e9e1c400440734ec210fc759149de5b014102d11))
* **internal:** remove unnecessary `[...]` in `[@see](https://github.com/see)` ([8b2df3c](https://github.com/Finch-API/finch-api-java/commit/8b2df3cab95afc11b9275bbce043a7ba061a1c26))


### Documentation

* fix missing readme comment ([32795c6](https://github.com/Finch-API/finch-api-java/commit/32795c657795d4855a237d88ef8509cd6c420aee))
* more code comments ([7e48fcf](https://github.com/Finch-API/finch-api-java/commit/7e48fcff3d3c3a80fae1585250d7ae9767a8cea7))

## 7.3.1 (2025-07-08)

Full Changelog: [v7.3.0...v7.3.1](https://github.com/Finch-API/finch-api-java/compare/v7.3.0...v7.3.1)

### Chores

* **ci:** ensure docs generation always succeeds ([0da4805](https://github.com/Finch-API/finch-api-java/commit/0da480548ffd12fdff25f9174958098cafe17d67))

## 7.3.0 (2025-07-02)

Full Changelog: [v7.2.0...v7.3.0](https://github.com/Finch-API/finch-api-java/compare/v7.2.0...v7.3.0)

### Features

* **api:** api update ([ba2711a](https://github.com/Finch-API/finch-api-java/commit/ba2711a7466433c91cafd023ab09a29dda400322))
* **api:** api update ([85f964f](https://github.com/Finch-API/finch-api-java/commit/85f964f88bf80872817b2eff4e8a1017a9fabb4e))
* **api:** api update ([d06d641](https://github.com/Finch-API/finch-api-java/commit/d06d641383d5b756ed558ce9dc23382995855b97))
* **api:** api update ([ad3d78f](https://github.com/Finch-API/finch-api-java/commit/ad3d78f6515a72e9bc485e5eb9a5dfd98e8cd3d9))
* **client:** add a `withOptions` method ([a6d2027](https://github.com/Finch-API/finch-api-java/commit/a6d2027c37a9dcf2582041bfa003b3d52a2699f4))
* **client:** implement per-endpoint base URL support ([9b313e8](https://github.com/Finch-API/finch-api-java/commit/9b313e857a753068e492ffc9fd8a2a9022664ac9))


### Bug Fixes

* **ci:** release-doctor — report correct token name ([9ec953f](https://github.com/Finch-API/finch-api-java/commit/9ec953ffd3bc6c481f8b426db00fdee0364f737f))
* **client:** `hasNextPage` impl for some classes ([1d74258](https://github.com/Finch-API/finch-api-java/commit/1d74258cd7af29bab12fa98e22201fdd736ff70e))
* **client:** bump max requests per host to max requests (5 -&gt; 64) ([c2130c2](https://github.com/Finch-API/finch-api-java/commit/c2130c25fe4053c6d85800dbf4e00935b85ff293))
* **client:** don't close client on `withOptions` usage when original is gc'd ([f16754f](https://github.com/Finch-API/finch-api-java/commit/f16754fba73202a310517fafa12da662f70030e2))
* **client:** fix PayStatementResponse body ([6e3128c](https://github.com/Finch-API/finch-api-java/commit/6e3128c15c5554728a0a1ab30f52458031d52f6c))
* **client:** remove `@MustBeClosed` for future returning methods ([17cef16](https://github.com/Finch-API/finch-api-java/commit/17cef164e3b1da2ee49ed2c8e134bc3b2ff22e18))
* **client:** update pagination ([d6b79ed](https://github.com/Finch-API/finch-api-java/commit/d6b79edb8319349a9b1141eb686f1e72b45929aa))
* missing baseUrl call ([2040de9](https://github.com/Finch-API/finch-api-java/commit/2040de9e68d7b36faf74855e99b3e6d2d960cf7b))


### Chores

* **ci:** enable for pull requests ([d88d4b3](https://github.com/Finch-API/finch-api-java/commit/d88d4b39718a89f914aa89ad944d67eabb833f7a))
* **ci:** only run for pushes and fork pull requests ([65d0eb9](https://github.com/Finch-API/finch-api-java/commit/65d0eb99b3b44fca36f3b1598911b242f1405ef0))
* **docs:** grammar improvements ([ec2fe8b](https://github.com/Finch-API/finch-api-java/commit/ec2fe8b45c5898aee580617acbce9364802647be))
* **internal:** codegen related update ([ec234c1](https://github.com/Finch-API/finch-api-java/commit/ec234c1c781c1453c7cea59e897420e0b820a15b))
* **tests:** skip endpoints with basic auth ([6c2f07f](https://github.com/Finch-API/finch-api-java/commit/6c2f07f7ce293abdf78dd6584111eb1fcb6b7b52))


### Refactors

* **internal:** minor `ClientOptionsTest` change ([459de5c](https://github.com/Finch-API/finch-api-java/commit/459de5c5529c89b73febf0d0b30c12d46d314460))

## 7.2.0 (2025-05-16)

Full Changelog: [v7.1.0...v7.2.0](https://github.com/Finch-API/finch-api-java/compare/v7.1.0...v7.2.0)

### Features

* **api:** api update ([b3a270c](https://github.com/Finch-API/finch-api-java/commit/b3a270c4bb71fc109642968652ff6ab99c73d9b6))

## 7.1.0 (2025-05-16)

Full Changelog: [v7.0.0...v7.1.0](https://github.com/Finch-API/finch-api-java/compare/v7.0.0...v7.1.0)

### Features

* **api:** api update ([c5fd789](https://github.com/Finch-API/finch-api-java/commit/c5fd789cdfe81c008678b52250feef981f2fa2b6))

## 7.0.0 (2025-05-16)

Full Changelog: [v6.0.0...v7.0.0](https://github.com/Finch-API/finch-api-java/compare/v6.0.0...v7.0.0)

### ⚠ BREAKING CHANGES

* **client:** extract auto pagination to shared classes
* **client:** **Migration:** - If you were referencing the `AutoPager` class on a specific `*Page` or `*PageAsync` type, then you should instead reference the shared `AutoPager` and `AutoPagerAsync` types, under the `core` package
    - `AutoPagerAsync` now has different usage. You can call `.subscribe(...)` on the returned object instead to get called back each page item. You can also call `onCompleteFuture()` to get a future that completes when all items have been processed. Finally, you can call `.close()` on the returned object to stop auto-paginating early
    - If you were referencing `getNextPage` or `getNextPageParams`:
       - Swap to `nextPage()` and `nextPageParams()`
       - Note that these both now return non-optional types (use `hasNextPage()` before calling these, since they will throw if it's impossible to get another page)

### Features

* **api:** api update ([f226da9](https://github.com/Finch-API/finch-api-java/commit/f226da9c89911bb4f3f39f3657c2f725d0773e7a))
* **api:** api update ([7932861](https://github.com/Finch-API/finch-api-java/commit/79328615d98546e904f7cf99c222f7645ecd9131))
* **api:** api update ([17bd5c1](https://github.com/Finch-API/finch-api-java/commit/17bd5c172f3ef94e68846f5b18670b42560e1fce))
* **client:** allow providing some params positionally ([ec6fa40](https://github.com/Finch-API/finch-api-java/commit/ec6fa40e9be337318708f336e853b3f9e551dd47))
* **client:** extract auto pagination to shared classes ([c4a8874](https://github.com/Finch-API/finch-api-java/commit/c4a8874a3f7799b0d689beaafd00cf1a3727f0ea))

## 6.0.0 (2025-05-08)

Full Changelog: [v5.5.0...v6.0.0](https://github.com/Finch-API/finch-api-java/compare/v5.5.0...v6.0.0)

### ⚠ BREAKING CHANGES

* **client:** don't require end-users to specify constants
* **client:** **Migration:** Builder methods that previously accepted a single possible value no longer need to be called.

### Features

* **api:** api update ([59c1d39](https://github.com/Finch-API/finch-api-java/commit/59c1d397d17589eec93f6c1dab760aaa1d548188))
* **api:** api update ([2aa8003](https://github.com/Finch-API/finch-api-java/commit/2aa8003c7dfeb9be0a15a57d1c46931a7f85ab3e))
* **api:** api update ([988e834](https://github.com/Finch-API/finch-api-java/commit/988e8348cd1d2e31f5e2aaa91adfc835ae973ba0))
* **api:** api update ([b98adb3](https://github.com/Finch-API/finch-api-java/commit/b98adb325de5d5b7220bbeac1f1e5fd56f7a0c13))
* **api:** api update ([f816b28](https://github.com/Finch-API/finch-api-java/commit/f816b281bd01e85660f613f14431a43eb761a221))
* **api:** api update ([d399e4f](https://github.com/Finch-API/finch-api-java/commit/d399e4f9395f2e84f6a97399ae6f0fdcbc34d7cd))
* **api:** api update ([cc2b828](https://github.com/Finch-API/finch-api-java/commit/cc2b8288f7c3ce5bc62e7ca074fd53fc6f05e253))
* **api:** api update ([a9fefbc](https://github.com/Finch-API/finch-api-java/commit/a9fefbc485cfa35d7c34aa409333a7b2e244f26a))
* **api:** api update ([9e451d0](https://github.com/Finch-API/finch-api-java/commit/9e451d0ea744078d1c4f10c878a950ca3719237b))
* **api:** api update ([f45fb21](https://github.com/Finch-API/finch-api-java/commit/f45fb2151509dd96e2630b94ed4b3a1f3f711439))
* **api:** api update ([43c21f7](https://github.com/Finch-API/finch-api-java/commit/43c21f75d63053a888c4ba99dd63847b145bf360))
* **api:** api update ([35e522b](https://github.com/Finch-API/finch-api-java/commit/35e522ba3ad911b49f41ad4b62f1ddc3257dbcd2))
* **api:** api update ([70708d7](https://github.com/Finch-API/finch-api-java/commit/70708d78bc704b34f936e835b614e54c87c2db03))
* **api:** api update ([f8988d7](https://github.com/Finch-API/finch-api-java/commit/f8988d7fc959241b683da19b068c95a8ac023e24))
* **api:** api update ([53c3147](https://github.com/Finch-API/finch-api-java/commit/53c31470ca6f0cf5985f8ebd60446f8f08e84913))
* **api:** api update ([30df955](https://github.com/Finch-API/finch-api-java/commit/30df955523928c30ef0e29f1154ff5fee88d80d1))
* **api:** api update ([79e067e](https://github.com/Finch-API/finch-api-java/commit/79e067e9790c16095a9a81cea65fb500c6f4aea6))
* **client:** don't require end-users to specify constants ([055d459](https://github.com/Finch-API/finch-api-java/commit/055d4597de3f260537ccfa65a8f094e9df39bebb))


### Chores

* **internal:** remove flaky `-Xbackend-threads=0` option ([4271051](https://github.com/Finch-API/finch-api-java/commit/4271051bb2d5b34d55418363f2e8f958a3688dd5))
* **internal:** update java toolchain ([0242272](https://github.com/Finch-API/finch-api-java/commit/02422720923c2ec5b5348b0c7e90657433015847))

## 5.5.0 (2025-04-23)

Full Changelog: [v5.4.0...v5.5.0](https://github.com/Finch-API/finch-api-java/compare/v5.4.0...v5.5.0)

### Features

* **api:** api update ([8cdf256](https://github.com/Finch-API/finch-api-java/commit/8cdf256b5b9e96b4162b8baa3fc068cb510613e2))


### Chores

* **ci:** only use depot for staging repos ([415d708](https://github.com/Finch-API/finch-api-java/commit/415d708c3acfe3ab0b718e89178632d5952e261a))
* **ci:** run on more branches and use depot runners ([876a6f9](https://github.com/Finch-API/finch-api-java/commit/876a6f9fb669c659dda8a349ba676545c5b78568))
* **internal:** java 17 -&gt; 21 on ci ([5982e36](https://github.com/Finch-API/finch-api-java/commit/5982e367891992a817ad418309b575ba207a04b5))

## 5.4.0 (2025-04-22)

Full Changelog: [v5.3.0...v5.4.0](https://github.com/Finch-API/finch-api-java/compare/v5.3.0...v5.4.0)

### Features

* **api:** api update ([b8eba3e](https://github.com/Finch-API/finch-api-java/commit/b8eba3e183936982616060b0a73178e18e6db94a))


### Chores

* **ci:** add timeout thresholds for CI jobs ([6504b18](https://github.com/Finch-API/finch-api-java/commit/6504b185e8e4f58384f6eab74da25b6697e66d8d))

## 5.3.0 (2025-04-18)

Full Changelog: [v5.2.0...v5.3.0](https://github.com/Finch-API/finch-api-java/compare/v5.2.0...v5.3.0)

### Features

* **api:** api update ([8a943e8](https://github.com/Finch-API/finch-api-java/commit/8a943e843922b45684c633f2ef1d0e158b04c6d7))


### Performance Improvements

* **internal:** improve compilation+test speed ([7ce9aa1](https://github.com/Finch-API/finch-api-java/commit/7ce9aa1115f40676d990dabb5fbeb365b834cdcc))


### Documentation

* **client:** update jackson compat error message ([3966f0e](https://github.com/Finch-API/finch-api-java/commit/3966f0eb05820ed6359991b877d3599727b295d7))
* explain http client customization ([09d6b33](https://github.com/Finch-API/finch-api-java/commit/09d6b33bc87d1232cc855d0e9621a4f594985878))
* explain jackson compat in readme ([acd26d9](https://github.com/Finch-API/finch-api-java/commit/acd26d9181ec31200b4c820bffde37761aa18d52))
* update documentation links to be more uniform ([184534f](https://github.com/Finch-API/finch-api-java/commit/184534f3eda9aeffde671073fcd6b140620da87e))

## 5.2.0 (2025-04-12)

Full Changelog: [v5.1.0...v5.2.0](https://github.com/Finch-API/finch-api-java/compare/v5.1.0...v5.2.0)

### Features

* **api:** api update ([544560e](https://github.com/Finch-API/finch-api-java/commit/544560e359f1a248bda35b6d076f0711bcec181b))

## 5.1.0 (2025-04-11)

Full Changelog: [v5.0.0...v5.1.0](https://github.com/Finch-API/finch-api-java/compare/v5.0.0...v5.1.0)

### Features

* **api:** add models for hrs benefits individuals async responses ([511b7fb](https://github.com/Finch-API/finch-api-java/commit/511b7fb4b6969bfded3c4f021753c1823b10baf1))
* **api:** api update ([#533](https://github.com/Finch-API/finch-api-java/issues/533)) ([a7c802c](https://github.com/Finch-API/finch-api-java/commit/a7c802c84dff751a252c17ea3d4b19624792cba1))
* **api:** benefits mutation API endpoints (create benefit, update benefit, enroll individual, unenroll individual) now properly return async response types ([#539](https://github.com/Finch-API/finch-api-java/issues/539)) ([4d1722f](https://github.com/Finch-API/finch-api-java/commit/4d1722feebfff70b762a41c6ea7c7a72299de8a8))
* **client:** make pagination robust to missing data ([c054662](https://github.com/Finch-API/finch-api-java/commit/c054662ddf6e98fb805574d6851f8f81933bc07a))
* **client:** support setting base URL via env var ([#535](https://github.com/Finch-API/finch-api-java/issues/535)) ([2a19f7e](https://github.com/Finch-API/finch-api-java/commit/2a19f7ec2159e69798afdb92f6f220254276a5fe))


### Bug Fixes

* **client:** bump to better jackson version ([#537](https://github.com/Finch-API/finch-api-java/issues/537)) ([4b3bc8d](https://github.com/Finch-API/finch-api-java/commit/4b3bc8d9e5a06356889f49afd96b19085c0aedfe))
* **client:** page compilation error ([4da1190](https://github.com/Finch-API/finch-api-java/commit/4da1190d2b90298fb4d24ac48f2b9009fb39534f))


### Chores

* fix typo ([94a98e8](https://github.com/Finch-API/finch-api-java/commit/94a98e8ccff95f19fb8faf965525dd063745a3cb))
* fix typo ([#540](https://github.com/Finch-API/finch-api-java/issues/540)) ([c56d73d](https://github.com/Finch-API/finch-api-java/commit/c56d73d2d29464841ec771edfa791fda80fb073f))
* **internal:** expand CI branch coverage ([#536](https://github.com/Finch-API/finch-api-java/issues/536)) ([ed70465](https://github.com/Finch-API/finch-api-java/commit/ed704657d81ca00bc2e0baf40291d754b343d2aa))
* **internal:** reduce CI branch coverage ([72adfa6](https://github.com/Finch-API/finch-api-java/commit/72adfa647da7ce56023200595f04f46379245ff8))


### Documentation

* add comments for page methods ([c054662](https://github.com/Finch-API/finch-api-java/commit/c054662ddf6e98fb805574d6851f8f81933bc07a))


### Refactors

* **client:** deduplicate page response classes ([#538](https://github.com/Finch-API/finch-api-java/issues/538)) ([c054662](https://github.com/Finch-API/finch-api-java/commit/c054662ddf6e98fb805574d6851f8f81933bc07a))
* **client:** migrate pages to builder pattern ([#541](https://github.com/Finch-API/finch-api-java/issues/541)) ([5463e75](https://github.com/Finch-API/finch-api-java/commit/5463e75521312f9b219be62a6c7b4d090bec0754))

## 5.0.0 (2025-04-08)

Full Changelog: [v4.2.0...v5.0.0](https://github.com/Finch-API/finch-api-java/compare/v4.2.0...v5.0.0)

### ⚠ BREAKING CHANGES

* **client:** refactor exception structure and methods ([#505](https://github.com/Finch-API/finch-api-java/issues/505))
* **client:** refactor multipart formdata impl ([#473](https://github.com/Finch-API/finch-api-java/issues/473))

### Features

* **api:** add new endpoints for pay statement items ([#526](https://github.com/Finch-API/finch-api-java/issues/526)) ([1ab19a3](https://github.com/Finch-API/finch-api-java/commit/1ab19a34148407ce143df4d49697af386e17f560))
* **api:** api update ([#513](https://github.com/Finch-API/finch-api-java/issues/513)) ([5849824](https://github.com/Finch-API/finch-api-java/commit/5849824f4a7704255935cd6e13c1761427b8ca62))
* **api:** api update ([#515](https://github.com/Finch-API/finch-api-java/issues/515)) ([dffd823](https://github.com/Finch-API/finch-api-java/commit/dffd823f5649b18ca44e06d5f0f8bcb68ba43879))
* **api:** api update ([#517](https://github.com/Finch-API/finch-api-java/issues/517)) ([0123042](https://github.com/Finch-API/finch-api-java/commit/01230422dedfd1f4432fc84e4ed517eaf31319a9))
* **api:** api update ([#520](https://github.com/Finch-API/finch-api-java/issues/520)) ([a6b3092](https://github.com/Finch-API/finch-api-java/commit/a6b3092d8ce9e17f78f267d36467ca2057e6ac1f))
* **api:** api update ([#523](https://github.com/Finch-API/finch-api-java/issues/523)) ([842bb3f](https://github.com/Finch-API/finch-api-java/commit/842bb3fa15300004eea197bb5a8f57365f1eee78))
* **api:** manual updates ([#477](https://github.com/Finch-API/finch-api-java/issues/477)) ([83f00bd](https://github.com/Finch-API/finch-api-java/commit/83f00bd2aadd9049da1d8365dfa9bdd03d52a159))
* **api:** manual updates ([#527](https://github.com/Finch-API/finch-api-java/issues/527)) ([b5a2343](https://github.com/Finch-API/finch-api-java/commit/b5a2343b89278949689abdfb5b1303713ac57fbf))
* **client:** accept `InputStream` and `Path` for file params ([#479](https://github.com/Finch-API/finch-api-java/issues/479)) ([721cd2c](https://github.com/Finch-API/finch-api-java/commit/721cd2c2696a8929f3b7bbe27ba5df82f872df4f))
* **client:** add enum validation method ([1bd0c25](https://github.com/Finch-API/finch-api-java/commit/1bd0c2538ce50578fcd7ae51c944cdfb0736aa9b))
* **client:** allow configuring timeouts granularly ([#470](https://github.com/Finch-API/finch-api-java/issues/470)) ([4d3b414](https://github.com/Finch-API/finch-api-java/commit/4d3b414c120045834dc829e12cbc185c88fe2764))
* **client:** detect binary incompatible jackson versions ([#480](https://github.com/Finch-API/finch-api-java/issues/480)) ([fcf521a](https://github.com/Finch-API/finch-api-java/commit/fcf521a7e262ad96d7f3703114b221a4d2622d50))
* **client:** expose request body setter and getter ([#524](https://github.com/Finch-API/finch-api-java/issues/524)) ([1b97fe6](https://github.com/Finch-API/finch-api-java/commit/1b97fe6e3dc9b0e83c9f267fd37e985258b958e5))
* **client:** make datetime deserialization more lenient ([#522](https://github.com/Finch-API/finch-api-java/issues/522)) ([c7265b7](https://github.com/Finch-API/finch-api-java/commit/c7265b7fec4baacc24dba2415a9bb734731a46e3))
* **client:** make union deserialization more robust ([#521](https://github.com/Finch-API/finch-api-java/issues/521)) ([1bd0c25](https://github.com/Finch-API/finch-api-java/commit/1bd0c2538ce50578fcd7ae51c944cdfb0736aa9b))
* **client:** support a lower jackson version ([#512](https://github.com/Finch-API/finch-api-java/issues/512)) ([2897011](https://github.com/Finch-API/finch-api-java/commit/289701192191a42ca4f28eabb6ac73651f7d9909))
* **client:** support raw response access ([#471](https://github.com/Finch-API/finch-api-java/issues/471)) ([481c99c](https://github.com/Finch-API/finch-api-java/commit/481c99cf2bc062b137c99a69bfce289c3e570a5a))
* **client:** throw on incompatible jackson version ([2897011](https://github.com/Finch-API/finch-api-java/commit/289701192191a42ca4f28eabb6ac73651f7d9909))
* generate and publish docs ([#481](https://github.com/Finch-API/finch-api-java/issues/481)) ([c5c4196](https://github.com/Finch-API/finch-api-java/commit/c5c4196d609a6db22887e580ad14323506f0aa2a))


### Bug Fixes

* **client:** don't call `validate()` during deserialization if we don't have to ([#516](https://github.com/Finch-API/finch-api-java/issues/516)) ([e988e9d](https://github.com/Finch-API/finch-api-java/commit/e988e9da5f57c5d201021842312fd60ae4c41ae1))
* **client:** limit json deserialization coercion ([#518](https://github.com/Finch-API/finch-api-java/issues/518)) ([0bd7dd5](https://github.com/Finch-API/finch-api-java/commit/0bd7dd5974c4d30f0adc02b6af1f4f227d2c743e))
* **client:** map deserialization bug ([8d03e6d](https://github.com/Finch-API/finch-api-java/commit/8d03e6dd61fa910bcd9788a58ad4cbd0141356ac))
* **client:** return `Optional&lt;T&gt;` instead of `Optional<? extends T>` ([#529](https://github.com/Finch-API/finch-api-java/issues/529)) ([8b601dc](https://github.com/Finch-API/finch-api-java/commit/8b601dc398296e351a1f0590ef858063fec9f48a))
* **client:** support kotlin 1.8 runtime ([#502](https://github.com/Finch-API/finch-api-java/issues/502)) ([0fb2cbc](https://github.com/Finch-API/finch-api-java/commit/0fb2cbc5711394b6f823e5e9c985cd64b11bbc21))
* compilation error ([ebc6f30](https://github.com/Finch-API/finch-api-java/commit/ebc6f30543123460b1c6f297c6c1ad32453ff77c))
* pluralize `list` response variables ([#519](https://github.com/Finch-API/finch-api-java/issues/519)) ([17c4e8f](https://github.com/Finch-API/finch-api-java/commit/17c4e8fbbf4698f67ddcfedb383d677e5e5a9d1d))
* **tests:** fix jackson attributes ([3ccd785](https://github.com/Finch-API/finch-api-java/commit/3ccd785da8291d41d74aa71bfaa604b5a38295b6))


### Performance Improvements

* **client:** cached parsed type in `HttpResponseFor` ([#525](https://github.com/Finch-API/finch-api-java/issues/525)) ([16616bf](https://github.com/Finch-API/finch-api-java/commit/16616bf6a5dab5996375d41d9b8404fb2928ac89))


### Chores

* **client:** expose `Optional`, not nullable, from `ClientOptions` ([#476](https://github.com/Finch-API/finch-api-java/issues/476)) ([fc827bc](https://github.com/Finch-API/finch-api-java/commit/fc827bc6bd38e80bf7f09b241e559e46d7adcf2a))
* **client:** refactor exception structure and methods ([#505](https://github.com/Finch-API/finch-api-java/issues/505)) ([4be4f06](https://github.com/Finch-API/finch-api-java/commit/4be4f068408cf19a55f8fcc1b64aac6fc24fd73d))
* **client:** refactor multipart formdata impl ([#473](https://github.com/Finch-API/finch-api-java/issues/473)) ([7cb2a7f](https://github.com/Finch-API/finch-api-java/commit/7cb2a7f642d7bcaf67deec5d5f355682fe9b8e3e))
* **client:** remove unnecessary json state from some query param classes ([1bd0c25](https://github.com/Finch-API/finch-api-java/commit/1bd0c2538ce50578fcd7ae51c944cdfb0736aa9b))
* **internal:** add `.kotlin` to `.gitignore` ([#483](https://github.com/Finch-API/finch-api-java/issues/483)) ([473058a](https://github.com/Finch-API/finch-api-java/commit/473058a82d86a318c3c467d60e6cedfcd416fb22))
* **internal:** add generated comment ([#496](https://github.com/Finch-API/finch-api-java/issues/496)) ([9543169](https://github.com/Finch-API/finch-api-java/commit/9543169b8b1af2c39666c6be1df6ea40f0e1a67f))
* **internal:** add invalid json deserialization tests ([1bd0c25](https://github.com/Finch-API/finch-api-java/commit/1bd0c2538ce50578fcd7ae51c944cdfb0736aa9b))
* **internal:** add json roundtripping tests ([1bd0c25](https://github.com/Finch-API/finch-api-java/commit/1bd0c2538ce50578fcd7ae51c944cdfb0736aa9b))
* **internal:** add some tests for union classes ([#501](https://github.com/Finch-API/finch-api-java/issues/501)) ([4aff498](https://github.com/Finch-API/finch-api-java/commit/4aff4981754d9336e20b29713c5b95a03819dfec))
* **internal:** codegen related update ([60e5c13](https://github.com/Finch-API/finch-api-java/commit/60e5c131ff4b41265efd39bff4c29a6c1a4df442))
* **internal:** codegen related update ([#469](https://github.com/Finch-API/finch-api-java/issues/469)) ([a308954](https://github.com/Finch-API/finch-api-java/commit/a3089549cd0743446d2b906db5fcd830f579ddd8))
* **internal:** codegen related update ([#488](https://github.com/Finch-API/finch-api-java/issues/488)) ([5742de2](https://github.com/Finch-API/finch-api-java/commit/5742de269c36314324b0fb8f4214efb87af09dff))
* **internal:** codegen related update ([#504](https://github.com/Finch-API/finch-api-java/issues/504)) ([9be38e0](https://github.com/Finch-API/finch-api-java/commit/9be38e0fce500731d023902658ec0fa8926b27e1))
* **internal:** codegen related update ([#531](https://github.com/Finch-API/finch-api-java/issues/531)) ([433f15a](https://github.com/Finch-API/finch-api-java/commit/433f15ad426ef4e24d4ca9c0bf7254d2b6a859bc))
* **internal:** delete duplicate tests ([d1b1bd2](https://github.com/Finch-API/finch-api-java/commit/d1b1bd2847f0ffa069f9d9bce5702f093b129797))
* **internal:** delete unused methods and annotations ([#514](https://github.com/Finch-API/finch-api-java/issues/514)) ([8d03e6d](https://github.com/Finch-API/finch-api-java/commit/8d03e6dd61fa910bcd9788a58ad4cbd0141356ac))
* **internal:** don't use `JvmOverloads` in interfaces ([0d38744](https://github.com/Finch-API/finch-api-java/commit/0d387447276d8cbe1dad8c4ab69fc6d72e5b36d6))
* **internal:** fix example formatting ([#508](https://github.com/Finch-API/finch-api-java/issues/508)) ([89c25c1](https://github.com/Finch-API/finch-api-java/commit/89c25c19eca3db5ef766e64e605291d6dad69d05))
* **internal:** generate more tests ([35fd786](https://github.com/Finch-API/finch-api-java/commit/35fd7864ce86a276116c74475f5654579f5fd7a2))
* **internal:** make multipart assertions more robust ([f0417a8](https://github.com/Finch-API/finch-api-java/commit/f0417a891f12e01d7040af3ccb07e13f07ca8034))
* **internal:** make test classes internal ([#495](https://github.com/Finch-API/finch-api-java/issues/495)) ([2048a6a](https://github.com/Finch-API/finch-api-java/commit/2048a6a29711b2436894c0498bcd97c89ce7ac4c))
* **internal:** reenable warnings as errors ([#485](https://github.com/Finch-API/finch-api-java/issues/485)) ([0d38744](https://github.com/Finch-API/finch-api-java/commit/0d387447276d8cbe1dad8c4ab69fc6d72e5b36d6))
* **internal:** refactor enum query param serialization ([#503](https://github.com/Finch-API/finch-api-java/issues/503)) ([8894d83](https://github.com/Finch-API/finch-api-java/commit/8894d8307db6b7bdc92319b6f356addec96c64a5))
* **internal:** refactor query param serialization impl and tests ([#498](https://github.com/Finch-API/finch-api-java/issues/498)) ([6da412b](https://github.com/Finch-API/finch-api-java/commit/6da412b3e388bc9034c4ec7bdfd5579657b39a47))
* **internal:** refactor some test assertions ([d1b1bd2](https://github.com/Finch-API/finch-api-java/commit/d1b1bd2847f0ffa069f9d9bce5702f093b129797))
* **internal:** reformat some tests ([#500](https://github.com/Finch-API/finch-api-java/issues/500)) ([35fd786](https://github.com/Finch-API/finch-api-java/commit/35fd7864ce86a276116c74475f5654579f5fd7a2))
* **internal:** remove unnecessary `assertNotNull` calls ([f0417a8](https://github.com/Finch-API/finch-api-java/commit/f0417a891f12e01d7040af3ccb07e13f07ca8034))
* **internal:** remove unnecessary import ([#509](https://github.com/Finch-API/finch-api-java/issues/509)) ([4b12e68](https://github.com/Finch-API/finch-api-java/commit/4b12e6826583668726201f446ccb63bd4e97d51c))
* **internal:** rename `getPathParam` ([#499](https://github.com/Finch-API/finch-api-java/issues/499)) ([d1b1bd2](https://github.com/Finch-API/finch-api-java/commit/d1b1bd2847f0ffa069f9d9bce5702f093b129797))
* **internal:** reorder some params methodsc ([d1b1bd2](https://github.com/Finch-API/finch-api-java/commit/d1b1bd2847f0ffa069f9d9bce5702f093b129797))
* **internal:** swap from `getNullable` to `getOptional` ([#528](https://github.com/Finch-API/finch-api-java/issues/528)) ([70033bd](https://github.com/Finch-API/finch-api-java/commit/70033bd2f85bbb1cccefbff8eb86193f912e92c2))
* **internal:** use `getOrNull` instead of `orElse(null)` ([#484](https://github.com/Finch-API/finch-api-java/issues/484)) ([9c0806b](https://github.com/Finch-API/finch-api-java/commit/9c0806b3134e745134ee74cbeda97d2e80584c57))
* **tests:** improve enum examples ([#532](https://github.com/Finch-API/finch-api-java/issues/532)) ([775392d](https://github.com/Finch-API/finch-api-java/commit/775392dc621cd9a1f297897b00aba7264c294e2a))


### Documentation

* add `build` method comments ([#497](https://github.com/Finch-API/finch-api-java/issues/497)) ([d199989](https://github.com/Finch-API/finch-api-java/commit/d199989894e98456e329085b6904bc58f889bae6))
* add comments to `JsonField` classes ([8b601dc](https://github.com/Finch-API/finch-api-java/commit/8b601dc398296e351a1f0590ef858063fec9f48a))
* add raw response readme documentation ([#474](https://github.com/Finch-API/finch-api-java/issues/474)) ([81a5824](https://github.com/Finch-API/finch-api-java/commit/81a5824dbff19ae8328a747aed49dc5ea1fbc2c8))
* deduplicate and refine comments ([#494](https://github.com/Finch-API/finch-api-java/issues/494)) ([651b10e](https://github.com/Finch-API/finch-api-java/commit/651b10e981e1c1e182fce79205176e637930473b))
* document `JsonValue` construction in readme ([#487](https://github.com/Finch-API/finch-api-java/issues/487)) ([e790ad5](https://github.com/Finch-API/finch-api-java/commit/e790ad57e21491a0edcada3ae2d544f3ae7eb35e))
* document how to forcibly omit required field ([7989f32](https://github.com/Finch-API/finch-api-java/commit/7989f32f6893b9374514ccda99c88d8ab093bf11))
* minor readme tweak ([#511](https://github.com/Finch-API/finch-api-java/issues/511)) ([12e8d47](https://github.com/Finch-API/finch-api-java/commit/12e8d474f44c2e32c74eed6beb57a8fa2080de03))
* note required fields in `builder` javadoc ([#475](https://github.com/Finch-API/finch-api-java/issues/475)) ([2d0c4c8](https://github.com/Finch-API/finch-api-java/commit/2d0c4c8f7d3b629db18937db95415474b10f8bc9))
* refine comments on multipart params ([#507](https://github.com/Finch-API/finch-api-java/issues/507)) ([f0417a8](https://github.com/Finch-API/finch-api-java/commit/f0417a891f12e01d7040af3ccb07e13f07ca8034))
* revise readme docs about nested params ([#486](https://github.com/Finch-API/finch-api-java/issues/486)) ([3682e62](https://github.com/Finch-API/finch-api-java/commit/3682e62316dcbac48b8c2a7e3b1df8f19ae5d96e))
* swap examples used in readme ([#530](https://github.com/Finch-API/finch-api-java/issues/530)) ([7989f32](https://github.com/Finch-API/finch-api-java/commit/7989f32f6893b9374514ccda99c88d8ab093bf11))
* update readme exception docs ([#510](https://github.com/Finch-API/finch-api-java/issues/510)) ([949341a](https://github.com/Finch-API/finch-api-java/commit/949341a607502df838f4c062d4a4afaaa4bdf2b8))
* update URLs from stainlessapi.com to stainless.com ([#467](https://github.com/Finch-API/finch-api-java/issues/467)) ([238b853](https://github.com/Finch-API/finch-api-java/commit/238b853b930f203759499a7d9540c35b586a3915))

## 4.2.0 (2025-02-27)

Full Changelog: [v4.1.0...v4.2.0](https://github.com/Finch-API/finch-api-java/compare/v4.1.0...v4.2.0)

### Features

* **api:** api update ([#463](https://github.com/Finch-API/finch-api-java/issues/463)) ([2eb1796](https://github.com/Finch-API/finch-api-java/commit/2eb1796d9d21e25e60b5242041cc7ef9e7e1df0e))
* **client:** allow omitting params object when none required ([#455](https://github.com/Finch-API/finch-api-java/issues/455)) ([cac8229](https://github.com/Finch-API/finch-api-java/commit/cac82298a09597acfa12046c8d6396aa08bb3807))


### Bug Fixes

* **client:** add missing `@JvmStatic` ([#457](https://github.com/Finch-API/finch-api-java/issues/457)) ([258a817](https://github.com/Finch-API/finch-api-java/commit/258a817f842e9344c107586f1ac7c879f6c1e3ae))


### Chores

* **client:** use deep identity methods for primitive array types ([#459](https://github.com/Finch-API/finch-api-java/issues/459)) ([4424710](https://github.com/Finch-API/finch-api-java/commit/4424710651151e1a0a075ee7a4c05ed96dc1ce64))
* **internal:** add async service tests ([#458](https://github.com/Finch-API/finch-api-java/issues/458)) ([4698263](https://github.com/Finch-API/finch-api-java/commit/4698263f9490cc4df1b8412c084c1ade14c38b68))
* **internal:** improve sync service tests ([4698263](https://github.com/Finch-API/finch-api-java/commit/4698263f9490cc4df1b8412c084c1ade14c38b68))
* **internal:** refactor `ServiceParamsTest` ([#460](https://github.com/Finch-API/finch-api-java/issues/460)) ([c375fa6](https://github.com/Finch-API/finch-api-java/commit/c375fa659417a964964c150b7b0f8dc27ceab91f))


### Documentation

* readme parameter tweaks ([4698263](https://github.com/Finch-API/finch-api-java/commit/4698263f9490cc4df1b8412c084c1ade14c38b68))

## 4.1.0 (2025-02-25)

Full Changelog: [v4.0.2...v4.1.0](https://github.com/Finch-API/finch-api-java/compare/v4.0.2...v4.1.0)

### Features

* **api:** api update ([#454](https://github.com/Finch-API/finch-api-java/issues/454)) ([6a36319](https://github.com/Finch-API/finch-api-java/commit/6a3631913bea77b83216b72d47bc96fc9381aaa7))
* **client:** get rid of annoying checked exceptions ([#449](https://github.com/Finch-API/finch-api-java/issues/449)) ([e7312ce](https://github.com/Finch-API/finch-api-java/commit/e7312ce5f83cad66a8b1c71697dda825c595480b))
* **client:** support `JsonField#asX()` for known values ([#443](https://github.com/Finch-API/finch-api-java/issues/443)) ([d2c8ddd](https://github.com/Finch-API/finch-api-java/commit/d2c8ddd34286909b0c77b36a931c7784c6031297))
* **client:** update enum `asX` methods ([#442](https://github.com/Finch-API/finch-api-java/issues/442)) ([caffc54](https://github.com/Finch-API/finch-api-java/commit/caffc542b831856cac7e1be5079b03a112b203f7))


### Bug Fixes

* **client:** mark some request bodies as optional ([#451](https://github.com/Finch-API/finch-api-java/issues/451)) ([344ac4b](https://github.com/Finch-API/finch-api-java/commit/344ac4bd5a99c29f50c8bf62640e536251fc491d))
* **internal:** format code ([a34264f](https://github.com/Finch-API/finch-api-java/commit/a34264f4f11d18a8322e289f6505cc119853fc68))


### Chores

* **ci:** update gradle actions to v4 ([#447](https://github.com/Finch-API/finch-api-java/issues/447)) ([97cc45e](https://github.com/Finch-API/finch-api-java/commit/97cc45e241bf75d7255ba8fc645975168a944b7d))
* **docs:** add faq to readme ([#450](https://github.com/Finch-API/finch-api-java/issues/450)) ([fd63219](https://github.com/Finch-API/finch-api-java/commit/fd63219b1fe6bda4743f2150cfa1ee4290e271d9))
* **docs:** reorganize readme ([#444](https://github.com/Finch-API/finch-api-java/issues/444)) ([164050e](https://github.com/Finch-API/finch-api-java/commit/164050e39888c30f3c6f38c8b94f31c356813db5))
* **internal:** codegen related update ([#448](https://github.com/Finch-API/finch-api-java/issues/448)) ([6db2948](https://github.com/Finch-API/finch-api-java/commit/6db294858870c374b2cb30bf4fd02a52e66452b6))
* **internal:** get rid of configuration cache ([#446](https://github.com/Finch-API/finch-api-java/issues/446)) ([35edbd8](https://github.com/Finch-API/finch-api-java/commit/35edbd85822b3a521077d9d1ac96d5e071d018a5))
* **internal:** make body class constructors private ([545758d](https://github.com/Finch-API/finch-api-java/commit/545758da4865c820e81165c78cd9034aa75e0a9b))
* **internal:** make body classes for multipart requests ([545758d](https://github.com/Finch-API/finch-api-java/commit/545758da4865c820e81165c78cd9034aa75e0a9b))
* **internal:** misc formatting changes ([545758d](https://github.com/Finch-API/finch-api-java/commit/545758da4865c820e81165c78cd9034aa75e0a9b))
* **internal:** optimize build and test perf ([54b58c8](https://github.com/Finch-API/finch-api-java/commit/54b58c894270795449f4a4ad42d0bc6ff0448658))
* **internal:** remove unnecessary non-null asserts in tests ([344ac4b](https://github.com/Finch-API/finch-api-java/commit/344ac4bd5a99c29f50c8bf62640e536251fc491d))
* **internal:** rename internal body classes ([545758d](https://github.com/Finch-API/finch-api-java/commit/545758da4865c820e81165c78cd9034aa75e0a9b))
* **internal:** update formatter ([#439](https://github.com/Finch-API/finch-api-java/issues/439)) ([54b58c8](https://github.com/Finch-API/finch-api-java/commit/54b58c894270795449f4a4ad42d0bc6ff0448658))
* **internal:** update some formatting in `Values.kt` ([d2c8ddd](https://github.com/Finch-API/finch-api-java/commit/d2c8ddd34286909b0c77b36a931c7784c6031297))
* **internal:** use `assertNotNull` in tests for type narrowing ([344ac4b](https://github.com/Finch-API/finch-api-java/commit/344ac4bd5a99c29f50c8bf62640e536251fc491d))
* **internal:** use better test example values ([#441](https://github.com/Finch-API/finch-api-java/issues/441)) ([545758d](https://github.com/Finch-API/finch-api-java/commit/545758da4865c820e81165c78cd9034aa75e0a9b))
* **test:** update some test values ([#437](https://github.com/Finch-API/finch-api-java/issues/437)) ([602f2c0](https://github.com/Finch-API/finch-api-java/commit/602f2c0e0ae1d1351d141faf91e20a3c5e3164eb))


### Documentation

* add immutability explanation to readme ([#452](https://github.com/Finch-API/finch-api-java/issues/452)) ([8f256fb](https://github.com/Finch-API/finch-api-java/commit/8f256fbfc0f39a56d8f416b5ea03e42c3e422c60))
* add source file links to readme ([#453](https://github.com/Finch-API/finch-api-java/issues/453)) ([becaa47](https://github.com/Finch-API/finch-api-java/commit/becaa47cb5fb7138518157dfa92410d268fa55fd))

## 4.0.2 (2025-02-12)

Full Changelog: [v4.0.1...v4.0.2](https://github.com/Finch-API/finch-api-java/compare/v4.0.1...v4.0.2)

### Chores

* **internal:** refactor `PhantomReachableClosingAsyncStreamResponse` impl ([#434](https://github.com/Finch-API/finch-api-java/issues/434)) ([e4c0a86](https://github.com/Finch-API/finch-api-java/commit/e4c0a86b8a1dfb914b40edd43dfb5f199f76231d))


### Documentation

* add more phantom reachability docs ([e4c0a86](https://github.com/Finch-API/finch-api-java/commit/e4c0a86b8a1dfb914b40edd43dfb5f199f76231d))

## 4.0.1 (2025-02-11)

Full Changelog: [v4.0.0...v4.0.1](https://github.com/Finch-API/finch-api-java/compare/v4.0.0...v4.0.1)

### Chores

* **internal:** codegen related update ([#431](https://github.com/Finch-API/finch-api-java/issues/431)) ([8636c1c](https://github.com/Finch-API/finch-api-java/commit/8636c1c3dfc3e454e0d314283ffd060eb9f1a621))

## 4.0.0 (2025-02-05)

Full Changelog: [v3.3.0...v4.0.0](https://github.com/Finch-API/finch-api-java/compare/v3.3.0...v4.0.0)

### ⚠ BREAKING CHANGES

* **client:** better union variant method and variable names ([#410](https://github.com/Finch-API/finch-api-java/issues/410))

### Features

* **api:** api update ([#418](https://github.com/Finch-API/finch-api-java/issues/418)) ([1e88c1b](https://github.com/Finch-API/finch-api-java/commit/1e88c1b166a5a153372ee6bc5a6e1693822cc9fa))
* **api:** api update ([#426](https://github.com/Finch-API/finch-api-java/issues/426)) ([77e6a73](https://github.com/Finch-API/finch-api-java/commit/77e6a7383806b0615a3bca5e25094b54cf427420))
* **api:** api update ([#427](https://github.com/Finch-API/finch-api-java/issues/427)) ([daf9de7](https://github.com/Finch-API/finch-api-java/commit/daf9de711530f47caf431d316f682c82139cd26a))
* **client:** add `_queryParams` and `_headers` methods ([#419](https://github.com/Finch-API/finch-api-java/issues/419)) ([2a3c658](https://github.com/Finch-API/finch-api-java/commit/2a3c6582c5179b922d9729535c47e9383efcb620))
* **client:** add `close` method ([#412](https://github.com/Finch-API/finch-api-java/issues/412)) ([d9b722b](https://github.com/Finch-API/finch-api-java/commit/d9b722b1d27703dd7bb5a26b962ab7df102a030b))
* **client:** better union variant method and variable names ([#410](https://github.com/Finch-API/finch-api-java/issues/410)) ([d0db606](https://github.com/Finch-API/finch-api-java/commit/d0db606cfd7914c13915861498bd32340ff9f9f3))
* **client:** send client-side timeout headers ([#428](https://github.com/Finch-API/finch-api-java/issues/428)) ([d17227d](https://github.com/Finch-API/finch-api-java/commit/d17227dcce3a87afae057009635f749908e6397f))


### Bug Fixes

* **api:** add missing `@MustBeClosed` annotations ([#429](https://github.com/Finch-API/finch-api-java/issues/429)) ([abe41ab](https://github.com/Finch-API/finch-api-java/commit/abe41abe42c306d6c19df15151dcea02908a4e98))
* **api:** switch `CompletableFuture&lt;Void&gt;` to `CompletableFuture<Void?>` ([abe41ab](https://github.com/Finch-API/finch-api-java/commit/abe41abe42c306d6c19df15151dcea02908a4e98))
* **client:** add missing validation calls on response ([abe41ab](https://github.com/Finch-API/finch-api-java/commit/abe41abe42c306d6c19df15151dcea02908a4e98))
* **client:** always provide a body for `PATCH` methods ([abe41ab](https://github.com/Finch-API/finch-api-java/commit/abe41abe42c306d6c19df15151dcea02908a4e98))
* **client:** compiler errors ([#422](https://github.com/Finch-API/finch-api-java/issues/422)) ([2694656](https://github.com/Finch-API/finch-api-java/commit/2694656b93676e6758c71fc55beccf74fe495e00))
* **client:** don't leak responses when retrying ([#423](https://github.com/Finch-API/finch-api-java/issues/423)) ([1c877e6](https://github.com/Finch-API/finch-api-java/commit/1c877e649c7907d3140dbd1e5d437b45db01672f))
* **client:** make service impl constructors internal ([#405](https://github.com/Finch-API/finch-api-java/issues/405)) ([38d434d](https://github.com/Finch-API/finch-api-java/commit/38d434d35ed917af6b4e699db6a7928e15f898a3))
* **client:** make some classes and constructors non-public ([#416](https://github.com/Finch-API/finch-api-java/issues/416)) ([0a1b627](https://github.com/Finch-API/finch-api-java/commit/0a1b627cb52cf11b76f497ad379e98e30e1a9559))


### Chores

* add max retries to test ([#411](https://github.com/Finch-API/finch-api-java/issues/411)) ([e3831a7](https://github.com/Finch-API/finch-api-java/commit/e3831a7eec0fda1e05cc29ce5fbd77a23b05f308))
* **internal:** add and tweak check functions ([#401](https://github.com/Finch-API/finch-api-java/issues/401)) ([a08f4ba](https://github.com/Finch-API/finch-api-java/commit/a08f4ba13b492b408550783c8306668039963250))
* **internal:** codegen related update ([#394](https://github.com/Finch-API/finch-api-java/issues/394)) ([94b4589](https://github.com/Finch-API/finch-api-java/commit/94b45894c92283b2f24a8c0c9938dc456203e7e9))
* **internal:** codegen related update ([#425](https://github.com/Finch-API/finch-api-java/issues/425)) ([84cd37e](https://github.com/Finch-API/finch-api-java/commit/84cd37eb0660362f57d92404e4ca17ad4c8340fa))
* **internal:** extract a `checkRequired` function ([#400](https://github.com/Finch-API/finch-api-java/issues/400)) ([f0fec86](https://github.com/Finch-API/finch-api-java/commit/f0fec86853463134ddda5385e801c568de18487c))
* **internal:** fix up root `build.gradle.kts` formatting ([#396](https://github.com/Finch-API/finch-api-java/issues/396)) ([595151c](https://github.com/Finch-API/finch-api-java/commit/595151c73573c47ce6d789431c35f3ad1665eac6))
* **internal:** improve `RetryingHttpClientTest` ([#421](https://github.com/Finch-API/finch-api-java/issues/421)) ([6f997fe](https://github.com/Finch-API/finch-api-java/commit/6f997fed271b1d2ffab8c54c365d32993ea4b0b1))
* **internal:** minor formatting/style changes ([abe41ab](https://github.com/Finch-API/finch-api-java/commit/abe41abe42c306d6c19df15151dcea02908a4e98))
* **internal:** remove some unnecessary `constructor` keywords ([0a1b627](https://github.com/Finch-API/finch-api-java/commit/0a1b627cb52cf11b76f497ad379e98e30e1a9559))
* **internal:** remove unused Gradle imports ([#397](https://github.com/Finch-API/finch-api-java/issues/397)) ([c5f656d](https://github.com/Finch-API/finch-api-java/commit/c5f656d35f9642c946d18330bec0a453b522f234))
* **internal:** remove unused or unnecessary Gradle imports ([#398](https://github.com/Finch-API/finch-api-java/issues/398)) ([5d706bc](https://github.com/Finch-API/finch-api-java/commit/5d706bc05046466b2b7a3ee43ec85c21943cb731))
* **internal:** rename some tests ([abe41ab](https://github.com/Finch-API/finch-api-java/commit/abe41abe42c306d6c19df15151dcea02908a4e98))
* **internal:** swap `checkNotNull` to `checkRequired` ([#409](https://github.com/Finch-API/finch-api-java/issues/409)) ([4018e4c](https://github.com/Finch-API/finch-api-java/commit/4018e4c4154bba72bb09a8421c1c75128da64c9c))
* **internal:** tweak client options nullability handling ([a08f4ba](https://github.com/Finch-API/finch-api-java/commit/a08f4ba13b492b408550783c8306668039963250))
* **internal:** update some gradle formatting ([#399](https://github.com/Finch-API/finch-api-java/issues/399)) ([623b174](https://github.com/Finch-API/finch-api-java/commit/623b1747a63e47b165e18cf5428faa9c9baa8d98))
* **internal:** upgrade kotlin compiler and gradle ([#403](https://github.com/Finch-API/finch-api-java/issues/403)) ([0d0766b](https://github.com/Finch-API/finch-api-java/commit/0d0766b6c48e7efd60dbb7f3e2306771d307526c))
* simplify examples involving lists ([#402](https://github.com/Finch-API/finch-api-java/issues/402)) ([4520086](https://github.com/Finch-API/finch-api-java/commit/4520086fb9d7c43ffec2386fa585e3a56107f7ec))


### Documentation

* `async` and `sync` method comments ([#415](https://github.com/Finch-API/finch-api-java/issues/415)) ([ab65f2f](https://github.com/Finch-API/finch-api-java/commit/ab65f2fe56ddd3199441d48921ef60f94eda85bb))
* add client documentation ([#414](https://github.com/Finch-API/finch-api-java/issues/414)) ([d4b8051](https://github.com/Finch-API/finch-api-java/commit/d4b805129069eaa3d584abc78274f8b017dce885))
* add more documentation ([#404](https://github.com/Finch-API/finch-api-java/issues/404)) ([1cef90d](https://github.com/Finch-API/finch-api-java/commit/1cef90d50b2920f67b9455c0b1a1cdad5d86a0d0))
* builder, enum, and union comments ([#417](https://github.com/Finch-API/finch-api-java/issues/417)) ([1e1e28e](https://github.com/Finch-API/finch-api-java/commit/1e1e28e262030d8a05af6a9c3736f91650bede4f))
* fix incorrect additional properties info ([#424](https://github.com/Finch-API/finch-api-java/issues/424)) ([856e1c9](https://github.com/Finch-API/finch-api-java/commit/856e1c9f646fb80df8f6751634d6f39ccdf633b7))
* move up requirements section ([#408](https://github.com/Finch-API/finch-api-java/issues/408)) ([a595f32](https://github.com/Finch-API/finch-api-java/commit/a595f323b1bc0d26ef4ffda2b16f747c7d062660))
* update readme ([#406](https://github.com/Finch-API/finch-api-java/issues/406)) ([31e854c](https://github.com/Finch-API/finch-api-java/commit/31e854c04ea5f0e9271d40b96e3fb313155de390))


### Refactors

* **internal:** extract request preparation logic ([2a3c658](https://github.com/Finch-API/finch-api-java/commit/2a3c6582c5179b922d9729535c47e9383efcb620))

## 3.3.0 (2025-01-09)

Full Changelog: [v3.2.0...v3.3.0](https://github.com/Finch-API/finch-api-java/compare/v3.2.0...v3.3.0)

### Features

* **api:** api update ([#391](https://github.com/Finch-API/finch-api-java/issues/391)) ([30f0271](https://github.com/Finch-API/finch-api-java/commit/30f027146276a8a894bacc9867fbf0afe0006a34))

## 3.2.0 (2025-01-08)

Full Changelog: [v3.1.1...v3.2.0](https://github.com/Finch-API/finch-api-java/compare/v3.1.1...v3.2.0)

### Features

* **client:** add various convenience setters to models ([#387](https://github.com/Finch-API/finch-api-java/issues/387)) ([051f37d](https://github.com/Finch-API/finch-api-java/commit/051f37d5ce901f5a05797d50dad3fc177a893012))
* **client:** allow setting arbitrary JSON for top-level body params ([051f37d](https://github.com/Finch-API/finch-api-java/commit/051f37d5ce901f5a05797d50dad3fc177a893012))
* **client:** expose getters for `JsonField` of body params ([051f37d](https://github.com/Finch-API/finch-api-java/commit/051f37d5ce901f5a05797d50dad3fc177a893012))


### Bug Fixes

* **client:** consistently throw on omitting required fields ([051f37d](https://github.com/Finch-API/finch-api-java/commit/051f37d5ce901f5a05797d50dad3fc177a893012))
* **client:** convert `JsonField` containing list type to mutable in builder ([051f37d](https://github.com/Finch-API/finch-api-java/commit/051f37d5ce901f5a05797d50dad3fc177a893012))


### Chores

* **internal:** codegen related update ([#389](https://github.com/Finch-API/finch-api-java/issues/389)) ([75e1dfd](https://github.com/Finch-API/finch-api-java/commit/75e1dfd7cb81654e68221e8426d8d4d27ce8b6e6))


### Styles

* **internal:** explicitly add some method return types ([051f37d](https://github.com/Finch-API/finch-api-java/commit/051f37d5ce901f5a05797d50dad3fc177a893012))
* **internal:** move headers and query params setters below others ([051f37d](https://github.com/Finch-API/finch-api-java/commit/051f37d5ce901f5a05797d50dad3fc177a893012))
* **internal:** simplify existing convenience setters on params ([051f37d](https://github.com/Finch-API/finch-api-java/commit/051f37d5ce901f5a05797d50dad3fc177a893012))

## 3.1.1 (2025-01-07)

Full Changelog: [v3.1.0...v3.1.1](https://github.com/Finch-API/finch-api-java/compare/v3.1.0...v3.1.1)

### Documentation

* add params class javadocs ([#384](https://github.com/Finch-API/finch-api-java/issues/384)) ([cb2cc7f](https://github.com/Finch-API/finch-api-java/commit/cb2cc7f1773146e00552de74b50e7327b3b14266))

## 3.1.0 (2025-01-07)

Full Changelog: [v3.0.0...v3.1.0](https://github.com/Finch-API/finch-api-java/compare/v3.0.0...v3.1.0)

### Features

* **api:** manual updates ([#381](https://github.com/Finch-API/finch-api-java/issues/381)) ([8205b91](https://github.com/Finch-API/finch-api-java/commit/8205b91ecd7314e605dc5fb7940928f2b76be4b9))

## 3.0.0 (2025-01-06)

Full Changelog: [v2.0.0...v3.0.0](https://github.com/Finch-API/finch-api-java/compare/v2.0.0...v3.0.0)

### ⚠ BREAKING CHANGES

* **client:** switch query params objects to use `QueryParams` ([#369](https://github.com/Finch-API/finch-api-java/issues/369))

### Features

* **client:** allow passing null or optional for nullable fields ([#379](https://github.com/Finch-API/finch-api-java/issues/379)) ([e4f8ca9](https://github.com/Finch-API/finch-api-java/commit/e4f8ca9dd0387833aa49d7a386bf806cf2af597b))


### Chores

* **internal:** codegen related update ([#374](https://github.com/Finch-API/finch-api-java/issues/374)) ([720b466](https://github.com/Finch-API/finch-api-java/commit/720b4664e700de2ddc5438a6ef3b0b9a4e882b32))
* **internal:** codegen related update ([#376](https://github.com/Finch-API/finch-api-java/issues/376)) ([e61b257](https://github.com/Finch-API/finch-api-java/commit/e61b257b31e6824ceabe52c3d01e97a76ea7d0b2))


### Styles

* **internal:** sort fields ([#377](https://github.com/Finch-API/finch-api-java/issues/377)) ([0d8e0c9](https://github.com/Finch-API/finch-api-java/commit/0d8e0c980e77ceb4870ae930a22bc893249596b2))


### Refactors

* **client:** switch query params objects to use `QueryParams` ([#369](https://github.com/Finch-API/finch-api-java/issues/369)) ([af3c693](https://github.com/Finch-API/finch-api-java/commit/af3c693140281966f4162675c137b93bdcbf0014))
* **internal:** use constructor to deserialize json ([#371](https://github.com/Finch-API/finch-api-java/issues/371)) ([418c911](https://github.com/Finch-API/finch-api-java/commit/418c911946742d49875c927b53dd86ddd750d59a))

## 2.0.0 (2024-12-19)

Full Changelog: [v1.12.0...v2.0.0](https://github.com/Finch-API/finch-api-java/compare/v1.12.0...v2.0.0)

### ⚠ BREAKING CHANGES

* **client:** numeric enum member type ([#349](https://github.com/Finch-API/finch-api-java/issues/349))

### Features

* **api:** api update ([#348](https://github.com/Finch-API/finch-api-java/issues/348)) ([1f7f08f](https://github.com/Finch-API/finch-api-java/commit/1f7f08fdb0fac4043baa61ea2153529fad1fe8a1))
* **api:** api update ([#350](https://github.com/Finch-API/finch-api-java/issues/350)) ([76486fd](https://github.com/Finch-API/finch-api-java/commit/76486fd74b4c69f1c1e758226877c50876e4e1dd))
* **api:** api update ([#358](https://github.com/Finch-API/finch-api-java/issues/358)) ([aef03b5](https://github.com/Finch-API/finch-api-java/commit/aef03b5cab006660274c63214e6900a3659ab54d))
* **api:** api update ([#363](https://github.com/Finch-API/finch-api-java/issues/363)) ([1f2e37b](https://github.com/Finch-API/finch-api-java/commit/1f2e37bd6728a70c0c3a5eb5ddf4485183ea30b7))


### Bug Fixes

* **client:** numeric enum member type ([#349](https://github.com/Finch-API/finch-api-java/issues/349)) ([7705d87](https://github.com/Finch-API/finch-api-java/commit/7705d87e122e0d06a8b88ac45ccca67a96521562))


### Chores

* **docs:** add example project ([#367](https://github.com/Finch-API/finch-api-java/issues/367)) ([7801ba2](https://github.com/Finch-API/finch-api-java/commit/7801ba2d49fc9131e28ac3c6aeffa719efaa1289))
* **docs:** fix code block language ([#368](https://github.com/Finch-API/finch-api-java/issues/368)) ([723c35a](https://github.com/Finch-API/finch-api-java/commit/723c35a6b2f504bb3a480e0154537190515d0f1a))
* **docs:** update readme ([#365](https://github.com/Finch-API/finch-api-java/issues/365)) ([fc4a2ac](https://github.com/Finch-API/finch-api-java/commit/fc4a2aceea8968037cc11a2300bdb2f3296d93d4))
* **internal:** codegen related update ([#346](https://github.com/Finch-API/finch-api-java/issues/346)) ([90f7c99](https://github.com/Finch-API/finch-api-java/commit/90f7c993a426713f980b561f8ea0410f6e4079e5))
* **internal:** codegen related update ([#355](https://github.com/Finch-API/finch-api-java/issues/355)) ([1a5d595](https://github.com/Finch-API/finch-api-java/commit/1a5d59579770cb25845c8047e43681aebf457480))
* **internal:** remove unused and expand used wildcard imports ([#359](https://github.com/Finch-API/finch-api-java/issues/359)) ([c825267](https://github.com/Finch-API/finch-api-java/commit/c825267ecf91ac10db7738b6df7f350d4f36d390))
* **internal:** remove unused and expand used wildcard imports ([#361](https://github.com/Finch-API/finch-api-java/issues/361)) ([3c80b52](https://github.com/Finch-API/finch-api-java/commit/3c80b52b83abfcce2f99cb3203b0008c02a35d0f))
* **internal:** remove unused imports ([#354](https://github.com/Finch-API/finch-api-java/issues/354)) ([cddb901](https://github.com/Finch-API/finch-api-java/commit/cddb901f2e7ec7c266ee535511325ff753402384))
* **test:** remove unused imports ([#356](https://github.com/Finch-API/finch-api-java/issues/356)) ([a313b58](https://github.com/Finch-API/finch-api-java/commit/a313b580708ec7885eb574610b84a1b139202bcf))
* **test:** use `JsonValue` instead of `JsonString` ([#357](https://github.com/Finch-API/finch-api-java/issues/357)) ([d336f7d](https://github.com/Finch-API/finch-api-java/commit/d336f7d962bea0a56d89a553faf8cc2b1339556a))
* update example values in tests and docs ([#351](https://github.com/Finch-API/finch-api-java/issues/351)) ([792f3f7](https://github.com/Finch-API/finch-api-java/commit/792f3f76ae6584f9f83924b4cbee31a6067a0b18))
* update parameter examples in tests and docs ([#364](https://github.com/Finch-API/finch-api-java/issues/364)) ([5fb0cac](https://github.com/Finch-API/finch-api-java/commit/5fb0cac8da7fd4957fbaaacdbc8b46255740b6ce))


### Styles

* **internal:** make enum value definitions less verbose ([#352](https://github.com/Finch-API/finch-api-java/issues/352)) ([08a5c64](https://github.com/Finch-API/finch-api-java/commit/08a5c64440d627e115c0cd360675292cab9b53b5))
* **internal:** move enum identity methods to bottom of class ([#353](https://github.com/Finch-API/finch-api-java/issues/353)) ([bd29c58](https://github.com/Finch-API/finch-api-java/commit/bd29c58c914b831560d94ad7cd60a3ae6cb79742))

## 1.12.0 (2024-11-27)

Full Changelog: [v1.11.1...v1.12.0](https://github.com/Finch-API/finch-api-java/compare/v1.11.1...v1.12.0)

### Features

* **api:** api update ([#344](https://github.com/Finch-API/finch-api-java/issues/344)) ([995447b](https://github.com/Finch-API/finch-api-java/commit/995447bc6ce0c99dd0fef03af69574ad028fb2cc))
* derive gpg release key's id via gpg itself ([#341](https://github.com/Finch-API/finch-api-java/issues/341)) ([5d9b02d](https://github.com/Finch-API/finch-api-java/commit/5d9b02de8fa17a49a1d05e71aea488007d6db1a4))


### Bug Fixes

* remove reference to removed deps 'guava' ([ab6b83c](https://github.com/Finch-API/finch-api-java/commit/ab6b83ceff97195bced4391a82dc4fafe086ad3e))


### Chores

* fix formatting ([a8911c2](https://github.com/Finch-API/finch-api-java/commit/a8911c2030d43fa0de1e13428378a099366a22b4))
* **internal:** codegen changes ([#340](https://github.com/Finch-API/finch-api-java/issues/340)) ([3c5d768](https://github.com/Finch-API/finch-api-java/commit/3c5d768f7a1511c6625b6008f3140c5a7ad1e3cd))
* **internal:** codegen changes ([#342](https://github.com/Finch-API/finch-api-java/issues/342)) ([3876694](https://github.com/Finch-API/finch-api-java/commit/3876694b22866aeed1e47ab17264f253001d9290))
* **internal:** codegen related update ([#335](https://github.com/Finch-API/finch-api-java/issues/335)) ([4c594c8](https://github.com/Finch-API/finch-api-java/commit/4c594c8869c07387731fdde4519575bb93f865e5))
* **internal:** codegen related update ([#337](https://github.com/Finch-API/finch-api-java/issues/337)) ([586ee38](https://github.com/Finch-API/finch-api-java/commit/586ee38c5744b36d44dd42756cc74bf1d542ca56))
* **internal:** codegen related update ([#343](https://github.com/Finch-API/finch-api-java/issues/343)) ([2827201](https://github.com/Finch-API/finch-api-java/commit/28272014e7a7c5439b369c92d336c9247f226368))
* **internal:** update example values ([#339](https://github.com/Finch-API/finch-api-java/issues/339)) ([de78eab](https://github.com/Finch-API/finch-api-java/commit/de78eab92fb90d7d324d99f93f6dbb4d0e7e3cd0))

## 1.11.1 (2024-11-20)

Full Changelog: [v1.11.0...v1.11.1](https://github.com/Finch-API/finch-api-java/compare/v1.11.0...v1.11.1)

### Chores

* **internal:** version bump ([#332](https://github.com/Finch-API/finch-api-java/issues/332)) ([3de23d2](https://github.com/Finch-API/finch-api-java/commit/3de23d2270bd6d2ed39d632dd5c3ee9e76ca97cd))

## 1.11.0 (2024-11-19)

Full Changelog: [v1.10.0...v1.11.0](https://github.com/Finch-API/finch-api-java/compare/v1.10.0...v1.11.0)

### Features

* **api:** api update ([#329](https://github.com/Finch-API/finch-api-java/issues/329)) ([123d80c](https://github.com/Finch-API/finch-api-java/commit/123d80cd9329a60376368502d17ea6bd3ee8b2b3))


### Chores

* rebuild project due to codegen change ([#325](https://github.com/Finch-API/finch-api-java/issues/325)) ([96b384c](https://github.com/Finch-API/finch-api-java/commit/96b384c1117eb07e946349a47dfdb4aeee01b4d7))
* rebuild project due to codegen change ([#328](https://github.com/Finch-API/finch-api-java/issues/328)) ([11dba94](https://github.com/Finch-API/finch-api-java/commit/11dba9441b91130ed65afd3bdb56e8430002583f))
* rebuild project due to codegen change ([#330](https://github.com/Finch-API/finch-api-java/issues/330)) ([317e18f](https://github.com/Finch-API/finch-api-java/commit/317e18fa1107e6be1de1f4dfb751a1d565906102))

## 1.10.0 (2024-11-01)

Full Changelog: [v1.9.0...v1.10.0](https://github.com/Finch-API/finch-api-java/compare/v1.9.0...v1.10.0)

### Features

* **api:** updates ([fb4968b](https://github.com/Finch-API/finch-api-java/commit/fb4968bbaf30ac5ae2b4c08b40de0cceb9b7b15a))

## 1.9.0 (2024-11-01)

Full Changelog: [v1.8.0...v1.9.0](https://github.com/Finch-API/finch-api-java/compare/v1.8.0...v1.9.0)

### Features

* **api:** api update ([#319](https://github.com/Finch-API/finch-api-java/issues/319)) ([bc9ca6a](https://github.com/Finch-API/finch-api-java/commit/bc9ca6a70dea5e928fa63f02b6ee98a9d855132a))

## 1.8.0 (2024-10-25)

Full Changelog: [v1.7.0...v1.8.0](https://github.com/Finch-API/finch-api-java/compare/v1.7.0...v1.8.0)

### Features

* **api:** api update ([#314](https://github.com/Finch-API/finch-api-java/issues/314)) ([e12eb30](https://github.com/Finch-API/finch-api-java/commit/e12eb30ad4f4e5de45829d58514fc55b8c936e6a))
* **api:** api update ([#316](https://github.com/Finch-API/finch-api-java/issues/316)) ([f8d5182](https://github.com/Finch-API/finch-api-java/commit/f8d5182bb368fe1ff1c55d6b14dd751d0b911460))

## 1.7.0 (2024-10-03)

Full Changelog: [v1.6.0...v1.7.0](https://github.com/Finch-API/finch-api-java/compare/v1.6.0...v1.7.0)

### Features

* **api:** api update ([#311](https://github.com/Finch-API/finch-api-java/issues/311)) ([7944337](https://github.com/Finch-API/finch-api-java/commit/7944337a3299e32f5863be6366f280f3093b98b7))

## 1.6.0 (2024-10-02)

Full Changelog: [v1.5.0...v1.6.0](https://github.com/Finch-API/finch-api-java/compare/v1.5.0...v1.6.0)

### Features

* **api:** manual updates ([#304](https://github.com/Finch-API/finch-api-java/issues/304)) ([b744b4d](https://github.com/Finch-API/finch-api-java/commit/b744b4dd5231158a9925b7cdefb5da765259fba6))
* **api:** manual updates ([#305](https://github.com/Finch-API/finch-api-java/issues/305)) ([ea50091](https://github.com/Finch-API/finch-api-java/commit/ea50091dc35e61e4e317959abb9288ab4998743c))


### Chores

* **internal:** codegen related update ([#301](https://github.com/Finch-API/finch-api-java/issues/301)) ([b46c9ff](https://github.com/Finch-API/finch-api-java/commit/b46c9ff71cede520d0acbad571da2d0fc5604beb))
* **internal:** codegen related update ([#306](https://github.com/Finch-API/finch-api-java/issues/306)) ([3c50e88](https://github.com/Finch-API/finch-api-java/commit/3c50e88fc82bd96be22ff7fa3043d17bbb6285a6))
* **internal:** fix test ([be5830b](https://github.com/Finch-API/finch-api-java/commit/be5830bbcb574c9ac2c984d76ba6256a42fc1078))
* **internal:** skip failing tests ([#303](https://github.com/Finch-API/finch-api-java/issues/303)) ([caf3fb8](https://github.com/Finch-API/finch-api-java/commit/caf3fb8225dd13d6416c38abf37c9e167c1bc39b))

## 1.5.0 (2024-09-20)

Full Changelog: [v1.4.0...v1.5.0](https://github.com/Finch-API/finch-api-java/compare/v1.4.0...v1.5.0)

### Features

* **api:** OpenAPI spec update via Stainless API ([#300](https://github.com/Finch-API/finch-api-java/issues/300)) ([18f03cc](https://github.com/Finch-API/finch-api-java/commit/18f03cc39839d681008359a758008219836197a5))
* **client:** added structured fields to errors ([#299](https://github.com/Finch-API/finch-api-java/issues/299)) ([5d9dc9e](https://github.com/Finch-API/finch-api-java/commit/5d9dc9e4fb7b4111c4925c86afef2ede0bd44de4))


### Documentation

* adjust additional properties example ([#297](https://github.com/Finch-API/finch-api-java/issues/297)) ([110e7a3](https://github.com/Finch-API/finch-api-java/commit/110e7a3fe17fe9c092c476860b24df79deaf0015))

## 1.4.0 (2024-09-03)

Full Changelog: [v1.3.0...v1.4.0](https://github.com/Finch-API/finch-api-java/compare/v1.3.0...v1.4.0)

### Features

* **api:** OpenAPI spec update via Stainless API ([#294](https://github.com/Finch-API/finch-api-java/issues/294)) ([b206b73](https://github.com/Finch-API/finch-api-java/commit/b206b7388a43f4eb3af42e843bc67a69364c0d00))

## 1.3.0 (2024-08-30)

Full Changelog: [v1.2.1...v1.3.0](https://github.com/Finch-API/finch-api-java/compare/v1.2.1...v1.3.0)

### Features

* **api:** OpenAPI spec update via Stainless API ([#291](https://github.com/Finch-API/finch-api-java/issues/291)) ([9475ba0](https://github.com/Finch-API/finch-api-java/commit/9475ba0f7fcae9d40053ec581b141f625fab1747))


### Chores

* consistent string literal escaping ([#289](https://github.com/Finch-API/finch-api-java/issues/289)) ([8097c3c](https://github.com/Finch-API/finch-api-java/commit/8097c3cb8d4995904fb478aa8a00087784df5067))
* **internal:** codegen related update ([#292](https://github.com/Finch-API/finch-api-java/issues/292)) ([59082c1](https://github.com/Finch-API/finch-api-java/commit/59082c1ba2113c6b9c349e377fcaa6460ec8113b))

## 1.2.1 (2024-08-28)

Full Changelog: [v1.2.0...v1.2.1](https://github.com/Finch-API/finch-api-java/compare/v1.2.0...v1.2.1)

### Chores

* **internal:** codegen related update ([#286](https://github.com/Finch-API/finch-api-java/issues/286)) ([39546ec](https://github.com/Finch-API/finch-api-java/commit/39546ec164739d4378c3e92888fa039e3ed0ee8f))

## 1.2.0 (2024-08-28)

Full Changelog: [v1.1.0...v1.2.0](https://github.com/Finch-API/finch-api-java/compare/v1.1.0...v1.2.0)

### Features

* chore: update reviewers for new teams ([#283](https://github.com/Finch-API/finch-api-java/issues/283)) ([37494b4](https://github.com/Finch-API/finch-api-java/commit/37494b4a4ee94e5dabe92f1c2558e1ba92a80579))

## 1.1.0 (2024-08-13)

Full Changelog: [v1.0.1...v1.1.0](https://github.com/Finch-API/finch-api-java/compare/v1.0.1...v1.1.0)

### Features

* **api:** update via SDK Studio ([#280](https://github.com/Finch-API/finch-api-java/issues/280)) ([5e5eb00](https://github.com/Finch-API/finch-api-java/commit/5e5eb00ef453d8742ecd686710cb396676ac6a73))

## 1.0.1 (2024-08-09)

Full Changelog: [v1.0.0...v1.0.1](https://github.com/Finch-API/finch-api-java/compare/v1.0.0...v1.0.1)

### Chores

* **ci:** bump prism mock server version ([#278](https://github.com/Finch-API/finch-api-java/issues/278)) ([ba70559](https://github.com/Finch-API/finch-api-java/commit/ba705597766c36bae54fe7ed6d3f07cabe8365ca))

## 1.0.0 (2024-08-01)

Full Changelog: [v0.33.0...v1.0.0](https://github.com/Finch-API/finch-api-java/compare/v0.33.0...v1.0.0)

### Chores

* 1.0.0 stable release ([#275](https://github.com/Finch-API/finch-api-java/issues/275)) ([412d3b9](https://github.com/Finch-API/finch-api-java/commit/412d3b99e567d1af23abe8ac19fafaec56d909ec))
* stainless release ([#277](https://github.com/Finch-API/finch-api-java/issues/277)) ([70e63ef](https://github.com/Finch-API/finch-api-java/commit/70e63ef4895270e61a13e580e06374de613e6b39))

## 0.33.0 (2024-07-30)

Full Changelog: [v0.32.0...v0.33.0](https://github.com/Finch-API/finch-api-java/compare/v0.32.0...v0.33.0)

### Features

* **client:** deprecate getAccessToken in favor of client.accessTokens().create() ([#272](https://github.com/Finch-API/finch-api-java/issues/272)) ([cf49dcd](https://github.com/Finch-API/finch-api-java/commit/cf49dcdf460003745d56ba8fec499d8798007a72))


### Chores

* **ci:** run tests in CI ([#274](https://github.com/Finch-API/finch-api-java/issues/274)) ([353a867](https://github.com/Finch-API/finch-api-java/commit/353a867b5ac4d6f6741602612719cc132884bc6d))

## 0.32.0 (2024-07-30)

Full Changelog: [v0.31.1...v0.32.0](https://github.com/Finch-API/finch-api-java/compare/v0.31.1...v0.32.0)

### Features

* **client:** improve binary return values ([#270](https://github.com/Finch-API/finch-api-java/issues/270)) ([2be9d90](https://github.com/Finch-API/finch-api-java/commit/2be9d90fdec626d274b69e3979fc6efd1106aa38))


### Chores

* **formatting:** fix formatting ([65f8cd8](https://github.com/Finch-API/finch-api-java/commit/65f8cd8c8a8d139b15dda679f7b0de4f0fb12eb9))

## 0.31.1 (2024-07-29)

Full Changelog: [v0.31.0...v0.31.1](https://github.com/Finch-API/finch-api-java/compare/v0.31.0...v0.31.1)

### Bug Fixes

* **client:** GetAccessTokenResponse was incorrectly expecting property 'accessToken' instead of 'access_token' ([#265](https://github.com/Finch-API/finch-api-java/issues/265)) ([b6a6413](https://github.com/Finch-API/finch-api-java/commit/b6a641361a579a111f08eeb61d2d782483d44f61))

## 0.31.0 (2024-07-26)

Full Changelog: [v0.30.2...v0.31.0](https://github.com/Finch-API/finch-api-java/compare/v0.30.2...v0.31.0)

### Features

* **api:** add 'payment frequencies' and 'pay group ids' to payment model ([#262](https://github.com/Finch-API/finch-api-java/issues/262)) ([0e1ab3c](https://github.com/Finch-API/finch-api-java/commit/0e1ab3c963b19e8212a76f24546f499794098405))

## 0.30.2 (2024-07-24)

Full Changelog: [v0.30.1...v0.30.2](https://github.com/Finch-API/finch-api-java/compare/v0.30.1...v0.30.2)

### Bug Fixes

* **api:** mark redirect_uri as optional for getAccessToken helper ([#260](https://github.com/Finch-API/finch-api-java/issues/260)) ([b7dcddf](https://github.com/Finch-API/finch-api-java/commit/b7dcddf91d957ad1cf868fab086a7eeb11de07ba))

## 0.30.1 (2024-07-23)

Full Changelog: [v0.30.0...v0.30.1](https://github.com/Finch-API/finch-api-java/compare/v0.30.0...v0.30.1)

### Chores

* **tests:** update prism version ([#258](https://github.com/Finch-API/finch-api-java/issues/258)) ([4823ae8](https://github.com/Finch-API/finch-api-java/commit/4823ae8833af62c8004440b8277082f4e54a82a5))

## 0.30.0 (2024-07-19)

Full Changelog: [v0.29.5...v0.30.0](https://github.com/Finch-API/finch-api-java/compare/v0.29.5...v0.30.0)

### ⚠ BREAKING CHANGES

* **api:** authentication method type is an enum, not a plain string ([#252](https://github.com/Finch-API/finch-api-java/issues/252))

### Bug Fixes

* **api:** authentication method type is an enum, not a plain string ([#252](https://github.com/Finch-API/finch-api-java/issues/252)) ([1ac0fc0](https://github.com/Finch-API/finch-api-java/commit/1ac0fc0b93dd61b578c1f6ad0524a6969cb552c7))


### Chores

* **ci:** limit release doctor target branches ([#254](https://github.com/Finch-API/finch-api-java/issues/254)) ([1b078f2](https://github.com/Finch-API/finch-api-java/commit/1b078f234b00c05aaa67b16be3bcf5538eee695a))
* **docs:** improve docstrings ([#255](https://github.com/Finch-API/finch-api-java/issues/255)) ([7e1dcaa](https://github.com/Finch-API/finch-api-java/commit/7e1dcaad71fa44c5f7f6adcd8d62fd30761aec49))

## 0.29.5 (2024-07-17)

Full Changelog: [v0.29.4...v0.29.5](https://github.com/Finch-API/finch-api-java/compare/v0.29.4...v0.29.5)

### Bug Fixes

* **api:** remove unused fields ([#246](https://github.com/Finch-API/finch-api-java/issues/246)) ([7167bf4](https://github.com/Finch-API/finch-api-java/commit/7167bf43d60e137cdd03885aca8f4839a43079bb))


### Chores

* **docs:** minor update to formatting of API link in README ([#249](https://github.com/Finch-API/finch-api-java/issues/249)) ([f6edd21](https://github.com/Finch-API/finch-api-java/commit/f6edd218b3db15b094744a5a4d5390a549e36913))
* **internal:** codegen related update ([#250](https://github.com/Finch-API/finch-api-java/issues/250)) ([e40ae76](https://github.com/Finch-API/finch-api-java/commit/e40ae760666e55b81aff436e89367f911602fcc2))

## 0.29.4 (2024-07-11)

Full Changelog: [v0.29.3...v0.29.4](https://github.com/Finch-API/finch-api-java/compare/v0.29.3...v0.29.4)

### Chores

* **ci:** also run workflows for PRs targeting `next` ([#241](https://github.com/Finch-API/finch-api-java/issues/241)) ([653add2](https://github.com/Finch-API/finch-api-java/commit/653add2705c8b209480b792517f9f056625e19c9))


### Documentation

* **examples:** update example values ([#243](https://github.com/Finch-API/finch-api-java/issues/243)) ([1386333](https://github.com/Finch-API/finch-api-java/commit/13863332bbc42cdc7f5cd2d120c1bb181c3ac4b7))

## 0.29.3 (2024-07-10)

Full Changelog: [v0.29.2...v0.29.3](https://github.com/Finch-API/finch-api-java/compare/v0.29.2...v0.29.3)

### Chores

* **docs:** document minimum Java version (Java 8) in README ([#239](https://github.com/Finch-API/finch-api-java/issues/239)) ([6b0e37d](https://github.com/Finch-API/finch-api-java/commit/6b0e37d843994f97a8197e804e7fa1b4f3ae4ef2))

## 0.29.2 (2024-07-01)

Full Changelog: [v0.29.1...v0.29.2](https://github.com/Finch-API/finch-api-java/compare/v0.29.1...v0.29.2)

### Chores

* sync openapi spec ([#236](https://github.com/Finch-API/finch-api-java/issues/236)) ([668950b](https://github.com/Finch-API/finch-api-java/commit/668950b5a3d941a54fe14580a0bb9e094082b845))

## 0.29.1 (2024-06-28)

Full Changelog: [v0.29.0...v0.29.1](https://github.com/Finch-API/finch-api-java/compare/v0.29.0...v0.29.1)

### Chores

* gitignore test server logs ([#234](https://github.com/Finch-API/finch-api-java/issues/234)) ([5090e70](https://github.com/Finch-API/finch-api-java/commit/5090e70842acda92a26c3289fc13cedcedcdb61c))

## 0.29.0 (2024-06-17)

Full Changelog: [v0.28.1...v0.29.0](https://github.com/Finch-API/finch-api-java/compare/v0.28.1...v0.29.0)

### Features

* **client:** add support for `putQueryParam` on `ClientOptions` ([#232](https://github.com/Finch-API/finch-api-java/issues/232)) ([d2c4f26](https://github.com/Finch-API/finch-api-java/commit/d2c4f26da11d8898fa7560f10fa9863208659d85))

## 0.28.1 (2024-06-07)

Full Changelog: [v0.28.0...v0.28.1](https://github.com/Finch-API/finch-api-java/compare/v0.28.0...v0.28.1)

### Bug Fixes

* rename pay groups endpoint ([#229](https://github.com/Finch-API/finch-api-java/issues/229)) ([d896f6a](https://github.com/Finch-API/finch-api-java/commit/d896f6a704c299ceeca1df1a0c65f97701870ca0))

## 0.28.0 (2024-06-06)

Full Changelog: [v0.27.2...v0.28.0](https://github.com/Finch-API/finch-api-java/compare/v0.27.2...v0.28.0)

### Features

* **api:** updates ([#226](https://github.com/Finch-API/finch-api-java/issues/226)) ([0d3853c](https://github.com/Finch-API/finch-api-java/commit/0d3853cce1253aebbe7ac476986ed95d474d1275))

## 0.27.2 (2024-05-29)

Full Changelog: [v0.27.1...v0.27.2](https://github.com/Finch-API/finch-api-java/compare/v0.27.1...v0.27.2)

### Documentation

* **examples:** fix example snippets ([b3dc8dd](https://github.com/Finch-API/finch-api-java/commit/b3dc8ddcdfdc196841c9b5b4fc9921271a5078e7))

## 0.27.1 (2024-05-17)

Full Changelog: [v0.27.0...v0.27.1](https://github.com/Finch-API/finch-api-java/compare/v0.27.0...v0.27.1)

### Chores

* **internal:** resolve spec formatting issue ([#221](https://github.com/Finch-API/finch-api-java/issues/221)) ([15696d4](https://github.com/Finch-API/finch-api-java/commit/15696d4d9c0a94c623ff23bae3cd831cf1b56e77))
* **tests:** update some example values ([#219](https://github.com/Finch-API/finch-api-java/issues/219)) ([bc5a108](https://github.com/Finch-API/finch-api-java/commit/bc5a108a4a6645fe09ed811c9a16d113938bcf1c))

## 0.27.0 (2024-05-14)

Full Changelog: [v0.26.6...v0.27.0](https://github.com/Finch-API/finch-api-java/compare/v0.26.6...v0.27.0)

### Features

* propagate resource description field from stainless config to SDK docs ([#211](https://github.com/Finch-API/finch-api-java/issues/211)) ([07c4e2a](https://github.com/Finch-API/finch-api-java/commit/07c4e2a453606ed724e5dff0840fb3375311104f))


### Bug Fixes

* **api:** correct authentication methods type ([#216](https://github.com/Finch-API/finch-api-java/issues/216)) ([3bd8f8f](https://github.com/Finch-API/finch-api-java/commit/3bd8f8f224bae0990533827fd9b66ab3444a2676))


### Chores

* **docs:** add SECURITY.md ([#213](https://github.com/Finch-API/finch-api-java/issues/213)) ([8e29a75](https://github.com/Finch-API/finch-api-java/commit/8e29a75a4d2cae90c5629cf28a091e8045db916b))
* **internal:** add scripts-to-rule-them-all ([#218](https://github.com/Finch-API/finch-api-java/issues/218)) ([6e51a61](https://github.com/Finch-API/finch-api-java/commit/6e51a61b5a8c7e39d5e646e94ea0069f93362968))
* **internal:** minor updates ([#215](https://github.com/Finch-API/finch-api-java/issues/215)) ([3b61721](https://github.com/Finch-API/finch-api-java/commit/3b617218146c3ac2af368271c5859b1118b3f93a))
* **tests:** update client ID example value ([#217](https://github.com/Finch-API/finch-api-java/issues/217)) ([f1f4a5e](https://github.com/Finch-API/finch-api-java/commit/f1f4a5e814954497104048e341135e71e4f3e45d))

## 0.26.6 (2024-05-01)

Full Changelog: [v0.26.5...v0.26.6](https://github.com/Finch-API/finch-api-java/compare/v0.26.5...v0.26.6)

### Chores

* **internal:** bump mock server version to ~5.8.0 ([#208](https://github.com/Finch-API/finch-api-java/issues/208)) ([c0d14f5](https://github.com/Finch-API/finch-api-java/commit/c0d14f519c9756d4555d5c0bb0b9f1f4649d7a19))

## 0.26.5 (2024-04-30)

Full Changelog: [v0.26.4...v0.26.5](https://github.com/Finch-API/finch-api-java/compare/v0.26.4...v0.26.5)

### Chores

* **internal:** add scripts/mock ([#206](https://github.com/Finch-API/finch-api-java/issues/206)) ([e44e504](https://github.com/Finch-API/finch-api-java/commit/e44e5045a3d8715e710d1be2abc209e585a7f882))

## 0.26.4 (2024-04-30)

Full Changelog: [v0.26.3...v0.26.4](https://github.com/Finch-API/finch-api-java/compare/v0.26.3...v0.26.4)

### Chores

* **internal:** add link to openapi spec ([#204](https://github.com/Finch-API/finch-api-java/issues/204)) ([a4fa6c9](https://github.com/Finch-API/finch-api-java/commit/a4fa6c9e69c3a182dbe7e03f6f213da8fbec10d7))

## 0.26.3 (2024-04-29)

Full Changelog: [v0.26.2...v0.26.3](https://github.com/Finch-API/finch-api-java/compare/v0.26.2...v0.26.3)

### Bug Fixes

* **internal:** escape characters for POM description in gradle publish ([#203](https://github.com/Finch-API/finch-api-java/issues/203)) ([d500403](https://github.com/Finch-API/finch-api-java/commit/d500403bfa57fe33bdf2e2800f1fc1c65e2eec16))


### Chores

* **internal:** use actions/checkout@v4 for codeflow ([#200](https://github.com/Finch-API/finch-api-java/issues/200)) ([b8f017b](https://github.com/Finch-API/finch-api-java/commit/b8f017b4682cbd86fccca04858b057f2d1dd35bc))


### Documentation

* clarify behavior around employee_size ([#202](https://github.com/Finch-API/finch-api-java/issues/202)) ([3492cd3](https://github.com/Finch-API/finch-api-java/commit/3492cd3d3c260c29b7423522b8b75084e4b513ba))

## 0.26.2 (2024-04-23)

Full Changelog: [v0.26.1...v0.26.2](https://github.com/Finch-API/finch-api-java/compare/v0.26.1...v0.26.2)

### Chores

* **internal:** gradlew v8.7, use gradle task config avoidance APIs ([#198](https://github.com/Finch-API/finch-api-java/issues/198)) ([526a3d9](https://github.com/Finch-API/finch-api-java/commit/526a3d92591cfedee3666d783b3423a45f731ccd))

## 0.26.1 (2024-04-21)

Full Changelog: [v0.26.0...v0.26.1](https://github.com/Finch-API/finch-api-java/compare/v0.26.0...v0.26.1)

### Chores

* **ci:** validate Gradle wrapper ([#196](https://github.com/Finch-API/finch-api-java/issues/196)) ([4b38797](https://github.com/Finch-API/finch-api-java/commit/4b38797340732c091b2ea921f9233c293c8f50f4))

## 0.26.0 (2024-04-16)

Full Changelog: [v0.25.0...v0.26.0](https://github.com/Finch-API/finch-api-java/compare/v0.25.0...v0.26.0)

### Features

* **api:** updates ([#192](https://github.com/Finch-API/finch-api-java/issues/192)) ([fcb1e91](https://github.com/Finch-API/finch-api-java/commit/fcb1e91a991f0399d7a0a306a5c3b63fc88aeb58))


### Chores

* **internal:** formatting ([#194](https://github.com/Finch-API/finch-api-java/issues/194)) ([2e2ada9](https://github.com/Finch-API/finch-api-java/commit/2e2ada990868b109aa9775076a81bfa14579f295))


### Build System

* configure UTF-8 locale in devcontainer ([#195](https://github.com/Finch-API/finch-api-java/issues/195)) ([e0a37c5](https://github.com/Finch-API/finch-api-java/commit/e0a37c558779f13fcf15d4ba65f26a7117dd6db4))

## 0.25.0 (2024-04-10)

Full Changelog: [v0.24.0...v0.25.0](https://github.com/Finch-API/finch-api-java/compare/v0.24.0...v0.25.0)

### Features

* **client:** implement support for multipart/form-data body requests ([#190](https://github.com/Finch-API/finch-api-java/issues/190)) ([4f08515](https://github.com/Finch-API/finch-api-java/commit/4f085155fcb09e1300d5c5f503dd4eaf98ac1c8b))

## 0.24.0 (2024-04-09)

Full Changelog: [v0.23.0...v0.24.0](https://github.com/Finch-API/finch-api-java/compare/v0.23.0...v0.24.0)

### Features

* **api:** updates ([#187](https://github.com/Finch-API/finch-api-java/issues/187)) ([4600d43](https://github.com/Finch-API/finch-api-java/commit/4600d4308b16aa06a06ef3b5bc2999757b622daa))


### Chores

* **tests:** import wiremock.client.WireMock.put ([#189](https://github.com/Finch-API/finch-api-java/issues/189)) ([3d5d1e7](https://github.com/Finch-API/finch-api-java/commit/3d5d1e7874b041e38e0d7ad4ecbe7f04b0096f2a))

## 0.23.0 (2024-04-04)

Full Changelog: [v0.22.1...v0.23.0](https://github.com/Finch-API/finch-api-java/compare/v0.22.1...v0.23.0)

### Features

* **client:** add support for top-level array body params ([#183](https://github.com/Finch-API/finch-api-java/issues/183)) ([e528955](https://github.com/Finch-API/finch-api-java/commit/e528955572cc5fc304f861f35bf1097dbe0f441d))


### Chores

* **api:** improve descriptions ([#186](https://github.com/Finch-API/finch-api-java/issues/186)) ([00c3753](https://github.com/Finch-API/finch-api-java/commit/00c37531d9a87eb713d474364097261fc97582ba))
* **deps:** update jackson to v2.14.3 ([#181](https://github.com/Finch-API/finch-api-java/issues/181)) ([5f6c2f7](https://github.com/Finch-API/finch-api-java/commit/5f6c2f79d911b73b78aee6db3782ca3794695775))
* **deps:** update junit5 to v5.9.3 ([#185](https://github.com/Finch-API/finch-api-java/issues/185)) ([db2931a](https://github.com/Finch-API/finch-api-java/commit/db2931acbe2c270be7ad457fab06a8beffbf29ef))
* **deps:** update kotlin-gradle-plugin to v1.9.23 ([#184](https://github.com/Finch-API/finch-api-java/issues/184)) ([43c0614](https://github.com/Finch-API/finch-api-java/commit/43c061492df6fc655e97ea1c8932965c2c9d6be3))

## 0.22.1 (2024-03-27)

Full Changelog: [v0.22.0...v0.22.1](https://github.com/Finch-API/finch-api-java/compare/v0.22.0...v0.22.1)

### Bug Fixes

* handle nullable values inside of arrays ([#178](https://github.com/Finch-API/finch-api-java/issues/178)) ([a859d7f](https://github.com/Finch-API/finch-api-java/commit/a859d7fcca3590acffefbdb56a6bbf379ceffbfc))


### Chores

* revert temporary commit ([3f05676](https://github.com/Finch-API/finch-api-java/commit/3f0567625cecfddfbb3f684a089dfe57d6d69521))
* temporary commit ([#179](https://github.com/Finch-API/finch-api-java/issues/179)) ([0bd3bdc](https://github.com/Finch-API/finch-api-java/commit/0bd3bdcb78fdfe8dfa9edad16467bbe27e30c8d5))


### Documentation

* **readme:** consistent use of sentence case in headings ([#176](https://github.com/Finch-API/finch-api-java/issues/176)) ([969e463](https://github.com/Finch-API/finch-api-java/commit/969e4637f946fd45c0aa13a06820aeef99a79a3b))

## 0.22.0 (2024-03-13)

Full Changelog: [v0.21.1...v0.22.0](https://github.com/Finch-API/finch-api-java/compare/v0.21.1...v0.22.0)

### Features

* add HttpRequestBody.contentLength() ([#174](https://github.com/Finch-API/finch-api-java/issues/174)) ([3e5f3f5](https://github.com/Finch-API/finch-api-java/commit/3e5f3f5318da2bb403878009aa53fe632a3db128))

## 0.21.1 (2024-03-05)

Full Changelog: [v0.21.0...v0.21.1](https://github.com/Finch-API/finch-api-java/compare/v0.21.0...v0.21.1)

### Chores

* add api.md ([#172](https://github.com/Finch-API/finch-api-java/issues/172)) ([54cc0ed](https://github.com/Finch-API/finch-api-java/commit/54cc0edecb18e985cad1e40cf66532b13ad21146))

## 0.21.0 (2024-03-05)

Full Changelog: [v0.20.0...v0.21.0](https://github.com/Finch-API/finch-api-java/compare/v0.20.0...v0.21.0)

### Features

* **api:** remove deprecated `deduction` from docstring ([#167](https://github.com/Finch-API/finch-api-java/issues/167)) ([cf4b0e3](https://github.com/Finch-API/finch-api-java/commit/cf4b0e31b4f6703141ed21c38c236f7775018f98))


### Chores

* remove internal-only field ([#171](https://github.com/Finch-API/finch-api-java/issues/171)) ([b6465a1](https://github.com/Finch-API/finch-api-java/commit/b6465a1e69732abdc44c9979ffc171d3a5f4de25))
* update some doc strings ([#169](https://github.com/Finch-API/finch-api-java/issues/169)) ([189695e](https://github.com/Finch-API/finch-api-java/commit/189695e9dd1ce31d1f54660a3b0d9bc929c632c0))


### Documentation

* update some doc strings ([#170](https://github.com/Finch-API/finch-api-java/issues/170)) ([756ba0b](https://github.com/Finch-API/finch-api-java/commit/756ba0b9222e8171e9ad5b08dba015531ed77d76))

## 0.20.0 (2024-02-23)

Full Changelog: [v0.19.1...v0.20.0](https://github.com/Finch-API/finch-api-java/compare/v0.19.1...v0.20.0)

### Features

* **api:** make redirect_uri optional ([#165](https://github.com/Finch-API/finch-api-java/issues/165)) ([7bd04da](https://github.com/Finch-API/finch-api-java/commit/7bd04da2ed4d44e47ef4b7401e2015bb3d40cf27))

## 0.19.1 (2024-02-23)

Full Changelog: [v0.19.0...v0.19.1](https://github.com/Finch-API/finch-api-java/compare/v0.19.0...v0.19.1)

### Chores

* **ci:** update actions/setup-java action to v4 ([#159](https://github.com/Finch-API/finch-api-java/issues/159)) ([14036c4](https://github.com/Finch-API/finch-api-java/commit/14036c42bc6ad872503cd6021981ce9eac889430))
* **internal:** update deps ([#157](https://github.com/Finch-API/finch-api-java/issues/157)) ([5af2b48](https://github.com/Finch-API/finch-api-java/commit/5af2b48261e5718c6d081d8c3c40faf53569d91f))
* update dependency com.diffplug.spotless:spotless-plugin-gradle to v6.25.0 ([#161](https://github.com/Finch-API/finch-api-java/issues/161)) ([31416ab](https://github.com/Finch-API/finch-api-java/commit/31416ab89ba552edc59268bb829ff29b49fe1783))
* update dependency com.github.tomakehurst:wiremock-jre8 to v2.35.2 ([#164](https://github.com/Finch-API/finch-api-java/issues/164)) ([97a9de1](https://github.com/Finch-API/finch-api-java/commit/97a9de1f6648a63e18d9fa219a9eb19b8095a1e1))
* update dependency com.google.guava:guava to v33 ([#162](https://github.com/Finch-API/finch-api-java/issues/162)) ([7ec9b80](https://github.com/Finch-API/finch-api-java/commit/7ec9b808fbc30d1bbef247ca3b23137100225c6a))
* update dependency com.squareup.okhttp3:okhttp to v4.12.0 ([#160](https://github.com/Finch-API/finch-api-java/issues/160)) ([4689351](https://github.com/Finch-API/finch-api-java/commit/46893517c2103a2a951c8bf921727956ebde3b7b))
* update dependency org.apache.httpcomponents.client5:httpclient5 to v5.3.1 ([#158](https://github.com/Finch-API/finch-api-java/issues/158)) ([84d1596](https://github.com/Finch-API/finch-api-java/commit/84d1596f4e70789524887b6bd370dae41a63ca12))
* update dependency org.assertj:assertj-core to v3.25.3 ([#154](https://github.com/Finch-API/finch-api-java/issues/154)) ([712f10b](https://github.com/Finch-API/finch-api-java/commit/712f10b23eaed8e1e1ff6f3a85fb37ec5c0b4f02))
* update dependency org.assertj:assertj-guava to v3.25.3 ([#156](https://github.com/Finch-API/finch-api-java/issues/156)) ([f196f19](https://github.com/Finch-API/finch-api-java/commit/f196f196e88a1e33c92fcafc066a190c9e7cb153))
* update dependency org.slf4j:slf4j-simple to v2 ([#163](https://github.com/Finch-API/finch-api-java/issues/163)) ([908ff08](https://github.com/Finch-API/finch-api-java/commit/908ff085f5353c751cba7abd5226710b588678e2))

## 0.19.0 (2024-02-22)

Full Changelog: [v0.18.1...v0.19.0](https://github.com/Finch-API/finch-api-java/compare/v0.18.1...v0.19.0)

### Features

* **api:** create new sandbox job ([#150](https://github.com/Finch-API/finch-api-java/issues/150)) ([4e9226b](https://github.com/Finch-API/finch-api-java/commit/4e9226b54cada845fdf5351e431fd0852cfa1c3f))


### Chores

* update dependency org.apache.httpcomponents.core5:httpcore5 to v5.2.4 ([#152](https://github.com/Finch-API/finch-api-java/issues/152)) ([ac75fd1](https://github.com/Finch-API/finch-api-java/commit/ac75fd17b51746a837e0f33cc869abec07b6253a))
* update dependency org.slf4j:slf4j-simple to v1.7.36 ([#153](https://github.com/Finch-API/finch-api-java/issues/153)) ([2daf2d6](https://github.com/Finch-API/finch-api-java/commit/2daf2d66b1e495e0432bdedd3ece5adfd3e5ceee))

## 0.18.1 (2024-02-15)

Full Changelog: [v0.18.0...v0.18.1](https://github.com/Finch-API/finch-api-java/compare/v0.18.0...v0.18.1)

### Chores

* **internal:** refactor release environment script ([#147](https://github.com/Finch-API/finch-api-java/issues/147)) ([0071bb2](https://github.com/Finch-API/finch-api-java/commit/0071bb285a9a66ab0e9ecb9959bd6d53920bfeaf))

## 0.18.0 (2024-02-02)

Full Changelog: [v0.17.1...v0.18.0](https://github.com/Finch-API/finch-api-java/compare/v0.17.1...v0.18.0)

### Features

* **api:** create access token reads client opts if not provided ([#145](https://github.com/Finch-API/finch-api-java/issues/145)) ([645d324](https://github.com/Finch-API/finch-api-java/commit/645d3242ebfbfd0000b2b28492dda6096b554381))


### Bug Fixes

* **pagination:** correct hasNextPage check ([#144](https://github.com/Finch-API/finch-api-java/issues/144)) ([53eee41](https://github.com/Finch-API/finch-api-java/commit/53eee41cb2c441ec7bd4889fabfcb302177510e2))


### Chores

* **interal:** make link to api.md relative ([#146](https://github.com/Finch-API/finch-api-java/issues/146)) ([7e3e753](https://github.com/Finch-API/finch-api-java/commit/7e3e753c0aa45b2e5c3a7e194525107b59e72a1e))
* **internal:** support pre-release versioning ([#142](https://github.com/Finch-API/finch-api-java/issues/142)) ([a0ee2c2](https://github.com/Finch-API/finch-api-java/commit/a0ee2c2d6da28cafdb218c47e8ada8a831ef5bc6))

## 0.17.1 (2024-01-29)

Full Changelog: [v0.17.0...v0.17.1](https://github.com/Finch-API/finch-api-java/compare/v0.17.0...v0.17.1)

### Bug Fixes

* **api:** fix authentication_type enum ([#139](https://github.com/Finch-API/finch-api-java/issues/139)) ([6200a53](https://github.com/Finch-API/finch-api-java/commit/6200a537fd34209f4542f3afdc1fd8c87108f98d))
* **api:** update `employer_size` parameter to `employee_size` ([#141](https://github.com/Finch-API/finch-api-java/issues/141)) ([afa0df8](https://github.com/Finch-API/finch-api-java/commit/afa0df8471b63e9d06835d6983d932f1286c44c8))

## 0.17.0 (2024-01-18)

Full Changelog: [v0.16.0...v0.17.0](https://github.com/Finch-API/finch-api-java/compare/v0.16.0...v0.17.0)

### Features

* **api:** add employer_contributions field ([#138](https://github.com/Finch-API/finch-api-java/issues/138)) ([a79589d](https://github.com/Finch-API/finch-api-java/commit/a79589d6349395f938578b6f629ebc0a64fb08db))


### Chores

* **ci:** rely on Stainless GitHub App for releases ([#137](https://github.com/Finch-API/finch-api-java/issues/137)) ([a66fdd3](https://github.com/Finch-API/finch-api-java/commit/a66fdd3f55fb91c00b3c74aab64bff6fa41804b7))
* **internal:** speculative retry-after-ms support ([#135](https://github.com/Finch-API/finch-api-java/issues/135)) ([c000421](https://github.com/Finch-API/finch-api-java/commit/c00042136a86196326f29227d5cca4db4d2c8e7d))

## 0.16.0 (2024-01-12)

Full Changelog: [v0.15.0...v0.16.0](https://github.com/Finch-API/finch-api-java/compare/v0.15.0...v0.16.0)

### Features

* **webhooks:** add types to the `unwrap` method ([#132](https://github.com/Finch-API/finch-api-java/issues/132)) ([b474d37](https://github.com/Finch-API/finch-api-java/commit/b474d37aec292f7e6afaad6c8fc6f17935603e83))


### Documentation

* **readme:** improve api reference ([#134](https://github.com/Finch-API/finch-api-java/issues/134)) ([aaf27e0](https://github.com/Finch-API/finch-api-java/commit/aaf27e03e64fafb559c7a40a1e607860ff97cd95))

## 0.15.0 (2024-01-11)

Full Changelog: [v0.14.0...v0.15.0](https://github.com/Finch-API/finch-api-java/compare/v0.14.0...v0.15.0)

### Features

* **client:** hook up sandbox auth ([#131](https://github.com/Finch-API/finch-api-java/issues/131)) ([897400c](https://github.com/Finch-API/finch-api-java/commit/897400c7075f74794f168f724d3f83f94fe189df))
* remove redundant endpoint, add sandbox client options (not yet used) ([#130](https://github.com/Finch-API/finch-api-java/issues/130)) ([1b03f96](https://github.com/Finch-API/finch-api-java/commit/1b03f9685aa991d4d5b3f06a5c5fca1af243b17a))


### Chores

* **internal:** rename unreleased connection status type ([#128](https://github.com/Finch-API/finch-api-java/issues/128)) ([f6b4e30](https://github.com/Finch-API/finch-api-java/commit/f6b4e30c5798ebb3f566d4010bda571df41b5ce8))

## 0.14.0 (2024-01-09)

Full Changelog: [v0.13.2...v0.14.0](https://github.com/Finch-API/finch-api-java/compare/v0.13.2...v0.14.0)

### Features

* **api:** add method to create access token ([#125](https://github.com/Finch-API/finch-api-java/issues/125)) ([b456bde](https://github.com/Finch-API/finch-api-java/commit/b456bdee9ae7effecb7a1c4c1a7faacd6b26c335))
* **api:** add sandbox APIs ([#127](https://github.com/Finch-API/finch-api-java/issues/127)) ([44671e6](https://github.com/Finch-API/finch-api-java/commit/44671e666b645dac5d43e499d29531f0b88dc34a))


### Chores

* add .keep files for examples and custom code directories ([#126](https://github.com/Finch-API/finch-api-java/issues/126)) ([98b8b4a](https://github.com/Finch-API/finch-api-java/commit/98b8b4a234444abe4dd136931524ee22df2aa2d1))
* **internal:** bump license ([#123](https://github.com/Finch-API/finch-api-java/issues/123)) ([121f7f9](https://github.com/Finch-API/finch-api-java/commit/121f7f9ffe98731113aecda46effa52976c2ee62))

## 0.13.2 (2023-12-19)

Full Changelog: [v0.13.1...v0.13.2](https://github.com/Finch-API/finch-api-java/compare/v0.13.1...v0.13.2)

### Documentation

* replace &lt;br&gt; tags with newlines ([#121](https://github.com/Finch-API/finch-api-java/issues/121)) ([64d81cf](https://github.com/Finch-API/finch-api-java/commit/64d81cf0e418edc3dcd32ab3dcdbb2e09b1e9806))

## 0.13.1 (2023-12-17)

Full Changelog: [v0.13.0...v0.13.1](https://github.com/Finch-API/finch-api-java/compare/v0.13.0...v0.13.1)

### Chores

* **ci:** run release workflow once per day ([#119](https://github.com/Finch-API/finch-api-java/issues/119)) ([f1b0194](https://github.com/Finch-API/finch-api-java/commit/f1b01942f11e9ca40b126b73268597c28a75d076))

## 0.13.0 (2023-12-07)

Full Changelog: [v0.12.0...v0.13.0](https://github.com/Finch-API/finch-api-java/compare/v0.12.0...v0.13.0)

### Features

* **api:** add `lp` tax payer type enum value ([#117](https://github.com/Finch-API/finch-api-java/issues/117)) ([ab3fbbb](https://github.com/Finch-API/finch-api-java/commit/ab3fbbbd5f8c36d24b69ec78e1ceddc336102204))

## 0.12.0 (2023-12-06)

Full Changelog: [v0.11.0...v0.12.0](https://github.com/Finch-API/finch-api-java/compare/v0.11.0...v0.12.0)

### Features

* **api:** add `client_type` and `connection_type` to introspection ([#114](https://github.com/Finch-API/finch-api-java/issues/114)) ([1429584](https://github.com/Finch-API/finch-api-java/commit/1429584dcb5d7f5ba2abe9cb7765e11b46f34c3c))

## 0.11.0 (2023-12-04)

Full Changelog: [v0.10.1...v0.11.0](https://github.com/Finch-API/finch-api-java/compare/v0.10.1...v0.11.0)

### Features

* **api:** add `/jobs` endpoints ([#112](https://github.com/Finch-API/finch-api-java/issues/112)) ([450e65a](https://github.com/Finch-API/finch-api-java/commit/450e65ae9c89f659136f2b5c4fa4943112a42823))

## 0.10.1 (2023-12-04)

Full Changelog: [v0.10.0...v0.10.1](https://github.com/Finch-API/finch-api-java/compare/v0.10.0...v0.10.1)

## 0.10.0 (2023-11-21)

Full Changelog: [v0.9.0...v0.10.0](https://github.com/Finch-API/finch-api-java/compare/v0.9.0...v0.10.0)

### Features

* **api:** updates ([#109](https://github.com/Finch-API/finch-api-java/issues/109)) ([37c706a](https://github.com/Finch-API/finch-api-java/commit/37c706ac9e0a082811bd1d967d070687686e0850))


### Chores

* **internal:** update stats file ([#107](https://github.com/Finch-API/finch-api-java/issues/107)) ([41093ba](https://github.com/Finch-API/finch-api-java/commit/41093ba9df9fe09c2fdf4881e46728f7bcffe5a3))

## 0.9.0 (2023-11-13)

Full Changelog: [v0.8.1...v0.9.0](https://github.com/Finch-API/finch-api-java/compare/v0.8.1...v0.9.0)

### Features

* **api:** updates ([#105](https://github.com/Finch-API/finch-api-java/issues/105)) ([1e7342c](https://github.com/Finch-API/finch-api-java/commit/1e7342cb5190bc86c39b5288ed83f160b76f0420))

## 0.8.1 (2023-11-07)

Full Changelog: [v0.8.0...v0.8.1](https://github.com/Finch-API/finch-api-java/compare/v0.8.0...v0.8.1)

### Chores

* **docs:** fix some typos ([#103](https://github.com/Finch-API/finch-api-java/issues/103)) ([a7b027e](https://github.com/Finch-API/finch-api-java/commit/a7b027ea211d77569fe5b54e0c8a94594673bfe3))

## 0.8.0 (2023-11-06)

Full Changelog: [v0.7.0...v0.8.0](https://github.com/Finch-API/finch-api-java/compare/v0.7.0...v0.8.0)

### Features

* **client:** allow binary returns ([#99](https://github.com/Finch-API/finch-api-java/issues/99)) ([6232afc](https://github.com/Finch-API/finch-api-java/commit/6232afc5972c220c5940550147d56ff2699e930f))


### Documentation

* **readme:** improve example snippets ([#101](https://github.com/Finch-API/finch-api-java/issues/101)) ([522188f](https://github.com/Finch-API/finch-api-java/commit/522188f904fa5c59c56c67b867aebe66bbab5ef0))

## 0.7.0 (2023-11-05)

Full Changelog: [v0.6.0...v0.7.0](https://github.com/Finch-API/finch-api-java/compare/v0.6.0...v0.7.0)

### Features

* **client:** allow binary returns ([#99](https://github.com/Finch-API/finch-api-java/issues/99)) ([6232afc](https://github.com/Finch-API/finch-api-java/commit/6232afc5972c220c5940550147d56ff2699e930f))


### Documentation

* **readme:** improve example snippets ([#101](https://github.com/Finch-API/finch-api-java/issues/101)) ([522188f](https://github.com/Finch-API/finch-api-java/commit/522188f904fa5c59c56c67b867aebe66bbab5ef0))

## 0.6.0 (2023-10-31)

Full Changelog: [v0.5.1...v0.6.0](https://github.com/Finch-API/finch-api-java/compare/v0.5.1...v0.6.0)

### Features

* **github:** include a devcontainer setup ([#97](https://github.com/Finch-API/finch-api-java/issues/97)) ([d38039d](https://github.com/Finch-API/finch-api-java/commit/d38039dd8453f03935240367d2abb1d9f23a4902))

## 0.5.1 (2023-10-24)

Full Changelog: [v0.5.0...v0.5.1](https://github.com/Finch-API/finch-api-java/compare/v0.5.0...v0.5.1)

## 0.5.0 (2023-10-24)

Full Changelog: [v0.4.2...v0.5.0](https://github.com/Finch-API/finch-api-java/compare/v0.4.2...v0.5.0)

### Features

* **client:** adjust retry behavior ([#93](https://github.com/Finch-API/finch-api-java/issues/93)) ([cdfcc14](https://github.com/Finch-API/finch-api-java/commit/cdfcc14e1a04c0bac09e5803d160046827ae8783))

## 0.4.2 (2023-10-19)

Full Changelog: [v0.4.1...v0.4.2](https://github.com/Finch-API/finch-api-java/compare/v0.4.1...v0.4.2)

## 0.4.1 (2023-10-18)

Full Changelog: [v0.4.0...v0.4.1](https://github.com/Finch-API/finch-api-java/compare/v0.4.0...v0.4.1)

### Chores

* **internal:** add missing deprecation notice ([#89](https://github.com/Finch-API/finch-api-java/issues/89)) ([697ae9a](https://github.com/Finch-API/finch-api-java/commit/697ae9a413d75372b9252427592947e54a807519))

## 0.4.0 (2023-10-16)

Full Changelog: [v0.3.6...v0.4.0](https://github.com/Finch-API/finch-api-java/compare/v0.3.6...v0.4.0)

### Features

* make webhook headers case insensitive ([#87](https://github.com/Finch-API/finch-api-java/issues/87)) ([921143b](https://github.com/Finch-API/finch-api-java/commit/921143b43698f2f21a403bfd989e1c49b190da25))


### Chores

* **internal:** minor reformatting ([#84](https://github.com/Finch-API/finch-api-java/issues/84)) ([d3c0044](https://github.com/Finch-API/finch-api-java/commit/d3c0044f6442be5d9880e545053a06ae58c53222))


### Documentation

* organisation -&gt; organization (UK to US English) ([#88](https://github.com/Finch-API/finch-api-java/issues/88)) ([6907cdb](https://github.com/Finch-API/finch-api-java/commit/6907cdb0f1599a87ddc4683534c89b428f8710e5))

## 0.3.6 (2023-10-12)

Full Changelog: [v0.3.5...v0.3.6](https://github.com/Finch-API/finch-api-java/compare/v0.3.5...v0.3.6)

### Chores

* **internal:** rearrange client arguments ([#82](https://github.com/Finch-API/finch-api-java/issues/82)) ([a703739](https://github.com/Finch-API/finch-api-java/commit/a70373900b373560c739967026515ac92fc21892))

## 0.3.5 (2023-10-11)

Full Changelog: [v0.3.4...v0.3.5](https://github.com/Finch-API/finch-api-java/compare/v0.3.4...v0.3.5)

### Bug Fixes

* correct benfits to benefits ([#80](https://github.com/Finch-API/finch-api-java/issues/80)) ([049218c](https://github.com/Finch-API/finch-api-java/commit/049218cb6ffad8e864d8af6c09f783e5035bdb35))

## 0.3.4 (2023-10-04)

Full Changelog: [v0.3.3...v0.3.4](https://github.com/Finch-API/finch-api-java/compare/v0.3.3...v0.3.4)

### Features

* **api:** add `/forward` endpoint and other updates ([#76](https://github.com/Finch-API/finch-api-java/issues/76)) ([f8590fa](https://github.com/Finch-API/finch-api-java/commit/f8590fa0796f77433470a2665bbfba5079b3b46e))


### Chores

* **docs:** adjust some docstrings ([#77](https://github.com/Finch-API/finch-api-java/issues/77)) ([a8cdb4f](https://github.com/Finch-API/finch-api-java/commit/a8cdb4f107a6b0a36aae4dceb26ab6289ae1f34e))
* **docs:** adjust some docstrings ([#78](https://github.com/Finch-API/finch-api-java/issues/78)) ([9402e63](https://github.com/Finch-API/finch-api-java/commit/9402e630e7d9b6cb164e444fd8bfb6f5bb3d7c56))
* **internal:** add a top-level generated comment to each file ([#79](https://github.com/Finch-API/finch-api-java/issues/79)) ([439d020](https://github.com/Finch-API/finch-api-java/commit/439d020b5caba0794e40aa85ed0aef9e16e07d5e))

## 0.3.3 (2023-09-25)

Full Changelog: [v0.3.2...v0.3.3](https://github.com/Finch-API/finch-api-java/compare/v0.3.2...v0.3.3)

### Features

* **ci:** add reviewers ([#69](https://github.com/Finch-API/finch-api-java/issues/69)) ([b779b96](https://github.com/Finch-API/finch-api-java/commit/b779b9621ffda3423bf5887e1ef2b3512f5d6e84))

## 0.3.2 (2023-09-19)

Full Changelog: [v0.3.1...v0.3.2](https://github.com/Finch-API/finch-api-java/compare/v0.3.1...v0.3.2)

### Features

* **client:** retry on 408 Request Timeout ([#65](https://github.com/Finch-API/finch-api-java/issues/65)) ([f3601a6](https://github.com/Finch-API/finch-api-java/commit/f3601a6041c8afd06b0a96e3736cc77750d606e5))


### Chores

* **api:** remove deprecated & unused ATS API ([#68](https://github.com/Finch-API/finch-api-java/issues/68)) ([60d13e0](https://github.com/Finch-API/finch-api-java/commit/60d13e06834161d73dda20f2679ca2d76d612e78))

## 0.3.1 (2023-09-06)

Full Changelog: [v0.3.0...v0.3.1](https://github.com/Finch-API/finch-api-java/compare/v0.3.0...v0.3.1)

### Features

* add webhook verification methods ([#62](https://github.com/Finch-API/finch-api-java/issues/62)) ([98a20c4](https://github.com/Finch-API/finch-api-java/commit/98a20c42736e388531f16501c7bc94f3f74b8bb7))

## 0.3.0 (2023-08-29)

Full Changelog: [v0.2.4...v0.3.0](https://github.com/Finch-API/finch-api-java/compare/v0.2.4...v0.3.0)

### ⚠ BREAKING CHANGES

* **client:** restructure some methods ([#59](https://github.com/Finch-API/finch-api-java/issues/59))

### Features

* **client:** restructure some methods ([#59](https://github.com/Finch-API/finch-api-java/issues/59)) ([4a53cb8](https://github.com/Finch-API/finch-api-java/commit/4a53cb840a3a61a272f3a81071fe870564a1b59c))


### Chores

* **ci:** setup workflows to create releases and release PRs ([#56](https://github.com/Finch-API/finch-api-java/issues/56)) ([09f532d](https://github.com/Finch-API/finch-api-java/commit/09f532d1717713f532dd83e1c718d2d66a1fdccd))

## [0.2.4](https://github.com/Finch-API/finch-api-java/compare/v0.2.3...v0.2.4) (2023-08-26)


### Chores

* **internal:** minor code re-ordering ([#52](https://github.com/Finch-API/finch-api-java/issues/52)) ([982b0f8](https://github.com/Finch-API/finch-api-java/commit/982b0f841a2c5f5b1d5c4b3a07e8e6bfd01f5ede))
* **internal:** remove reviewer ([#54](https://github.com/Finch-API/finch-api-java/issues/54)) ([8918d16](https://github.com/Finch-API/finch-api-java/commit/8918d165f8a69bb0b4733262ec23c0bfce0e2b6c))

## [0.2.3](https://github.com/Finch-API/finch-api-java/compare/v0.2.2...v0.2.3) (2023-08-16)


### Features

* **ci:** add a publish-sonatype workflow for manual running ([#38](https://github.com/Finch-API/finch-api-java/issues/38)) ([955e06f](https://github.com/Finch-API/finch-api-java/commit/955e06ff1870a413af1f4c172a6a5fe0ce1a9190))
* default timeout is set for java clients ([#46](https://github.com/Finch-API/finch-api-java/issues/46)) ([81cf300](https://github.com/Finch-API/finch-api-java/commit/81cf3009cdea49ead9c289e584bcd45b0d2f9c1e))
* generate addXxx methods for array types ([#48](https://github.com/Finch-API/finch-api-java/issues/48)) ([b09c620](https://github.com/Finch-API/finch-api-java/commit/b09c620b1c0eba7a68ab247682c37068a6d674c6))


### Bug Fixes

* set correct timeouts on okhttp client ([#49](https://github.com/Finch-API/finch-api-java/issues/49)) ([e4d644c](https://github.com/Finch-API/finch-api-java/commit/e4d644cf115662f552a6686d083f8b57d1f2fb4a))


### Chores

* assign default reviewers to release PRs ([#47](https://github.com/Finch-API/finch-api-java/issues/47)) ([d68e3ca](https://github.com/Finch-API/finch-api-java/commit/d68e3cadfb2c47fb7f9b8faf7cb7d51441625b15))
* **ci:** allow release to proceed without signing key id secret ([#43](https://github.com/Finch-API/finch-api-java/issues/43)) ([eb68631](https://github.com/Finch-API/finch-api-java/commit/eb68631766141498cc548a3bca4cf208bc3c6904))
* **internal:** add `codegen.log` to `.gitignore` ([#36](https://github.com/Finch-API/finch-api-java/issues/36)) ([fdb1391](https://github.com/Finch-API/finch-api-java/commit/fdb13916e3c44f4cc98cfa9201e8157c08bda562))
* **internal:** publish with --stacktrace for more helpful error information ([#40](https://github.com/Finch-API/finch-api-java/issues/40)) ([9837fbf](https://github.com/Finch-API/finch-api-java/commit/9837fbfe20c813ffbd72e5a9d6537502cea25b09))
* **internal:** reorganize types ([#44](https://github.com/Finch-API/finch-api-java/issues/44)) ([6e16f39](https://github.com/Finch-API/finch-api-java/commit/6e16f39e868a9687cdffadc2b5b4eadb4f95851d))
* **internal:** support passing GPG_SIGNING_KEY_ID from secrets ([#42](https://github.com/Finch-API/finch-api-java/issues/42)) ([8559c90](https://github.com/Finch-API/finch-api-java/commit/8559c90c4b58fe66b04749edf22a83bd7da56f7a))

## [0.2.2](https://github.com/Finch-API/finch-api-java/compare/v0.2.1...v0.2.2) (2023-07-22)


### Bug Fixes

* auto-close responses even if an exception is thrown during deserialization ([#33](https://github.com/Finch-API/finch-api-java/issues/33)) ([b428fc2](https://github.com/Finch-API/finch-api-java/commit/b428fc2817885e74e13b4eeee6354f627768b80b))


### Chores

* reformatting and response auto-closing ([#34](https://github.com/Finch-API/finch-api-java/issues/34)) ([a923265](https://github.com/Finch-API/finch-api-java/commit/a923265e3df98118a4530c226815c85c995b7ecd))

## [0.2.1](https://github.com/Finch-API/finch-api-java/compare/v0.2.0...v0.2.1) (2023-07-17)


### Chores

* unreleased changes ([#30](https://github.com/Finch-API/finch-api-java/issues/30)) ([adcffe5](https://github.com/Finch-API/finch-api-java/commit/adcffe5e01386f00977e7b3e59691f9e0cdc6a6c))

## [0.2.0](https://github.com/Finch-API/finch-api-java/compare/v0.1.0...v0.2.0) (2023-06-29)


### ⚠ BREAKING CHANGES

* improve pagination response types ([#16](https://github.com/Finch-API/finch-api-java/issues/16))

### Features

* add JsonValue.convert method ([#14](https://github.com/Finch-API/finch-api-java/issues/14)) ([c8e25a8](https://github.com/Finch-API/finch-api-java/commit/c8e25a8c6d6984f72d807f496a362f9c2267915a))
* **core:** add `asUnknown` to `JsonField` ([#17](https://github.com/Finch-API/finch-api-java/issues/17)) ([7f1a599](https://github.com/Finch-API/finch-api-java/commit/7f1a59990c62892bbc1906b1bf20c0638da165f5))
* improve pagination response types ([#16](https://github.com/Finch-API/finch-api-java/issues/16)) ([dd55fad](https://github.com/Finch-API/finch-api-java/commit/dd55fad7654c196d1f7d91c6e5e4cc50b8a57980))
* **tests:** support specifying `SKIP_MOCK_TESTS=true` ([#18](https://github.com/Finch-API/finch-api-java/issues/18)) ([54f4511](https://github.com/Finch-API/finch-api-java/commit/54f4511903408094aa10ba2f4ce4a4b2c180fbb7))


### Chores

* **internal:** add explicit type annotations to `validate()` ([#15](https://github.com/Finch-API/finch-api-java/issues/15)) ([6346363](https://github.com/Finch-API/finch-api-java/commit/6346363ca201d194158d3366e34a8b5d71a48866))
* **internal:** added version comment ([#12](https://github.com/Finch-API/finch-api-java/issues/12)) ([fde66a8](https://github.com/Finch-API/finch-api-java/commit/fde66a85f4f93c9fe8bd43d36c333dfc5d0ed554))
* **internal:** cleaner asUnknown implementation ([#19](https://github.com/Finch-API/finch-api-java/issues/19)) ([c2ff924](https://github.com/Finch-API/finch-api-java/commit/c2ff92488d9cf79dd8d26fb2ee9f264379c6a654))
* **internal:** remove unused check-test-server script ([#20](https://github.com/Finch-API/finch-api-java/issues/20)) ([27ddf0c](https://github.com/Finch-API/finch-api-java/commit/27ddf0cfa71d1a3e5aa4b628773a978c19ebeeef))


### Documentation

* add trailing newlines ([#27](https://github.com/Finch-API/finch-api-java/issues/27)) ([0e6eac9](https://github.com/Finch-API/finch-api-java/commit/0e6eac94270e3411bad15aea9d28a6920a718c3f))
* improve some naming ([#23](https://github.com/Finch-API/finch-api-java/issues/23)) ([fb6d2d0](https://github.com/Finch-API/finch-api-java/commit/fb6d2d05e8cb383f5afa0d280fa30f0c470abe51))
* point to github repo instead of email contact ([#22](https://github.com/Finch-API/finch-api-java/issues/22)) ([b0d04b0](https://github.com/Finch-API/finch-api-java/commit/b0d04b0f66066b277888183c2c7cc9ec5c815777))
* **readme:** fix main example snippet ([#26](https://github.com/Finch-API/finch-api-java/issues/26)) ([5f0a17f](https://github.com/Finch-API/finch-api-java/commit/5f0a17f09cfe37dd70b9870ab3fb69b9c92fc2a1))
* **readme:** update main example ([#25](https://github.com/Finch-API/finch-api-java/issues/25)) ([1b99edd](https://github.com/Finch-API/finch-api-java/commit/1b99edd58e289bfebb29c10b88b7fcdd532ccc59))
