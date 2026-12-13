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

![Concept map](board.svg)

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
