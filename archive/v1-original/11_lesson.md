# Episode 11 — Page Object Model for Mobile Test Automation

**Target:** 6 minutes. **Audience:** junior/intermediate software engineers. **Prerequisites:** none beyond basic familiarity with mobile apps. **Chapter anchor:** PDF pp. 8–10, 16.

**Learning objective:** By the end, the viewer can explain and apply the decision illustrated in the worked example and answer the knowledge check.

## Teaching content and timed storyboard

| Time | Scene | Narration seed (expand with the worked example) | Visual / editing direction |
|---|---|---|---|
| 0:00–0:36 | Hook | A login button ID changes and forty tests fail. How can one edit fix the locator everywhere? | Show fictional problem first; then title, no long logo intro. |
| 0:36–1:48 | Explain | Screen objects encapsulate screen interactions and locators behind intent-oriented methods. Tests express user journeys and normally hold business assertions. Shared interface methods can delegate platform differences. | Reveal key terms one at a time. Define each in plain English. |
| 1:48–3:18 | Diagram walkthrough | Follow the flow and explain what each relationship means. | Use 11_diagram.svg. Reveal nodes and arrows in the order specified below. |
| 3:18–4:59 | Worked example | Show pseudocode: loginScreen.login(user,password); assert homeScreen.isVisible(). Inside LoginScreen, select the platform-specific username, password and submit locators. Change the Android button ID in one mapping and rerun the affected checks. | Recreate this as a labeled simulated demo; zoom/highlight the changing state. Explain expected vs actual behavior where relevant. |
| 4:59–5:38 | Guardrail and check | This is schematic code, not a complete runnable project. Avoid a giant screen object or hiding business assertions in generic interaction methods. Ask: What belongs in the test rather than the login screen object? | Show risk callout, then question. Hold for 3 seconds before revealing answer. |
| 5:38–6:00 | Answer and takeaway | The expected business outcome, such as successful navigation to the home screen. | Show answer and one action the viewer can take; end on a small playlist card. |

## Canonical diagram
![Episode 11 diagram](11_diagram.svg)

Exact nodes: Login test / LoginScreen object / Android locators / iOS locators / App UI / Home assertion.

Exact relationships: Login test → LoginScreen object; LoginScreen object → Android locators; LoginScreen object → iOS locators; Android locators → App UI; iOS locators → App UI; App UI → Home assertion.

Animation: reveal each source node before its destination; draw the arrow as the narrator explains the relationship. For fan-outs, reveal branches separately; for feedback loops, reveal the returning arrow last. Keep the diagram static while the viewer reads. The arrow denotes a conceptual relationship unless the scene explicitly defines a time or data dependency. Zoom or pan when needed rather than shrinking labels.

## Knowledge check
Question: What belongs in the test rather than the login screen object?

Answer: The expected business outcome, such as successful navigation to the home screen.

## Technical research and boundaries
Chapter-derived basis: pages 8–10, 16 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [Selenium page object models](https://www.selenium.dev/documentation/test_practices/encouraged/page_object_models/)
- [UiAutomator2 locator strategies](https://appium.github.io/appium-uiautomator2-driver/latest/reference/locator-strategies/)
- [XCUITest locator strategies (v10)](https://appium.github.io/appium-xcuitest-driver/v10/reference/locator-strategies/)

Specific accuracy requirement: This is schematic code, not a complete runnable project. Avoid a giant screen object or hiding business assertions in generic interaction methods.

## YouTube packaging
Title: Page Object Model for Mobile Test Automation

Thumbnail: use the central contrast from the hook; show a single large diagram fragment or phone and 2–5 words, not the full episode title. No misleading metrics.

Description: Learn page Object Model for Mobile Test Automation. This standalone lesson explains the concept, walks through a visual model, and applies it to a practical mobile quality engineering scenario. Source: Samal et al., *Zero-Friction Sprints*, chapter 1 (PDF pp. 8–10, 16); further reading above. All examples are illustrative unless stated otherwise.

Tags: mobile testing, quality engineering, agile testing, test automation, software testing

## Episode-specific generation prompt
Use the master instructions and this episode only. Build a 6-minute independent lesson using the six timed scenes. Expand the narration seeds into spoken natural sentences, explain each canonical diagram relationship accurately, and use the specified demonstration and question. Do not replace the guardrail with promotional claims. Output a timestamped shot list, narration, overlay text, asset list, actual captions if audio is rendered, and final QA checklist. Use the provided SVG as the visual source of truth. If a scene requires a real tool or environment that is unavailable, label the scene as an illustrative simulation.
