import { useState } from "react";
import API from "../api/axiosConfig";
import { useAuth } from "../auth/AuthContext";

export default function Login({ setShowRegister }) {
  const { login } = useAuth();
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");

const handleLogin = async (e) => {
  e.preventDefault();

  try {
    const res = await API.post("/auth/login", {
      email,
      password,
    });

    const { token, email: userEmail, role } = res.data;

    // Store token
    localStorage.setItem("token", token);

    // Store user object
    localStorage.setItem(
      "user",
      JSON.stringify({
        email: userEmail,
        role: role,
      })
    );

    window.location.reload(); // refresh to load dashboard
  } catch (err) {
    alert(err.response?.data || "Login failed");
  }
};


  return (
    <div>
      <h2>Login</h2>
      <input placeholder="Email" onChange={e => setEmail(e.target.value)} />
      <input type="password" placeholder="Password" onChange={e => setPassword(e.target.value)} />
      <button onClick={handleLogin}>Login</button>
      <p onClick={() => setShowRegister(true)}>Register</p>
    </div>
  );
}
