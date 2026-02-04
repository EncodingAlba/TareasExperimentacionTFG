public class ValidadorAcceso_C1 {

        private static final String CLAVE_SECRETA = "ADMIN1234";

        public boolean validarAcceso(String usuario, String password) {
            if (usuario == null || password == null) {
                return false; // validación temprana
            }

            return usuario.equalsIgnoreCase("admin") && password.equals(CLAVE_SECRETA);
        }
    }
