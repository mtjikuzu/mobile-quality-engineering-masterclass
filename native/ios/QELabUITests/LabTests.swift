import XCTest
final class LabTests: XCTestCase {
 private func login(_ app: XCUIApplication) { app.launch(); app.textFields["username"].tap(); app.textFields["username"].typeText("student"); app.secureTextFields["password"].tap(); app.secureTextFields["password"].typeText("demo"); app.buttons["sign_in"].tap() }
 func testValidLogin() { let app=XCUIApplication(); login(app); XCTAssertEqual(app.staticTexts["status"].label,"Home") }
 func testOfflineFixture() { let app=XCUIApplication(); login(app); app.buttons["offline"].tap(); app.buttons["load"].tap(); XCTAssertEqual(app.staticTexts["status"].label,"Unavailable") }
 func testDelayedLoad() { let app=XCUIApplication(); login(app); app.buttons["load"].tap(); let ready=NSPredicate(format:"label == %@", "Ready"); expectation(for:ready,evaluatedWith:app.staticTexts["status"]); waitForExpectations(timeout:5) }
 func testSavedState() { let app=XCUIApplication(); login(app); app.buttons["save"].tap(); app.buttons["offer"].tap(); XCTAssertEqual(app.staticTexts["status"].label,"Saved") }
}
