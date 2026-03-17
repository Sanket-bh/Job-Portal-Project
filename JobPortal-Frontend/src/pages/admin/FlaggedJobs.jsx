import { useEffect, useState } from "react";
import API from "../../api/axiosConfig";

export default function FlaggedJobs() {

  const [jobs, setJobs] = useState([]);

  const loadFlaggedJobs = async () => {
    try {
      const res = await API.get("/admin/jobs/flagged");
      setJobs(res.data);
    } catch (err) {
      alert(err.response?.data || "Error loading flagged jobs");
    }
  };

  useEffect(() => {
    loadFlaggedJobs();
  }, []);

  const deleteJob = async (id) => {
    try {
      await API.delete(`/admin/jobs/${id}`);
      alert("Job deleted");
      loadFlaggedJobs(); // refresh after delete
    } catch (err) {
      alert(err.response?.data || "Delete failed");
    }
  };

return jobs.map(job => (
  <div key={job.jobId} style={{ border: "1px solid gray", padding: "10px", margin: "10px" }}>
    
    <p><strong>Title:</strong> {job.jobTitle}</p>
    <p><strong>Company:</strong> {job.companyName}</p>
    <p><strong>Status:</strong> {job.spamStatus}</p>

    <button onClick={() => API.delete(`/admin/jobs/${job.jobId}`)}>
      Delete
    </button>

  </div>
));

}
