import java.util.Objects;

public class GestorPermisos_C1 {





        private static final String ROL_ADMIN = "ADMIN";
        private static final String ROL_USER  = "USER";

        public String obtenerNivelAcceso(String rol, int antiguedad, boolean estaActivo) {
            if (!estaActivo) {
                return "CUENTA_DESACTIVADA";
            }
            if (rol == null) {
                return "ERROR_ROL_NULO";
            }

            if (ROL_ADMIN.equals(rol)) {
                return "ACCESO_TOTAL";
            }

            if (ROL_USER.equals(rol)) {
                return (antiguedad >= 5) ? "ACCESO_AVANZADO" : "ACCESO_BASICO";
            }

            return "SIN_ACCESO";
        }


}
