"""Bounded teaching model, not a native mobile test."""
policy={"shared Android/iOS journey":"Appium","Android app-specific check":"Espresso","Apple UI interaction":"XCUIAutomation"}
for requirement, tool in policy.items(): print(requirement, "->", tool)
print("distinct tools:",len(set(policy.values())))
