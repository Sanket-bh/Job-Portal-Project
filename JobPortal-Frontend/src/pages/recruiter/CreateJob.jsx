import { useState } from "react";
import API from "../../api/axiosConfig";
import { useAuth } from "../../auth/AuthContext";

export default function CreateJob() {
  const { user } = useAuth();

  const [title, setTitle] = useState("");
  const [description, setDescription] = useState("");
  const [location, setLocation] = useState("");

  const handleCreate = async () => {
    try {
      await API.post("/recruiter/jobs", {
        title,
        description,
        location,
        recruiterEmail: user.email,
        company: "My Company"
      });

      alert("Job Created Successfully");
      setTitle("");
      setDescription("");
      setLocation("");
    } catch (err) {
      alert("Error creating job");
    }
  };

  return (
    <div>
      <h2>Create Job</h2>

      <input
        placeholder="Title"
        value={title}
        onChange={e => setTitle(e.target.value)}
      />

      <input
        placeholder="Description"
        value={description}
        onChange={e => setDescription(e.target.value)}
      />

      <input
        placeholder="Location"
        value={location}
        onChange={e => setLocation(e.target.value)}
      />

      <button onClick={handleCreate}>Post Job</button>
    </div>
  );
}
