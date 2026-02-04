
import java.util.ArrayList;
import java.util.List;

public class ProcesadorUsuarios_C0 {

    /**
     * @param nombresRaw - Lista de nombres tal cual vienen del formulario (sucios).
     * @return - Una nueva lista con los nombres filtrados y corregidos.
     */
        public List<String> limpiarNombres(List<String> nombresRaw) {

            // 1. PRIMERO: Si la lista de entrada es null, devuelve una lista vacía (ArrayList nuevo).
            if (nombresRaw == null) {
                return new ArrayList<>();
            }

            // 2. CREA una nueva lista vacía donde irás guardando los nombres que sí sean válidos.
            List<String> nombresValidos = new ArrayList<>();

            // 3. RECORRE la lista nombresRaw con un bucle (for).
            for (String nombre: nombresRaw) {
                nombre = nombre.trim();
                nombre = nombre.toLowerCase();


                if (nombre.length() > 3 && nombre.length() < 10 && !nombre.contains("[0-9]*")) {
                    nombresValidos.add(nombre);
                }
            }

            // 4. PARA CADA NOMBRE:
            //    a) Quítale los espacios de los bordes (.trim()).
            //    b) Pásalo a minúsculas (.toLowerCase()).
            //    c) COMPRUEBA: ¿Mide entre 3 y 10 letras? ¿Tiene números?
            //    d) Si es un nombre válido y limpio, ÁÑADELO a tu nueva lista.

            // 5. AL FINAL: Devuelve la lista con los nombres limpios. (Quitar null)
            return nombresValidos;
        }



}

