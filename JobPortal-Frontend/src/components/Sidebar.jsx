export default function Sidebar({ options, setActive }) {
  return (
    <div style={{ width: "220px", background: "#eee", padding: "20px" }}>
      {options.map((opt) => (
        <div key={opt} onClick={() => setActive(opt)} style={{ margin: "10px 0", cursor: "pointer" }}>
          {opt}
        </div>
      ))}
    </div>
  );
}
