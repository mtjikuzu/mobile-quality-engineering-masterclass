"""Bounded teaching model, not a native mobile test."""
records = {}
def submit(key):
    records.setdefault(key, {"status":"accepted"})
submit("order-1")
# Model a lost response, then retry with the same key.
submit("order-1")
print("stored records:", len(records))
assert len(records)==1
