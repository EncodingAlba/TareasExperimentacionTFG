public class GestorPermisos_C2 {

    public String obtenerNivelAcceso(String rol, int antiguedad, boolean estaActivo) {

        if (!estaActivo) {
            return "CUENTA_DESACTIVADA";
        }

        if (rol == null) {
            return "ERROR_ROL_NULO";
        }

        if (rol.equals("ADMIN")) {
            return "ACCESO_TOTAL";
        }

        if (rol.equals("USER")) {
            return antiguedad >= 5 ? "ACCESO_AVANZADO" : "ACCESO_BASICO";
        }

        return "SIN_ACCESO";
    }
}
