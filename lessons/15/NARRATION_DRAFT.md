# Why Automated Tests Become Flaky and How to Fix Them

Word-for-word model-track draft. Native result sentences must be authored after native execution. Do not speak headings. Timing estimates are for planning only.

## goal
Enumerate two shared-state orderings and compare isolated accounts. We will use a small Python model to check the rule.

## theory
Flakiness is inconsistent test behavior under nominally equivalent conditions. Investigate synchronization, shared data, remote dependencies, unstable locators, device health and genuine app races. Preserve the initial failure.

## prediction
Can operation order change the result without changing the code?

## editor
A flaky test gives inconsistent outcomes under equivalent intended conditions. The model enumerates two possible orders in which users write to a shared account.

## setup
Python three point thirteen is the baseline. Open the lesson folder in a clean editor. The file named demo dot py contains the model. No external packages are needed.

## run
In the terminal, enter python3 demo.py.

## result
When A writes first, B overwrites the owner and A fails. When A writes last, A passes. Both isolated-account checks pass because neither user overwrites the other.

## recap
Compare that result with your prediction. The result establishes the rule for these inputs only. It does not establish native mobile behavior.

## exercise
Change one input, predict what will happen, and run the same command again. Check the output against the rule. Restore the original input.
