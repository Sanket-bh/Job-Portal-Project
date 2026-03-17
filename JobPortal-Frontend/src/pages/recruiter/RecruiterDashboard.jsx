import { useState } from "react";
import DashboardLayout from "../../layouts/DashboardLayout";
import CreateJob from "./CreateJob";
import ViewJobs from "./ViewJobs";
import Applications from "./Applications";

export default function RecruiterDashboard() {
  const [active, setActive] = useState("CreateJob");

  return (
    <DashboardLayout
      options={["CreateJob", "ViewJobs", "Applications"]}
      active={active}
      setActive={setActive}
    >
      {active === "CreateJob" && <CreateJob />}
      {active === "ViewJobs" && <ViewJobs />}
      {active === "Applications" && <Applications />}
    </DashboardLayout>
  );
}
