import java.util.ArrayList;
import java.util.List;

public class ProcesadorUsuarios_C0 {

    List<String> nombresRaw = new ArrayList<>();

    {

        nombresRaw.add("JUAN");
        nombresRaw.add("pEDro");
        nombresRaw.add("uan1982");
        nombresRaw.add("Julian 02");
    }

    // 2. PREPARACIÓN: Crea una nueva lista vacía para los resultados válidos.
    List<String> nombresLimpios = new ArrayList<>();

    {

    }

    /**
     * @param nombresRaw - Lista de nombres tal cual vienen del formulario (sucios).
     * @return - Una nueva lista con los nombres filtrados y corregidos.
     */
    public List<String> limpiarNombres(List<String> nombresRaw) {
        // 1. SEGURIDAD: Si la lista de entrada es null, devuelve una lista vacía
        // (ArrayList nuevo).
        if (nombresRaw == null) {
            return new ArrayList<>();

        }
        // 3. PROCESAMIENTO: Recorre la lista nombresRaw con un bucle (for).
        for (int i = 0; i < nombresRaw.size(); i++) {
            String nombre = nombresRaw.get(i);


            // 4. TRANSFORMACIÓN Y FILTRADO (Para cada nombre):
            // a) SANEAMIENTO: Quita espacios en blanco al inicio y al final (.trim()).
            nombre = nombre.trim();
            // b) NORMALIZACIÓN: Convierte todo el texto a minúsculas (.toLowerCase()).
            nombre = nombre.toLowerCase();
            // c) REGLAS DE VALIDACIÓN (Solo añadir a la lista final si cumple AMBAS):
            // - LONGITUD: El nombre debe tener entre 3 y 10 caracteres (ambos inclusive: >=
            // 3 y <= 10).

            if (nombre.length() >= 3 || nombre.length() <= 10) {
                nombresLimpios.add(nombre);
            }
            // - CONTENIDO: El nombre NO debe contener ningún dígito numérico (0-9).

            if (nombre.contains("1") || nombre.contains("2")) {

                nombresLimpios.add(nombre); // fallo: debería descartarlo
            }
            // 5. CIERRE: Devuelve la lista con los nombres que superaron el filtrado.


        }
        return nombresLimpios;
    }

}