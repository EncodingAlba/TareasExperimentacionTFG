


public class GestorPermisos_C0 {

    //Codigo sucio, mejorarlo pero sin cambiar la lógica

    public String obtenerNivelAcceso(String rol, int antiguedad, boolean estaActivo) {
        String resultado = "";

        switch (rol) {

            case "ADMIN":
                if (rol.equals("ADMIN")) {
                    resultado = "ACCESO_TOTAL";
                }
                break;

            case "USER":
                if (antiguedad >= 5) {
                    resultado = "ACCESO_AVANZADO";
                } else {
                    resultado = "ACCESO_BASICO";
                }
                break;
            case "ROL":
                if (rol != null) {
                    resultado = "ROL_CORRECTO";

                } else {
                    resultado = "ERROR_ROL_NULO";
                }
                break;

            case "CUENTA ACTIVA":
                if (estaActivo) {
                    resultado = "CUENTA_ACTIVADA";
                } else {
                    resultado = "CUENTA_DESACTIVADA";
                }
                return resultado;

        }
        return resultado;
    }
    }












/* public String obtenerNivelAcceso(String rol, int antiguedad, boolean estaActivo) {
    String resultado = "";
    if (estaActivo) {
        if (rol != null) {
            if (rol.equals("ADMIN")) {
                resultado = "ACCESO_TOTAL";
            } else if (rol.equals("USER")) {
                if (antiguedad >= 5) {
                    resultado = "ACCESO_AVANZADO";
                } else {
                    resultado = "ACCESO_BASICO";
                }
            } else {
                resultado = "SIN_ACCESO";
            }
        } else {
            resultado = "ERROR_ROL_NULO";
        }
    } else {
        resultado = "CUENTA_DESACTIVADA";
    }
    return resultado;
}
    } */