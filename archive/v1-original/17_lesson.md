# Episode 17 — Building a Mobile Testing CI/CD Pipeline

**Target:** 6 minutes. **Audience:** junior/intermediate software engineers. **Prerequisites:** none beyond basic familiarity with mobile apps. **Chapter anchor:** PDF pp. 13–14.

**Learning objective:** By the end, the viewer can explain and apply the decision illustrated in the worked example and answer the knowledge check.

## Teaching content and timed storyboard

| Time | Scene | Narration seed (expand with the worked example) | Visual / editing direction |
|---|---|---|---|
| 0:00–0:36 | Hook | What should happen automatically when a developer opens a pull request for a mobile app? | Show fictional problem first; then title, no long logo intro. |
| 0:36–1:48 | Explain | Continuous integration builds changes, runs selected checks and exposes results. Configure designated critical checks as merge gates; continuous delivery prepares verified artifacts for deployment, with release controls appropriate to the product. | Reveal key terms one at a time. Define each in plain English. |
| 1:48–3:18 | Diagram walkthrough | Follow the flow and explain what each relationship means. | Use 17_diagram.svg. Reveal nodes and arrows in the order specified below. |
| 3:18–4:59 | Worked example | Show platform builds using suitable SDK runners, simulator-compatible iOS app artifacts versus device builds, and parallel smoke jobs. Publish test results even on failure, then block merge when required checks fail. Separately schedule real-device regression. | Recreate this as a labeled simulated demo; zoom/highlight the changing state. Explain expected vs actual behavior where relevant. |
| 4:59–5:38 | Guardrail and check | A green gate is evidence for selected checks, not proof of defect-free software. Avoid fake shell commands or treating an IPA as a universal simulator artifact. Ask: What should a failed required smoke check do? | Show risk callout, then question. Hold for 3 seconds before revealing answer. |
| 5:38–6:00 | Answer and takeaway | Prevent the designated merge until the issue or gate policy is properly resolved. | Show answer and one action the viewer can take; end on a small playlist card. |

## Canonical diagram
![Episode 17 diagram](17_diagram.svg)

Exact nodes: Pull request / Unit and API checks / Build platform apps / Android smoke / iOS smoke / Reports / Required gate.

Exact relationships: Pull request → Unit and API checks; Unit and API checks → Build platform apps; Build platform apps → Android smoke; Build platform apps → iOS smoke; Android smoke → Reports; iOS smoke → Reports; Reports → Required gate.

Animation: reveal each source node before its destination; draw the arrow as the narrator explains the relationship. For fan-outs, reveal branches separately; for feedback loops, reveal the returning arrow last. Keep the diagram static while the viewer reads. The arrow denotes a conceptual relationship unless the scene explicitly defines a time or data dependency. Zoom or pan when needed rather than shrinking labels.

## Knowledge check
Question: What should a failed required smoke check do?

Answer: Prevent the designated merge until the issue or gate policy is properly resolved.

## Technical research and boundaries
Chapter-derived basis: pages 13–14 of the uploaded chapter (see master source credit). The narration is a teaching adaptation, not a quotation. External references below support or qualify the concept; all fictional examples are illustrative, not empirical claims.

- [GitHub Actions workflow syntax](https://docs.github.com/en/actions/reference/workflows-and-actions/workflow-syntax)
- [GitHub protected branches](https://docs.github.com/en/repositories/configuring-branches-and-merges-in-your-repository/managing-protected-branches)
- [GitHub Actions matrix jobs](https://docs.github.com/en/actions/how-tos/write-workflows/choose-what-workflows-do/run-job-variations)
- [Apple Xcode testing](https://developer.apple.com/documentation/xcode/testing)

Specific accuracy requirement: A green gate is evidence for selected checks, not proof of defect-free software. Avoid fake shell commands or treating an IPA as a universal simulator artifact.

## YouTube packaging
Title: Building a Mobile Testing CI/CD Pipeline

Thumbnail: use the central contrast from the hook; show a single large diagram fragment or phone and 2–5 words, not the full episode title. No misleading metrics.

Description: Learn building a Mobile Testing CI/CD Pipeline. This standalone lesson explains the concept, walks through a visual model, and applies it to a practical mobile quality engineering scenario. Source: Samal et al., *Zero-Friction Sprints*, chapter 1 (PDF pp. 13–14); further reading above. All examples are illustrative unless stated otherwise.

Tags: mobile testing, quality engineering, agile testing, test automation, software testing

## Episode-specific generation prompt
Use the master instructions and this episode only. Build a 6-minute independent lesson using the six timed scenes. Expand the narration seeds into spoken natural sentences, explain each canonical diagram relationship accurately, and use the specified demonstration and question. Do not replace the guardrail with promotional claims. Output a timestamped shot list, narration, overlay text, asset list, actual captions if audio is rendered, and final QA checklist. Use the provided SVG as the visual source of truth. If a scene requires a real tool or environment that is unavailable, label the scene as an illustrative simulation.
