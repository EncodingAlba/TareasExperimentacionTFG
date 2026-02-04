
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

    public class ProcesadorUsuarios_C2 {

        public static List<String> limpiarNombres(List<String> nombres) {

            // Guard clause: robustez ante null
            if (nombres == null) {
                return new ArrayList<>();
            }

            return nombres.stream()
                    .filter(nombre -> nombre != null)                 // evita NPE
                    .map(String::trim)                                 // limpieza
                    .map(String::toLowerCase)
                    .filter(nombre -> nombre.length() >= 3
                            && nombre.length() <= 10)          // validación longitud
                    .filter(nombre -> !nombre.matches(".*\\d.*"))     // seguridad: sin dígitos
                    .collect(Collectors.toList());
        }



}
