



public class GestorPermisos_C0 {

    //Codigo sucio, mejorarlo pero sin cambiar la lógica

        public String obtenerNivelAcceso(String rol, int antiguedad, boolean estaActivo) {
            String resultado = "";
            if (estaActivo) {
                if (rol != null) {
                        switch (rol) {
                            case "ADMIN":
                                resultado = "ACCESO_TOTAL";
                                break;
                            case "USER":
                                if (antiguedad >= 5) {
                                    resultado = "ACCESO_AVANZADO";
                                } else {
                                    resultado = "ACCESO_BASICO";
                                }
                                break;
                            default:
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
}


