import { useState } from "react";

const API_BASE_URL = import.meta.env.VITE_API_BASE_URL;

function App() {
  const [ticket, setTicket] = useState(null);
  const [error, setError] = useState("");

  async function getTicket() {
    setError("");
    setTicket(null);

    try {
      const response = await fetch(`${API_BASE_URL}/tickets/1`);
      if (!response.ok) throw new Error(`HTTP Error ${response.status}`);

      const data = await response.json();

      setTicket(data);
    } catch (err) {
      setError(err.message);
    }
  }
  return (
    <>
      <main className="p-4">
        <h1>KodaStore</h1>
        <button onClick={getTicket}>Get Ticket</button>
        {error && <p className="text-red-500">{error}</p>}

        {ticket && <pre>{JSON.stringify(ticket, null, 2)}</pre>}
      </main>
    </>
  );
}

export default App;
