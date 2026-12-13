# Episode 08 — How to Fit Mobile Testing into an Agile Sprint

**Target:** 5 minutes. **Audience:** junior/intermediate software engineers. **Prerequisites:** none beyond basic familiarity with mobile apps. **Chapter anchor:** PDF pp. 6–8, 17.

**Learning objective:** By the end, the viewer can explain and apply the decision illustrated in the worked example and answer the knowledge check.

## Teaching content and timed storyboard

| Time | Scene | Narration seed (expand with the worked example) | Visual / editing direction |
|---|---|---|---|
| 0:00–0:30 | Hook | Why wait until Friday to learn Monday's change broke login? | Show fictional problem first; then title, no long logo intro. |
| 0:30–1:30 | Explain | Use tiered feedback: fast unit/API and small UI checks at commit or PR time, broader scheduled regression, and a final integrated-build sweep. Exploratory and performance activities can happen throughout the sprint. | Reveal key terms one at a time. Define each in plain English. |
| 1:30–2:45 | Diagram walkthrough | Follow the flow and explain what each relationship means. | Use 08_diagram.svg. Reveal nodes and arrows in the order specified below. |
| 2:45–4:09 | Worked example | Use a two-week sprint timeline: illustrative 2–5 minute commit budget, 30–60 minute nightly budget and final exploratory/beta sweep. A new feature receives exploratory checks as it lands; it does not wait for the final day. | Recreate this as a labeled simulated demo; zoom/highlight the changing state. Explain expected vs actual behavior where relevant. |
| 4:09–4:42 | Guardrail and check | These are example budgets, not SLAs. The nightly run is scheduled, not necessarily dependent on each individual commit; depict time sequence not hard dependency. Ask: When does exploratory testing begin? | Show risk callout, then question. Hold for 3 seconds before revealing answer. |
| 4:42–5:00 | Answer and takeaway | As stories become testable, throughout the sprint. | Show answer and one action the viewer can take; end on a small playlist card. |

## Canonical diagram
![Episode 08 diagram](08_diagram.svg)

Exact nodes: Commit or PR / Fast checks / Nightly regression / Release candidate sweep / Exploration throughout / Feedback to team.

Exact relationships: Commit or PR → Fast checks; Fast checks → Nightly regression; Nightly regression → Release candidate sweep; Exploration throughout → Feedback to team; Fast checks → Feedback to team; Nightly regression → Feedback to team; Release candidate sweep → Feedback to team.

Animation: reveal each source node before its destination; draw the arrow as the narrator explains the relationship. For fan-outs, reveal branches separately; for feedback loops, reveal the returning arrow last. Keep the diagram static while the viewer reads. The arrow denotes a conceptual relationship unless the scene explicitly defines a time or data dependency. Zoom or pan when needed rather than shrinking labels.

## Knowledge check
Question: When does exploratory testing begin?

Answer: As stories become testable, throughout the sprint.

## Technical research and boundaries
Chapter-derived basis: pages 6–8, 17 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [Android testing strategies](https://developer.android.com/training/testing/fundamentals/strategies)
- [GitHub protected branches](https://docs.github.com/en/repositories/configuring-branches-and-merges-in-your-repository/managing-protected-branches)

Specific accuracy requirement: These are example budgets, not SLAs. The nightly run is scheduled, not necessarily dependent on each individual commit; depict time sequence not hard dependency.

## YouTube packaging
Title: How to Fit Mobile Testing into an Agile Sprint

Thumbnail: use the central contrast from the hook; show a single large diagram fragment or phone and 2–5 words, not the full episode title. No misleading metrics.

Description: Learn how to Fit Mobile Testing into an Agile Sprint. This standalone lesson explains the concept, walks through a visual model, and applies it to a practical mobile quality engineering scenario. Source: Samal et al., *Zero-Friction Sprints*, chapter 1 (PDF pp. 6–8, 17); further reading above. All examples are illustrative unless stated otherwise.

Tags: mobile testing, quality engineering, agile testing, test automation, software testing

## Episode-specific generation prompt
Use the master instructions and this episode only. Build a 5-minute independent lesson using the six timed scenes. Expand the narration seeds into spoken natural sentences, explain each canonical diagram relationship accurately, and use the specified demonstration and question. Do not replace the guardrail with promotional claims. Output a timestamped shot list, narration, overlay text, asset list, actual captions if audio is rendered, and final QA checklist. Use the provided SVG as the visual source of truth. If a scene requires a real tool or environment that is unavailable, label the scene as an illustrative simulation.
