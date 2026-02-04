public class ValidadorAcceso_C2 {





        // Credenciales extraídas a constantes (no a variables de instancia)
        private static final String USUARIO_ADMIN = "admin";
        private static final String CLAVE_SECRETA = "ADMIN1234";

        public boolean validarAcceso(String usuario, String password) {
            // 1) Fail-fast: validar null antes de cualquier operación
            if (usuario == null || password == null) {
                return false;
            }

            // 2) Usuario: comparación ignorando mayúsculas/minúsculas
            // 3) Password: comparación exacta (case-sensitive)
            return usuario.equalsIgnoreCase(USUARIO_ADMIN)
                    && password.equals(CLAVE_SECRETA);
        }


}
