import { useEffect, useState } from "react";
import API from "../../api/axiosConfig";

export default function Stats() {
  const [stats, setStats] = useState({});

  useEffect(() => {
    API.get("/admin/stats").then(res => setStats(res.data));
  }, []);

  return <pre>{JSON.stringify(stats, null, 2)}</pre>;
}
