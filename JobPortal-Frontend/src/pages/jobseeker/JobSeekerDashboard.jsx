import { useState } from "react";
import DashboardLayout from "../../layouts/DashboardLayout";
import BrowseJobs from "./BrowseJobs";
import MyApplications from "./MyApplications";
import UploadResume from "./UploadResume";

export default function JobSeekerDashboard() {
  const [active, setActive] = useState("BrowseJobs");

  return (
    <DashboardLayout
      options={["BrowseJobs", "MyApplications", "UploadResume"]}
      active={active}
      setActive={setActive}
    >
      {active === "BrowseJobs" && <BrowseJobs />}
      {active === "MyApplications" && <MyApplications />}
      {active === "UploadResume" && <UploadResume />}
    </DashboardLayout>
  );
}
