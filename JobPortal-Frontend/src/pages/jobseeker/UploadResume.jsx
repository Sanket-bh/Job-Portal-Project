import { useState, useEffect } from "react";
import API from "../../api/axiosConfig";

export default function UploadResume() {

  const [file, setFile] = useState(null);
  const [uploadedFileName, setUploadedFileName] = useState(null);
  const [previewUrl, setPreviewUrl] = useState(null);
  const [showModal, setShowModal] = useState(false);

  // 🔥 Auto load resume info
  useEffect(() => {
    const fetchResume = async () => {
      try {
        const res = await API.get("/user/resume");

        if (res.data) {
          setUploadedFileName(res.data);
        }
      } catch (err) {
        console.log("No resume found");
      }
    };

    fetchResume();
  }, []);

  // ✅ Upload Resume
  const handleUpload = async () => {
    if (!file) {
      alert("Please select a file");
      return;
    }

    const formData = new FormData();
    formData.append("resume", file);

    try {
      await API.post("/user/upload-resume", formData, {
        headers: { "Content-Type": "multipart/form-data" }
      });

      alert("Resume uploaded successfully");
      setUploadedFileName(file.name);
      setFile(null);

    } catch (err) {
      alert(err.response?.data || "Upload failed");
    }
  };

  // 🗑 Delete Resume
  const handleDelete = async () => {
    try {
      await API.delete("/user/delete-resume");

      alert("Resume deleted");
      setUploadedFileName(null);

    } catch (err) {
      alert(err.response?.data || "Delete failed");
    }
  };

  // 📄 Preview Resume (Modal Instead of New Tab)
  const handlePreview = async () => {
    try {
      const response = await API.get(
        "/user/resume/preview",
        { responseType: "blob" }
      );

      const fileBlob = new Blob([response.data], { type: "application/pdf" });
      const fileURL = URL.createObjectURL(fileBlob);

      setPreviewUrl(fileURL);
      setShowModal(true);

    } catch (err) {
      alert("Failed to load resume");
    }
  };

  // ⬇ Download Resume
  const handleDownload = async () => {
    try {
      const response = await API.get(
        "/user/resume/download",
        { responseType: "blob" }
      );

      const fileBlob = new Blob([response.data], { type: "application/pdf" });
      const url = URL.createObjectURL(fileBlob);

      const link = document.createElement("a");
      link.href = url;
      link.download = uploadedFileName || "resume.pdf";
      link.click();

    } catch (err) {
      alert("Download failed");
    }
  };

  return (
    <div style={{ padding: "20px" }}>

      <h2>Upload Resume</h2>

      {uploadedFileName ? (
        <div style={{
          border: "1px solid #ccc",
          padding: "15px",
          borderRadius: "8px"
        }}>
          <p><strong>Uploaded Resume:</strong> {uploadedFileName}</p>

          <button
            onClick={handlePreview}
            style={{ marginRight: "10px" }}
          >
            Preview
          </button>

          <button
            onClick={handleDownload}
            style={{ marginRight: "10px" }}
          >
            Download
          </button>

          <button onClick={handleDelete}>
            Delete
          </button>
        </div>
      ) : (
        <>
          <input
            type="file"
            accept="application/pdf"
            onChange={(e) => setFile(e.target.files[0])}
          />
          <br /><br />
          <button onClick={handleUpload}>
            Upload Resume
          </button>
        </>
      )}

      {/* 📄 Resume Preview Modal */}
      {showModal && (
        <div style={{
          position: "fixed",
          top: 0,
          left: 0,
          width: "100vw",
          height: "100vh",
          background: "rgba(0,0,0,0.6)",
          display: "flex",
          justifyContent: "center",
          alignItems: "center"
        }}>
          <div style={{
            width: "80%",
            height: "90%",
            background: "#fff",
            padding: "20px",
            borderRadius: "10px"
          }}>

            <button
              onClick={() => setShowModal(false)}
              style={{
                float: "right",
                marginBottom: "10px"
              }}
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
