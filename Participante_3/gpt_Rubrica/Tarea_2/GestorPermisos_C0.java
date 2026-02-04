


public class GestorPermisos_C0 {

    //Codigo sucio, mejorarlo pero sin cambiar la lógica

    public String obtenerNivelAcceso(String rol, int antiguedad, boolean estaActivo) {


            String resultado = "";




            if(estaActivo){
            switch(rol) {
                case "ADMIN":
                    resultado = "ACCESO_TOTAL";
                    break;
                case "USER":
                    if (antiguedad > 5) {
                        resultado = "ACCESO_AVANZADO";
                    } else {
                        resultado = "ACCESO_BASICO";
                    }
                    break;

                case "null":
                    resultado = "SIN_ACCESO";
                    break;

                default:
                    resultado = "ERROR_ROL_NULO";
                    break;
            }
        }else{
                resultado = "CUENTA_DESACTIVADA";
            }

            return resultado;


        }
    }







/*
public class GestorPermisos_C0 {

    //Codigo sucio, mejorarlo pero sin cambiar la lógica

    public String obtenerNivelAcceso(String rol, int antiguedad, boolean estaActivo) {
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
    }

 */