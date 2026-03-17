import { useState } from "react";
import DashboardLayout from "../../layouts/DashboardLayout";
import Stats from "./Stats";
import FlaggedJobs from "./FlaggedJobs";
import RecruiterManagement from "./RecruiterManagement";

export default function AdminDashboard() {
  const [active, setActive] = useState("Stats");

  return (
    <DashboardLayout
      options={["Stats", "FlaggedJobs", "Recruiters"]}
      active={active}
      setActive={setActive}
    >
      {active === "Stats" && <Stats />}
      {active === "FlaggedJobs" && <FlaggedJobs />}
      {active === "Recruiters" && <RecruiterManagement />}
    </DashboardLayout>
  );
}
