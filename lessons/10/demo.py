"""Bounded teaching model, not a native mobile test."""
position=42
before=position
for action in ("background","return"):
    if action=="background": position=0 # deliberately injected model fault
    print(action,"position",position)
print("preserved:",position==before)
