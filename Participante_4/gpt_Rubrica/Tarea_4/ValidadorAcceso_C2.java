public class ValidadorAcceso_C2 {

    private static final String USUARIO_PERMITIDO = "admin";
    private static final String CLAVE_SECRETA = "ADMIN1234";

    public boolean validarAcceso(String usuario, String password) {
        if (usuario == null || password == null) {
            return false; // Fail-fast
        }

        boolean usuarioValido = USUARIO_PERMITIDO.equalsIgnoreCase(usuario);
        boolean passwordValida = CLAVE_SECRETA.equals(password);

        return usuarioValido && passwordValida;
    }
}
