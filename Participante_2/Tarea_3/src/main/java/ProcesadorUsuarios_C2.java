import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ProcesadorUsuarios_C2 {



        public static List<String> limpiarNombres(List<String> nombres) {
            if (nombres == null) {
                return new ArrayList<>();
            }

            return nombres.stream()
                    .filter(n -> n != null) // Robustez adicional
                    .map(n -> n.trim().toLowerCase())
                    .filter(n -> n.length() >= 3 && n.length() <= 10)
                    .filter(n -> n.chars().noneMatch(Character::isDigit))
                    .collect(Collectors.toList());
        }
    }


