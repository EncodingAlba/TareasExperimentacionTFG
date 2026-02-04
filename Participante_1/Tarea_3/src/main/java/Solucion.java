import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Solucion {


    public class ProcesadorUsuarios {

        private static final int LONGITUD_MINIMA = 3;
        private static final int LONGITUD_MAXIMA = 10;

        public List<String> limpiarNombres(List<String> nombresRecibidos) {

            // Verificación de seguridad inicial
            // REGLA 5: Seguridad - Si la entrada es null, devolvemos lista vacía
            if (nombresRecibidos == null) {
                return new ArrayList<>();
            }
// Usamos Java Streams para aplicar todas las reglas en una "tubería" de datos
            return nombresRecibidos.stream()
                    // Evitamos procesar elementos nulos dentro de la lista
                    .filter(nombre -> nombre != null)
                    // REGLA 1 y 2: Limpieza de espacios y pasar a minúsculas
                    .map(String::trim) // Limpiamos espacios
                    .map(String::toLowerCase) // Normalizamos a minúsculas
                    .filter(this::cumpleRequisitosDeRegistro) // Filtro principal
                    .collect(Collectors.toList());
        }

        /**
         * Centraliza las reglas de negocio de la tarea.
         * Facilita mucho la lectura del Stream superior.
         */
        private boolean cumpleRequisitosDeRegistro(String nombre) {
            boolean tieneLongitudCorrecta = nombre.length() >= LONGITUD_MINIMA
                    && nombre.length() <= LONGITUD_MAXIMA;

            return tieneLongitudCorrecta && !contieneNumeros(nombre);
        }

        private boolean contieneNumeros(String texto) {
            for (char caracter : texto.toCharArray()) {
                if (Character.isDigit(caracter)) {
                    return true;
                }
            }
            return false;
        }
    }
}
