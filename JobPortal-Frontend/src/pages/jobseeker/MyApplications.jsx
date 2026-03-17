import { useEffect, useState } from "react";
import API from "../../api/axiosConfig";
import { useAuth } from "../../auth/AuthContext";

export default function MyApplications() {
  const { user } = useAuth();
  const [apps, setApps] = useState([]);

  useEffect(() => {
    API.get(`/applications?userEmail=${user.email}`)
      .then(res => setApps(res.data));
  }, []);

  return (
    <div>
      <h2>My Applications</h2>

{apps.map(app => (
  <div key={app.applicationId}
       style={{
         border: "1px solid #ccc",
         padding: "15px",
         marginBottom: "15px",
         borderRadius: "8px",
         background: "#fafafa"
       }}>

    <h3>{app.jobTitle}</h3>
    <p><strong>Company:</strong> {app.companyName}</p>
    <p><strong>Location:</strong> {app.location}</p>
    <p><strong>Status:</strong> {app.status}</p>
    <p><strong>Match Score:</strong> {app.matchScore}%</p>

    {app.skillGap && (
      <p><strong>Skill Gap:</strong> {app.skillGap}</p>
    )}

    <p>
      <strong>Applied At:</strong>{" "}
      {new Date(app.appliedAt).toLocaleString()}
    </p>

  </div>
))}

    </div>
  );
}
