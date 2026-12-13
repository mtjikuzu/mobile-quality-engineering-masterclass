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

![Concept map](board.svg)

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
