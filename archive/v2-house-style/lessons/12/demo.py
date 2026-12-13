"""Bounded teaching model, not a native mobile test."""
before=[("login","Log in"),("help","Help")]
after=[("promo","Offer")]+before
for items in (before,after):
    matches=[x for x in items if x[0]=="login"]
    print("index 0:",items[0][0],"ID matches:",len(matches),matches[0][0])
assert len([x for x in after if x[0]=="login"])==1
