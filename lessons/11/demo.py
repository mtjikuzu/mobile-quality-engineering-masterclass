"""Bounded teaching model, not a native mobile test."""
class LoginScreen:
    submit_id="login_v2"
    def login(self, elements): return self.submit_id in elements
for user in ("test-a","test-b"):
    assert LoginScreen().login({"login_v2"})
    print(user,"PASS")
print("mapping definitions:",1)
