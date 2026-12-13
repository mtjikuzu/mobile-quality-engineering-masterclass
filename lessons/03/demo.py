"""Bounded teaching model, not a native mobile test."""
sessions = {"A":35,"B":25,"C":20,"D":10,"E":10}
core=[]
for name in sorted(sessions,key=sessions.get,reverse=True):
    core.append(name)
    if sum(sessions[x] for x in core)/sum(sessions.values()) >= .8: break
print("core:", core)
print("session share:", sum(sessions[x] for x in core), "/", sum(sessions.values()))
print("with risk sentinel:", core+["D"])
