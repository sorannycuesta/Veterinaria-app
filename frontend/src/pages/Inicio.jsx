import { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import api from "../api/client.js";
import { useAuth } from "../context/AuthContext.jsx";

export default function Inicio() {
  const { usuario } = useAuth();
  const [resumen, setResumen] = useState({ citas: 0, mascotas: 0, alertas: 0 });

  // useEffect: carga los datos del resumen al montar el componente
  useEffect(() => {
    Promise.all([api.get("/citas"), api.get("/mascotas"), api.get("/inventario")]).then(([c, m, i]) => {
      setResumen({
        citas: c.data.filter((x) => x.estado === "pendiente").length,
        mascotas: m.data.length,
        alertas: i.data.filter((p) => p.alerta).length,
      });
    });
  }, []);

  return (
    <>
      <h1>Hola, {usuario?.nombre} 👋</h1>
      <div className="grid">
        <Link to="/citas" className="card stat"><span>{resumen.citas}</span>Citas pendientes</Link>
        <Link to="/mascotas" className="card stat"><span>{resumen.mascotas}</span>Mascotas registradas</Link>
        <Link to="/inventario" className="card stat"><span>{resumen.alertas}</span>Productos con alerta</Link>
      </div>
    </>
  );
}
