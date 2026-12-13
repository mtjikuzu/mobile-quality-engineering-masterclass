# Episode 09 — Risk-Based Testing: What Should You Automate First?

**Target:** 4 minutes. **Audience:** junior/intermediate software engineers. **Prerequisites:** none beyond basic familiarity with mobile apps. **Chapter anchor:** PDF pp. 7–8.

**Learning objective:** By the end, the viewer can explain and apply the decision illustrated in the worked example and answer the knowledge check.

## Teaching content and timed storyboard

| Time | Scene | Narration seed (expand with the worked example) | Visual / editing direction |
|---|---|---|---|
| 0:00–0:24 | Hook | If your team can automate only three flows this week, which three matter most? | Show fictional problem first; then title, no long logo intro. |
| 0:24–1:12 | Explain | Risk-based testing allocates effort according to potential impact and likelihood. Critical journeys, platform-specific behavior and interruptions all matter; choose automation level and cadence according to risk and feasibility. | Reveal key terms one at a time. Define each in plain English. |
| 1:12–2:12 | Diagram walkthrough | Follow the flow and explain what each relationship means. | Use 09_diagram.svg. Reveal nodes and arrows in the order specified below. |
| 2:12–3:19 | Worked example | Score fictional playback failure impact 5 likelihood 4 = 20, login failure 5×3 = 15, color preference issue 1×2 = 2. Automate playback and login first, add payment-specific checks if the feature exists. Choose API checks where sufficient and UI checks for true journeys. | Recreate this as a labeled simulated demo; zoom/highlight the changing state. Explain expected vs actual behavior where relevant. |
| 3:19–3:46 | Guardrail and check | Scores are illustrative ordinal prioritization aids, not calibrated probabilities; severity alone can justify a check. Ask: Should every high-risk behavior be tested through UI automation? | Show risk callout, then question. Hold for 3 seconds before revealing answer. |
| 3:46–4:00 | Answer and takeaway | No. Choose the lowest suitable test level plus targeted UI and exploratory coverage. | Show answer and one action the viewer can take; end on a small playlist card. |

## Canonical diagram
![Episode 09 diagram](09_diagram.svg)

Exact nodes: Identify journeys / Assess likelihood / Assess impact / Rank risks / Choose test level and cadence.

Exact relationships: Identify journeys → Assess likelihood; Identify journeys → Assess impact; Assess likelihood → Rank risks; Assess impact → Rank risks; Rank risks → Choose test level and cadence.

Animation: reveal each source node before its destination; draw the arrow as the narrator explains the relationship. For fan-outs, reveal branches separately; for feedback loops, reveal the returning arrow last. Keep the diagram static while the viewer reads. The arrow denotes a conceptual relationship unless the scene explicitly defines a time or data dependency. Zoom or pan when needed rather than shrinking labels.

## Knowledge check
Question: Should every high-risk behavior be tested through UI automation?

Answer: No. Choose the lowest suitable test level plus targeted UI and exploratory coverage.

## Technical research and boundaries
Chapter-derived basis: pages 7–8 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [ISTQB risk-based testing](https://glossary.istqb.org/en_US/term/risk-based-testing?exact_matches_first=true&term=verification)
- [Android testing strategies](https://developer.android.com/training/testing/fundamentals/strategies)

Specific accuracy requirement: Scores are illustrative ordinal prioritization aids, not calibrated probabilities; severity alone can justify a check.

## YouTube packaging
Title: Risk-Based Testing: What Should You Automate First?

Thumbnail: use the central contrast from the hook; show a single large diagram fragment or phone and 2–5 words, not the full episode title. No misleading metrics.

Description: Learn risk-Based Testing: What Should You Automate First?. This standalone lesson explains the concept, walks through a visual model, and applies it to a practical mobile quality engineering scenario. Source: Samal et al., *Zero-Friction Sprints*, chapter 1 (PDF pp. 7–8); further reading above. All examples are illustrative unless stated otherwise.

Tags: mobile testing, quality engineering, agile testing, test automation, software testing

## Episode-specific generation prompt
Use the master instructions and this episode only. Build a 4-minute independent lesson using the six timed scenes. Expand the narration seeds into spoken natural sentences, explain each canonical diagram relationship accurately, and use the specified demonstration and question. Do not replace the guardrail with promotional claims. Output a timestamped shot list, narration, overlay text, asset list, actual captions if audio is rendered, and final QA checklist. Use the provided SVG as the visual source of truth. If a scene requires a real tool or environment that is unavailable, label the scene as an illustrative simulation.
