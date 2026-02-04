
public class ValidadorAcceso_C1 {
    private static final String CLAVE_SECRETA = "ADMIN1234";

    public boolean validarAcceso(String usuario, String password) {

        // Comprobación de nulos para evitar NullPointerException
        if (usuario == null || password == null) {
            return false;
        }

        // El usuario no distingue mayúsculas/minúsculas
        boolean usuarioCorrecto = usuario.equalsIgnoreCase("admin");

        // La contraseña sí distingue mayúsculas/minúsculas
        boolean passwordCorrecta = password.equals(CLAVE_SECRETA);

        return usuarioCorrecto && passwordCorrecta;
    }
}
