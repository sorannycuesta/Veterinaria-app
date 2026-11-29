import { createContext, useContext, useReducer } from "react";
import api from "../api/client.js";

// 1) Context API: contenedor de la sesión compartido por toda la aplicación
const AuthContext = createContext(null);

// 2) useReducer: transiciones de estado de la sesión
const estadoInicial = {
  usuario: JSON.parse(localStorage.getItem("usuario") || "null"),
  token: localStorage.getItem("token"),
};

function authReducer(state, action) {
  switch (action.type) {
    case "LOGIN":
      return { usuario: action.usuario, token: action.token };
    case "LOGOUT":
      return { usuario: null, token: null };
    default:
      return state;
  }
}

export function AuthProvider({ children }) {
  const [state, dispatch] = useReducer(authReducer, estadoInicial);

  const login = async (email, password) => {
    const { data } = await api.post("/auth/login", { email, password }); // petición con Axios
    localStorage.setItem("token", data.token);
    localStorage.setItem("usuario", JSON.stringify(data.usuario));
    dispatch({ type: "LOGIN", usuario: data.usuario, token: data.token });
  };

  const logout = () => {
    localStorage.removeItem("token");
    localStorage.removeItem("usuario");
    dispatch({ type: "LOGOUT" });
  };

  return (
    <AuthContext.Provider value={{ ...state, login, logout, autenticado: Boolean(state.token) }}>
      {children}
    </AuthContext.Provider>
  );
}

// 3) useContext: hook personalizado para consumir el contexto
export function useAuth() {
  const ctx = useContext(AuthContext);
  if (!ctx) throw new Error("useAuth debe usarse dentro de <AuthProvider>");
  return ctx;
}
