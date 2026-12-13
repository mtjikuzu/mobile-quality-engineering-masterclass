"""Bounded teaching model, not a native mobile test."""
for ready in (1,6):
    fixed=5
    observed=next((t for t in range(11) if t>=ready),None)
    print("ready tick",ready,"fixed succeeds",fixed>=ready,"condition tick",observed)
print("condition timeout:",next((t for t in range(11) if t>=12),None) is None)
