

public class ValidadorAcceso_C0 {

        private static final String claveSecreta = "ADMIN1234";
        private static final String usuario = "admin";

        public boolean validarAcceso(String usuario, String password) {



            if (usuario.toLowerCase().equals("admin") && password.equals(claveSecreta)) {
                return true;
            }else if(usuario.equals("") && password.equals("")){
                return false;

            }

            if(usuario == "" && password == ""){
                return false;
            }
            return false;
        }
    }

