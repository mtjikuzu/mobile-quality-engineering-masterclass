"""Bounded teaching model, not a native mobile test."""
cases=["playback","download","watchlist"]
for mode in ("repeated UI setup","isolated prebuilt fixture"):
    setup=sum(3 if mode.startswith("repeated") else 1 for _ in cases)
    print(mode,"setup operations",setup,"assertions",len(cases))
