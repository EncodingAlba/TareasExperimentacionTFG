import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class ProcesadorUsuarios_C2 {


    public static List<String> limpiarNombres(List<String> nombresRaw) {
        if (nombresRaw == null) {
            return new ArrayList<>();
        }

        return nombresRaw.stream()
                .filter(Objects::nonNull)
                .map(String::trim)
                .map(String::toLowerCase)
                .filter(nombre -> nombre.length() >= 3 && nombre.length() <= 10)
                .filter(nombre -> !nombre.matches(".*\\d.*")) // descarta si contiene dígitos
                .collect(Collectors.toList());
    }
}
