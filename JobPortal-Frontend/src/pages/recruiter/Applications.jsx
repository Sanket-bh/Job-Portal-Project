import { useEffect, useState } from "react";
import API from "../../api/axiosConfig";

export default function Applications() {

  const [jobs, setJobs] = useState([]);
  const [selectedJobId, setSelectedJobId] = useState("");
  const [applications, setApplications] = useState([]);
  const [previewUrl, setPreviewUrl] = useState(null);
  const [showModal, setShowModal] = useState(false);

  // 🔹 Load Recruiter's Jobs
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

  // 🔹 Load Applications when job selected
  const loadApplications = async (jobId) => {
    try {
      const res = await API.get(`/recruiter/applications/job/${jobId}`);
      setApplications(res.data);
    } catch (err) {
      alert("Failed to load applications");
    }
  };

  // 🔹 When dropdown changes
  const handleJobSelect = (e) => {
    const jobId = e.target.value;
    setSelectedJobId(jobId);
    if (jobId) loadApplications(jobId);
  };

  // 🔹 Update Status
  const updateStatus = async (applicationId, status) => {
    try {
      await API.put(
        `/recruiter/applications/${applicationId}/status?status=${status}`
      );
      alert(`Application ${status}`);
      loadApplications(selectedJobId);
    } catch (err) {
      alert("Failed to update status");
    }
  };

  // 🔹 Resume Preview
  const previewResume = async (email) => {
    try {
      const response = await API.get(
        `/recruiter/resume/${email}`,
        { responseType: "blob" }
      );

      const fileBlob = new Blob([response.data], { type: "application/pdf" });
      const fileURL = URL.createObjectURL(fileBlob);

      setPreviewUrl(fileURL);
      setShowModal(true);

    } catch {
      alert("Resume not available");
    }
  };

  return (
    <div style={{ padding: "25px" }}>

      <h2 style={{ marginBottom: "20px" }}>View Applications</h2>

      {/* 🔽 Job Dropdown */}
      <select
        value={selectedJobId}
        onChange={handleJobSelect}
        style={{
          padding: "8px",
          marginBottom: "20px",
          width: "300px"
        }}
      >
        <option value="">Select Job</option>

        {jobs.map(job => (
          <option key={job.id} value={job.id}>
            {job.title}  ({new Date(job.createdAt || Date.now()).toLocaleDateString()})
          </option>
        ))}

      </select>

      {/* Applications */}
      {applications.length === 0 && selectedJobId && (
        <p>No applications for this job.</p>
      )}

      {applications.map(app => (
        <div
          key={app.applicationId}
          style={{
            border: "1px solid #ddd",
            borderRadius: "10px",
            padding: "20px",
            marginBottom: "20px",
            background: "#fff",
            boxShadow: "0 4px 10px rgba(0,0,0,0.05)"
          }}
        >

          <p><strong>Application ID:</strong> {app.applicationId}</p>
          <p><strong>Applicant:</strong> {app.applicantEmail}</p>
          <p><strong>Status:</strong> {app.status}</p>
          <p><strong>Match Score:</strong> {app.matchScore}%</p>

          {app.skillGap && (
            <p><strong>Skill Gap:</strong> {app.skillGap}</p>
          )}

          <div style={{ marginTop: "10px" }}>

            <button
              onClick={() => previewResume(app.applicantEmail)}
              style={{ marginRight: "10px" }}
            >
              View Resume
            </button>

            {app.status === "APPLIED" && (
              <>
                <button
                  onClick={() =>
                    updateStatus(app.applicationId, "SHORTLISTED")
                  }
                  style={{ marginRight: "10px" }}
                >
                  Shortlist
                </button>

                <button
                  onClick={() =>
                    updateStatus(app.applicationId, "REJECTED")
                  }
                >
                  Reject
                </button>
              </>
            )}

            {app.status !== "APPLIED" && (
              <span style={{
                marginLeft: "10px",
                fontWeight: "bold",
                color: "green"
              }}>
                Final Decision: {app.status}
              </span>
            )}

          </div>

        </div>
      ))}

      {/* Resume Modal */}
      {showModal && (
        <div style={{
          position: "fixed",
          inset: 0,
          background: "rgba(0,0,0,0.6)",
          display: "flex",
          justifyContent: "center",
          alignItems: "center"
        }}>
          <div style={{
            width: "80%",
            height: "90%",
            background: "#fff",
            borderRadius: "10px",
            padding: "15px"
          }}>
            <button
              onClick={() => setShowModal(false)}
              style={{ float: "right" }}
            >
              Close
            </button>

            <iframe
              src={previewUrl}
              width="100%"
              height="95%"
              title="Resume Preview"
            />
          </div>
        </div>
      )}

    </div>
  );
}
