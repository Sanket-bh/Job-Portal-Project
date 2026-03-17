import { useState } from "react";
import API from "../api/axiosConfig";

export default function Register({ setShowRegister }) {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [role, setRole] = useState("JOB_SEEKER");

  const register = async () => {
    await API.post("/auth/register", { email, password, role });
    alert("Registered Successfully");
    setShowRegister(false);
  };

  return (
    <div>
      <h2>Register</h2>
      <input placeholder="Email" onChange={e => setEmail(e.target.value)} />
      <input type="password" onChange={e => setPassword(e.target.value)} />
      <select onChange={e => setRole(e.target.value)}>
        <option value="JOB_SEEKER">Job Seeker</option>
        <option value="RECRUITER">Recruiter</option>
      </select>
      <button onClick={register}>Register</button>
    </div>
  );
}
