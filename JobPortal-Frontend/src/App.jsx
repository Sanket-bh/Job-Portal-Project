import { AuthProvider, useAuth } from "./auth/AuthContext";
import Login from "./pages/Login";
import Register from "./pages/Register";
import AdminDashboard from "./pages/admin/AdminDashboard";
import RecruiterDashboard from "./pages/recruiter/RecruiterDashboard";
import JobSeekerDashboard from "./pages/jobseeker/JobSeekerDashboard";
import { useState } from "react";

function MainApp() {
  const { user } = useAuth();
  const [showRegister, setShowRegister] = useState(false);

  if (!user) {
    return showRegister ?
      <Register setShowRegister={setShowRegister} /> :
      <Login setShowRegister={setShowRegister} />;
  }

  if (user.role === "ADMIN") return <AdminDashboard />;
  if (user.role === "RECRUITER") return <RecruiterDashboard />;
  if (user.role === "JOB_SEEKER") return <JobSeekerDashboard />;
}

function App() {
  return (
    <AuthProvider>
      <MainApp />
    </AuthProvider>
  );
}

export default App;
