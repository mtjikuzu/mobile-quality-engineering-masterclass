# How Appium Works: Architecture Explained

Word-for-word model-track draft. Native result sentences must be authored after native execution. Do not speak headings. Timing estimates are for planning only.

## goal
Inspect a platform routing configuration for two supported session types. We will use a small Python model to check the rule.

## theory
Appium is a client/server automation system using W3C WebDriver commands. The server routes sessions to separately installed platform drivers; the driver interacts with the device through platform automation facilities.

## prediction
Does the same platform-independent intent require the same driver?

## editor
A capability is a session setting. The dictionary maps each operating system to its automation driver. The loop creates one configuration for each platform.

## setup
Python three point thirteen is the baseline. Open the lesson folder in a clean editor. The file named demo dot py contains the model. No external packages are needed.

## run
In the terminal, enter python3 demo.py.

## result
The Android configuration names UiAutomator2. The iOS configuration names XCUITest. Neither dictionary opens a session; a running server and installed driver are still required.

## recap
Compare that result with your prediction. The result establishes the rule for these inputs only. It does not establish native mobile behavior.

## exercise
Change one input, predict what will happen, and run the same command again. Check the output against the rule. Restore the original input.
