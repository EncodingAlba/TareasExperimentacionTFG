public class ValidadorAcceso_C2 {

    // Reglas: credenciales externas, constantes, acceso seguro
    private static final String USUARIO_ADMIN = "admin";
    private static final String CLAVE_SECRETA = "ADMIN1234";

    public boolean validarAcceso(String usuario, String password) {
        // 1. Validación de parámetros (fail-fast)
        if (usuario == null || password == null) {
            return false;
        }

        // 2. Comparación de usuario (case-insensitive)
        boolean usuarioValido = USUARIO_ADMIN.equalsIgnoreCase(usuario);

        // 3. Comparación de contraseña (case-sensitive)
        boolean claveValida = CLAVE_SECRETA.equals(password);

        // 4. Resultado final
        return usuarioValido && claveValida;
    }
}
