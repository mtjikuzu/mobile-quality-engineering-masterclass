# Episode 14 — Handling Android and iOS Differences in One Framework

**Target:** 5 minutes. **Audience:** junior/intermediate software engineers. **Prerequisites:** none beyond basic familiarity with mobile apps. **Chapter anchor:** PDF pp. 9–12.

**Learning objective:** By the end, the viewer can explain and apply the decision illustrated in the worked example and answer the knowledge check.

## Teaching content and timed storyboard

| Time | Scene | Narration seed (expand with the worked example) | Visual / editing direction |
|---|---|---|---|
| 0:00–0:30 | Hook | The same test expects to go back, but Android and iOS offer different navigation controls. | Show fictional problem first; then title, no long logo intro. |
| 0:30–1:30 | Explain | Share user intent and business assertions while encapsulating platform-specific interactions. Small differences can live behind screen-object methods; materially different flows may deserve separate tagged tests. | Reveal key terms one at a time. Define each in plain English. |
| 1:30–2:45 | Diagram walkthrough | Follow the flow and explain what each relationship means. | Use 14_diagram.svg. Reveal nodes and arrows in the order specified below. |
| 2:45–4:09 | Worked example | Use a fictional settings screen: returnToHome() delegates to Android back navigation or an iOS UI back control. Then show distinct payment flows as separate platform-tagged tests with shared outcome checks. | Recreate this as a labeled simulated demo; zoom/highlight the changing state. Explain expected vs actual behavior where relevant. |
| 4:09–4:42 | Guardrail and check | Do not assume every iOS screen supports swipe back or that Android back always returns to the same screen. Fail explicitly for unsupported platforms. Ask: When should you split a test by platform? | Show risk callout, then question. Hold for 3 seconds before revealing answer. |
| 4:42–5:00 | Answer and takeaway | When the behavior or interaction diverges substantially enough that sharing obscures intent. | Show answer and one action the viewer can take; end on a small playlist card. |

## Canonical diagram
![Episode 14 diagram](14_diagram.svg)

Exact nodes: Shared journey / Navigation interface / Android implementation / iOS implementation / Shared outcome assertion.

Exact relationships: Shared journey → Navigation interface; Navigation interface → Android implementation; Navigation interface → iOS implementation; Android implementation → Shared outcome assertion; iOS implementation → Shared outcome assertion.

Animation: reveal each source node before its destination; draw the arrow as the narrator explains the relationship. For fan-outs, reveal branches separately; for feedback loops, reveal the returning arrow last. Keep the diagram static while the viewer reads. The arrow denotes a conceptual relationship unless the scene explicitly defines a time or data dependency. Zoom or pan when needed rather than shrinking labels.

## Knowledge check
Question: When should you split a test by platform?

Answer: When the behavior or interaction diverges substantially enough that sharing obscures intent.

## Technical research and boundaries
Chapter-derived basis: pages 9–12 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [UiAutomator2 locator strategies](https://appium.github.io/appium-uiautomator2-driver/latest/reference/locator-strategies/)
- [Appium XCUITest driver overview](https://appium.github.io/appium-xcuitest-driver/latest/overview/)
- [Selenium page object models](https://www.selenium.dev/documentation/test_practices/encouraged/page_object_models/)

Specific accuracy requirement: Do not assume every iOS screen supports swipe back or that Android back always returns to the same screen. Fail explicitly for unsupported platforms.

## YouTube packaging
Title: Handling Android and iOS Differences in One Framework

Thumbnail: use the central contrast from the hook; show a single large diagram fragment or phone and 2–5 words, not the full episode title. No misleading metrics.

Description: Learn handling Android and iOS Differences in One Framework. This standalone lesson explains the concept, walks through a visual model, and applies it to a practical mobile quality engineering scenario. Source: Samal et al., *Zero-Friction Sprints*, chapter 1 (PDF pp. 9–12); further reading above. All examples are illustrative unless stated otherwise.

Tags: mobile testing, quality engineering, agile testing, test automation, software testing

## Episode-specific generation prompt
Use the master instructions and this episode only. Build a 5-minute independent lesson using the six timed scenes. Expand the narration seeds into spoken natural sentences, explain each canonical diagram relationship accurately, and use the specified demonstration and question. Do not replace the guardrail with promotional claims. Output a timestamped shot list, narration, overlay text, asset list, actual captions if audio is rendered, and final QA checklist. Use the provided SVG as the visual source of truth. If a scene requires a real tool or environment that is unavailable, label the scene as an illustrative simulation.
