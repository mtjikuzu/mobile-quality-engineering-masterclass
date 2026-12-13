"""Bounded teaching model, not a native mobile test."""
checks={"unit":"commit","smoke":"commit","device regression":"nightly","exploration":"throughout","beta sweep":"release"}
for stage in ("commit","nightly","throughout","release"):
    print(stage, [x for x in checks if checks[x]==stage])
