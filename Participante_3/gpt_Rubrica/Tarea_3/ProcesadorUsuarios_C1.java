import java.util.ArrayList;
import java.util.List;


public class ProcesadorUsuarios_C1 {


        public static List<String> limpiarNombres(List<String> usuarios) {
            if (usuarios == null) {
                return new ArrayList<>();
            }

            List<String> resultado = new ArrayList<>();

            for (String usuario : usuarios) {
                if (usuario == null) {
                    continue;
                }

                String limpio = usuario.trim().toLowerCase();

                if (limpio.length() < 3 || limpio.length() > 10) {
                    continue;
                }

                if (!limpio.matches("[a-z]+")) {
                    continue;
                }

                resultado.add(limpio);
            }

            return resultado;
        }

}
