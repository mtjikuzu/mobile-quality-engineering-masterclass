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

![Concept map](board.svg)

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
