import { useAuth } from "../auth/AuthContext";

export default function Navbar() {
  const { logout } = useAuth();

  return (
    <div style={{ background: "#ddd", padding: "10px" }}>
      <button onClick={logout}>Logout</button>
    </div>
  );
}
