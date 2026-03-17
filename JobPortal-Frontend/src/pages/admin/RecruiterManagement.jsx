import { useEffect, useState } from "react";
import API from "../../api/axiosConfig";

export default function RecruiterManagement() {

  const [recruiters, setRecruiters] = useState([]);

  const loadRecruiters = async () => {
    try {
      const res = await API.get("/admin/recruiters");
      setRecruiters(res.data);
    } catch (err) {
      console.error(err);
    }
  };

  useEffect(() => {
    loadRecruiters();
  }, []);

  const approve = async (id) => {
    await API.put(`/admin/recruiter/${id}/approve`);
    loadRecruiters();
  };

  const block = async (id) => {
    await API.put(`/admin/recruiter/${id}/block`);
    loadRecruiters();
  };

  return (
    <div>
      <h2>Recruiters</h2>

      {recruiters.length === 0 && <p>No recruiters found</p>}

      {recruiters.map(r => (
        <div
          key={r.id}
          style={{ border: "1px solid gray", padding: "10px", margin: "10px" }}
        >
          <p><strong>Email:</strong> {r.email}</p>
          <p><strong>Status:</strong> {r.active ? "Approved" : "Pending"}</p>

          {!r.active && (
            <button onClick={() => approve(r.id)}>
              Approve
            </button>
          )}

          {r.active && (
            <button onClick={() => block(r.id)}>
              Block
            </button>
          )}
        </div>
      ))}
    </div>
  );
}

