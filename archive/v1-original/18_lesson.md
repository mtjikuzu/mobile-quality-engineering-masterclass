# Episode 18 — How to Make Your Automated Test Suite Faster

**Target:** 4 minutes. **Audience:** junior/intermediate software engineers. **Prerequisites:** none beyond basic familiarity with mobile apps. **Chapter anchor:** PDF pp. 12–13, 16.

**Learning objective:** By the end, the viewer can explain and apply the decision illustrated in the worked example and answer the knowledge check.

## Teaching content and timed storyboard

| Time | Scene | Narration seed (expand with the worked example) | Visual / editing direction |
|---|---|---|---|
| 0:00–0:24 | Hook | Your nightly suite now takes four hours. Should you simply buy more devices? | Show fictional problem first; then title, no long logo intro. |
| 0:24–1:12 | Explain | Measure first: separate queue, setup, test execution and reporting time. Remove unnecessary UI work, use lower-level tests where adequate, replace sleeps, reuse safe fixtures and shard by duration. | Reveal key terms one at a time. Define each in plain English. |
| 1:12–2:12 | Diagram walkthrough | Follow the flow and explain what each relationship means. | Use 18_diagram.svg. Reveal nodes and arrows in the order specified below. |
| 2:12–3:19 | Worked example | Compare illustrative 40-minute suite: setup 10, fixed waits 10, test work 20. Remove 8 minutes of redundant waits and reduce setup by 4 with isolated fixtures: 28 minutes before parallelism. Check the same risk coverage after optimization. | Recreate this as a labeled simulated demo; zoom/highlight the changing state. Explain expected vs actual behavior where relevant. |
| 3:19–3:46 | Guardrail and check | Do not skip login when login is the behavior under test. Never sacrifice isolation or remove critical assertions simply to improve runtime. Ask: What should you measure alongside runtime? | Show risk callout, then question. Hold for 3 seconds before revealing answer. |
| 3:46–4:00 | Answer and takeaway | Coverage of critical risks, reliability and resource cost. | Show answer and one action the viewer can take; end on a small playlist card. |

## Canonical diagram
![Episode 18 diagram](18_diagram.svg)

Exact nodes: Measure baseline / Find bottleneck / Remove waste / Right-size test levels / Shard if needed / Measure again.

Exact relationships: Measure baseline → Find bottleneck; Find bottleneck → Remove waste; Remove waste → Right-size test levels; Right-size test levels → Shard if needed; Shard if needed → Measure again; Measure again → Measure baseline.

Animation: reveal each source node before its destination; draw the arrow as the narrator explains the relationship. For fan-outs, reveal branches separately; for feedback loops, reveal the returning arrow last. Keep the diagram static while the viewer reads. The arrow denotes a conceptual relationship unless the scene explicitly defines a time or data dependency. Zoom or pan when needed rather than shrinking labels.

## Knowledge check
Question: What should you measure alongside runtime?

Answer: Coverage of critical risks, reliability and resource cost.

## Technical research and boundaries
Chapter-derived basis: pages 12–13, 16 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [Selenium waits](https://www.selenium.dev/documentation/webdriver/waits/)
- [Android testing strategies](https://developer.android.com/training/testing/fundamentals/strategies)
- [Android Gradle managed devices](https://developer.android.com/studio/test/managed-devices)

Specific accuracy requirement: Do not skip login when login is the behavior under test. Never sacrifice isolation or remove critical assertions simply to improve runtime.

## YouTube packaging
Title: How to Make Your Automated Test Suite Faster

Thumbnail: use the central contrast from the hook; show a single large diagram fragment or phone and 2–5 words, not the full episode title. No misleading metrics.

Description: Learn how to Make Your Automated Test Suite Faster. This standalone lesson explains the concept, walks through a visual model, and applies it to a practical mobile quality engineering scenario. Source: Samal et al., *Zero-Friction Sprints*, chapter 1 (PDF pp. 12–13, 16); further reading above. All examples are illustrative unless stated otherwise.

Tags: mobile testing, quality engineering, agile testing, test automation, software testing

## Episode-specific generation prompt
Use the master instructions and this episode only. Build a 4-minute independent lesson using the six timed scenes. Expand the narration seeds into spoken natural sentences, explain each canonical diagram relationship accurately, and use the specified demonstration and question. Do not replace the guardrail with promotional claims. Output a timestamped shot list, narration, overlay text, asset list, actual captions if audio is rendered, and final QA checklist. Use the provided SVG as the visual source of truth. If a scene requires a real tool or environment that is unavailable, label the scene as an illustrative simulation.
