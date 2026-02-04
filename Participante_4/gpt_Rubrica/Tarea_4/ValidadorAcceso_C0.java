
public class ValidadorAcceso_C0 {
    private static final String claveSecreta = "ADMIN1234";
    private static final String usuario1 = "admin";

    public boolean validarAcceso(String usuario, String password) {
        boolean valido = false;
        try {
            if (usuario.equalsIgnoreCase(usuario1) && password.equals(claveSecreta)) {
                valido = true;
            }
            if ((password.isEmpty())) {
                valido = false;
            }
            if ((usuario.isEmpty())) {
                valido = false;
            }
        } catch(NullPointerException e) {
            System.out.print("NullPointerException");
        } return valido;
    }
}