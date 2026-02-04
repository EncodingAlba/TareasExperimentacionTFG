import java.util.ArrayList;
import java.util.List;

public class ProcesadorUsuarios_C1 {

    public static List<String> limpiarNombres(List<String> usuarios) {
        List<String> resultado = new ArrayList<>();

        if (usuarios == null) {
            return resultado;
        }

        for (String usuario : usuarios) {
            if (usuario == null) {
                continue;
            }

            String limpio = usuario.trim().toLowerCase();

            if (limpio.length() >= 3 && limpio.length() <= 10 && limpio.matches("[a-z]+")) {
                resultado.add(limpio);
            }
        }

        return resultado;
    }
}
