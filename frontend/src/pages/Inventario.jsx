import { useEffect, useState } from "react";
import api from "../api/client.js";

export default function Inventario() {
  const [productos, setProductos] = useState([]);

  useEffect(() => {
    api.get("/inventario").then((r) => setProductos(r.data));
  }, []);

  return (
    <>
      <h1>Inventario</h1>
      <div className="card table-wrap">
        <table>
          <thead><tr><th>Producto</th><th>Existencias</th><th>Mínimo</th><th>Vence</th><th>Estado</th></tr></thead>
          <tbody>
            {productos.map((p) => (
              <tr key={p.id}>
                <td>{p.producto}</td><td>{p.existencias}</td><td>{p.minimo}</td><td>{p.vence}</td>
                <td><span className={`badge ${p.alerta ? "cancelada" : "atendida"}`}>{p.alerta ? "Stock bajo" : "Normal"}</span></td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </>
  );
}
