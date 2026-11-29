import { useEffect, useState } from "react";
import api, { mensajeDeError } from "../api/client.js";

const vacio = { nombre: "", especie: "", raza: "", propietario: "" };

export default function Mascotas() {
  const [mascotas, setMascotas] = useState([]);
  const [form, setForm] = useState(vacio);
  const [error, setError] = useState("");

  useEffect(() => {
    api.get("/mascotas").then((r) => setMascotas(r.data));
  }, []);

  const cambiar = (e) => setForm({ ...form, [e.target.name]: e.target.value });

  const guardar = async (e) => {
    e.preventDefault();
    setError("");
    try {
      const { data } = await api.post("/mascotas", form);
      setMascotas((prev) => [...prev, data]);
      setForm(vacio);
    } catch (err) {
      setError(mensajeDeError(err));
    }
  };

  return (
    <>
      <h1>Mascotas</h1>
      <form className="card form-row" onSubmit={guardar}>
        <input name="nombre" placeholder="Nombre" value={form.nombre} onChange={cambiar} required />
        <input name="especie" placeholder="Especie" value={form.especie} onChange={cambiar} required />
        <input name="raza" placeholder="Raza" value={form.raza} onChange={cambiar} />
        <input name="propietario" placeholder="Propietario" value={form.propietario} onChange={cambiar} required />
        <button>Registrar</button>
      </form>
      {error && <p className="error">{error}</p>}
      <div className="card table-wrap">
        <table>
          <thead><tr><th>Nombre</th><th>Especie</th><th>Raza</th><th>Propietario</th></tr></thead>
          <tbody>
            {mascotas.map((m) => (
              <tr key={m.id}><td>{m.nombre}</td><td>{m.especie}</td><td>{m.raza}</td><td>{m.propietario}</td></tr>
            ))}
          </tbody>
        </table>
      </div>
    </>
  );
}
