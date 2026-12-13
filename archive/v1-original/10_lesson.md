# Episode 10 — Exploratory Testing in Continuous Delivery

**Target:** 4 minutes. **Audience:** junior/intermediate software engineers. **Prerequisites:** none beyond basic familiarity with mobile apps. **Chapter anchor:** PDF pp. 7–8, 14–15.

**Learning objective:** By the end, the viewer can explain and apply the decision illustrated in the worked example and answer the knowledge check.

## Teaching content and timed storyboard

| Time | Scene | Narration seed (expand with the worked example) | Visual / editing direction |
|---|---|---|---|
| 0:00–0:24 | Hook | Automation says green, but a user gets stuck after an incoming call. How could the team catch this? | Show fictional problem first; then title, no long logo intro. |
| 0:24–1:12 | Explain | Exploratory testing combines learning, test design and execution. A short charter focuses on a risk while allowing adaptation to observed behavior. It complements deterministic checks and is shared by the team. | Reveal key terms one at a time. Define each in plain English. |
| 1:12–2:12 | Diagram walkthrough | Follow the flow and explain what each relationship means. | Use 10_diagram.svg. Reveal nodes and arrows in the order specified below. |
| 2:12–3:19 | Worked example | Give a 20-minute fictional charter: explore playback continuity during interruptions. Rotate, background, return and simulate a notification. Record device, build, steps, expected and actual behavior. Convert repeatable high-risk findings into regression cases. | Recreate this as a labeled simulated demo; zoom/highlight the changing state. Explain expected vs actual behavior where relevant. |
| 3:19–3:46 | Guardrail and check | Do not portray exploration as random tapping or only an end-of-sprint manual gate. Use non-sensitive test data. Ask: What should a charter produce? | Show risk callout, then question. Hold for 3 seconds before revealing answer. |
| 3:46–4:00 | Answer and takeaway | Evidence, findings, risks and follow-up actions rather than just a pass/fail count. | Show answer and one action the viewer can take; end on a small playlist card. |

## Canonical diagram
![Episode 10 diagram](10_diagram.svg)

Exact nodes: Charter / Explore app / Observe and vary / Record evidence / Debrief and follow up.

Exact relationships: Charter → Explore app; Explore app → Observe and vary; Observe and vary → Record evidence; Record evidence → Debrief and follow up; Debrief and follow up → Charter.

Animation: reveal each source node before its destination; draw the arrow as the narrator explains the relationship. For fan-outs, reveal branches separately; for feedback loops, reveal the returning arrow last. Keep the diagram static while the viewer reads. The arrow denotes a conceptual relationship unless the scene explicitly defines a time or data dependency. Zoom or pan when needed rather than shrinking labels.

## Knowledge check
Question: What should a charter produce?

Answer: Evidence, findings, risks and follow-up actions rather than just a pass/fail count.

## Technical research and boundaries
Chapter-derived basis: pages 7–8, 14–15 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [ISTQB exploratory testing](https://glossary.istqb.org/en_US/term/exploratory-testing)
- [Android Emulator](https://developer.android.com/studio/run/emulator)

Specific accuracy requirement: Do not portray exploration as random tapping or only an end-of-sprint manual gate. Use non-sensitive test data.

## YouTube packaging
Title: Exploratory Testing in Continuous Delivery

Thumbnail: use the central contrast from the hook; show a single large diagram fragment or phone and 2–5 words, not the full episode title. No misleading metrics.

Description: Learn exploratory Testing in Continuous Delivery. This standalone lesson explains the concept, walks through a visual model, and applies it to a practical mobile quality engineering scenario. Source: Samal et al., *Zero-Friction Sprints*, chapter 1 (PDF pp. 7–8, 14–15); further reading above. All examples are illustrative unless stated otherwise.

Tags: mobile testing, quality engineering, agile testing, test automation, software testing

## Episode-specific generation prompt
Use the master instructions and this episode only. Build a 4-minute independent lesson using the six timed scenes. Expand the narration seeds into spoken natural sentences, explain each canonical diagram relationship accurately, and use the specified demonstration and question. Do not replace the guardrail with promotional claims. Output a timestamped shot list, narration, overlay text, asset list, actual captions if audio is rendered, and final QA checklist. Use the provided SVG as the visual source of truth. If a scene requires a real tool or environment that is unavailable, label the scene as an illustrative simulation.
