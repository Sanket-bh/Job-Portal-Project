import { useEffect, useState } from "react";
import API from "../../api/axiosConfig";
import { useAuth } from "../../auth/AuthContext";

export default function BrowseJobs() {
  const [jobs, setJobs] = useState([]);
  const { user } = useAuth();

  useEffect(() => {
    API.get("/jobs").then(res => setJobs(res.data));
  }, []);

const apply = async (jobId) => {
  try {
    await API.post("/applications/apply", { jobId });

    alert("Applied Successfully");

    // ✅ Remove job from list instantly
    setJobs(prev => prev.filter(job => job.id !== jobId));

  } catch (err) {
    alert(err.response?.data || "Error applying");
  }
};



const report = async (jobId) => {
  try {
    await API.put(`/applications/report/${jobId}`);
    alert("Reported Successfully");
  } catch (err) {
    alert(err.response?.data || "Error reporting");
  }
};


  return (
    <div>
      <h2>Browse Jobs</h2>

{jobs.map(job => (
  <div key={job.id} style={{ border: "1px solid gray", padding: "10px", margin: "10px" }}>
    <h3>{job.title}</h3>
    <p><strong>Description:</strong> {job.description}</p>
    <p><strong>Location:</strong> {job.location}</p>

    <button onClick={() => apply(job.id)}>Apply</button>
    <button onClick={() => report(job.id)}>Report</button>
  </div>
))}

    </div>
  );
}
