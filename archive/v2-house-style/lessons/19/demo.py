"""Bounded teaching model, not a native mobile test."""
candidates=[("delete","button","deleted"),("save","button","saved")]
for identity,role,outcome in candidates:
    acceptable=(identity,role,outcome)==("save","button","saved")
    print(identity,"review candidate" if acceptable else "reject")
print("original failure retained:",True)
