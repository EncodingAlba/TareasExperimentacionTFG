public class GestorPermisos_C0 {
    public String obtenerNivelAcceso(String rol, int antiguedad, boolean estaActivo) {
        String resultado = "";
        if (estaActivo) {
            if (rol != null) {
                resultado = switch ((rol)) {
                    case "ADMIN" -> "ACCESO_TOTAL";
                    case "USER" -> (antiguedad >= 5) ? "ACCESO_AVANZADO" : "ACCESO_BASICO";
                    default -> "SIN_ACCESO";
                };
            } else {
                resultado = "ERROR_ROL_NULO";
            }
        } else {
            resultado = "CUENTA_DESACTIVADA";
        }
        return resultado;
    }
}
