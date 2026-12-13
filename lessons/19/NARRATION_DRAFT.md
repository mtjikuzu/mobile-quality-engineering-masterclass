# Self-Healing Test Automation: Benefits and Risks

Word-for-word model-track draft. Native result sentences must be authored after native execution. Do not speak headings. Timing estimates are for planning only.

## goal
Evaluate candidate locators using role, identity and postcondition checks. We will use a small Python model to check the rule.

## theory
Locator healing proposes alternatives when an original selector fails. A candidate can be useful for triage, but similarity is not proof of semantic identity. Require evidence and reviewed changes, especially for critical flows.

## prediction
Should a similar-looking Delete control be accepted when Save disappears?

## editor
Locator healing proposes a replacement for a failed element lookup. The candidate must match the intended identity, role and postcondition. These tuples are supplied fixtures.

## setup
Python three point thirteen is the baseline. Open the lesson folder in a clean editor. The file named demo dot py contains the model. No external packages are needed.

## run
In the terminal, enter python3 demo.py.

## result
Delete is rejected and save is marked for review. The final line records the configured policy to retain the original failure. This is not an automatic healing engine.

## recap
Compare that result with your prediction. The result establishes the rule for these inputs only. It does not establish native mobile behavior.

## exercise
Change one input, predict what will happen, and run the same command again. Check the output against the rule. Restore the original input.
