# Explicit Waits vs. Hard-Coded Sleeps

Word-for-word model-track draft. Native result sentences must be authored after native execution. Do not speak headings. Timing estimates are for planning only.

## goal
Compare a fixed delay rule with condition polling using deterministic logical ticks. We will use a small Python model to check the rule.

## theory
A fixed sleep always delays execution by its chosen duration. An explicit wait polls a meaningful condition until it succeeds or times out. Native frameworks may synchronize with supported operations, but not every async task is automatically covered.

## prediction
Which rule handles readiness at both tick one and tick six?

## editor
A fixed sleep delays execution regardless of readiness. Polling checks a condition repeatedly until a deadline. The model uses logical ticks, not real seconds.

## setup
Python three point thirteen is the baseline. Open the lesson folder in a clean editor. The file named demo dot py contains the model. No external packages are needed.

## run
In the terminal, enter python3 demo.py.

## result
At tick one both rules can succeed, but the fixed rule waits longer. At tick six the fixed rule fails and the polling rule finds readiness. A readiness value beyond the deadline produces a timeout.

## recap
Compare that result with your prediction. The result establishes the rule for these inputs only. It does not establish native mobile behavior.

## exercise
Change one input, predict what will happen, and run the same command again. Check the output against the rule. Restore the original input.
