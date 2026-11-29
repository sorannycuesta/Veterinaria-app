import { NavLink, useNavigate } from "react-router-dom";
import { useAuth } from "../context/AuthContext.jsx";

export default function Navbar() {
  const { usuario, logout } = useAuth();
  const navigate = useNavigate();

  const salir = () => {
    logout();
    navigate("/login");
  };

  return (
    <header className="navbar">
      <strong>🐾 Clínica Veterinaria</strong>
      <nav>
        <NavLink to="/" end>Inicio</NavLink>
        <NavLink to="/citas">Citas</NavLink>
        <NavLink to="/mascotas">Mascotas</NavLink>
        <NavLink to="/inventario">Inventario</NavLink>
      </nav>
      <div className="user">
        <span>{usuario?.nombre}</span>
        <button onClick={salir}>Salir</button>
      </div>
    </header>
  );
}
