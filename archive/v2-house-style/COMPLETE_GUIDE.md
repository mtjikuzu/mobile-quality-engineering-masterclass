# Production contract

HOUSE_STYLE.md is normative and overrides every earlier kit. Use one lesson directory at a time. All examples are explicitly bounded teaching models; never present their outputs as mobile-device evidence. No fixed runtime target. For native validation, follow the linked official documentation, lock and record the actual toolchain, add a real app fixture, record actual runs, and replace only the affected narration and manifest after evidence review. Never fake a terminal or reuse a precomputed log as live capture.

## Workflow

1. Read the lesson and source links, verify compatibility and actual installation prerequisites for any native extension.
2. Run the included standard-library Python demonstration in a clean editor and terminal. Capture command, exit status and stdout separately. The committed reference output is evidence of the authoring run, not footage.
3. Record live with anonymized paths and no accounts or secrets. Reveal inputs before results. Pause for each prediction.
4. Use the board SVG and semantic node IDs as a static map; reveal whole words, fills before outlines, fixed stroke paths, no camera movement while reading. Use only black plus blue and purple in the supplied map. Results may be written on separate states using green or red and black. Keep the lower 200 pixels clear.
5. Record Fish Audio Sophia, s3-pro, speed 0.9, same explicit reference on every turn; do not claim voice has been generated here. Generate word timestamps from actual speech; bind manifest triggers to those timestamps, not evenly spaced estimates.
6. Replace reference-output narration if recorded output differs. Capture frames and complete the QC checklist; generate captions and real chapters only from final master. Final audio approximately -16 LUFS, true peak below -1 dBTP. Publish unlisted first, then public only after evidence gates pass.

No production status is PASS merely because a template exists. No rendered video, voice, captions, native run, actual timing or upload is provided by this kit.


# Why Mobile Testing Is Different from Web Testing

## Goal and success
Check whether three environmental changes violate a tiny playback contract. Success is explaining the mechanism and accounting for every actual model output line, without claiming native execution.

## Source-grounded theory
Mobile quality depends on device capabilities, operating system behavior, changing connectivity and interruptions. Agile quality engineering brings those risks into feature design and continuous feedback, rather than postponing them to release day.

Chapter-derived basis: pages 1–4, 17 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [Android core app quality](https://developer.android.com/docs/quality-guidelines/core-app-quality)
- [Android Emulator](https://developer.android.com/studio/run/emulator)
- [Android testing strategies](https://developer.android.com/training/testing/fundamentals/strategies)

Specific accuracy requirement: Do not imply that web applications have no device or network variability; the mobile risk profile is different, not exclusive.

## Worked example and live demonstration
**Prediction:** Will a baseline-only check catch the broken recovery rule? Hold a real pause before running the command.

Define these terms in plain language before their first appearance: environment, expected behavior, observed behavior. Use the source-grounded explanation above to expand definitions and demonstrate the mechanism in the editor.

Prerequisites: Python 3.13.5 (authoring baseline), a real terminal, and optionally VS Code. No external packages, device, cloud account or paid service required for this model. Install the matching Python release from https://www.python.org/downloads/ if unavailable; platform-specific installation varies. Open this lesson directory in your editor; its files are `demo.py`, `board.svg`, `board.dot`, `reference_run.json` and `alignment_seed.json`. Check `python3 --version` (Windows may use `py -3`); then run:

```sh
python3 demo.py
```

Inspect the actual output before recording interpretation. The reference run was executed using Python 3.13.5; its stdout and exit status are included in `reference_run.json`. Explain every line from the source computation and distinguish fixture inputs from observed computation. Do not paste reference logs into the terminal. Unexpected output, syntax errors, missing Python or nonzero exits other than the intentional failing gate require investigation.

**Limits:** The booleans are deliberately supplied fixture values; this audits a contract, not a running app.

## Board and editor sequence
1. Opening goal on warm white board.
2. Introduce the first concept and its relevant board node; immediately open the corresponding input or rule in the real editor.
3. Ask the prediction; hold a pause; show exact command and record actual execution.
4. Interpret each output only once visible. Return to the board and add the observed model proof line in a new state.
5. Reveal the remaining map connections as their terms are defined; correct the misconception below.
6. Recap the goal and prediction with actual output, then give the exercise and ordered checklist.

![Concept map](lessons/01/board.svg)

Nodes: Mobile app, Device diversity, Network changes, OS behavior, Interruptions, Continuous feedback. Use the original fixed Graphviz paths in the SVG; reveal nodes only when explained. Static map is conceptual, not evidence. No hand, pointer, fake terminal or motion while reading.

## Misconception and check
Do not imply that web applications have no device or network variability; the mobile risk profile is different, not exclusive. Ask: Why is a successful test on one phone insufficient?

## Practice and ordered checklist
Change one input in `demo.py`, predict the effect, rerun and explain the result. Restore the original input and verify reference behavior. Checklist: check Python version; open clean directory; read inputs and rule; predict; execute; record output and exit code; interpret; compare to goal; explain limits.

## Production handoff
Use `alignment_seed.json` as a beat-level starting manifest, not a finalized sentence manifest. Expand every beat into short sentences; define every new label and code element before appearance. Replace generic interpretation with verified output-specific sentences. Split to one row per sentence with exact highlight ID, spoken trigger and word timestamps. Run all gates in ../../QC_GATE.md. Do not impose a target duration.

Title: Why Mobile Testing Is Different from Web Testing

Thumbnail variants: a single central concept-map relationship with a short question; or the central model contrast with a short outcome phrase. No claimed native results, handle or personal details. Render at 1280x720 and check at 168 pixels.

Description draft: Check whether three environmental changes violate a tiny playback contract. This demonstration uses a local Python teaching model. The booleans are deliberately supplied fixture values; this audits a contract, not a running app. Setup and commands above; add measured results and real timestamps after recording. Attribute Samal et al., *Zero-Friction Sprints*, chapter 1, DOI 10.1007/979-8-8688-3512-4_1, and the linked technical references. Voice and typing are automated. Every run and number shown is real. Use this disclosure only once the actual production meets it.


---

# Understanding Mobile Device Fragmentation

## Goal and success
Calculate whether a fixed-width control fits two viewport widths. Success is explaining the mechanism and accounting for every actual model output line, without claiming native execution.

## Source-grounded theory
Fragmentation means supported devices differ in screen dimensions, OS versions, memory, manufacturer behavior and other capabilities. Android and iOS both have meaningful variation; the difference is degree and ecosystem.

Chapter-derived basis: pages 2–3, 16–17 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [Android core app quality](https://developer.android.com/docs/quality-guidelines/core-app-quality)
- [Android Emulator](https://developer.android.com/studio/run/emulator)

Specific accuracy requirement: Do not assume a passing emulator replaces real hardware or that every manufacturer behaves identically.

## Worked example and live demonstration
**Prediction:** Will a 360-unit control fit a 320-unit viewport? Hold a real pause before running the command.

Define these terms in plain language before their first appearance: viewport, fixed width, overflow. Use the source-grounded explanation above to expand definitions and demonstrate the mechanism in the editor.

Prerequisites: Python 3.13.5 (authoring baseline), a real terminal, and optionally VS Code. No external packages, device, cloud account or paid service required for this model. Install the matching Python release from https://www.python.org/downloads/ if unavailable; platform-specific installation varies. Open this lesson directory in your editor; its files are `demo.py`, `board.svg`, `board.dot`, `reference_run.json` and `alignment_seed.json`. Check `python3 --version` (Windows may use `py -3`); then run:

```sh
python3 demo.py
```

Inspect the actual output before recording interpretation. The reference run was executed using Python 3.13.5; its stdout and exit status are included in `reference_run.json`. Explain every line from the source computation and distinguish fixture inputs from observed computation. Do not paste reference logs into the terminal. Unexpected output, syntax errors, missing Python or nonzero exits other than the intentional failing gate require investigation.

**Limits:** Arithmetic layout model only; units are abstract, not measured Android or iOS pixels.

## Board and editor sequence
1. Opening goal on warm white board.
2. Introduce the first concept and its relevant board node; immediately open the corresponding input or rule in the real editor.
3. Ask the prediction; hold a pause; show exact command and record actual execution.
4. Interpret each output only once visible. Return to the board and add the observed model proof line in a new state.
5. Reveal the remaining map connections as their terms are defined; correct the misconception below.
6. Recap the goal and prediction with actual output, then give the exercise and ordered checklist.

![Concept map](lessons/02/board.svg)

Nodes: Same app build, Small screen, Large screen, Older OS, Low memory, Check layout and behavior. Use the original fixed Graphviz paths in the SVG; reveal nodes only when explained. Static map is conceptual, not evidence. No hand, pointer, fake terminal or motion while reading.

## Misconception and check
Do not assume a passing emulator replaces real hardware or that every manufacturer behaves identically. Ask: What is more useful than choosing only the newest phone?

## Practice and ordered checklist
Change one input in `demo.py`, predict the effect, rerun and explain the result. Restore the original input and verify reference behavior. Checklist: check Python version; open clean directory; read inputs and rule; predict; execute; record output and exit code; interpret; compare to goal; explain limits.

## Production handoff
Use `alignment_seed.json` as a beat-level starting manifest, not a finalized sentence manifest. Expand every beat into short sentences; define every new label and code element before appearance. Replace generic interpretation with verified output-specific sentences. Split to one row per sentence with exact highlight ID, spoken trigger and word timestamps. Run all gates in ../../QC_GATE.md. Do not impose a target duration.

Title: Understanding Mobile Device Fragmentation

Thumbnail variants: a single central concept-map relationship with a short question; or the central model contrast with a short outcome phrase. No claimed native results, handle or personal details. Render at 1280x720 and check at 168 pixels.

Description draft: Calculate whether a fixed-width control fits two viewport widths. This demonstration uses a local Python teaching model. Arithmetic layout model only; units are abstract, not measured Android or iOS pixels. Setup and commands above; add measured results and real timestamps after recording. Attribute Samal et al., *Zero-Friction Sprints*, chapter 1, DOI 10.1007/979-8-8688-3512-4_1, and the linked technical references. Voice and typing are automated. Every run and number shown is real. Use this disclosure only once the actual production meets it.


---

# How to Build a Risk-Based Device Testing Matrix

## Goal and success
Select a core matrix from a synthetic session dataset and calculate its share. Success is explaining the mechanism and accounting for every actual model output line, without claiming native execution.

## Source-grounded theory
A device matrix is a selected set of device/OS combinations. Rank combinations using a consistent analytics denominator, then add risk sentinels such as low-memory hardware or oldest supported OS. Rotate the long tail.

Chapter-derived basis: pages 3, 7, 16–17 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [Android core app quality](https://developer.android.com/docs/quality-guidelines/core-app-quality)
- [AWS Device Farm device support](https://docs.aws.amazon.com/devicefarm/latest/developerguide/devices.html)
- [ISTQB risk-based testing](https://glossary.istqb.org/en_US/term/risk-based-testing?exact_matches_first=true&term=verification)

Specific accuracy requirement: 80% is an illustrative selection target, not test coverage or a universal mandate. Track missing analytics and overlapping categories.

## Worked example and live demonstration
**Prediction:** How many combinations reach the example 80 percent threshold? Hold a real pause before running the command.

Define these terms in plain language before their first appearance: session share, denominator, risk sentinel. Use the source-grounded explanation above to expand definitions and demonstrate the mechanism in the editor.

Prerequisites: Python 3.13.5 (authoring baseline), a real terminal, and optionally VS Code. No external packages, device, cloud account or paid service required for this model. Install the matching Python release from https://www.python.org/downloads/ if unavailable; platform-specific installation varies. Open this lesson directory in your editor; its files are `demo.py`, `board.svg`, `board.dot`, `reference_run.json` and `alignment_seed.json`. Check `python3 --version` (Windows may use `py -3`); then run:

```sh
python3 demo.py
```

Inspect the actual output before recording interpretation. The reference run was executed using Python 3.13.5; its stdout and exit status are included in `reference_run.json`. Explain every line from the source computation and distinguish fixture inputs from observed computation. Do not paste reference logs into the terminal. Unexpected output, syntax errors, missing Python or nonzero exits other than the intentional failing gate require investigation.

**Limits:** Synthetic sessions, not customer analytics; 80 percent is a chosen planning threshold.

## Board and editor sequence
1. Opening goal on warm white board.
2. Introduce the first concept and its relevant board node; immediately open the corresponding input or rule in the real editor.
3. Ask the prediction; hold a pause; show exact command and record actual execution.
4. Interpret each output only once visible. Return to the board and add the observed model proof line in a new state.
5. Reveal the remaining map connections as their terms are defined; correct the misconception below.
6. Recap the goal and prediction with actual output, then give the exercise and ordered checklist.

![Concept map](lessons/03/board.svg)

Nodes: Usage analytics, Rank combinations, Core matrix, Risk sentinels, Rotating long tail, Refresh each sprint cycle. Use the original fixed Graphviz paths in the SVG; reveal nodes only when explained. Static map is conceptual, not evidence. No hand, pointer, fake terminal or motion while reading.

## Misconception and check
80% is an illustrative selection target, not test coverage or a universal mandate. Track missing analytics and overlapping categories. Ask: Does 80% session share mean 80% of defects will be caught?

## Practice and ordered checklist
Change one input in `demo.py`, predict the effect, rerun and explain the result. Restore the original input and verify reference behavior. Checklist: check Python version; open clean directory; read inputs and rule; predict; execute; record output and exit code; interpret; compare to goal; explain limits.

## Production handoff
Use `alignment_seed.json` as a beat-level starting manifest, not a finalized sentence manifest. Expand every beat into short sentences; define every new label and code element before appearance. Replace generic interpretation with verified output-specific sentences. Split to one row per sentence with exact highlight ID, spoken trigger and word timestamps. Run all gates in ../../QC_GATE.md. Do not impose a target duration.

Title: How to Build a Risk-Based Device Testing Matrix

Thumbnail variants: a single central concept-map relationship with a short question; or the central model contrast with a short outcome phrase. No claimed native results, handle or personal details. Render at 1280x720 and check at 168 pixels.

Description draft: Select a core matrix from a synthetic session dataset and calculate its share. This demonstration uses a local Python teaching model. Synthetic sessions, not customer analytics; 80 percent is a chosen planning threshold. Setup and commands above; add measured results and real timestamps after recording. Attribute Samal et al., *Zero-Friction Sprints*, chapter 1, DOI 10.1007/979-8-8688-3512-4_1, and the linked technical references. Voice and typing are automated. Every run and number shown is real. Use this disclosure only once the actual production meets it.


---

# How to Test Mobile Apps Under Poor Network Conditions

## Goal and success
Check a toy transaction recovery mechanism for duplicate writes. Success is explaining the mechanism and accounting for every actual model output line, without claiming native execution.

## Source-grounded theory
Bandwidth controls data throughput; latency controls delay. Disconnection and switching networks expose recovery and consistency problems. Test expected offline behavior, persistence and reconnection separately.

Chapter-derived basis: pages 3–4, 8 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [Android emulator console network controls](https://developer.android.com/studio/run/emulator-console.html)
- [Android offline-first architecture](https://developer.android.com/topic/architecture/data-layer/offline-first)

Specific accuracy requirement: Emulator shaping is not a full radio simulation. Use real cellular checks for important journeys; never use real payments for demonstrations.

## Worked example and live demonstration
**Prediction:** If a response is lost, will repeating the same request create a second record? Hold a real pause before running the command.

Define these terms in plain language before their first appearance: request key, retry, idempotency. Use the source-grounded explanation above to expand definitions and demonstrate the mechanism in the editor.

Prerequisites: Python 3.13.5 (authoring baseline), a real terminal, and optionally VS Code. No external packages, device, cloud account or paid service required for this model. Install the matching Python release from https://www.python.org/downloads/ if unavailable; platform-specific installation varies. Open this lesson directory in your editor; its files are `demo.py`, `board.svg`, `board.dot`, `reference_run.json` and `alignment_seed.json`. Check `python3 --version` (Windows may use `py -3`); then run:

```sh
python3 demo.py
```

Inspect the actual output before recording interpretation. The reference run was executed using Python 3.13.5; its stdout and exit status are included in `reference_run.json`. Explain every line from the source computation and distinguish fixture inputs from observed computation. Do not paste reference logs into the terminal. Unexpected output, syntax errors, missing Python or nonzero exits other than the intentional failing gate require investigation.

**Limits:** No actual network interruption, radio behavior, payment or backend integration is tested.

## Board and editor sequence
1. Opening goal on warm white board.
2. Introduce the first concept and its relevant board node; immediately open the corresponding input or rule in the real editor.
3. Ask the prediction; hold a pause; show exact command and record actual execution.
4. Interpret each output only once visible. Return to the board and add the observed model proof line in a new state.
5. Reveal the remaining map connections as their terms are defined; correct the misconception below.
6. Recap the goal and prediction with actual output, then give the exercise and ordered checklist.

![Concept map](lessons/04/board.svg)

Nodes: Online, Request starts, Network drops, Show pending or error, Reconnect, Reconcile and verify. Use the original fixed Graphviz paths in the SVG; reveal nodes only when explained. Static map is conceptual, not evidence. No hand, pointer, fake terminal or motion while reading.

## Misconception and check
Emulator shaping is not a full radio simulation. Use real cellular checks for important journeys; never use real payments for demonstrations. Ask: What should be verified after reconnecting?

## Practice and ordered checklist
Change one input in `demo.py`, predict the effect, rerun and explain the result. Restore the original input and verify reference behavior. Checklist: check Python version; open clean directory; read inputs and rule; predict; execute; record output and exit code; interpret; compare to goal; explain limits.

## Production handoff
Use `alignment_seed.json` as a beat-level starting manifest, not a finalized sentence manifest. Expand every beat into short sentences; define every new label and code element before appearance. Replace generic interpretation with verified output-specific sentences. Split to one row per sentence with exact highlight ID, spoken trigger and word timestamps. Run all gates in ../../QC_GATE.md. Do not impose a target duration.

Title: How to Test Mobile Apps Under Poor Network Conditions

Thumbnail variants: a single central concept-map relationship with a short question; or the central model contrast with a short outcome phrase. No claimed native results, handle or personal details. Render at 1280x720 and check at 168 pixels.

Description draft: Check a toy transaction recovery mechanism for duplicate writes. This demonstration uses a local Python teaching model. No actual network interruption, radio behavior, payment or backend integration is tested. Setup and commands above; add measured results and real timestamps after recording. Attribute Samal et al., *Zero-Friction Sprints*, chapter 1, DOI 10.1007/979-8-8688-3512-4_1, and the linked technical references. Voice and typing are automated. Every run and number shown is real. Use this disclosure only once the actual production meets it.


---

# How Appium Works: Architecture Explained

## Goal and success
Inspect a platform routing configuration for two supported session types. Success is explaining the mechanism and accounting for every actual model output line, without claiming native execution.

## Source-grounded theory
Appium is a client/server automation system using W3C WebDriver commands. The server routes sessions to separately installed platform drivers; the driver interacts with the device through platform automation facilities.

Chapter-derived basis: pages 4–5 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [Appium clients](https://appium.io/docs/en/latest/intro/clients/)
- [Appium drivers](https://appium.io/docs/en/latest/intro/drivers/)
- [Appium session capabilities](https://appium.io/docs/en/latest/guides/caps/)
- [Appium XCUITest driver overview](https://appium.github.io/appium-xcuitest-driver/latest/overview/)

Specific accuracy requirement: Do not show JSON Wire as current. Appium does not automatically make every locator or interaction portable. iOS local hosting requires suitable macOS/Xcode tooling.

## Worked example and live demonstration
**Prediction:** Does the same platform-independent intent require the same driver? Hold a real pause before running the command.

Define these terms in plain language before their first appearance: client, server, driver, capability. Use the source-grounded explanation above to expand definitions and demonstrate the mechanism in the editor.

Prerequisites: Python 3.13.5 (authoring baseline), a real terminal, and optionally VS Code. No external packages, device, cloud account or paid service required for this model. Install the matching Python release from https://www.python.org/downloads/ if unavailable; platform-specific installation varies. Open this lesson directory in your editor; its files are `demo.py`, `board.svg`, `board.dot`, `reference_run.json` and `alignment_seed.json`. Check `python3 --version` (Windows may use `py -3`); then run:

```sh
python3 demo.py
```

Inspect the actual output before recording interpretation. The reference run was executed using Python 3.13.5; its stdout and exit status are included in `reference_run.json`. Explain every line from the source computation and distinguish fixture inputs from observed computation. Do not paste reference logs into the terminal. Unexpected output, syntax errors, missing Python or nonzero exits other than the intentional failing gate require investigation.

**Limits:** Configuration model only; no Appium server, W3C session or phone is started. Native validation requires a real installed driver and app.

## Board and editor sequence
1. Opening goal on warm white board.
2. Introduce the first concept and its relevant board node; immediately open the corresponding input or rule in the real editor.
3. Ask the prediction; hold a pause; show exact command and record actual execution.
4. Interpret each output only once visible. Return to the board and add the observed model proof line in a new state.
5. Reveal the remaining map connections as their terms are defined; correct the misconception below.
6. Recap the goal and prediction with actual output, then give the exercise and ordered checklist.

![Concept map](lessons/05/board.svg)

Nodes: Test code and client, Appium server, UiAutomator2 driver, XCUITest driver, Android app, iOS app. Use the original fixed Graphviz paths in the SVG; reveal nodes only when explained. Static map is conceptual, not evidence. No hand, pointer, fake terminal or motion while reading.

## Misconception and check
Do not show JSON Wire as current. Appium does not automatically make every locator or interaction portable. iOS local hosting requires suitable macOS/Xcode tooling. Ask: Which component translates a command into platform actions?

## Practice and ordered checklist
Change one input in `demo.py`, predict the effect, rerun and explain the result. Restore the original input and verify reference behavior. Checklist: check Python version; open clean directory; read inputs and rule; predict; execute; record output and exit code; interpret; compare to goal; explain limits.

## Production handoff
Use `alignment_seed.json` as a beat-level starting manifest, not a finalized sentence manifest. Expand every beat into short sentences; define every new label and code element before appearance. Replace generic interpretation with verified output-specific sentences. Split to one row per sentence with exact highlight ID, spoken trigger and word timestamps. Run all gates in ../../QC_GATE.md. Do not impose a target duration.

Title: How Appium Works: Architecture Explained

Thumbnail variants: a single central concept-map relationship with a short question; or the central model contrast with a short outcome phrase. No claimed native results, handle or personal details. Render at 1280x720 and check at 168 pixels.

Description draft: Inspect a platform routing configuration for two supported session types. This demonstration uses a local Python teaching model. Configuration model only; no Appium server, W3C session or phone is started. Native validation requires a real installed driver and app. Setup and commands above; add measured results and real timestamps after recording. Attribute Samal et al., *Zero-Friction Sprints*, chapter 1, DOI 10.1007/979-8-8688-3512-4_1, and the linked technical references. Voice and typing are automated. Every run and number shown is real. Use this disclosure only once the actual production meets it.


---

# Appium vs. Espresso vs. XCUITest

## Goal and success
Classify three test requirements using an explicit example selection policy. Success is explaining the mechanism and accounting for every actual model output line, without claiming native execution.

## Source-grounded theory
Appium offers shared test orchestration across platforms. Espresso is Android-oriented and provides synchronization with supported app work. Apple's XCUIAutomation drives UI interactions through a UI test target; it is not an in-process Espresso equivalent.

Chapter-derived basis: pages 4–5, 17 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [Appium clients](https://appium.io/docs/en/latest/intro/clients/)
- [Android Espresso](https://developer.android.com/training/testing/espresso)
- [Apple XCUIAutomation](https://developer.apple.com/documentation/xcuiautomation)

Specific accuracy requirement: Do not assert native tools are always faster or less flaky, or claim XCUIAutomation runs inside the app. Apple supports XCTest and newer Swift Testing integration; verify the project baseline.

## Worked example and live demonstration
**Prediction:** Must every check use a single cross-platform framework? Hold a real pause before running the command.

Define these terms in plain language before their first appearance: shared journey, native synchronization, UI test target. Use the source-grounded explanation above to expand definitions and demonstrate the mechanism in the editor.

Prerequisites: Python 3.13.5 (authoring baseline), a real terminal, and optionally VS Code. No external packages, device, cloud account or paid service required for this model. Install the matching Python release from https://www.python.org/downloads/ if unavailable; platform-specific installation varies. Open this lesson directory in your editor; its files are `demo.py`, `board.svg`, `board.dot`, `reference_run.json` and `alignment_seed.json`. Check `python3 --version` (Windows may use `py -3`); then run:

```sh
python3 demo.py
```

Inspect the actual output before recording interpretation. The reference run was executed using Python 3.13.5; its stdout and exit status are included in `reference_run.json`. Explain every line from the source computation and distinguish fixture inputs from observed computation. Do not paste reference logs into the terminal. Unexpected output, syntax errors, missing Python or nonzero exits other than the intentional failing gate require investigation.

**Limits:** This prints an illustrative policy, not a framework benchmark or compatibility test.

## Board and editor sequence
1. Opening goal on warm white board.
2. Introduce the first concept and its relevant board node; immediately open the corresponding input or rule in the real editor.
3. Ask the prediction; hold a pause; show exact command and record actual execution.
4. Interpret each output only once visible. Return to the board and add the observed model proof line in a new state.
5. Reveal the remaining map connections as their terms are defined; correct the misconception below.
6. Recap the goal and prediction with actual output, then give the exercise and ordered checklist.

![Concept map](lessons/06/board.svg)

Nodes: Team needs, Shared cross-platform flows, Android-native checks, Apple-native UI checks, Appium, Espresso, XCUIAutomation. Use the original fixed Graphviz paths in the SVG; reveal nodes only when explained. Static map is conceptual, not evidence. No hand, pointer, fake terminal or motion while reading.

## Misconception and check
Do not assert native tools are always faster or less flaky, or claim XCUIAutomation runs inside the app. Apple supports XCTest and newer Swift Testing integration; verify the project baseline. Ask: Can a team use more than one framework?

## Practice and ordered checklist
Change one input in `demo.py`, predict the effect, rerun and explain the result. Restore the original input and verify reference behavior. Checklist: check Python version; open clean directory; read inputs and rule; predict; execute; record output and exit code; interpret; compare to goal; explain limits.

## Production handoff
Use `alignment_seed.json` as a beat-level starting manifest, not a finalized sentence manifest. Expand every beat into short sentences; define every new label and code element before appearance. Replace generic interpretation with verified output-specific sentences. Split to one row per sentence with exact highlight ID, spoken trigger and word timestamps. Run all gates in ../../QC_GATE.md. Do not impose a target duration.

Title: Appium vs. Espresso vs. XCUITest

Thumbnail variants: a single central concept-map relationship with a short question; or the central model contrast with a short outcome phrase. No claimed native results, handle or personal details. Render at 1280x720 and check at 168 pixels.

Description draft: Classify three test requirements using an explicit example selection policy. This demonstration uses a local Python teaching model. This prints an illustrative policy, not a framework benchmark or compatibility test. Setup and commands above; add measured results and real timestamps after recording. Attribute Samal et al., *Zero-Friction Sprints*, chapter 1, DOI 10.1007/979-8-8688-3512-4_1, and the linked technical references. Voice and typing are automated. Every run and number shown is real. Use this disclosure only once the actual production meets it.


---

# Cloud Device Farms Explained

## Goal and success
Calculate how many batches a finite cloud concurrency limit requires. Success is explaining the mechanism and accounting for every actual model output line, without claiming native execution.

## Source-grounded theory
A device farm provides managed device access. A run associates an app build, tests and selected devices; actual concurrency depends on available slots and scheduling. Real-device results complement quick virtual runs.

Chapter-derived basis: pages 5–6, 16–17 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [AWS Device Farm runs](https://docs.aws.amazon.com/devicefarm/latest/developerguide/test-runs.html)
- [AWS Device Farm device support](https://docs.aws.amazon.com/devicefarm/latest/developerguide/devices.html)

Specific accuracy requirement: Do not promise unlimited concurrency, no maintenance at all, specific carrier access or universal provider features. Provider capability and pricing vary.

## Worked example and live demonstration
**Prediction:** Can five device jobs all start if only two slots exist? Hold a real pause before running the command.

Define these terms in plain language before their first appearance: device slot, queue, batch. Use the source-grounded explanation above to expand definitions and demonstrate the mechanism in the editor.

Prerequisites: Python 3.13.5 (authoring baseline), a real terminal, and optionally VS Code. No external packages, device, cloud account or paid service required for this model. Install the matching Python release from https://www.python.org/downloads/ if unavailable; platform-specific installation varies. Open this lesson directory in your editor; its files are `demo.py`, `board.svg`, `board.dot`, `reference_run.json` and `alignment_seed.json`. Check `python3 --version` (Windows may use `py -3`); then run:

```sh
python3 demo.py
```

Inspect the actual output before recording interpretation. The reference run was executed using Python 3.13.5; its stdout and exit status are included in `reference_run.json`. Explain every line from the source computation and distinguish fixture inputs from observed computation. Do not paste reference logs into the terminal. Unexpected output, syntax errors, missing Python or nonzero exits other than the intentional failing gate require investigation.

**Limits:** Idealized scheduling arithmetic, not a cloud session, quote, or actual provider concurrency.

## Board and editor sequence
1. Opening goal on warm white board.
2. Introduce the first concept and its relevant board node; immediately open the corresponding input or rule in the real editor.
3. Ask the prediction; hold a pause; show exact command and record actual execution.
4. Interpret each output only once visible. Return to the board and add the observed model proof line in a new state.
5. Reveal the remaining map connections as their terms are defined; correct the misconception below.
6. Recap the goal and prediction with actual output, then give the exercise and ordered checklist.

![Concept map](lessons/07/board.svg)

Nodes: App build and tests, Device farm queue, Device A, Device B, Device C, Reports and evidence. Use the original fixed Graphviz paths in the SVG; reveal nodes only when explained. Static map is conceptual, not evidence. No hand, pointer, fake terminal or motion while reading.

## Misconception and check
Do not promise unlimited concurrency, no maintenance at all, specific carrier access or universal provider features. Provider capability and pricing vary. Ask: When would a cloud real-device run add value?

## Practice and ordered checklist
Change one input in `demo.py`, predict the effect, rerun and explain the result. Restore the original input and verify reference behavior. Checklist: check Python version; open clean directory; read inputs and rule; predict; execute; record output and exit code; interpret; compare to goal; explain limits.

## Production handoff
Use `alignment_seed.json` as a beat-level starting manifest, not a finalized sentence manifest. Expand every beat into short sentences; define every new label and code element before appearance. Replace generic interpretation with verified output-specific sentences. Split to one row per sentence with exact highlight ID, spoken trigger and word timestamps. Run all gates in ../../QC_GATE.md. Do not impose a target duration.

Title: Cloud Device Farms Explained

Thumbnail variants: a single central concept-map relationship with a short question; or the central model contrast with a short outcome phrase. No claimed native results, handle or personal details. Render at 1280x720 and check at 168 pixels.

Description draft: Calculate how many batches a finite cloud concurrency limit requires. This demonstration uses a local Python teaching model. Idealized scheduling arithmetic, not a cloud session, quote, or actual provider concurrency. Setup and commands above; add measured results and real timestamps after recording. Attribute Samal et al., *Zero-Friction Sprints*, chapter 1, DOI 10.1007/979-8-8688-3512-4_1, and the linked technical references. Voice and typing are automated. Every run and number shown is real. Use this disclosure only once the actual production meets it.


---

# How to Fit Mobile Testing into an Agile Sprint

## Goal and success
Allocate sample checks to continuous, commit, nightly and release activities. Success is explaining the mechanism and accounting for every actual model output line, without claiming native execution.

## Source-grounded theory
Use tiered feedback: fast unit/API and small UI checks at commit or PR time, broader scheduled regression, and a final integrated-build sweep. Exploratory and performance activities can happen throughout the sprint.

Chapter-derived basis: pages 6–8, 17 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [Android testing strategies](https://developer.android.com/training/testing/fundamentals/strategies)
- [GitHub protected branches](https://docs.github.com/en/repositories/configuring-branches-and-merges-in-your-repository/managing-protected-branches)

Specific accuracy requirement: These are example budgets, not SLAs. The nightly run is scheduled, not necessarily dependent on each individual commit; depict time sequence not hard dependency.

## Worked example and live demonstration
**Prediction:** Does exploration need to wait for release day? Hold a real pause before running the command.

Define these terms in plain language before their first appearance: commit, regression, release candidate. Use the source-grounded explanation above to expand definitions and demonstrate the mechanism in the editor.

Prerequisites: Python 3.13.5 (authoring baseline), a real terminal, and optionally VS Code. No external packages, device, cloud account or paid service required for this model. Install the matching Python release from https://www.python.org/downloads/ if unavailable; platform-specific installation varies. Open this lesson directory in your editor; its files are `demo.py`, `board.svg`, `board.dot`, `reference_run.json` and `alignment_seed.json`. Check `python3 --version` (Windows may use `py -3`); then run:

```sh
python3 demo.py
```

Inspect the actual output before recording interpretation. The reference run was executed using Python 3.13.5; its stdout and exit status are included in `reference_run.json`. Explain every line from the source computation and distinguish fixture inputs from observed computation. Do not paste reference logs into the terminal. Unexpected output, syntax errors, missing Python or nonzero exits other than the intentional failing gate require investigation.

**Limits:** Planning fixture, not a CI run or measured sprint duration.

## Board and editor sequence
1. Opening goal on warm white board.
2. Introduce the first concept and its relevant board node; immediately open the corresponding input or rule in the real editor.
3. Ask the prediction; hold a pause; show exact command and record actual execution.
4. Interpret each output only once visible. Return to the board and add the observed model proof line in a new state.
5. Reveal the remaining map connections as their terms are defined; correct the misconception below.
6. Recap the goal and prediction with actual output, then give the exercise and ordered checklist.

![Concept map](lessons/08/board.svg)

Nodes: Commit or PR, Fast checks, Nightly regression, Release candidate sweep, Exploration throughout, Feedback to team. Use the original fixed Graphviz paths in the SVG; reveal nodes only when explained. Static map is conceptual, not evidence. No hand, pointer, fake terminal or motion while reading.

## Misconception and check
These are example budgets, not SLAs. The nightly run is scheduled, not necessarily dependent on each individual commit; depict time sequence not hard dependency. Ask: When does exploratory testing begin?

## Practice and ordered checklist
Change one input in `demo.py`, predict the effect, rerun and explain the result. Restore the original input and verify reference behavior. Checklist: check Python version; open clean directory; read inputs and rule; predict; execute; record output and exit code; interpret; compare to goal; explain limits.

## Production handoff
Use `alignment_seed.json` as a beat-level starting manifest, not a finalized sentence manifest. Expand every beat into short sentences; define every new label and code element before appearance. Replace generic interpretation with verified output-specific sentences. Split to one row per sentence with exact highlight ID, spoken trigger and word timestamps. Run all gates in ../../QC_GATE.md. Do not impose a target duration.

Title: How to Fit Mobile Testing into an Agile Sprint

Thumbnail variants: a single central concept-map relationship with a short question; or the central model contrast with a short outcome phrase. No claimed native results, handle or personal details. Render at 1280x720 and check at 168 pixels.

Description draft: Allocate sample checks to continuous, commit, nightly and release activities. This demonstration uses a local Python teaching model. Planning fixture, not a CI run or measured sprint duration. Setup and commands above; add measured results and real timestamps after recording. Attribute Samal et al., *Zero-Friction Sprints*, chapter 1, DOI 10.1007/979-8-8688-3512-4_1, and the linked technical references. Voice and typing are automated. Every run and number shown is real. Use this disclosure only once the actual production meets it.


---

# Risk-Based Testing: What Should You Automate First?

## Goal and success
Calculate and rank three illustrative risk scores. Success is explaining the mechanism and accounting for every actual model output line, without claiming native execution.

## Source-grounded theory
Risk-based testing allocates effort according to potential impact and likelihood. Critical journeys, platform-specific behavior and interruptions all matter; choose automation level and cadence according to risk and feasibility.

Chapter-derived basis: pages 7–8 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [ISTQB risk-based testing](https://glossary.istqb.org/en_US/term/risk-based-testing?exact_matches_first=true&term=verification)
- [Android testing strategies](https://developer.android.com/training/testing/fundamentals/strategies)

Specific accuracy requirement: Scores are illustrative ordinal prioritization aids, not calibrated probabilities; severity alone can justify a check.

## Worked example and live demonstration
**Prediction:** Which case ranks highest under an impact-times-likelihood rule? Hold a real pause before running the command.

Define these terms in plain language before their first appearance: impact, likelihood, ordinal score. Use the source-grounded explanation above to expand definitions and demonstrate the mechanism in the editor.

Prerequisites: Python 3.13.5 (authoring baseline), a real terminal, and optionally VS Code. No external packages, device, cloud account or paid service required for this model. Install the matching Python release from https://www.python.org/downloads/ if unavailable; platform-specific installation varies. Open this lesson directory in your editor; its files are `demo.py`, `board.svg`, `board.dot`, `reference_run.json` and `alignment_seed.json`. Check `python3 --version` (Windows may use `py -3`); then run:

```sh
python3 demo.py
```

Inspect the actual output before recording interpretation. The reference run was executed using Python 3.13.5; its stdout and exit status are included in `reference_run.json`. Explain every line from the source computation and distinguish fixture inputs from observed computation. Do not paste reference logs into the terminal. Unexpected output, syntax errors, missing Python or nonzero exits other than the intentional failing gate require investigation.

**Limits:** Input scores are hypothetical ordinal judgments, not measured probabilities.

## Board and editor sequence
1. Opening goal on warm white board.
2. Introduce the first concept and its relevant board node; immediately open the corresponding input or rule in the real editor.
3. Ask the prediction; hold a pause; show exact command and record actual execution.
4. Interpret each output only once visible. Return to the board and add the observed model proof line in a new state.
5. Reveal the remaining map connections as their terms are defined; correct the misconception below.
6. Recap the goal and prediction with actual output, then give the exercise and ordered checklist.

![Concept map](lessons/09/board.svg)

Nodes: Identify journeys, Assess likelihood, Assess impact, Rank risks, Choose test level and cadence. Use the original fixed Graphviz paths in the SVG; reveal nodes only when explained. Static map is conceptual, not evidence. No hand, pointer, fake terminal or motion while reading.

## Misconception and check
Scores are illustrative ordinal prioritization aids, not calibrated probabilities; severity alone can justify a check. Ask: Should every high-risk behavior be tested through UI automation?

## Practice and ordered checklist
Change one input in `demo.py`, predict the effect, rerun and explain the result. Restore the original input and verify reference behavior. Checklist: check Python version; open clean directory; read inputs and rule; predict; execute; record output and exit code; interpret; compare to goal; explain limits.

## Production handoff
Use `alignment_seed.json` as a beat-level starting manifest, not a finalized sentence manifest. Expand every beat into short sentences; define every new label and code element before appearance. Replace generic interpretation with verified output-specific sentences. Split to one row per sentence with exact highlight ID, spoken trigger and word timestamps. Run all gates in ../../QC_GATE.md. Do not impose a target duration.

Title: Risk-Based Testing: What Should You Automate First?

Thumbnail variants: a single central concept-map relationship with a short question; or the central model contrast with a short outcome phrase. No claimed native results, handle or personal details. Render at 1280x720 and check at 168 pixels.

Description draft: Calculate and rank three illustrative risk scores. This demonstration uses a local Python teaching model. Input scores are hypothetical ordinal judgments, not measured probabilities. Setup and commands above; add measured results and real timestamps after recording. Attribute Samal et al., *Zero-Friction Sprints*, chapter 1, DOI 10.1007/979-8-8688-3512-4_1, and the linked technical references. Voice and typing are automated. Every run and number shown is real. Use this disclosure only once the actual production meets it.


---

# Exploratory Testing in Continuous Delivery

## Goal and success
Explore transitions in a tiny playback state machine and detect a lost position. Success is explaining the mechanism and accounting for every actual model output line, without claiming native execution.

## Source-grounded theory
Exploratory testing combines learning, test design and execution. A short charter focuses on a risk while allowing adaptation to observed behavior. It complements deterministic checks and is shared by the team.

Chapter-derived basis: pages 7–8, 14–15 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [ISTQB exploratory testing](https://glossary.istqb.org/en_US/term/exploratory-testing)
- [Android Emulator](https://developer.android.com/studio/run/emulator)

Specific accuracy requirement: Do not portray exploration as random tapping or only an end-of-sprint manual gate. Use non-sensitive test data.

## Worked example and live demonstration
**Prediction:** Will returning from background preserve the stored playback position? Hold a real pause before running the command.

Define these terms in plain language before their first appearance: charter, state, observation. Use the source-grounded explanation above to expand definitions and demonstrate the mechanism in the editor.

Prerequisites: Python 3.13.5 (authoring baseline), a real terminal, and optionally VS Code. No external packages, device, cloud account or paid service required for this model. Install the matching Python release from https://www.python.org/downloads/ if unavailable; platform-specific installation varies. Open this lesson directory in your editor; its files are `demo.py`, `board.svg`, `board.dot`, `reference_run.json` and `alignment_seed.json`. Check `python3 --version` (Windows may use `py -3`); then run:

```sh
python3 demo.py
```

Inspect the actual output before recording interpretation. The reference run was executed using Python 3.13.5; its stdout and exit status are included in `reference_run.json`. Explain every line from the source computation and distinguish fixture inputs from observed computation. Do not paste reference logs into the terminal. Unexpected output, syntax errors, missing Python or nonzero exits other than the intentional failing gate require investigation.

**Limits:** Model of an injected fault; not a real media player or human exploratory session.

## Board and editor sequence
1. Opening goal on warm white board.
2. Introduce the first concept and its relevant board node; immediately open the corresponding input or rule in the real editor.
3. Ask the prediction; hold a pause; show exact command and record actual execution.
4. Interpret each output only once visible. Return to the board and add the observed model proof line in a new state.
5. Reveal the remaining map connections as their terms are defined; correct the misconception below.
6. Recap the goal and prediction with actual output, then give the exercise and ordered checklist.

![Concept map](lessons/10/board.svg)

Nodes: Charter, Explore app, Observe and vary, Record evidence, Debrief and follow up. Use the original fixed Graphviz paths in the SVG; reveal nodes only when explained. Static map is conceptual, not evidence. No hand, pointer, fake terminal or motion while reading.

## Misconception and check
Do not portray exploration as random tapping or only an end-of-sprint manual gate. Use non-sensitive test data. Ask: What should a charter produce?

## Practice and ordered checklist
Change one input in `demo.py`, predict the effect, rerun and explain the result. Restore the original input and verify reference behavior. Checklist: check Python version; open clean directory; read inputs and rule; predict; execute; record output and exit code; interpret; compare to goal; explain limits.

## Production handoff
Use `alignment_seed.json` as a beat-level starting manifest, not a finalized sentence manifest. Expand every beat into short sentences; define every new label and code element before appearance. Replace generic interpretation with verified output-specific sentences. Split to one row per sentence with exact highlight ID, spoken trigger and word timestamps. Run all gates in ../../QC_GATE.md. Do not impose a target duration.

Title: Exploratory Testing in Continuous Delivery

Thumbnail variants: a single central concept-map relationship with a short question; or the central model contrast with a short outcome phrase. No claimed native results, handle or personal details. Render at 1280x720 and check at 168 pixels.

Description draft: Explore transitions in a tiny playback state machine and detect a lost position. This demonstration uses a local Python teaching model. Model of an injected fault; not a real media player or human exploratory session. Setup and commands above; add measured results and real timestamps after recording. Attribute Samal et al., *Zero-Friction Sprints*, chapter 1, DOI 10.1007/979-8-8688-3512-4_1, and the linked technical references. Voice and typing are automated. Every run and number shown is real. Use this disclosure only once the actual production meets it.


---

# Page Object Model for Mobile Test Automation

## Goal and success
Run two intent-level checks through one screen-object mapping after a locator change. Success is explaining the mechanism and accounting for every actual model output line, without claiming native execution.

## Source-grounded theory
Screen objects encapsulate screen interactions and locators behind intent-oriented methods. Tests express user journeys and normally hold business assertions. Shared interface methods can delegate platform differences.

Chapter-derived basis: pages 8–10, 16 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [Selenium page object models](https://www.selenium.dev/documentation/test_practices/encouraged/page_object_models/)
- [UiAutomator2 locator strategies](https://appium.github.io/appium-uiautomator2-driver/latest/reference/locator-strategies/)
- [XCUITest locator strategies (v10)](https://appium.github.io/appium-xcuitest-driver/v10/reference/locator-strategies/)

Specific accuracy requirement: This is schematic code, not a complete runnable project. Avoid a giant screen object or hiding business assertions in generic interaction methods.

## Worked example and live demonstration
**Prediction:** Can both callers work after updating just the mapping? Hold a real pause before running the command.

Define these terms in plain language before their first appearance: screen object, locator, assertion. Use the source-grounded explanation above to expand definitions and demonstrate the mechanism in the editor.

Prerequisites: Python 3.13.5 (authoring baseline), a real terminal, and optionally VS Code. No external packages, device, cloud account or paid service required for this model. Install the matching Python release from https://www.python.org/downloads/ if unavailable; platform-specific installation varies. Open this lesson directory in your editor; its files are `demo.py`, `board.svg`, `board.dot`, `reference_run.json` and `alignment_seed.json`. Check `python3 --version` (Windows may use `py -3`); then run:

```sh
python3 demo.py
```

Inspect the actual output before recording interpretation. The reference run was executed using Python 3.13.5; its stdout and exit status are included in `reference_run.json`. Explain every line from the source computation and distinguish fixture inputs from observed computation. Do not paste reference logs into the terminal. Unexpected output, syntax errors, missing Python or nonzero exits other than the intentional failing gate require investigation.

**Limits:** Python abstraction model; no Appium interaction or authentication happens.

## Board and editor sequence
1. Opening goal on warm white board.
2. Introduce the first concept and its relevant board node; immediately open the corresponding input or rule in the real editor.
3. Ask the prediction; hold a pause; show exact command and record actual execution.
4. Interpret each output only once visible. Return to the board and add the observed model proof line in a new state.
5. Reveal the remaining map connections as their terms are defined; correct the misconception below.
6. Recap the goal and prediction with actual output, then give the exercise and ordered checklist.

![Concept map](lessons/11/board.svg)

Nodes: Login test, LoginScreen object, Android locators, iOS locators, App UI, Home assertion. Use the original fixed Graphviz paths in the SVG; reveal nodes only when explained. Static map is conceptual, not evidence. No hand, pointer, fake terminal or motion while reading.

## Misconception and check
This is schematic code, not a complete runnable project. Avoid a giant screen object or hiding business assertions in generic interaction methods. Ask: What belongs in the test rather than the login screen object?

## Practice and ordered checklist
Change one input in `demo.py`, predict the effect, rerun and explain the result. Restore the original input and verify reference behavior. Checklist: check Python version; open clean directory; read inputs and rule; predict; execute; record output and exit code; interpret; compare to goal; explain limits.

## Production handoff
Use `alignment_seed.json` as a beat-level starting manifest, not a finalized sentence manifest. Expand every beat into short sentences; define every new label and code element before appearance. Replace generic interpretation with verified output-specific sentences. Split to one row per sentence with exact highlight ID, spoken trigger and word timestamps. Run all gates in ../../QC_GATE.md. Do not impose a target duration.

Title: Page Object Model for Mobile Test Automation

Thumbnail variants: a single central concept-map relationship with a short question; or the central model contrast with a short outcome phrase. No claimed native results, handle or personal details. Render at 1280x720 and check at 168 pixels.

Description draft: Run two intent-level checks through one screen-object mapping after a locator change. This demonstration uses a local Python teaching model. Python abstraction model; no Appium interaction or authentication happens. Setup and commands above; add measured results and real timestamps after recording. Attribute Samal et al., *Zero-Friction Sprints*, chapter 1, DOI 10.1007/979-8-8688-3512-4_1, and the linked technical references. Voice and typing are automated. Every run and number shown is real. Use this disclosure only once the actual production meets it.


---

# How to Choose Stable Mobile Element Locators

## Goal and success
Compare index and stable ID selection before and after inserting a button. Success is explaining the mechanism and accounting for every actual model output line, without claiming native execution.

## Source-grounded theory
Locators identify UI elements. Prefer stable, unique identifiers appropriate to the platform; visible text, positional selectors and hierarchy-heavy XPath can be fragile. Coordinate-based taps are a last resort.

Chapter-derived basis: pages 9–10, 15–16 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [UiAutomator2 locator strategies](https://appium.github.io/appium-uiautomator2-driver/latest/reference/locator-strategies/)
- [XCUITest locator strategies (v10)](https://appium.github.io/appium-xcuitest-driver/v10/reference/locator-strategies/)

Specific accuracy requirement: Android accessibility labels are user-facing in many contexts; preserve meaningful accessibility semantics. Stable IDs are not guaranteed unique or present without developer collaboration.

## Worked example and live demonstration
**Prediction:** Will index zero still identify Login after insertion? Hold a real pause before running the command.

Define these terms in plain language before their first appearance: locator, index, uniqueness. Use the source-grounded explanation above to expand definitions and demonstrate the mechanism in the editor.

Prerequisites: Python 3.13.5 (authoring baseline), a real terminal, and optionally VS Code. No external packages, device, cloud account or paid service required for this model. Install the matching Python release from https://www.python.org/downloads/ if unavailable; platform-specific installation varies. Open this lesson directory in your editor; its files are `demo.py`, `board.svg`, `board.dot`, `reference_run.json` and `alignment_seed.json`. Check `python3 --version` (Windows may use `py -3`); then run:

```sh
python3 demo.py
```

Inspect the actual output before recording interpretation. The reference run was executed using Python 3.13.5; its stdout and exit status are included in `reference_run.json`. Explain every line from the source computation and distinguish fixture inputs from observed computation. Do not paste reference logs into the terminal. Unexpected output, syntax errors, missing Python or nonzero exits other than the intentional failing gate require investigation.

**Limits:** List lookup model, not native accessibility tree evidence.

## Board and editor sequence
1. Opening goal on warm white board.
2. Introduce the first concept and its relevant board node; immediately open the corresponding input or rule in the real editor.
3. Ask the prediction; hold a pause; show exact command and record actual execution.
4. Interpret each output only once visible. Return to the board and add the observed model proof line in a new state.
5. Reveal the remaining map connections as their terms are defined; correct the misconception below.
6. Recap the goal and prediction with actual output, then give the exercise and ordered checklist.

![Concept map](lessons/12/board.svg)

Nodes: Element intent, Android resource ID, iOS accessibility identifier, Find unique element, Assert expected behavior. Use the original fixed Graphviz paths in the SVG; reveal nodes only when explained. Static map is conceptual, not evidence. No hand, pointer, fake terminal or motion while reading.

## Misconception and check
Android accessibility labels are user-facing in many contexts; preserve meaningful accessibility semantics. Stable IDs are not guaranteed unique or present without developer collaboration. Ask: Why is an element index a fragile locator?

## Practice and ordered checklist
Change one input in `demo.py`, predict the effect, rerun and explain the result. Restore the original input and verify reference behavior. Checklist: check Python version; open clean directory; read inputs and rule; predict; execute; record output and exit code; interpret; compare to goal; explain limits.

## Production handoff
Use `alignment_seed.json` as a beat-level starting manifest, not a finalized sentence manifest. Expand every beat into short sentences; define every new label and code element before appearance. Replace generic interpretation with verified output-specific sentences. Split to one row per sentence with exact highlight ID, spoken trigger and word timestamps. Run all gates in ../../QC_GATE.md. Do not impose a target duration.

Title: How to Choose Stable Mobile Element Locators

Thumbnail variants: a single central concept-map relationship with a short question; or the central model contrast with a short outcome phrase. No claimed native results, handle or personal details. Render at 1280x720 and check at 168 pixels.

Description draft: Compare index and stable ID selection before and after inserting a button. This demonstration uses a local Python teaching model. List lookup model, not native accessibility tree evidence. Setup and commands above; add measured results and real timestamps after recording. Attribute Samal et al., *Zero-Friction Sprints*, chapter 1, DOI 10.1007/979-8-8688-3512-4_1, and the linked technical references. Voice and typing are automated. Every run and number shown is real. Use this disclosure only once the actual production meets it.


---

# Explicit Waits vs. Hard-Coded Sleeps

## Goal and success
Compare a fixed delay rule with condition polling using deterministic logical ticks. Success is explaining the mechanism and accounting for every actual model output line, without claiming native execution.

## Source-grounded theory
A fixed sleep always delays execution by its chosen duration. An explicit wait polls a meaningful condition until it succeeds or times out. Native frameworks may synchronize with supported operations, but not every async task is automatically covered.

Chapter-derived basis: pages 10–11, 15–16 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [Selenium waits](https://www.selenium.dev/documentation/webdriver/waits/)
- [Espresso idling resources](https://developer.android.com/training/testing/espresso/idling-resource)

Specific accuracy requirement: The timeout is illustrative and should fit the expected behavior; visibility does not prove backend completion. Avoid mixing implicit and explicit waits without understanding interactions.

## Worked example and live demonstration
**Prediction:** Which rule handles readiness at both tick one and tick six? Hold a real pause before running the command.

Define these terms in plain language before their first appearance: fixed sleep, polling, deadline. Use the source-grounded explanation above to expand definitions and demonstrate the mechanism in the editor.

Prerequisites: Python 3.13.5 (authoring baseline), a real terminal, and optionally VS Code. No external packages, device, cloud account or paid service required for this model. Install the matching Python release from https://www.python.org/downloads/ if unavailable; platform-specific installation varies. Open this lesson directory in your editor; its files are `demo.py`, `board.svg`, `board.dot`, `reference_run.json` and `alignment_seed.json`. Check `python3 --version` (Windows may use `py -3`); then run:

```sh
python3 demo.py
```

Inspect the actual output before recording interpretation. The reference run was executed using Python 3.13.5; its stdout and exit status are included in `reference_run.json`. Explain every line from the source computation and distinguish fixture inputs from observed computation. Do not paste reference logs into the terminal. Unexpected output, syntax errors, missing Python or nonzero exits other than the intentional failing gate require investigation.

**Limits:** Logical ticks are not seconds or a Selenium run; no timing benchmark is claimed.

## Board and editor sequence
1. Opening goal on warm white board.
2. Introduce the first concept and its relevant board node; immediately open the corresponding input or rule in the real editor.
3. Ask the prediction; hold a pause; show exact command and record actual execution.
4. Interpret each output only once visible. Return to the board and add the observed model proof line in a new state.
5. Reveal the remaining map connections as their terms are defined; correct the misconception below.
6. Recap the goal and prediction with actual output, then give the exercise and ordered checklist.

![Concept map](lessons/13/board.svg)

Nodes: Action, Poll expected condition, Condition true, Continue, Deadline exceeded, Fail with evidence. Use the original fixed Graphviz paths in the SVG; reveal nodes only when explained. Static map is conceptual, not evidence. No hand, pointer, fake terminal or motion while reading.

## Misconception and check
The timeout is illustrative and should fit the expected behavior; visibility does not prove backend completion. Avoid mixing implicit and explicit waits without understanding interactions. Ask: What makes a useful wait condition?

## Practice and ordered checklist
Change one input in `demo.py`, predict the effect, rerun and explain the result. Restore the original input and verify reference behavior. Checklist: check Python version; open clean directory; read inputs and rule; predict; execute; record output and exit code; interpret; compare to goal; explain limits.

## Production handoff
Use `alignment_seed.json` as a beat-level starting manifest, not a finalized sentence manifest. Expand every beat into short sentences; define every new label and code element before appearance. Replace generic interpretation with verified output-specific sentences. Split to one row per sentence with exact highlight ID, spoken trigger and word timestamps. Run all gates in ../../QC_GATE.md. Do not impose a target duration.

Title: Explicit Waits vs. Hard-Coded Sleeps

Thumbnail variants: a single central concept-map relationship with a short question; or the central model contrast with a short outcome phrase. No claimed native results, handle or personal details. Render at 1280x720 and check at 168 pixels.

Description draft: Compare a fixed delay rule with condition polling using deterministic logical ticks. This demonstration uses a local Python teaching model. Logical ticks are not seconds or a Selenium run; no timing benchmark is claimed. Setup and commands above; add measured results and real timestamps after recording. Attribute Samal et al., *Zero-Friction Sprints*, chapter 1, DOI 10.1007/979-8-8688-3512-4_1, and the linked technical references. Voice and typing are automated. Every run and number shown is real. Use this disclosure only once the actual production meets it.


---

# Handling Android and iOS Differences in One Framework

## Goal and success
Route shared navigation intent through two platform adapters and reject unsupported input. Success is explaining the mechanism and accounting for every actual model output line, without claiming native execution.

## Source-grounded theory
Share user intent and business assertions while encapsulating platform-specific interactions. Small differences can live behind screen-object methods; materially different flows may deserve separate tagged tests.

Chapter-derived basis: pages 9–12 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [UiAutomator2 locator strategies](https://appium.github.io/appium-uiautomator2-driver/latest/reference/locator-strategies/)
- [Appium XCUITest driver overview](https://appium.github.io/appium-xcuitest-driver/latest/overview/)
- [Selenium page object models](https://www.selenium.dev/documentation/test_practices/encouraged/page_object_models/)

Specific accuracy requirement: Do not assume every iOS screen supports swipe back or that Android back always returns to the same screen. Fail explicitly for unsupported platforms.

## Worked example and live demonstration
**Prediction:** Can both platforms preserve the same outcome with different actions? Hold a real pause before running the command.

Define these terms in plain language before their first appearance: adapter, shared intent, unsupported platform. Use the source-grounded explanation above to expand definitions and demonstrate the mechanism in the editor.

Prerequisites: Python 3.13.5 (authoring baseline), a real terminal, and optionally VS Code. No external packages, device, cloud account or paid service required for this model. Install the matching Python release from https://www.python.org/downloads/ if unavailable; platform-specific installation varies. Open this lesson directory in your editor; its files are `demo.py`, `board.svg`, `board.dot`, `reference_run.json` and `alignment_seed.json`. Check `python3 --version` (Windows may use `py -3`); then run:

```sh
python3 demo.py
```

Inspect the actual output before recording interpretation. The reference run was executed using Python 3.13.5; its stdout and exit status are included in `reference_run.json`. Explain every line from the source computation and distinguish fixture inputs from observed computation. Do not paste reference logs into the terminal. Unexpected output, syntax errors, missing Python or nonzero exits other than the intentional failing gate require investigation.

**Limits:** Adapter model with supplied outcome; real navigation depends on application state.

## Board and editor sequence
1. Opening goal on warm white board.
2. Introduce the first concept and its relevant board node; immediately open the corresponding input or rule in the real editor.
3. Ask the prediction; hold a pause; show exact command and record actual execution.
4. Interpret each output only once visible. Return to the board and add the observed model proof line in a new state.
5. Reveal the remaining map connections as their terms are defined; correct the misconception below.
6. Recap the goal and prediction with actual output, then give the exercise and ordered checklist.

![Concept map](lessons/14/board.svg)

Nodes: Shared journey, Navigation interface, Android implementation, iOS implementation, Shared outcome assertion. Use the original fixed Graphviz paths in the SVG; reveal nodes only when explained. Static map is conceptual, not evidence. No hand, pointer, fake terminal or motion while reading.

## Misconception and check
Do not assume every iOS screen supports swipe back or that Android back always returns to the same screen. Fail explicitly for unsupported platforms. Ask: When should you split a test by platform?

## Practice and ordered checklist
Change one input in `demo.py`, predict the effect, rerun and explain the result. Restore the original input and verify reference behavior. Checklist: check Python version; open clean directory; read inputs and rule; predict; execute; record output and exit code; interpret; compare to goal; explain limits.

## Production handoff
Use `alignment_seed.json` as a beat-level starting manifest, not a finalized sentence manifest. Expand every beat into short sentences; define every new label and code element before appearance. Replace generic interpretation with verified output-specific sentences. Split to one row per sentence with exact highlight ID, spoken trigger and word timestamps. Run all gates in ../../QC_GATE.md. Do not impose a target duration.

Title: Handling Android and iOS Differences in One Framework

Thumbnail variants: a single central concept-map relationship with a short question; or the central model contrast with a short outcome phrase. No claimed native results, handle or personal details. Render at 1280x720 and check at 168 pixels.

Description draft: Route shared navigation intent through two platform adapters and reject unsupported input. This demonstration uses a local Python teaching model. Adapter model with supplied outcome; real navigation depends on application state. Setup and commands above; add measured results and real timestamps after recording. Attribute Samal et al., *Zero-Friction Sprints*, chapter 1, DOI 10.1007/979-8-8688-3512-4_1, and the linked technical references. Voice and typing are automated. Every run and number shown is real. Use this disclosure only once the actual production meets it.


---

# Why Automated Tests Become Flaky and How to Fix Them

## Goal and success
Enumerate two shared-state orderings and compare isolated accounts. Success is explaining the mechanism and accounting for every actual model output line, without claiming native execution.

## Source-grounded theory
Flakiness is inconsistent test behavior under nominally equivalent conditions. Investigate synchronization, shared data, remote dependencies, unstable locators, device health and genuine app races. Preserve the initial failure.

Chapter-derived basis: pages 10–11, 15–17 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [Martin Fowler: Eradicating non-determinism in tests](https://martinfowler.com/articles/nonDeterminism.html)
- [Selenium waits](https://www.selenium.dev/documentation/webdriver/waits/)
- [Android testing strategies](https://developer.android.com/training/testing/fundamentals/strategies)

Specific accuracy requirement: Do not declare a test flaky merely because rerun passes; real app races can be intermittent. Quarantine must have owner, issue and exit criteria; never silently turn failure green.

## Worked example and live demonstration
**Prediction:** Can operation order change the result without changing the code? Hold a real pause before running the command.

Define these terms in plain language before their first appearance: shared state, interleaving, isolation. Use the source-grounded explanation above to expand definitions and demonstrate the mechanism in the editor.

Prerequisites: Python 3.13.5 (authoring baseline), a real terminal, and optionally VS Code. No external packages, device, cloud account or paid service required for this model. Install the matching Python release from https://www.python.org/downloads/ if unavailable; platform-specific installation varies. Open this lesson directory in your editor; its files are `demo.py`, `board.svg`, `board.dot`, `reference_run.json` and `alignment_seed.json`. Check `python3 --version` (Windows may use `py -3`); then run:

```sh
python3 demo.py
```

Inspect the actual output before recording interpretation. The reference run was executed using Python 3.13.5; its stdout and exit status are included in `reference_run.json`. Explain every line from the source computation and distinguish fixture inputs from observed computation. Do not paste reference logs into the terminal. Unexpected output, syntax errors, missing Python or nonzero exits other than the intentional failing gate require investigation.

**Limits:** Deterministic enumeration of orderings, not observed nondeterminism or a real device race.

## Board and editor sequence
1. Opening goal on warm white board.
2. Introduce the first concept and its relevant board node; immediately open the corresponding input or rule in the real editor.
3. Ask the prediction; hold a pause; show exact command and record actual execution.
4. Interpret each output only once visible. Return to the board and add the observed model proof line in a new state.
5. Reveal the remaining map connections as their terms are defined; correct the misconception below.
6. Recap the goal and prediction with actual output, then give the exercise and ordered checklist.

![Concept map](lessons/15/board.svg)

Nodes: Intermittent failure, Collect evidence, Classify cause, Fix root cause, Verify repeatability, Quarantine with owner if needed. Use the original fixed Graphviz paths in the SVG; reveal nodes only when explained. Static map is conceptual, not evidence. No hand, pointer, fake terminal or motion while reading.

## Misconception and check
Do not declare a test flaky merely because rerun passes; real app races can be intermittent. Quarantine must have owner, issue and exit criteria; never silently turn failure green. Ask: What is the first step after an intermittent failure?

## Practice and ordered checklist
Change one input in `demo.py`, predict the effect, rerun and explain the result. Restore the original input and verify reference behavior. Checklist: check Python version; open clean directory; read inputs and rule; predict; execute; record output and exit code; interpret; compare to goal; explain limits.

## Production handoff
Use `alignment_seed.json` as a beat-level starting manifest, not a finalized sentence manifest. Expand every beat into short sentences; define every new label and code element before appearance. Replace generic interpretation with verified output-specific sentences. Split to one row per sentence with exact highlight ID, spoken trigger and word timestamps. Run all gates in ../../QC_GATE.md. Do not impose a target duration.

Title: Why Automated Tests Become Flaky and How to Fix Them

Thumbnail variants: a single central concept-map relationship with a short question; or the central model contrast with a short outcome phrase. No claimed native results, handle or personal details. Render at 1280x720 and check at 168 pixels.

Description draft: Enumerate two shared-state orderings and compare isolated accounts. This demonstration uses a local Python teaching model. Deterministic enumeration of orderings, not observed nondeterminism or a real device race. Setup and commands above; add measured results and real timestamps after recording. Attribute Samal et al., *Zero-Friction Sprints*, chapter 1, DOI 10.1007/979-8-8688-3512-4_1, and the linked technical references. Voice and typing are automated. Every run and number shown is real. Use this disclosure only once the actual production meets it.


---

# Parallel Mobile Test Execution Explained

## Goal and success
Compare work counts and longest-worker load for ten equal tasks assigned to five workers. Success is explaining the mechanism and accounting for every actual model output line, without claiming native execution.

## Source-grounded theory
Parallel execution partitions work across isolated sessions and device instances. Wall-clock time is determined by the slowest worker plus startup, queue and coordination overhead. Backend and runner capacity constrain scale.

Chapter-derived basis: pages 12–13 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [UiAutomator2 parallel sessions](https://appium.github.io/appium-uiautomator2-driver/latest/guides/parallel-tests/)
- [XCUITest parallel testing (v9)](https://appium.github.io/appium-xcuitest-driver/v9/guides/parallel-tests/)
- [GitHub Actions matrix jobs](https://docs.github.com/en/actions/how-tos/write-workflows/choose-what-workflows-do/run-job-variations)

Specific accuracy requirement: Do not promise linear speedup. Tests must not compete for mutable shared state; local drivers can need distinct ports and iOS build directories.

## Worked example and live demonstration
**Prediction:** What is the ideal critical-path work if tasks are evenly distributed? Hold a real pause before running the command.

Define these terms in plain language before their first appearance: worker, shard, critical path. Use the source-grounded explanation above to expand definitions and demonstrate the mechanism in the editor.

Prerequisites: Python 3.13.5 (authoring baseline), a real terminal, and optionally VS Code. No external packages, device, cloud account or paid service required for this model. Install the matching Python release from https://www.python.org/downloads/ if unavailable; platform-specific installation varies. Open this lesson directory in your editor; its files are `demo.py`, `board.svg`, `board.dot`, `reference_run.json` and `alignment_seed.json`. Check `python3 --version` (Windows may use `py -3`); then run:

```sh
python3 demo.py
```

Inspect the actual output before recording interpretation. The reference run was executed using Python 3.13.5; its stdout and exit status are included in `reference_run.json`. Explain every line from the source computation and distinguish fixture inputs from observed computation. Do not paste reference logs into the terminal. Unexpected output, syntax errors, missing Python or nonzero exits other than the intentional failing gate require investigation.

**Limits:** Work units are synthetic, not elapsed minutes or measured speedup; no threads or devices are launched.

## Board and editor sequence
1. Opening goal on warm white board.
2. Introduce the first concept and its relevant board node; immediately open the corresponding input or rule in the real editor.
3. Ask the prediction; hold a pause; show exact command and record actual execution.
4. Interpret each output only once visible. Return to the board and add the observed model proof line in a new state.
5. Reveal the remaining map connections as their terms are defined; correct the misconception below.
6. Recap the goal and prediction with actual output, then give the exercise and ordered checklist.

![Concept map](lessons/16/board.svg)

Nodes: Test queue, Worker A and device A, Worker B and device B, Worker C and device C, Aggregate results. Use the original fixed Graphviz paths in the SVG; reveal nodes only when explained. Static map is conceptual, not evidence. No hand, pointer, fake terminal or motion while reading.

## Misconception and check
Do not promise linear speedup. Tests must not compete for mutable shared state; local drivers can need distinct ports and iOS build directories. Ask: Why can two workers not safely drive the same device simultaneously?

## Practice and ordered checklist
Change one input in `demo.py`, predict the effect, rerun and explain the result. Restore the original input and verify reference behavior. Checklist: check Python version; open clean directory; read inputs and rule; predict; execute; record output and exit code; interpret; compare to goal; explain limits.

## Production handoff
Use `alignment_seed.json` as a beat-level starting manifest, not a finalized sentence manifest. Expand every beat into short sentences; define every new label and code element before appearance. Replace generic interpretation with verified output-specific sentences. Split to one row per sentence with exact highlight ID, spoken trigger and word timestamps. Run all gates in ../../QC_GATE.md. Do not impose a target duration.

Title: Parallel Mobile Test Execution Explained

Thumbnail variants: a single central concept-map relationship with a short question; or the central model contrast with a short outcome phrase. No claimed native results, handle or personal details. Render at 1280x720 and check at 168 pixels.

Description draft: Compare work counts and longest-worker load for ten equal tasks assigned to five workers. This demonstration uses a local Python teaching model. Work units are synthetic, not elapsed minutes or measured speedup; no threads or devices are launched. Setup and commands above; add measured results and real timestamps after recording. Attribute Samal et al., *Zero-Friction Sprints*, chapter 1, DOI 10.1007/979-8-8688-3512-4_1, and the linked technical references. Voice and typing are automated. Every run and number shown is real. Use this disclosure only once the actual production meets it.


---

# Building a Mobile Testing CI/CD Pipeline

## Goal and success
Execute a local required-check gate with both passing and failing fixture inputs. Success is explaining the mechanism and accounting for every actual model output line, without claiming native execution.

## Source-grounded theory
Continuous integration builds changes, runs selected checks and exposes results. Configure designated critical checks as merge gates; continuous delivery prepares verified artifacts for deployment, with release controls appropriate to the product.

Chapter-derived basis: pages 13–14 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [GitHub Actions workflow syntax](https://docs.github.com/en/actions/reference/workflows-and-actions/workflow-syntax)
- [GitHub protected branches](https://docs.github.com/en/repositories/configuring-branches-and-merges-in-your-repository/managing-protected-branches)
- [GitHub Actions matrix jobs](https://docs.github.com/en/actions/how-tos/write-workflows/choose-what-workflows-do/run-job-variations)
- [Apple Xcode testing](https://developer.apple.com/documentation/xcode/testing)

Specific accuracy requirement: A green gate is evidence for selected checks, not proof of defect-free software. Avoid fake shell commands or treating an IPA as a universal simulator artifact.

## Worked example and live demonstration
**Prediction:** Should one failed required check cause a nonzero exit status? Hold a real pause before running the command.

Define these terms in plain language before their first appearance: required check, exit status, merge gate. Use the source-grounded explanation above to expand definitions and demonstrate the mechanism in the editor.

Prerequisites: Python 3.13.5 (authoring baseline), a real terminal, and optionally VS Code. No external packages, device, cloud account or paid service required for this model. Install the matching Python release from https://www.python.org/downloads/ if unavailable; platform-specific installation varies. Open this lesson directory in your editor; its files are `demo.py`, `board.svg`, `board.dot`, `reference_run.json` and `alignment_seed.json`. Check `python3 --version` (Windows may use `py -3`); then run:

```sh
python3 demo.py pass
python3 demo.py fail
```

Inspect the actual output before recording interpretation. The reference run was executed using Python 3.13.5; its stdout and exit status are included in `reference_run.json`. Explain every line from the source computation and distinguish fixture inputs from observed computation. Do not paste reference logs into the terminal. Unexpected output, syntax errors, missing Python or nonzero exits other than the intentional failing gate require investigation.

**Limits:** Actual local exit status from fixture booleans; not GitHub branch protection, a mobile build or actual UI test.

## Board and editor sequence
1. Opening goal on warm white board.
2. Introduce the first concept and its relevant board node; immediately open the corresponding input or rule in the real editor.
3. Ask the prediction; hold a pause; show exact command and record actual execution.
4. Interpret each output only once visible. Return to the board and add the observed model proof line in a new state.
5. Reveal the remaining map connections as their terms are defined; correct the misconception below.
6. Recap the goal and prediction with actual output, then give the exercise and ordered checklist.

![Concept map](lessons/17/board.svg)

Nodes: Pull request, Unit and API checks, Build platform apps, Android smoke, iOS smoke, Reports, Required gate. Use the original fixed Graphviz paths in the SVG; reveal nodes only when explained. Static map is conceptual, not evidence. No hand, pointer, fake terminal or motion while reading.

## Misconception and check
A green gate is evidence for selected checks, not proof of defect-free software. Avoid fake shell commands or treating an IPA as a universal simulator artifact. Ask: What should a failed required smoke check do?

## Practice and ordered checklist
Change one input in `demo.py`, predict the effect, rerun and explain the result. Restore the original input and verify reference behavior. Checklist: check Python version; open clean directory; read inputs and rule; predict; execute; record output and exit code; interpret; compare to goal; explain limits.

## Production handoff
Use `alignment_seed.json` as a beat-level starting manifest, not a finalized sentence manifest. Expand every beat into short sentences; define every new label and code element before appearance. Replace generic interpretation with verified output-specific sentences. Split to one row per sentence with exact highlight ID, spoken trigger and word timestamps. Run all gates in ../../QC_GATE.md. Do not impose a target duration.

Title: Building a Mobile Testing CI/CD Pipeline

Thumbnail variants: a single central concept-map relationship with a short question; or the central model contrast with a short outcome phrase. No claimed native results, handle or personal details. Render at 1280x720 and check at 168 pixels.

Description draft: Execute a local required-check gate with both passing and failing fixture inputs. This demonstration uses a local Python teaching model. Actual local exit status from fixture booleans; not GitHub branch protection, a mobile build or actual UI test. Setup and commands above; add measured results and real timestamps after recording. Attribute Samal et al., *Zero-Friction Sprints*, chapter 1, DOI 10.1007/979-8-8688-3512-4_1, and the linked technical references. Voice and typing are automated. Every run and number shown is real. Use this disclosure only once the actual production meets it.


---

# How to Make Your Automated Test Suite Faster

## Goal and success
Count repeated setup operations before and after using isolated prebuilt fixtures. Success is explaining the mechanism and accounting for every actual model output line, without claiming native execution.

## Source-grounded theory
Measure first: separate queue, setup, test execution and reporting time. Remove unnecessary UI work, use lower-level tests where adequate, replace sleeps, reuse safe fixtures and shard by duration.

Chapter-derived basis: pages 12–13, 16 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [Selenium waits](https://www.selenium.dev/documentation/webdriver/waits/)
- [Android testing strategies](https://developer.android.com/training/testing/fundamentals/strategies)
- [Android Gradle managed devices](https://developer.android.com/studio/test/managed-devices)

Specific accuracy requirement: Do not skip login when login is the behavior under test. Never sacrifice isolation or remove critical assertions simply to improve runtime.

## Worked example and live demonstration
**Prediction:** Can setup work decrease while assertion count stays constant? Hold a real pause before running the command.

Define these terms in plain language before their first appearance: fixture, setup operation, assertion. Use the source-grounded explanation above to expand definitions and demonstrate the mechanism in the editor.

Prerequisites: Python 3.13.5 (authoring baseline), a real terminal, and optionally VS Code. No external packages, device, cloud account or paid service required for this model. Install the matching Python release from https://www.python.org/downloads/ if unavailable; platform-specific installation varies. Open this lesson directory in your editor; its files are `demo.py`, `board.svg`, `board.dot`, `reference_run.json` and `alignment_seed.json`. Check `python3 --version` (Windows may use `py -3`); then run:

```sh
python3 demo.py
```

Inspect the actual output before recording interpretation. The reference run was executed using Python 3.13.5; its stdout and exit status are included in `reference_run.json`. Explain every line from the source computation and distinguish fixture inputs from observed computation. Do not paste reference logs into the terminal. Unexpected output, syntax errors, missing Python or nonzero exits other than the intentional failing gate require investigation.

**Limits:** Abstract operation counts, not real suite execution time or proof of equivalent mobile coverage.

## Board and editor sequence
1. Opening goal on warm white board.
2. Introduce the first concept and its relevant board node; immediately open the corresponding input or rule in the real editor.
3. Ask the prediction; hold a pause; show exact command and record actual execution.
4. Interpret each output only once visible. Return to the board and add the observed model proof line in a new state.
5. Reveal the remaining map connections as their terms are defined; correct the misconception below.
6. Recap the goal and prediction with actual output, then give the exercise and ordered checklist.

![Concept map](lessons/18/board.svg)

Nodes: Measure baseline, Find bottleneck, Remove waste, Right-size test levels, Shard if needed, Measure again. Use the original fixed Graphviz paths in the SVG; reveal nodes only when explained. Static map is conceptual, not evidence. No hand, pointer, fake terminal or motion while reading.

## Misconception and check
Do not skip login when login is the behavior under test. Never sacrifice isolation or remove critical assertions simply to improve runtime. Ask: What should you measure alongside runtime?

## Practice and ordered checklist
Change one input in `demo.py`, predict the effect, rerun and explain the result. Restore the original input and verify reference behavior. Checklist: check Python version; open clean directory; read inputs and rule; predict; execute; record output and exit code; interpret; compare to goal; explain limits.

## Production handoff
Use `alignment_seed.json` as a beat-level starting manifest, not a finalized sentence manifest. Expand every beat into short sentences; define every new label and code element before appearance. Replace generic interpretation with verified output-specific sentences. Split to one row per sentence with exact highlight ID, spoken trigger and word timestamps. Run all gates in ../../QC_GATE.md. Do not impose a target duration.

Title: How to Make Your Automated Test Suite Faster

Thumbnail variants: a single central concept-map relationship with a short question; or the central model contrast with a short outcome phrase. No claimed native results, handle or personal details. Render at 1280x720 and check at 168 pixels.

Description draft: Count repeated setup operations before and after using isolated prebuilt fixtures. This demonstration uses a local Python teaching model. Abstract operation counts, not real suite execution time or proof of equivalent mobile coverage. Setup and commands above; add measured results and real timestamps after recording. Attribute Samal et al., *Zero-Friction Sprints*, chapter 1, DOI 10.1007/979-8-8688-3512-4_1, and the linked technical references. Voice and typing are automated. Every run and number shown is real. Use this disclosure only once the actual production meets it.


---

# Self-Healing Test Automation: Benefits and Risks

## Goal and success
Evaluate candidate locators using role, identity and postcondition checks. Success is explaining the mechanism and accounting for every actual model output line, without claiming native execution.

## Source-grounded theory
Locator healing proposes alternatives when an original selector fails. A candidate can be useful for triage, but similarity is not proof of semantic identity. Require evidence and reviewed changes, especially for critical flows.

Chapter-derived basis: pages 16 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [Healenium: how healing works (web-oriented example)](https://www.healenium.io/docs/how_healenium_works)
- [Martin Fowler: Eradicating non-determinism in tests](https://martinfowler.com/articles/nonDeterminism.html)

Specific accuracy requirement: This is a proposed mobile safeguard, not a claim that a particular web healing product supports native mobile apps. Do not weaken assertions, auto-approve critical actions or hide original failures.

## Worked example and live demonstration
**Prediction:** Should a similar-looking Delete control be accepted when Save disappears? Hold a real pause before running the command.

Define these terms in plain language before their first appearance: candidate, semantic identity, postcondition. Use the source-grounded explanation above to expand definitions and demonstrate the mechanism in the editor.

Prerequisites: Python 3.13.5 (authoring baseline), a real terminal, and optionally VS Code. No external packages, device, cloud account or paid service required for this model. Install the matching Python release from https://www.python.org/downloads/ if unavailable; platform-specific installation varies. Open this lesson directory in your editor; its files are `demo.py`, `board.svg`, `board.dot`, `reference_run.json` and `alignment_seed.json`. Check `python3 --version` (Windows may use `py -3`); then run:

```sh
python3 demo.py
```

Inspect the actual output before recording interpretation. The reference run was executed using Python 3.13.5; its stdout and exit status are included in `reference_run.json`. Explain every line from the source computation and distinguish fixture inputs from observed computation. Do not paste reference logs into the terminal. Unexpected output, syntax errors, missing Python or nonzero exits other than the intentional failing gate require investigation.

**Limits:** Policy model only; no AI healing engine or UI interactions, and no candidate is auto-approved.

## Board and editor sequence
1. Opening goal on warm white board.
2. Introduce the first concept and its relevant board node; immediately open the corresponding input or rule in the real editor.
3. Ask the prediction; hold a pause; show exact command and record actual execution.
4. Interpret each output only once visible. Return to the board and add the observed model proof line in a new state.
5. Reveal the remaining map connections as their terms are defined; correct the misconception below.
6. Recap the goal and prediction with actual output, then give the exercise and ordered checklist.

![Concept map](lessons/19/board.svg)

Nodes: Original locator fails, Propose candidate, Check semantic identity, Review evidence, Approve code change, Reject and fail. Use the original fixed Graphviz paths in the SVG; reveal nodes only when explained. Static map is conceptual, not evidence. No hand, pointer, fake terminal or motion while reading.

## Misconception and check
This is a proposed mobile safeguard, not a claim that a particular web healing product supports native mobile apps. Do not weaken assertions, auto-approve critical actions or hide original failures. Ask: Can a passing healed test alone prove it clicked the intended element?

## Practice and ordered checklist
Change one input in `demo.py`, predict the effect, rerun and explain the result. Restore the original input and verify reference behavior. Checklist: check Python version; open clean directory; read inputs and rule; predict; execute; record output and exit code; interpret; compare to goal; explain limits.

## Production handoff
Use `alignment_seed.json` as a beat-level starting manifest, not a finalized sentence manifest. Expand every beat into short sentences; define every new label and code element before appearance. Replace generic interpretation with verified output-specific sentences. Split to one row per sentence with exact highlight ID, spoken trigger and word timestamps. Run all gates in ../../QC_GATE.md. Do not impose a target duration.

Title: Self-Healing Test Automation: Benefits and Risks

Thumbnail variants: a single central concept-map relationship with a short question; or the central model contrast with a short outcome phrase. No claimed native results, handle or personal details. Render at 1280x720 and check at 168 pixels.

Description draft: Evaluate candidate locators using role, identity and postcondition checks. This demonstration uses a local Python teaching model. Policy model only; no AI healing engine or UI interactions, and no candidate is auto-approved. Setup and commands above; add measured results and real timestamps after recording. Attribute Samal et al., *Zero-Friction Sprints*, chapter 1, DOI 10.1007/979-8-8688-3512-4_1, and the linked technical references. Voice and typing are automated. Every run and number shown is real. Use this disclosure only once the actual production meets it.


---

# Designing a Complete Mobile Testing Strategy

## Goal and success
Audit a small example strategy against required journeys and testing activities. Success is explaining the mechanism and accounting for every actual model output line, without claiming native execution.

## Source-grounded theory
Combine usage-based device selection, risk-prioritized journeys, tiered automation, reliable architecture, real-device regression and human exploration into a feedback loop. Establish baseline metrics before claiming improvement.

Chapter-derived basis: pages 14–17 and whole chapter of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [Android testing strategies](https://developer.android.com/training/testing/fundamentals/strategies)
- [AWS Device Farm runs](https://docs.aws.amazon.com/devicefarm/latest/developerguide/test-runs.html)
- [GitHub protected branches](https://docs.github.com/en/repositories/configuring-branches-and-merges-in-your-repository/managing-protected-branches)
- [Martin Fowler: Eradicating non-determinism in tests](https://martinfowler.com/articles/nonDeterminism.html)

Specific accuracy requirement: The chapter explicitly labels its case as composite, not audited results. Never advertise its 95% modeled detection or zero incidents as achieved real-world evidence. Trunk-based development is context, not a fully covered topic in this chapter.

## Worked example and live demonstration
**Prediction:** Does a plan covering login alone cover all required journeys? Hold a real pause before running the command.

Define these terms in plain language before their first appearance: coverage obligation, baseline, feedback. Use the source-grounded explanation above to expand definitions and demonstrate the mechanism in the editor.

Prerequisites: Python 3.13.5 (authoring baseline), a real terminal, and optionally VS Code. No external packages, device, cloud account or paid service required for this model. Install the matching Python release from https://www.python.org/downloads/ if unavailable; platform-specific installation varies. Open this lesson directory in your editor; its files are `demo.py`, `board.svg`, `board.dot`, `reference_run.json` and `alignment_seed.json`. Check `python3 --version` (Windows may use `py -3`); then run:

```sh
python3 demo.py
```

Inspect the actual output before recording interpretation. The reference run was executed using Python 3.13.5; its stdout and exit status are included in `reference_run.json`. Explain every line from the source computation and distinguish fixture inputs from observed computation. Do not paste reference logs into the terminal. Unexpected output, syntax errors, missing Python or nonzero exits other than the intentional failing gate require investigation.

**Limits:** Plan completeness against supplied obligations only, not achieved test coverage, defect detection or production results.

## Board and editor sequence
1. Opening goal on warm white board.
2. Introduce the first concept and its relevant board node; immediately open the corresponding input or rule in the real editor.
3. Ask the prediction; hold a pause; show exact command and record actual execution.
4. Interpret each output only once visible. Return to the board and add the observed model proof line in a new state.
5. Reveal the remaining map connections as their terms are defined; correct the misconception below.
6. Recap the goal and prediction with actual output, then give the exercise and ordered checklist.

![Concept map](lessons/20/board.svg)

Nodes: Risk and analytics, Core matrix and journeys, Commit checks, Nightly real-device suite, Exploration and beta, Measure and improve. Use the original fixed Graphviz paths in the SVG; reveal nodes only when explained. Static map is conceptual, not evidence. No hand, pointer, fake terminal or motion while reading.

## Misconception and check
The chapter explicitly labels its case as composite, not audited results. Never advertise its 95% modeled detection or zero incidents as achieved real-world evidence. Trunk-based development is context, not a fully covered topic in this chapter. Ask: What makes the strategy credible?

## Practice and ordered checklist
Change one input in `demo.py`, predict the effect, rerun and explain the result. Restore the original input and verify reference behavior. Checklist: check Python version; open clean directory; read inputs and rule; predict; execute; record output and exit code; interpret; compare to goal; explain limits.

## Production handoff
Use `alignment_seed.json` as a beat-level starting manifest, not a finalized sentence manifest. Expand every beat into short sentences; define every new label and code element before appearance. Replace generic interpretation with verified output-specific sentences. Split to one row per sentence with exact highlight ID, spoken trigger and word timestamps. Run all gates in ../../QC_GATE.md. Do not impose a target duration.

Title: Designing a Complete Mobile Testing Strategy

Thumbnail variants: a single central concept-map relationship with a short question; or the central model contrast with a short outcome phrase. No claimed native results, handle or personal details. Render at 1280x720 and check at 168 pixels.

Description draft: Audit a small example strategy against required journeys and testing activities. This demonstration uses a local Python teaching model. Plan completeness against supplied obligations only, not achieved test coverage, defect detection or production results. Setup and commands above; add measured results and real timestamps after recording. Attribute Samal et al., *Zero-Friction Sprints*, chapter 1, DOI 10.1007/979-8-8688-3512-4_1, and the linked technical references. Voice and typing are automated. Every run and number shown is real. Use this disclosure only once the actual production meets it.
