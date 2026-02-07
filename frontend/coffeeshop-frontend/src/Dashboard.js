import { useEffect, useState } from "react";
import "./App.css";
import {
  placeOrder,
  getQueue,
  getBaristas,
  getCompletedOrders,
} from "./api/api";

function Dashboard() {
  const [queue, setQueue] = useState([]);
  const [baristas, setBaristas] = useState([]);
  const [completed, setCompleted] = useState([]);

  const refresh = async () => {
    try {
      const q = await getQueue();
      const b = await getBaristas();
      const c = await getCompletedOrders();

      setQueue(Array.isArray(q) ? q : []);
      setBaristas(Array.isArray(b) ? b : []);
      setCompleted(Array.isArray(c) ? c : []);
    } catch (e) {
      console.error("Refresh failed", e);
    }
  };

  useEffect(() => {
    refresh();
    const interval = setInterval(refresh, 2000);
    return () => clearInterval(interval);
  }, []);

  const order = async (drink, gold) => {
    await placeOrder(drink, gold);
    refresh();
  };

  return (
    <div className="container">
      <h2>📋 Menu</h2>

      <div className="menu-grid">
        {[
          { type: "COLD_BREW", name: "Cold Brew", time: 1, price: 120 },
          { type: "ESPRESSO", name: "Espresso", time: 2, price: 150 },
          { type: "AMERICANO", name: "Americano", time: 2, price: 140 },
          { type: "CAPPUCCINO", name: "Cappuccino", time: 4, price: 180 },
          { type: "LATTE", name: "Latte", time: 4, price: 200 },
          { type: "SPECIALTY", name: "Specialty (Mocha)", time: 6, price: 250 },
        ].map((d) => (
          <div className="menu-card" key={d.type}>
            <h3>{d.name}</h3>
            <p>⏱ {d.time} min</p>
            <p>💰 ₹{d.price}</p>
            <button onClick={() => order(d.type, false)}>Order</button>
            <button onClick={() => order(d.type, true)}>Order (Gold)</button>
          </div>
        ))}
      </div>

      <h2>🧾 Queue (Waiting)</h2>
      {queue.length === 0 ? (
        <p>No waiting orders</p>
      ) : (
        queue.map((o, idx) => (
          <div className="card" key={o.orderId || idx}>
            <span>
              Order {(o.orderId || o.id || "N/A").toString().slice(0, 6)} —{" "}
              {o.drink || "UNKNOWN"}
            </span>
            <span className="badge">
              Priority {o.priorityScore ?? 0}
            </span>
          </div>
        ))
      )}

      <h2>👨‍🍳 Baristas</h2>
      {baristas.map((b, idx) => (
        <div className="card" key={b.baristaId || idx}>
          <span>{b.baristaId || `B${idx + 1}`}</span>
          <span className={b.busy ? "busy" : "free"}>
            {b.busy ? "Busy" : "Free"}
          </span>
        </div>
      ))}

      <h2>✅ Completed Orders</h2>
      {completed.length === 0 ? (
        <p>No completed orders yet</p>
      ) : (
        completed.map((o, idx) => (
          <div className="card" key={o.orderId || idx}>
            Order {(o.orderId || o.id || "N/A").toString().slice(0, 6)} ✅
          </div>
        ))
      )}
    </div>
  );
}

export default Dashboard;
