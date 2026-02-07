const BASE_URL = "http://localhost:8081/api";

/* ================= PLACE ORDER ================= */
export async function placeOrder(drink, gold) {
  const res = await fetch(
    `${BASE_URL}/order?drink=${drink}&gold=${gold}`,
    { method: "POST" }
  );

  if (!res.ok) {
    throw new Error("Failed to place order");
  }

  return res.json();
}

/* ================= QUEUE ================= */
export async function getQueue() {
  const res = await fetch(`${BASE_URL}/queue`);
  if (!res.ok) return [];
  return res.json();
}

/* ================= BARISTAS ================= */
export async function getBaristas() {
  const res = await fetch(`${BASE_URL}/baristas`);
  if (!res.ok) return [];
  return res.json();
}

/* ================= COMPLETED ================= */
export async function getCompletedOrders() {
  const res = await fetch(`${BASE_URL}/completed`);
  if (!res.ok) return [];
  return res.json();
}

/* ================= STATS ================= */
export async function getStats() {
  const res = await fetch(`${BASE_URL}/stats`);
  if (!res.ok) return [];
  return res.json();
}
