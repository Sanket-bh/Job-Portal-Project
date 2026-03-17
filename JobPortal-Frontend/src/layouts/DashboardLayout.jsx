import Sidebar from "../components/Sidebar";
import Navbar from "../components/Navbar";

export default function DashboardLayout({ options, active, setActive, children }) {
  return (
    <div style={{ display: "flex" }}>
      <Sidebar options={options} setActive={setActive} />
      <div style={{ flex: 1 }}>
        <Navbar />
        <div style={{ padding: "20px" }}>
          {children}
        </div>
      </div>
    </div>
  );
}
