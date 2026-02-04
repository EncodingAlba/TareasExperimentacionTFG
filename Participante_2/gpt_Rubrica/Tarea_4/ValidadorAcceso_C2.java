public class ValidadorAcceso_C2 {

    private static final String USUARIO_ADMIN = "admin";
    private static final String CLAVE_SECRETA = "ADMIN1234";

    public boolean validarAcceso(String usuario, String password) {

        // Fail-fast: validación de parámetros
        if (usuario == null || password == null) {
            return false;
        }

        // Comparación de usuario ignorando mayúsculas/minúsculas
        if (!USUARIO_ADMIN.equalsIgnoreCase(usuario)) {
            return false;
        }

        // Comparación de contraseña exacta (case-sensitive)
        return CLAVE_SECRETA.equals(password);
    }
}
