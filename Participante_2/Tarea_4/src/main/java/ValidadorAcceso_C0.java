

public class ValidadorAcceso_C0 {


    private final String claveSecreta = "ADMIN1234";
    private final String usuario = "admin";
    private final String password = "";

    public boolean validarAcceso(String usuario, String password) {

        if (claveSecreta == null || usuario == null) {

            return false;

        }

        if (usuario.toLowerCase().equals("admin")||usuario.toUpperCase().equals("ADMIN") && password.equals(claveSecreta)) {
            return true;
        } else {
            return false;
        }

    }
    }

