public class ValidadorAcceso_C1 {




        private static final String CLAVE_SECRETA = "ADMIN1234";

        public boolean validarAcceso(String usuario, String password) {

            // Guard clauses para evitar NullPointerException
            if (usuario == null || password == null) {
                return false;
            }

            // Usuario sin distinguir mayúsculas / minúsculas
            if (!"admin".equalsIgnoreCase(usuario)) {
                return false;
            }

            // Contraseña sensible a mayúsculas
            return CLAVE_SECRETA.equals(password);
        }


}
