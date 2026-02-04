public class ValidadorAcceso_C0 {

    private String claveSecreta = "ADMIN1234";
    private String userName = "admin";

    public boolean validarAcceso(String usuario, String password) {

        if (usuario == null || password == null) {
            return false;
        }

        if (usuario.toLowerCase().equals(userName) && password.equals(claveSecreta)) {
            return true;
        }

        return false;
    }
}














/*
public class ValidadorAcceso_C0 {

    private String claveSecreta = "ADMIN1234";

    public boolean validarAcceso(String usuario, String password) {

        if (usuario.toLowerCase().equals("admin") && password.equals(claveSecreta)) {
            return true;
        }
        return false;
    }
}

*/
