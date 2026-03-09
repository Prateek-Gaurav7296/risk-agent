# Malware Detection API - Generation Guide

This guide contains the exact prompts you need to copy and paste into an AI assistant (like Cursor, ChatGPT, or Claude) to regenerate this exact `POST /api/security/malware-detection` risk engine inside your *actual* company codebase.

Since you cannot use Git or transfer files directly to your secure work laptop, you can copy the prompts below one by one. The AI will generate the industrial-grade, database-driven risk engine in your real project.

---

## 🛑 Prompt 1: Project Structure & Database Entities
**Copy and paste this into your AI:**

```text
I am building a post-login browser telemetry risk engine in my existing Spring Boot project. I need to add a dynamic, rule-based malware detection engine. 

Please create the following JPA Entities and Repositories. We will use these to store user device fingerprints and dynamic risk scoring rules.

1. Create a `UserDeviceFingerprint` Entity:
- Table: `user_device_fingerprint`
- Fields: `Long id` (PK, Identity), `String userId`, `String deviceSignature`, `String userAgent` (TEXT column), `String platform`, `String screenResolution`, `String timezone`, `Timestamp firstSeen`, `Timestamp lastSeen`, `Boolean trusted`.
- Create a `DeviceRepository` extending `JpaRepository` with a method `Optional<UserDeviceFingerprint> findByUserIdAndDeviceSignature(String userId, String deviceSignature)`.

2. Create Configuration Entities for dynamic scoring (no hardcoded scores allowed):
- Create `RuleConfig` Entity (Table: `rule_configuration`): Fields `String ruleId` (PK), `String ruleName`, `int riskWeight`, `boolean enabled`.
- Create `RuleConfigRepository`.
- Create `RiskConfig` Entity (Table: `risk_configuration`): Fields `String configKey` (PK), `int configValue`.
- Create `RiskConfigRepository`.

3. Create a `ConfigService`:
- Autowire both config repositories.
- Method `int getRuleWeight(String ruleId, int defaultWeight)`: returns weight if rule is enabled, 0 if disabled.
- Method `int getGlobalConfig(String configKey, int defaultValue)`: fetches thresholds like 'THRESHOLD_BLOCK'.
- Method `boolean isRuleEnabled(String ruleId)`.

Please generate these Java classes with proper JPA annotations and getters/setters.
```

---

## 🛑 Prompt 2: DTOs & Utility Classes
**Copy and paste this into your AI:**

```text
Now, create the DTOs and Utility classes for the risk engine.

1. Create `SignalRequestDTO`:
- Fields: `String userAgent`, `String language`, `String platform`, `String timezone`, `String screenResolution`, `String referrer`, `String currentDomain`, `Boolean iframe`, `Long timestamp`.
- Hardware fields: `Boolean webdriver`, `Integer pluginsCount`, `Integer mimeTypesCount`, `Integer hardwareConcurrency`, `Double deviceMemory`, `String webglVendor`, `String webglRenderer`.

2. Create `RuleResult` DTO:
- Fields: `int riskScore`, `String ruleId`, `String reason`, `boolean triggered`.

3. Create `RiskResult` DTO:
- Fields: `int riskScore`, `String decision` (ALLOW, STEP_UP, BLOCK), `List<String> reasons`.

4. Create `DeviceSignatureUtil`:
- Method `static String generateSignature(SignalRequestDTO s)`.
- It should concatenate `userAgent + platform + screenResolution + timezone + webglRenderer` and return a SHA-256 hex string using Apache Commons Codec (`DigestUtils.sha256Hex`).
```

---

## 🛑 Prompt 3: Rule Engine Interfaces & Rules
**Copy and paste this into your AI:**

```text
Next, create the core Rule Engine framework. This must be an extensible interface where rules do NOT contain hardcoded scores.

1. Create a `RiskRule` interface:
- Method `String getRuleId()`.
- Method `RuleResult evaluate(SignalRequestDTO signals)`.

2. Create `WebDriverRule` implementing `RiskRule`:
- Returns Rule ID: `"AUTOMATION_WEBDRIVER"`.
- Logic: If `signals.webdriver` is true, set result `triggered = true` and reason `"Browser automation detected via webdriver flag"`. DO NOT set a hardcoded score.

3. Create `HeadlessBrowserRule` implementing `RiskRule`:
- Returns Rule ID: `"HEADLESS_BROWSER"`.
- Logic: If `signals.userAgent` contains `"HeadlessChrome"`, set `triggered = true` and reason `"Headless Chrome detected in user agent"`. DO NOT set a hardcoded score.

4. Create `MalwareRuleEngine` (@Service):
- Autowire `List<RiskRule> rules` and `ConfigService`.
- Method `RiskResult evaluate(SignalRequestDTO signals)`.
- Iterate through rules. If `!configService.isRuleEnabled()`, skip it.
- If a rule triggers, fetch its dynamic weight: `configService.getRuleWeight(rule.getRuleId(), 0)`. Add this to the `totalRisk` score and append the reason.
- Fetch global thresholds: `configService.getGlobalConfig("THRESHOLD_BLOCK", 100)` and `THRESHOLD_STEP_UP` (70).
- Set decision to BLOCK if >= block threshold, STEP_UP if >= step up threshold, else ALLOW.
```

---

## 🛑 Prompt 4: Core Services & Controller
**Copy and paste this into your AI:**

```text
Finally, stitch everything together with the orchestration services and the REST Controller.

1. Create `DeviceFingerprintService` (@Service):
- Autowire `DeviceRepository`.
- Method `boolean isKnownDevice(String userId, String signature)`: returns true if it exists in the DB.
- Method `void registerDevice(String userId, String signature, SignalRequestDTO signals)`: creates a new `UserDeviceFingerprint` entity, populates it from signals, sets timestamps, sets `trusted = false`, and saves it.

2. Create `RiskEngineService` (@Service):
- Autowire `MalwareRuleEngine`, `DeviceFingerprintService`, and `ConfigService`.
- Method `RiskResult evaluateRisk(String userId, SignalRequestDTO signals)`.
- Generate the signature via `DeviceSignatureUtil`.
- Check `isKnownDevice()`.
- Evaluate the rules via `MalwareRuleEngine.evaluate()`.
- If it's NOT a known device: fetch `NEW_DEVICE_SCORE` from `ConfigService` (default 20), add it to the `riskScore`, add "New device detected" to `reasons`, recalculate the BLOCK/STEP_UP thresholds, and call `registerDevice()`.
- Return the `RiskResult`.

3. Create `MalwareDetectionController` (@RestController):
- Map to `/api/security/malware-detection`.
- Autowire `RiskEngineService`.
- Create a `@PostMapping` taking `@RequestBody SignalRequestDTO signals` and `Principal principal`.
- Extract `userId` from Principal (fallback to "anonymous_user" if null for testing).
- Return `riskEngineService.evaluateRisk(userId, signals)`.
```

---

## 🛑 Prompt 5: Database Initialization Script (Optional)
**Copy and paste this into your AI if you want the DB scripts generated:**

```text
Generate a `data.sql` script to populate the H2/Postgres database with the default configurations for the Risk Engine.

Insert the following rules into `rule_configuration`:
- AUTOMATION_WEBDRIVER (Weight 80, enabled true)
- HEADLESS_BROWSER (Weight 60, enabled true)

Insert the following into `risk_configuration`:
- NEW_DEVICE_SCORE = 20
- THRESHOLD_BLOCK = 100
- THRESHOLD_STEP_UP = 70
```

---

## 🛑 Prompt 6: Frontend JavaScript Collector
**Copy and paste this into your AI to generate the frontend JS:**

```text
Generate a frontend JavaScript file named `collector.js` that collects browser telemetry to send to the risk engine.

It should have an `async function collectSignals()` that gathers:
- navigator.userAgent, language, platform, hardwareConcurrency, deviceMemory
- Screen resolution (width x height)
- Timezone (via Intl.DateTimeFormat)
- navigator.webdriver flag
- Plugins array length, mimeTypes array length
- It should dynamically create a `<canvas>` element, get the `webgl` context, extract the `WEBGL_debug_renderer_info` extension, and pull the `UNMASKED_RENDERER_WEBGL` and `UNMASKED_VENDOR_WEBGL` strings.

Then create an `async function sendSignals()` that calls `collectSignals()` and does a `fetch()` POST request to `/api/security/malware-detection` with `credentials: 'include'` and the payload as JSON.
```