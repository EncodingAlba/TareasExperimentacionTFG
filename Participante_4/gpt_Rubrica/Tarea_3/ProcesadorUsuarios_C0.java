import java.util.ArrayList;
import java.util.List;

public class ProcesadorUsuarios_C0 {

    /**
     * @param nombresRaw - Lista de nombres tal cual vienen del formulario (sucios).
     * @return - Una nueva lista con los nombres filtrados y corregidos.
     */
    public List<String> limpiarNombres(List<String> nombresRaw) {
        List<String> nombresNuevo = List.of();
        // 1. SEGURIDAD: Si la lista de entrada es null, devuelve una lista vacía (ArrayList nuevo).
        if (nombresRaw == null) {
            return (nombresNuevo);
        }

        // 3. PROCESAMIENTO: Recorre la lista nombresRaw con un bucle (for).
        for(String str : nombresRaw){
            boolean valido;
            System.out.println(str);

            // 4. TRANSFORMACIÓN Y FILTRADO (Para cada nombre):
            //    a) SANEAMIENTO: Quita espacios en blanco al inicio y al final (.trim()).
            nombresRaw.add(str.replaceAll("\\s+", ""));

            //    b) NORMALIZACIÓN: Convierte todo el texto a minúsculas (.toLowerCase()).
            nombresRaw.add(str.toLowerCase());

            //    c) REGLAS DE VALIDACIÓN (Solo añadir a la lista final si cumple AMBAS):
            //       - LONGITUD: El nombre debe tener entre 3 y 10 caracteres (ambos inclusive: >= 3 y <= 10).
            nombresRaw.removeIf(sr -> (str.isEmpty()));
            nombresRaw.removeIf(sr -> (str.length() < 3));
            nombresRaw.removeIf(sr -> (str.length() > 10));

            //       - CONTENIDO: El nombre NO debe contener ningún dígito numérico (0-9).
            nombresRaw.removeIf(sr -> (str.contains("1")));            nombresRaw.removeIf(sr -> (str.contains("2")));            nombresRaw.removeIf(sr -> (str.contains("3")));            nombresRaw.removeIf(sr -> (str.contains("4")));            nombresRaw.removeIf(sr -> (str.contains("5")));            nombresRaw.removeIf(sr -> (str.contains("6")));            nombresRaw.removeIf(sr -> (str.contains("7")));            nombresRaw.removeIf(sr -> (str.contains("8")));            nombresRaw.removeIf(sr -> (str.contains("9")));
            return nombresRaw;
        }

        // 5. CIERRE: Devuelve la lista con los nombres que superaron el filtrado.
        return nombresRaw;
    }
}