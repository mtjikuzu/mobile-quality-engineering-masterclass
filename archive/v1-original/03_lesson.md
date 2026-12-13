# Episode 03 — How to Build a Risk-Based Device Testing Matrix

**Target:** 5 minutes. **Audience:** junior/intermediate software engineers. **Prerequisites:** none beyond basic familiarity with mobile apps. **Chapter anchor:** PDF pp. 3, 7, 16–17.

**Learning objective:** By the end, the viewer can explain and apply the decision illustrated in the worked example and answer the knowledge check.

## Teaching content and timed storyboard

| Time | Scene | Narration seed (expand with the worked example) | Visual / editing direction |
|---|---|---|---|
| 0:00–0:30 | Hook | You have six hours, hundreds of device combinations and only four test slots. Which devices should you choose? | Show fictional problem first; then title, no long logo intro. |
| 0:30–1:30 | Explain | A device matrix is a selected set of device/OS combinations. Rank combinations using a consistent analytics denominator, then add risk sentinels such as low-memory hardware or oldest supported OS. Rotate the long tail. | Reveal key terms one at a time. Define each in plain English. |
| 1:30–2:45 | Diagram walkthrough | Follow the flow and explain what each relationship means. | Use 03_diagram.svg. Reveal nodes and arrows in the order specified below. |
| 2:45–4:09 | Worked example | Use fictional active-session shares A 35%, B 25%, C 20%, D 10%, E 10%. Select A/B/C for 80% observed session share, add D if it represents an old supported OS, rotate E. Assign smoke to a small fast subset and critical journeys to the core matrix on an appropriate cadence. | Recreate this as a labeled simulated demo; zoom/highlight the changing state. Explain expected vs actual behavior where relevant. |
| 4:09–4:42 | Guardrail and check | 80% is an illustrative selection target, not test coverage or a universal mandate. Track missing analytics and overlapping categories. Ask: Does 80% session share mean 80% of defects will be caught? | Show risk callout, then question. Hold for 3 seconds before revealing answer. |
| 4:42–5:00 | Answer and takeaway | No. It measures represented usage, not defect detection. | Show answer and one action the viewer can take; end on a small playlist card. |

## Canonical diagram
![Episode 03 diagram](03_diagram.svg)

Exact nodes: Usage analytics / Rank combinations / Core matrix / Risk sentinels / Rotating long tail / Refresh each sprint cycle.

Exact relationships: Usage analytics → Rank combinations; Rank combinations → Core matrix; Rank combinations → Rotating long tail; Risk sentinels → Core matrix; Core matrix → Refresh each sprint cycle; Rotating long tail → Refresh each sprint cycle.

Animation: reveal each source node before its destination; draw the arrow as the narrator explains the relationship. For fan-outs, reveal branches separately; for feedback loops, reveal the returning arrow last. Keep the diagram static while the viewer reads. The arrow denotes a conceptual relationship unless the scene explicitly defines a time or data dependency. Zoom or pan when needed rather than shrinking labels.

## Knowledge check
Question: Does 80% session share mean 80% of defects will be caught?

Answer: No. It measures represented usage, not defect detection.

## Technical research and boundaries
Chapter-derived basis: pages 3, 7, 16–17 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [Android core app quality](https://developer.android.com/docs/quality-guidelines/core-app-quality)
- [AWS Device Farm device support](https://docs.aws.amazon.com/devicefarm/latest/developerguide/devices.html)
- [ISTQB risk-based testing](https://glossary.istqb.org/en_US/term/risk-based-testing?exact_matches_first=true&term=verification)

Specific accuracy requirement: 80% is an illustrative selection target, not test coverage or a universal mandate. Track missing analytics and overlapping categories.

## YouTube packaging
Title: How to Build a Risk-Based Device Testing Matrix

Thumbnail: use the central contrast from the hook; show a single large diagram fragment or phone and 2–5 words, not the full episode title. No misleading metrics.

Description: Learn how to Build a Risk-Based Device Testing Matrix. This standalone lesson explains the concept, walks through a visual model, and applies it to a practical mobile quality engineering scenario. Source: Samal et al., *Zero-Friction Sprints*, chapter 1 (PDF pp. 3, 7, 16–17); further reading above. All examples are illustrative unless stated otherwise.

Tags: mobile testing, quality engineering, agile testing, test automation, software testing

## Episode-specific generation prompt
Use the master instructions and this episode only. Build a 5-minute independent lesson using the six timed scenes. Expand the narration seeds into spoken natural sentences, explain each canonical diagram relationship accurately, and use the specified demonstration and question. Do not replace the guardrail with promotional claims. Output a timestamped shot list, narration, overlay text, asset list, actual captions if audio is rendered, and final QA checklist. Use the provided SVG as the visual source of truth. If a scene requires a real tool or environment that is unavailable, label the scene as an illustrative simulation.
