"""Bounded teaching model, not a native mobile test."""
required={"login","playback","watchlist","offline"}
for name,planned in (("initial",{"login"}),("revised",required.copy())):
    print(name,"missing",sorted(required-planned),"planned",len(required & planned),"of",len(required))
