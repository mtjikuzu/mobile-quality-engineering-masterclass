# Exploratory Testing in Continuous Delivery

Word-for-word model-track draft. Native result sentences must be authored after native execution. Do not speak headings. Timing estimates are for planning only.

## goal
Explore transitions in a tiny playback state machine and detect a lost position. We will use a small Python model to check the rule.

## theory
Exploratory testing combines learning, test design and execution. A short charter focuses on a risk while allowing adaptation to observed behavior. It complements deterministic checks and is shared by the team.

## prediction
Will returning from background preserve the stored playback position?

## editor
A charter defines a risk to investigate. The model starts with a playback position of forty-two and injects a fault when the background action occurs.

## setup
Python three point thirteen is the baseline. Open the lesson folder in a clean editor. The file named demo dot py contains the model. No external packages are needed.

## run
In the terminal, enter python3 demo.py.

## result
The background action resets position to zero. Returning leaves it at zero. The preservation check is false. This is a deliberate model fault, not a discovered defect in a real app.

## recap
Compare that result with your prediction. The result establishes the rule for these inputs only. It does not establish native mobile behavior.

## exercise
Change one input, predict what will happen, and run the same command again. Check the output against the rule. Restore the original input.
