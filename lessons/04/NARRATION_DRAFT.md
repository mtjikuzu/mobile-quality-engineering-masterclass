# How to Test Mobile Apps Under Poor Network Conditions

Word-for-word model-track draft. Native result sentences must be authored after native execution. Do not speak headings. Timing estimates are for planning only.

## goal
Check a toy transaction recovery mechanism for duplicate writes. We will use a small Python model to check the rule.

## theory
Bandwidth controls data throughput; latency controls delay. Disconnection and switching networks expose recovery and consistency problems. Test expected offline behavior, persistence and reconnection separately.

## prediction
If a response is lost, will repeating the same request create a second record?

## editor
A retry repeats a request. A key identifies the same intended transaction. The dictionary stores a record only if its key is absent.

## setup
Python three point thirteen is the baseline. Open the lesson folder in a clean editor. The file named demo dot py contains the model. No external packages are needed.

## run
In the terminal, enter python3 demo.py.

## result
The two submissions produce one stored record. The assertion checks that count. This models duplicate prevention but does not implement an actual network or database.

## recap
Compare that result with your prediction. The result establishes the rule for these inputs only. It does not establish native mobile behavior.

## exercise
Change one input, predict what will happen, and run the same command again. Check the output against the rule. Restore the original input.
