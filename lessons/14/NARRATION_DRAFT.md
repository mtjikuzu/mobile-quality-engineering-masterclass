# Handling Android and iOS Differences in One Framework

Word-for-word model-track draft. Native result sentences must be authored after native execution. Do not speak headings. Timing estimates are for planning only.

## goal
Route shared navigation intent through two platform adapters and reject unsupported input. We will use a small Python model to check the rule.

## theory
Share user intent and business assertions while encapsulating platform-specific interactions. Small differences can live behind screen-object methods; materially different flows may deserve separate tagged tests.

## prediction
Can both platforms preserve the same outcome with different actions?

## editor
An adapter translates a shared intent into a platform-specific action. The model maps Android and iOS to different navigation actions and rejects any other platform.

## setup
Python three point thirteen is the baseline. Open the lesson folder in a clean editor. The file named demo dot py contains the model. No external packages are needed.

## run
In the terminal, enter python3 demo.py.

## result
Android returns system back and Home. iOS returns UI back control and Home. Other returns unsupported platform. These are dictionary values, not recorded navigation.

## recap
Compare that result with your prediction. The result establishes the rule for these inputs only. It does not establish native mobile behavior.

## exercise
Change one input, predict what will happen, and run the same command again. Check the output against the rule. Restore the original input.
