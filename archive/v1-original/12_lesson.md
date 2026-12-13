# Episode 12 — How to Choose Stable Mobile Element Locators

**Target:** 4 minutes. **Audience:** junior/intermediate software engineers. **Prerequisites:** none beyond basic familiarity with mobile apps. **Chapter anchor:** PDF pp. 9–10, 15–16.

**Learning objective:** By the end, the viewer can explain and apply the decision illustrated in the worked example and answer the knowledge check.

## Teaching content and timed storyboard

| Time | Scene | Narration seed (expand with the worked example) | Visual / editing direction |
|---|---|---|---|
| 0:00–0:24 | Hook | A translation changes “Sign in” to another language. Why does your automation break? | Show fictional problem first; then title, no long logo intro. |
| 0:24–1:12 | Explain | Locators identify UI elements. Prefer stable, unique identifiers appropriate to the platform; visible text, positional selectors and hierarchy-heavy XPath can be fragile. Coordinate-based taps are a last resort. | Reveal key terms one at a time. Define each in plain English. |
| 1:12–2:12 | Diagram walkthrough | Follow the flow and explain what each relationship means. | Use 12_diagram.svg. Reveal nodes and arrows in the order specified below. |
| 2:12–3:19 | Worked example | Compare a fictional Android resource ID com.streambox:id/login with an iOS accessibility identifier loginButton. Change visible text, insert another button, and demonstrate why a stable ID is still useful. Show duplicate identifier as a failure requiring correction. | Recreate this as a labeled simulated demo; zoom/highlight the changing state. Explain expected vs actual behavior where relevant. |
| 3:19–3:46 | Guardrail and check | Android accessibility labels are user-facing in many contexts; preserve meaningful accessibility semantics. Stable IDs are not guaranteed unique or present without developer collaboration. Ask: Why is an element index a fragile locator? | Show risk callout, then question. Hold for 3 seconds before revealing answer. |
| 3:46–4:00 | Answer and takeaway | Adding or reordering elements can make the index target the wrong element. | Show answer and one action the viewer can take; end on a small playlist card. |

## Canonical diagram
![Episode 12 diagram](12_diagram.svg)

Exact nodes: Element intent / Android resource ID / iOS accessibility identifier / Find unique element / Assert expected behavior.

Exact relationships: Element intent → Android resource ID; Element intent → iOS accessibility identifier; Android resource ID → Find unique element; iOS accessibility identifier → Find unique element; Find unique element → Assert expected behavior.

Animation: reveal each source node before its destination; draw the arrow as the narrator explains the relationship. For fan-outs, reveal branches separately; for feedback loops, reveal the returning arrow last. Keep the diagram static while the viewer reads. The arrow denotes a conceptual relationship unless the scene explicitly defines a time or data dependency. Zoom or pan when needed rather than shrinking labels.

## Knowledge check
Question: Why is an element index a fragile locator?

Answer: Adding or reordering elements can make the index target the wrong element.

## Technical research and boundaries
Chapter-derived basis: pages 9–10, 15–16 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [UiAutomator2 locator strategies](https://appium.github.io/appium-uiautomator2-driver/latest/reference/locator-strategies/)
- [XCUITest locator strategies (v10)](https://appium.github.io/appium-xcuitest-driver/v10/reference/locator-strategies/)

Specific accuracy requirement: Android accessibility labels are user-facing in many contexts; preserve meaningful accessibility semantics. Stable IDs are not guaranteed unique or present without developer collaboration.

## YouTube packaging
Title: How to Choose Stable Mobile Element Locators

Thumbnail: use the central contrast from the hook; show a single large diagram fragment or phone and 2–5 words, not the full episode title. No misleading metrics.

Description: Learn how to Choose Stable Mobile Element Locators. This standalone lesson explains the concept, walks through a visual model, and applies it to a practical mobile quality engineering scenario. Source: Samal et al., *Zero-Friction Sprints*, chapter 1 (PDF pp. 9–10, 15–16); further reading above. All examples are illustrative unless stated otherwise.

Tags: mobile testing, quality engineering, agile testing, test automation, software testing

## Episode-specific generation prompt
Use the master instructions and this episode only. Build a 4-minute independent lesson using the six timed scenes. Expand the narration seeds into spoken natural sentences, explain each canonical diagram relationship accurately, and use the specified demonstration and question. Do not replace the guardrail with promotional claims. Output a timestamped shot list, narration, overlay text, asset list, actual captions if audio is rendered, and final QA checklist. Use the provided SVG as the visual source of truth. If a scene requires a real tool or environment that is unavailable, label the scene as an illustrative simulation.
