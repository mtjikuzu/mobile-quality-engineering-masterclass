"""Bounded teaching model, not a native mobile test."""
def go_home(platform):
    actions={"Android":"system back","iOS":"UI back control"}
    if platform not in actions: raise ValueError("unsupported platform")
    return actions[platform],"Home"
for platform in ("Android","iOS","Other"):
    try:
        action,outcome=go_home(platform); assert outcome=="Home"; print(platform,action,outcome)
    except ValueError as error: print(platform,str(error))
