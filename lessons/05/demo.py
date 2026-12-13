"""Bounded teaching model, not a native mobile test."""
routes={"Android":"UiAutomator2","iOS":"XCUITest"}
for platform in routes:
    capabilities={"platformName":platform,"appium:automationName":routes[platform]}
    print(capabilities)
