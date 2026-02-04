public class Solu {
    // Constantes de clase (Mejor práctica de seguridad y memoria)
    private static final String USUARIO_VALIDO = "admin";
    private static final String CLAVE_VALIDA = "ADMIN1234";

    public boolean validarAcceso(String usuario, String password) {

        // 1. Control de Robustez: Evitamos el NullPointerException
        if (usuario == null || password == null) {
            return false;
        }

        // 2. Lógica de Identidad (Insensible a mayúsculas)
        boolean esUsuarioValido = usuario.equalsIgnoreCase(USUARIO_VALIDO);

        // 3. Lógica de Seguridad (Sensible a mayúsculas)
        boolean esPasswordValida = password.equals(CLAVE_VALIDA);

        return esUsuarioValido && esPasswordValida;
    }
}
