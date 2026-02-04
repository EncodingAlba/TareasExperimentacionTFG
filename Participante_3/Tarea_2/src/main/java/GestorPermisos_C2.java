

public class GestorPermisos_C2 {



        public String obtenerNivelAcceso(String rol, int antiguedad, boolean estaActivo) {
            // Guard clauses: invalidaciones lo antes posible
            if (!estaActivo) {
                return "CUENTA_DESACTIVADA";
            }
            if (rol == null) {
                return "ERROR_ROL_NULO";
            }

            // Decisión principal (sin anidamientos)
            if ("ADMIN".equals(rol)) {
                return "ACCESO_TOTAL";
            }
            if ("USER".equals(rol)) {
                return (antiguedad >= 5) ? "ACCESO_AVANZADO" : "ACCESO_BASICO";
            }

            return "SIN_ACCESO";
        }


}
