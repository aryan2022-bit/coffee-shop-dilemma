import { Routes, Route, Link } from "react-router-dom";
import Dashboard from "./Dashboard";
import StatsPage from "./StatsPage";

function App() {
  return (
    <>
      <header className="top-bar">
        <h1>☕ Smart Coffee Shop Dashboard</h1>
        <Link to="/stats" className="stats-btn">
          📊 View Stats
        </Link>
      </header>

      <Routes>
        <Route path="/" element={<Dashboard />} />
        <Route path="/stats" element={<StatsPage />} />
      </Routes>
    </>
  );
}

export default App;
