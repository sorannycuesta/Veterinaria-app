import { useEffect, useReducer, useState } from "react";
import api, { mensajeDeError } from "../api/client.js";

// useReducer: maneja la lista de citas con acciones claras
function citasReducer(state, action) {
  switch (action.type) {
    case "CARGAR":
      return action.citas;
    case "AGREGAR":
      return [...state, action.cita];
    case "ACTUALIZAR":
      return state.map((c) => (c.id === action.cita.id ? action.cita : c));
    case "ELIMINAR":
      return state.filter((c) => c.id !== action.id);
    default:
      return state;
  }
}

const vacio = { mascotaId: "", fecha: "", hora: "", motivo: "" };

export default function Citas() {
  const [citas, dispatch] = useReducer(citasReducer, []);
  const [mascotas, setMascotas] = useState([]);
  const [form, setForm] = useState(vacio);
  const [error, setError] = useState("");

  useEffect(() => {
    api.get("/citas").then((r) => dispatch({ type: "CARGAR", citas: r.data }));
    api.get("/mascotas").then((r) => setMascotas(r.data));
  }, []);

  const cambiar = (e) => setForm({ ...form, [e.target.name]: e.target.value });

  const agendar = async (e) => {
    e.preventDefault();
    setError("");
    try {
      const { data } = await api.post("/citas", form);
      dispatch({ type: "AGREGAR", cita: data });
      setForm(vacio);
    } catch (err) {
      setError(mensajeDeError(err));
    }
  };

  const cambiarEstado = async (id, estado) => {
    const { data } = await api.patch(`/citas/${id}`, { estado });
    dispatch({ type: "ACTUALIZAR", cita: data });
  };

  const eliminar = async (id) => {
    await api.delete(`/citas/${id}`);
    dispatch({ type: "ELIMINAR", id });
  };

  return (
    <>
      <h1>Citas</h1>
      <form className="card form-row" onSubmit={agendar}>
        <select name="mascotaId" value={form.mascotaId} onChange={cambiar} required>
          <option value="">Mascota...</option>
          {mascotas.map((m) => <option key={m.id} value={m.id}>{m.nombre} ({m.propietario})</option>)}
        </select>
        <input type="date" name="fecha" value={form.fecha} onChange={cambiar} required />
        <input type="time" name="hora" value={form.hora} onChange={cambiar} required />
        <input name="motivo" placeholder="Motivo" value={form.motivo} onChange={cambiar} required />
        <button>Agendar</button>
      </form>
      {error && <p className="error">{error}</p>}

      <div className="card table-wrap">
        <table>
          <thead><tr><th>Mascota</th><th>Fecha</th><th>Hora</th><th>Motivo</th><th>Estado</th><th></th></tr></thead>
          <tbody>
            {citas.length === 0 && <tr><td colSpan="6" className="muted">No hay citas registradas</td></tr>}
            {citas.map((c) => (
              <tr key={c.id}>
                <td>{c.mascota}</td><td>{c.fecha}</td><td>{c.hora}</td><td>{c.motivo}</td>
                <td><span className={`badge ${c.estado}`}>{c.estado}</span></td>
                <td className="acciones">
                  {c.estado === "pendiente" && <button onClick={() => cambiarEstado(c.id, "atendida")}>Atender</button>}
                  {c.estado === "pendiente" && <button className="sec" onClick={() => cambiarEstado(c.id, "cancelada")}>Cancelar</button>}
                  <button className="peligro" onClick={() => eliminar(c.id)}>Eliminar</button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </>
  );
}
