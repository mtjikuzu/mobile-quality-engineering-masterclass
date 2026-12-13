# Episode 02 — Understanding Mobile Device Fragmentation

**Target:** 4 minutes. **Audience:** junior/intermediate software engineers. **Prerequisites:** none beyond basic familiarity with mobile apps. **Chapter anchor:** PDF pp. 2–3, 16–17.

**Learning objective:** By the end, the viewer can explain and apply the decision illustrated in the worked example and answer the knowledge check.

## Teaching content and timed storyboard

| Time | Scene | Narration seed (expand with the worked example) | Visual / editing direction |
|---|---|---|---|
| 0:00–0:24 | Hook | Two users install the same build. One sees a clipped button and the other sees a normal screen. | Show fictional problem first; then title, no long logo intro. |
| 0:24–1:12 | Explain | Fragmentation means supported devices differ in screen dimensions, OS versions, memory, manufacturer behavior and other capabilities. Android and iOS both have meaningful variation; the difference is degree and ecosystem. | Reveal key terms one at a time. Define each in plain English. |
| 1:12–2:12 | Diagram walkthrough | Follow the flow and explain what each relationship means. | Use 02_diagram.svg. Reveal nodes and arrows in the order specified below. |
| 2:12–3:19 | Worked example | Draw a player with a Download button. On a small viewport the button is off-screen; in landscape it overlaps controls. Show test cases for rotation, large text and the oldest supported OS. | Recreate this as a labeled simulated demo; zoom/highlight the changing state. Explain expected vs actual behavior where relevant. |
| 3:19–3:46 | Guardrail and check | Do not assume a passing emulator replaces real hardware or that every manufacturer behaves identically. Ask: What is more useful than choosing only the newest phone? | Show risk callout, then question. Hold for 3 seconds before revealing answer. |
| 3:46–4:00 | Answer and takeaway | Sampling supported device and OS categories based on usage and risk. | Show answer and one action the viewer can take; end on a small playlist card. |

## Canonical diagram
![Episode 02 diagram](02_diagram.svg)

Exact nodes: Same app build / Small screen / Large screen / Older OS / Low memory / Check layout and behavior.

Exact relationships: Same app build → Small screen; Same app build → Large screen; Same app build → Older OS; Same app build → Low memory; Small screen → Check layout and behavior; Large screen → Check layout and behavior; Older OS → Check layout and behavior; Low memory → Check layout and behavior.

Animation: reveal each source node before its destination; draw the arrow as the narrator explains the relationship. For fan-outs, reveal branches separately; for feedback loops, reveal the returning arrow last. Keep the diagram static while the viewer reads. The arrow denotes a conceptual relationship unless the scene explicitly defines a time or data dependency. Zoom or pan when needed rather than shrinking labels.

## Knowledge check
Question: What is more useful than choosing only the newest phone?

Answer: Sampling supported device and OS categories based on usage and risk.

## Technical research and boundaries
Chapter-derived basis: pages 2–3, 16–17 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [Android core app quality](https://developer.android.com/docs/quality-guidelines/core-app-quality)
- [Android Emulator](https://developer.android.com/studio/run/emulator)

Specific accuracy requirement: Do not assume a passing emulator replaces real hardware or that every manufacturer behaves identically.

## YouTube packaging
Title: Understanding Mobile Device Fragmentation

Thumbnail: use the central contrast from the hook; show a single large diagram fragment or phone and 2–5 words, not the full episode title. No misleading metrics.

Description: Learn understanding Mobile Device Fragmentation. This standalone lesson explains the concept, walks through a visual model, and applies it to a practical mobile quality engineering scenario. Source: Samal et al., *Zero-Friction Sprints*, chapter 1 (PDF pp. 2–3, 16–17); further reading above. All examples are illustrative unless stated otherwise.

Tags: mobile testing, quality engineering, agile testing, test automation, software testing

## Episode-specific generation prompt
Use the master instructions and this episode only. Build a 4-minute independent lesson using the six timed scenes. Expand the narration seeds into spoken natural sentences, explain each canonical diagram relationship accurately, and use the specified demonstration and question. Do not replace the guardrail with promotional claims. Output a timestamped shot list, narration, overlay text, asset list, actual captions if audio is rendered, and final QA checklist. Use the provided SVG as the visual source of truth. If a scene requires a real tool or environment that is unavailable, label the scene as an illustrative simulation.
