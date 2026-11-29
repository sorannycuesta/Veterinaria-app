import { Routes, Route, Navigate } from "react-router-dom";
import ProtectedRoute from "./components/ProtectedRoute.jsx";
import Navbar from "./components/Navbar.jsx";
import Login from "./pages/Login.jsx";
import Inicio from "./pages/Inicio.jsx";
import Citas from "./pages/Citas.jsx";
import Mascotas from "./pages/Mascotas.jsx";
import Inventario from "./pages/Inventario.jsx";

function Layout({ children }) {
  return (
    <>
      <Navbar />
      <main className="container">{children}</main>
    </>
  );
}

export default function App() {
  return (
    <Routes>
      <Route path="/login" element={<Login />} />
      {/* Rutas privadas anidadas bajo ProtectedRoute */}
      <Route element={<ProtectedRoute />}>
        <Route path="/" element={<Layout><Inicio /></Layout>} />
        <Route path="/citas" element={<Layout><Citas /></Layout>} />
        <Route path="/mascotas" element={<Layout><Mascotas /></Layout>} />
        <Route path="/inventario" element={<Layout><Inventario /></Layout>} />
      </Route>
      <Route path="*" element={<Navigate to="/" replace />} />
    </Routes>
  );
}
