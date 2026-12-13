# Episode 20 — Designing a Complete Mobile Testing Strategy

**Target:** 6 minutes. **Audience:** junior/intermediate software engineers. **Prerequisites:** none beyond basic familiarity with mobile apps. **Chapter anchor:** PDF pp. 14–17 and whole chapter.

**Learning objective:** By the end, the viewer can explain and apply the decision illustrated in the worked example and answer the knowledge check.

## Teaching content and timed storyboard

| Time | Scene | Narration seed (expand with the worked example) | Visual / editing direction |
|---|---|---|---|
| 0:00–0:36 | Hook | A streaming team ships weekly but device-specific playback defects keep escaping. How would you redesign its quality system? | Show fictional problem first; then title, no long logo intro. |
| 0:36–1:48 | Explain | Combine usage-based device selection, risk-prioritized journeys, tiered automation, reliable architecture, real-device regression and human exploration into a feedback loop. Establish baseline metrics before claiming improvement. | Reveal key terms one at a time. Define each in plain English. |
| 1:48–3:18 | Diagram walkthrough | Follow the flow and explain what each relationship means. | Use 20_diagram.svg. Reveal nodes and arrows in the order specified below. |
| 3:18–4:59 | Worked example | Use the chapter's illustrative streaming composite: 20 core devices representing roughly 85% of users, with rotation for additional devices. Build a plan for login, playback, watchlist and offline download. Show modeled runtime 240→45 minutes only as hypothetical, then design baseline dashboard for time, first-attempt failures, escapes and coverage. | Recreate this as a labeled simulated demo; zoom/highlight the changing state. Explain expected vs actual behavior where relevant. |
| 4:59–5:38 | Guardrail and check | The chapter explicitly labels its case as composite, not audited results. Never advertise its 95% modeled detection or zero incidents as achieved real-world evidence. Trunk-based development is context, not a fully covered topic in this chapter. Ask: What makes the strategy credible? | Show risk callout, then question. Hold for 3 seconds before revealing answer. |
| 5:38–6:00 | Answer and takeaway | Measured baselines, defined risk coverage, trustworthy signals and iterative improvement. | Show answer and one action the viewer can take; end on a small playlist card. |

## Canonical diagram
![Episode 20 diagram](20_diagram.svg)

Exact nodes: Risk and analytics / Core matrix and journeys / Commit checks / Nightly real-device suite / Exploration and beta / Measure and improve.

Exact relationships: Risk and analytics → Core matrix and journeys; Core matrix and journeys → Commit checks; Core matrix and journeys → Nightly real-device suite; Core matrix and journeys → Exploration and beta; Commit checks → Measure and improve; Nightly real-device suite → Measure and improve; Exploration and beta → Measure and improve; Measure and improve → Risk and analytics.

Animation: reveal each source node before its destination; draw the arrow as the narrator explains the relationship. For fan-outs, reveal branches separately; for feedback loops, reveal the returning arrow last. Keep the diagram static while the viewer reads. The arrow denotes a conceptual relationship unless the scene explicitly defines a time or data dependency. Zoom or pan when needed rather than shrinking labels.

## Knowledge check
Question: What makes the strategy credible?

Answer: Measured baselines, defined risk coverage, trustworthy signals and iterative improvement.

## Technical research and boundaries
Chapter-derived basis: pages 14–17 and whole chapter of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [Android testing strategies](https://developer.android.com/training/testing/fundamentals/strategies)
- [AWS Device Farm runs](https://docs.aws.amazon.com/devicefarm/latest/developerguide/test-runs.html)
- [GitHub protected branches](https://docs.github.com/en/repositories/configuring-branches-and-merges-in-your-repository/managing-protected-branches)
- [Martin Fowler: Eradicating non-determinism in tests](https://martinfowler.com/articles/nonDeterminism.html)

Specific accuracy requirement: The chapter explicitly labels its case as composite, not audited results. Never advertise its 95% modeled detection or zero incidents as achieved real-world evidence. Trunk-based development is context, not a fully covered topic in this chapter.

## YouTube packaging
Title: Designing a Complete Mobile Testing Strategy

Thumbnail: use the central contrast from the hook; show a single large diagram fragment or phone and 2–5 words, not the full episode title. No misleading metrics.

Description: Learn designing a Complete Mobile Testing Strategy. This standalone lesson explains the concept, walks through a visual model, and applies it to a practical mobile quality engineering scenario. Source: Samal et al., *Zero-Friction Sprints*, chapter 1 (PDF pp. 14–17 and whole chapter); further reading above. All examples are illustrative unless stated otherwise.

Tags: mobile testing, quality engineering, agile testing, test automation, software testing

## Episode-specific generation prompt
Use the master instructions and this episode only. Build a 6-minute independent lesson using the six timed scenes. Expand the narration seeds into spoken natural sentences, explain each canonical diagram relationship accurately, and use the specified demonstration and question. Do not replace the guardrail with promotional claims. Output a timestamped shot list, narration, overlay text, asset list, actual captions if audio is rendered, and final QA checklist. Use the provided SVG as the visual source of truth. If a scene requires a real tool or environment that is unavailable, label the scene as an illustrative simulation.
