# Episode 15 — Why Automated Tests Become Flaky and How to Fix Them

**Target:** 5 minutes. **Audience:** junior/intermediate software engineers. **Prerequisites:** none beyond basic familiarity with mobile apps. **Chapter anchor:** PDF pp. 10–11, 15–17.

**Learning objective:** By the end, the viewer can explain and apply the decision illustrated in the worked example and answer the knowledge check.

## Teaching content and timed storyboard

| Time | Scene | Narration seed (expand with the worked example) | Visual / editing direction |
|---|---|---|---|
| 0:00–0:30 | Hook | The same build passes and fails with no intentional changes. Can you trust its green status? | Show fictional problem first; then title, no long logo intro. |
| 0:30–1:30 | Explain | Flakiness is inconsistent test behavior under nominally equivalent conditions. Investigate synchronization, shared data, remote dependencies, unstable locators, device health and genuine app races. Preserve the initial failure. | Reveal key terms one at a time. Define each in plain English. |
| 1:30–2:45 | Diagram walkthrough | Follow the flow and explain what each relationship means. | Use 15_diagram.svg. Reveal nodes and arrows in the order specified below. |
| 2:45–4:09 | Worked example | Show two test workers editing one fictional account, producing intermittent assertion failures. Isolate accounts and compare repeated runs. Record failure screenshot, logs, session and first-attempt outcome. A known transient infrastructure retry is narrowly scoped and logged. | Recreate this as a labeled simulated demo; zoom/highlight the changing state. Explain expected vs actual behavior where relevant. |
| 4:09–4:42 | Guardrail and check | Do not declare a test flaky merely because rerun passes; real app races can be intermittent. Quarantine must have owner, issue and exit criteria; never silently turn failure green. Ask: What is the first step after an intermittent failure? | Show risk callout, then question. Hold for 3 seconds before revealing answer. |
| 4:42–5:00 | Answer and takeaway | Preserve evidence and investigate before treating it as a false alarm. | Show answer and one action the viewer can take; end on a small playlist card. |

## Canonical diagram
![Episode 15 diagram](15_diagram.svg)

Exact nodes: Intermittent failure / Collect evidence / Classify cause / Fix root cause / Verify repeatability / Quarantine with owner if needed.

Exact relationships: Intermittent failure → Collect evidence; Collect evidence → Classify cause; Classify cause → Fix root cause; Fix root cause → Verify repeatability; Classify cause → Quarantine with owner if needed; Quarantine with owner if needed → Fix root cause.

Animation: reveal each source node before its destination; draw the arrow as the narrator explains the relationship. For fan-outs, reveal branches separately; for feedback loops, reveal the returning arrow last. Keep the diagram static while the viewer reads. The arrow denotes a conceptual relationship unless the scene explicitly defines a time or data dependency. Zoom or pan when needed rather than shrinking labels.

## Knowledge check
Question: What is the first step after an intermittent failure?

Answer: Preserve evidence and investigate before treating it as a false alarm.

## Technical research and boundaries
Chapter-derived basis: pages 10–11, 15–17 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [Martin Fowler: Eradicating non-determinism in tests](https://martinfowler.com/articles/nonDeterminism.html)
- [Selenium waits](https://www.selenium.dev/documentation/webdriver/waits/)
- [Android testing strategies](https://developer.android.com/training/testing/fundamentals/strategies)

Specific accuracy requirement: Do not declare a test flaky merely because rerun passes; real app races can be intermittent. Quarantine must have owner, issue and exit criteria; never silently turn failure green.

## YouTube packaging
Title: Why Automated Tests Become Flaky and How to Fix Them

Thumbnail: use the central contrast from the hook; show a single large diagram fragment or phone and 2–5 words, not the full episode title. No misleading metrics.

Description: Learn why Automated Tests Become Flaky and How to Fix Them. This standalone lesson explains the concept, walks through a visual model, and applies it to a practical mobile quality engineering scenario. Source: Samal et al., *Zero-Friction Sprints*, chapter 1 (PDF pp. 10–11, 15–17); further reading above. All examples are illustrative unless stated otherwise.

Tags: mobile testing, quality engineering, agile testing, test automation, software testing

## Episode-specific generation prompt
Use the master instructions and this episode only. Build a 5-minute independent lesson using the six timed scenes. Expand the narration seeds into spoken natural sentences, explain each canonical diagram relationship accurately, and use the specified demonstration and question. Do not replace the guardrail with promotional claims. Output a timestamped shot list, narration, overlay text, asset list, actual captions if audio is rendered, and final QA checklist. Use the provided SVG as the visual source of truth. If a scene requires a real tool or environment that is unavailable, label the scene as an illustrative simulation.
