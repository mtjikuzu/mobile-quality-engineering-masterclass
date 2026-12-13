# Understanding Mobile Device Fragmentation

Word-for-word model-track draft. Native result sentences must be authored after native execution. Do not speak headings. Timing estimates are for planning only.

## goal
Calculate whether a fixed-width control fits two viewport widths. We will use a small Python model to check the rule.

## theory
Fragmentation means supported devices differ in screen dimensions, OS versions, memory, manufacturer behavior and other capabilities. Android and iOS both have meaningful variation; the difference is degree and ecosystem.

## prediction
Will a 360-unit control fit a 320-unit viewport?

## editor
The fixed control is 360 units wide. A viewport is the available display area. The comparison asks whether the control width is no greater than the available width.

## setup
Python three point thirteen is the baseline. Open the lesson folder in a clean editor. The file named demo dot py contains the model. No external packages are needed.

## run
In the terminal, enter python3 demo.py.

## result
At 320 units the fixed control does not fit; the adaptive width does. At 400 units both fit. This is arithmetic, not a layout inspection.

## recap
Compare that result with your prediction. The result establishes the rule for these inputs only. It does not establish native mobile behavior.

## exercise
Change one input, predict what will happen, and run the same command again. Check the output against the rule. Restore the original input.
