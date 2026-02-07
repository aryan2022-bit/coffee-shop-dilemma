import { useEffect, useState } from "react";
import { getStats } from "./api/api";
import "./App.css";

function StatsPage() {
  const [stats, setStats] = useState([]);
  const [error, setError] = useState("");

  useEffect(() => {
    async function loadStats() {
      try {
        const data = await getStats();

        console.log("RAW STATS RESPONSE:", data);

        // 🔥 NORMALIZE EVERYTHING TO ARRAY
        if (Array.isArray(data)) {
          setStats(data);
        } else if (Array.isArray(data.results)) {
          setStats(data.results);
        } else if (Array.isArray(data.stats)) {
          setStats(data.stats);
        } else {
          setStats([]);
        }
      } catch (e) {
        setError("Failed to load stats");
      }
    }

    loadStats();
  }, []);

  return (
    <div className="container">
      <h1>📊 Peak Hour Simulation Stats</h1>

      {error && <p className="error">{error}</p>}

      {stats.length === 0 ? (
        <p>No stats available</p>
      ) : (
        <table className="stats-table">
          <thead>
            <tr>
              <th>Test Case</th>
              <th>Avg Wait (min)</th>
              <th>B1</th>
              <th>B2</th>
              <th>B3</th>
              <th>Complaints</th>
            </tr>
          </thead>
          <tbody>
            {stats.map((s, index) => (
              <tr key={index}>
                <td>{index + 1}</td>
                <td>{Number(s.avgWait).toFixed(2)}</td>
                <td>{Number(s.b1).toFixed(2)}</td>
                <td>{Number(s.b2).toFixed(2)}</td>
                <td>{Number(s.b3).toFixed(2)}</td>
                <td>{s.complaints}</td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );
}

export default StatsPage;
