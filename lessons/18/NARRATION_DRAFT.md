# How to Make Your Automated Test Suite Faster

Word-for-word model-track draft. Native result sentences must be authored after native execution. Do not speak headings. Timing estimates are for planning only.

## goal
Count repeated setup operations before and after using isolated prebuilt fixtures. We will use a small Python model to check the rule.

## theory
Measure first: separate queue, setup, test execution and reporting time. Remove unnecessary UI work, use lower-level tests where adequate, replace sleeps, reuse safe fixtures and shard by duration.

## prediction
Can setup work decrease while assertion count stays constant?

## editor
A fixture prepares the state a test needs. The model assigns three setup operations per case to repeated UI setup and one per case to prebuilt fixtures.

## setup
Python three point thirteen is the baseline. Open the lesson folder in a clean editor. The file named demo dot py contains the model. No external packages are needed.

## run
In the terminal, enter python3 demo.py.

## result
Three cases produce nine setup operations in the first mode and three in the second. Both modes retain three modeled assertions. The counts do not measure test runtime.

## recap
Compare that result with your prediction. The result establishes the rule for these inputs only. It does not establish native mobile behavior.

## exercise
Change one input, predict what will happen, and run the same command again. Check the output against the rule. Restore the original input.
