# Episode 04 — How to Test Mobile Apps Under Poor Network Conditions

**Target:** 5 minutes. **Audience:** junior/intermediate software engineers. **Prerequisites:** none beyond basic familiarity with mobile apps. **Chapter anchor:** PDF pp. 3–4, 8.

**Learning objective:** By the end, the viewer can explain and apply the decision illustrated in the worked example and answer the knowledge check.

## Teaching content and timed storyboard

| Time | Scene | Narration seed (expand with the worked example) | Visual / editing direction |
|---|---|---|---|
| 0:00–0:30 | Hook | A user taps Download, loses signal and reconnects. What should the app do? | Show fictional problem first; then title, no long logo intro. |
| 0:30–1:30 | Explain | Bandwidth controls data throughput; latency controls delay. Disconnection and switching networks expose recovery and consistency problems. Test expected offline behavior, persistence and reconnection separately. | Reveal key terms one at a time. Define each in plain English. |
| 1:30–2:45 | Diagram walkthrough | Follow the flow and explain what each relationship means. | Use 04_diagram.svg. Reveal nodes and arrows in the order specified below. |
| 2:45–4:09 | Worked example | Storyboard a download request interrupted mid-transfer. Run baseline, throttled speed, latency, offline and reconnection cases. Verify no crash, honest status, and resume or clean retry according to product requirements. For a purchase, verify no duplicate transaction using test backend state. | Recreate this as a labeled simulated demo; zoom/highlight the changing state. Explain expected vs actual behavior where relevant. |
| 4:09–4:42 | Guardrail and check | Emulator shaping is not a full radio simulation. Use real cellular checks for important journeys; never use real payments for demonstrations. Ask: What should be verified after reconnecting? | Show risk callout, then question. Hold for 3 seconds before revealing answer. |
| 4:42–5:00 | Answer and takeaway | The intended final state, data integrity and absence of unintended duplicates. | Show answer and one action the viewer can take; end on a small playlist card. |

## Canonical diagram
![Episode 04 diagram](04_diagram.svg)

Exact nodes: Online / Request starts / Network drops / Show pending or error / Reconnect / Reconcile and verify.

Exact relationships: Online → Request starts; Request starts → Network drops; Network drops → Show pending or error; Show pending or error → Reconnect; Reconnect → Reconcile and verify.

Animation: reveal each source node before its destination; draw the arrow as the narrator explains the relationship. For fan-outs, reveal branches separately; for feedback loops, reveal the returning arrow last. Keep the diagram static while the viewer reads. The arrow denotes a conceptual relationship unless the scene explicitly defines a time or data dependency. Zoom or pan when needed rather than shrinking labels.

## Knowledge check
Question: What should be verified after reconnecting?

Answer: The intended final state, data integrity and absence of unintended duplicates.

## Technical research and boundaries
Chapter-derived basis: pages 3–4, 8 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [Android emulator console network controls](https://developer.android.com/studio/run/emulator-console.html)
- [Android offline-first architecture](https://developer.android.com/topic/architecture/data-layer/offline-first)

Specific accuracy requirement: Emulator shaping is not a full radio simulation. Use real cellular checks for important journeys; never use real payments for demonstrations.

## YouTube packaging
Title: How to Test Mobile Apps Under Poor Network Conditions

Thumbnail: use the central contrast from the hook; show a single large diagram fragment or phone and 2–5 words, not the full episode title. No misleading metrics.

Description: Learn how to Test Mobile Apps Under Poor Network Conditions. This standalone lesson explains the concept, walks through a visual model, and applies it to a practical mobile quality engineering scenario. Source: Samal et al., *Zero-Friction Sprints*, chapter 1 (PDF pp. 3–4, 8); further reading above. All examples are illustrative unless stated otherwise.

Tags: mobile testing, quality engineering, agile testing, test automation, software testing

## Episode-specific generation prompt
Use the master instructions and this episode only. Build a 5-minute independent lesson using the six timed scenes. Expand the narration seeds into spoken natural sentences, explain each canonical diagram relationship accurately, and use the specified demonstration and question. Do not replace the guardrail with promotional claims. Output a timestamped shot list, narration, overlay text, asset list, actual captions if audio is rendered, and final QA checklist. Use the provided SVG as the visual source of truth. If a scene requires a real tool or environment that is unavailable, label the scene as an illustrative simulation.
