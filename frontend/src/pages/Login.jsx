import { useState } from "react";
import { Navigate, useNavigate } from "react-router-dom";
import { useAuth } from "../context/AuthContext.jsx";
import { mensajeDeError } from "../api/client.js";

export default function Login() {
  const { login, autenticado } = useAuth();
  const navigate = useNavigate();
  // useState: estado local del formulario
  const [email, setEmail] = useState("admin@vet.com");
  const [password, setPassword] = useState("admin123");
  const [error, setError] = useState("");
  const [cargando, setCargando] = useState(false);

  if (autenticado) return <Navigate to="/" replace />;

  const enviar = async (e) => {
    e.preventDefault();
    setError("");
    setCargando(true);
    try {
      await login(email, password);
      navigate("/");
    } catch (err) {
      setError(mensajeDeError(err));
    } finally {
      setCargando(false);
    }
  };

  return (
    <div className="login-wrap">
      <form className="card login" onSubmit={enviar}>
        <h1>🐾 Clínica Veterinaria</h1>
        <p className="muted">Inicia sesión para continuar</p>
        <label>Correo
          <input type="email" value={email} onChange={(e) => setEmail(e.target.value)} required />
        </label>
        <label>Contraseña
          <input type="password" value={password} onChange={(e) => setPassword(e.target.value)} required />
        </label>
        {error && <p className="error">{error}</p>}
        <button disabled={cargando}>{cargando ? "Ingresando..." : "Ingresar"}</button>
        <p className="muted small">Demo: admin@vet.com / admin123</p>
      </form>
    </div>
  );
}
