


public class GestorPermisos_C1 {

    public String obtenerNivelAcceso(String rol, int antiguedad, boolean estaActivo) {

        if (!estaActivo) {
            return "CUENTA_DESACTIVADA";
        }

        if (rol == null) {
            return "ERROR_ROL_NULO";
        }

        switch (rol) {
            case "ADMIN":
                return "ACCESO_TOTAL";

            case "USER":
                return antiguedad >= 5
                        ? "ACCESO_AVANZADO"
                        : "ACCESO_BASICO";

            default:
                return "SIN_ACCESO";
        }
    }
}

