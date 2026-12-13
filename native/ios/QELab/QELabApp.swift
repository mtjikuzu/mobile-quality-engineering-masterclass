import SwiftUI
@main struct QELabApp: App { var body: some Scene { WindowGroup { LabView() } } }
struct LabView: View {
 @State private var username=""
 @State private var password=""
 @State private var signedIn=false
 @State private var status="Signed out"
 @State private var offline=false
 @State private var generation=0
 @AppStorage("saved") private var saved=false
 var body: some View {
  VStack(spacing: 16) {
   if !signedIn {
    TextField("Username", text:$username).textInputAutocapitalization(.never).accessibilityIdentifier("username")
    SecureField("Password", text:$password).accessibilityIdentifier("password")
    Button("Sign in") { if username=="student" && password=="demo" { signedIn=true; status="Home" } else { status="Invalid credentials" } }.accessibilityIdentifier("sign_in")
   } else {
    Button("Toggle offline fixture") { generation += 1; offline.toggle(); status=offline ? "Offline fixture" : "Online fixture" }.accessibilityIdentifier("offline")
    Button("Load") { generation += 1; let ticket=generation; if offline { status="Unavailable" } else { status="Loading"; DispatchQueue.main.asyncAfter(deadline:.now()+1.5) { if ticket==generation { status="Ready" } } } }.accessibilityIdentifier("load")
    Button("Save") { saved=true; status="Saved" }.accessibilityIdentifier("save")
    Button("Read saved state") { status=saved ? "Saved" : "Not saved" }.accessibilityIdentifier("offer")
    Button("Sign out") { generation += 1; signedIn=false; status="Signed out"; password="" }.accessibilityIdentifier("back")
   }
   Text(status).accessibilityIdentifier("status")
  }.padding().textFieldStyle(.roundedBorder)
 }
}
