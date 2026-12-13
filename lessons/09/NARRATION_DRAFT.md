# Risk-Based Testing: What Should You Automate First?

Word-for-word model-track draft. Native result sentences must be authored after native execution. Do not speak headings. Timing estimates are for planning only.

## goal
Calculate and rank three illustrative risk scores. We will use a small Python model to check the rule.

## theory
Risk-based testing allocates effort according to potential impact and likelihood. Critical journeys, platform-specific behavior and interruptions all matter; choose automation level and cadence according to risk and feasibility.

## prediction
Which case ranks highest under an impact-times-likelihood rule?

## editor
Impact describes the severity of a failure. Likelihood describes its chance under an assumed scale. Multiply the two ratings and sort by the product.

## setup
Python three point thirteen is the baseline. Open the lesson folder in a clean editor. The file named demo dot py contains the model. No external packages are needed.

## run
In the terminal, enter python3 demo.py.

## result
Playback scores twenty, login fifteen and colour preference two. The ranking follows the fictional inputs. It does not estimate actual probability.

## recap
Compare that result with your prediction. The result establishes the rule for these inputs only. It does not establish native mobile behavior.

## exercise
Change one input, predict what will happen, and run the same command again. Check the output against the rule. Restore the original input.
