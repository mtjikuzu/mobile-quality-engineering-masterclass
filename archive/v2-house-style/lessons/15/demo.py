"""Bounded teaching model, not a native mobile test."""
for order in (("A","B"),("B","A")):
    account={}
    for user in order: account["owner"]=user
    print(order,"A assertion",account["owner"]=="A")
    isolated={u:{"owner":u} for u in order}
    print("isolated A assertion",isolated["A"]["owner"]=="A")
