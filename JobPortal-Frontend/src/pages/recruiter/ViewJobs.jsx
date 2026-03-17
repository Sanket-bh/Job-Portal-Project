import { useEffect, useState } from "react";
import API from "../../api/axiosConfig";

export default function ViewJobs() {

  const [jobs, setJobs] = useState([]);

  useEffect(() => {
    fetchJobs();
  }, []);

  const fetchJobs = async () => {
    try {
      const res = await API.get("/recruiter/jobs");
      setJobs(res.data);
    } catch (err) {
      alert("Failed to load jobs");
    }
  };

  return (
    <div style={{ padding: "25px" }}>

      <h2 style={{ marginBottom: "20px" }}>Your Jobs</h2>

      {jobs.length === 0 && (
        <p>No jobs posted yet.</p>
      )}

      {jobs.map(job => (
        <div
          key={job.id}
          style={{
            border: "1px solid #ddd",
            borderRadius: "10px",
            padding: "20px",
            marginBottom: "20px",
            backgroundColor: "#ffffff",
            boxShadow: "0 4px 10px rgba(0,0,0,0.05)"
          }}
        >

          <h3 style={{ marginBottom: "5px" }}>
            {job.title}
          </h3>

          <p style={{ color: "#666", marginBottom: "10px" }}>
            📍 {job.location}
          </p>

          <p style={{
            background: "#f5f5f5",
            padding: "10px",
            borderRadius: "6px"
          }}>
            {job.description}
          </p>

          <div style={{ marginTop: "15px" }}>

            <span style={{
              background: "#e3f2fd",
              padding: "5px 10px",
              borderRadius: "20px",
              marginRight: "10px",
              fontSize: "13px"
            }}>
              Status: {job.status || "OPEN"}
            </span>

            <span style={{
              background: "#fff3cd",
              padding: "5px 10px",
              borderRadius: "20px",
              fontSize: "13px"
            }}>
              Spam: {job.spamStatus || "CLEAN"}
            </span>

          </div>

        </div>
      ))}

    </div>
  );
}
