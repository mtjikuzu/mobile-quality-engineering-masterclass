# How to Choose Stable Mobile Element Locators

Word-for-word model-track draft. Native result sentences must be authored after native execution. Do not speak headings. Timing estimates are for planning only.

## goal
Compare index and stable ID selection before and after inserting a button. We will use a small Python model to check the rule.

## theory
Locators identify UI elements. Prefer stable, unique identifiers appropriate to the platform; visible text, positional selectors and hierarchy-heavy XPath can be fragile. Coordinate-based taps are a last resort.

## prediction
Will index zero still identify Login after insertion?

## editor
A locator is a rule for finding a user interface element. The first list starts with login. The second inserts an offer before it. Index zero means the first entry.

## setup
Python three point thirteen is the baseline. Open the lesson folder in a clean editor. The file named demo dot py contains the model. No external packages are needed.

## run
In the terminal, enter python3 demo.py.

## result
The first index selects login before insertion and promo afterwards. The identifier lookup still finds exactly one login entry in both lists. A real app must also maintain unique identifiers.

## recap
Compare that result with your prediction. The result establishes the rule for these inputs only. It does not establish native mobile behavior.

## exercise
Change one input, predict what will happen, and run the same command again. Check the output against the rule. Restore the original input.
