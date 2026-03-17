export default function JobCard({ job, children }) {
  return (
    <div style={{ border: "1px solid gray", padding: "10px", margin: "10px" }}>
      <h4>{job.title}</h4>
      <p>{job.location}</p>
      {children}
    </div>
  );
}
