public class GestorPermisos_C1 {

        public String obtenerNivelAcceso(String rol, int antiguedad, boolean estaActivo) {
            if (!estaActivo) {
                return "CUENTA_DESACTIVADA";
            }

            if (rol == null) {
                return "ERROR_ROL_NULO";
            }

            return switch (rol) {
                case "ADMIN" -> "ACCESO_TOTAL";
                case "USER" -> antiguedad >= 5 ? "ACCESO_AVANZADO" : "ACCESO_BASICO";
                default -> "SIN_ACCESO";
            };
        }
    }
