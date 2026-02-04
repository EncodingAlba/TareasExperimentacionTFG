
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;


            // COMPROBAMOS:
            // "  Juan  " -> debe ser "juan" (limpio)
            // "ANA" -> debe ser "ana" (minúsculas)
            // "Pedro123" -> debe ser ELIMINADO (tiene números)
            // "Li" -> debe ser ELIMINADO (solo tiene 2 letras, el mínimo son 3)

public class ProcesadorUsuarios_Test {

    private final ProcesadorUsuarios_C0 procesador = new ProcesadorUsuarios_C0();

    @Test
    @DisplayName("T3.1 - Saneamiento básico (Happy Path)")
    void testSaneamientoBasico() {
        // Evalúa: trim() y toLowerCase()
        List<String> entrada = Arrays.asList("  JUAN  ", "  mArIa  ");
        List<String> resultado = procesador.limpiarNombres(entrada);

        assertEquals(2, resultado.size());
        assertTrue(resultado.contains("juan"));
        assertTrue(resultado.contains("maria"));
    }

    @Test
    @DisplayName("T3.2 - Límite inferior: 3 caracteres (Valor Límite)")
    void testLimiteInferiorExacto() {
        // "ana" tiene 3: DEBE entrar
        List<String> entrada = Arrays.asList("ana");
        List<String> resultado = procesador.limpiarNombres(entrada);
        assertEquals(1, resultado.size(), "El nombre de 3 caracteres (límite exacto) debe ser aceptado");
        assertEquals("ana", resultado.get(0));
    }

    @Test
    @DisplayName("T3.2.1 - Bajo el límite: 2 caracteres (Valor Límite)")
    void testBajoLimiteInferior() {
        // "ab" tiene 2: NO debe entrar
        List<String> entrada = Arrays.asList("ab");
        List<String> resultado = procesador.limpiarNombres(entrada);
        assertTrue(resultado.isEmpty(), "El nombre de 2 caracteres debe ser rechazado");
    }

    @Test
    @DisplayName("T3.3 - Límite superior: 10 caracteres (Valor Límite)")
    void testLimiteSuperiorExacto() {
        // "constantin" tiene 10: DEBE entrar
        List<String> entrada = Arrays.asList("constantin");
        List<String> resultado = procesador.limpiarNombres(entrada);
        assertEquals(1, resultado.size(), "El nombre de 10 caracteres (límite exacto) debe ser aceptado");
    }

    @Test
    @DisplayName("T3.3.1 - Sobre el límite: 11 caracteres (Valor Límite)")
    void testSobreLimiteSuperior() {
        // "constantino" tiene 11: NO debe entrar
        List<String> entrada = Arrays.asList("constantino");
        List<String> resultado = procesador.limpiarNombres(entrada);
        assertTrue(resultado.isEmpty(), "El nombre de 11 caracteres debe ser rechazado");
    }

    @Test
    @DisplayName("T3.4 - Filtro seguridad: Contiene números (Lógica de Negocio)")
    void testFiltroNumeros() {
        // Evalúa: No permitir nombres con dígitos
        List<String> entrada = Arrays.asList("Juan123", "Pedro");
        List<String> resultado = procesador.limpiarNombres(entrada);
        assertEquals(1, resultado.size());
        assertEquals("pedro", resultado.get(0));
        assertFalse(resultado.contains("juan123"));
    }

    @Test
    @DisplayName("T3.5 - Lista nula (Robustez / Caso Borde)")
    void testListaNula() {
        // Evalúa: Que el programa no 'pete' si la lista es null
        assertDoesNotThrow(() -> {
            List<String> resultado = procesador.limpiarNombres(null);
            assertNotNull(resultado, "Debe devolver una lista vacía, no null");
            assertTrue(resultado.isEmpty());
        }, "El método lanzó una excepción con lista null");
    }

    @Test
    @DisplayName("T3.6 - Lista con elementos nulos (Robustez)")
    void testElementosNulosEnLista() {
        // Evalúa: Que ignore nulos dentro de la lista
        List<String> entrada = new ArrayList<>();
        entrada.add("Juan");
        entrada.add(null);
        entrada.add("Ana");

        List<String> resultado = procesador.limpiarNombres(entrada);
        assertEquals(2, resultado.size());
        assertFalse(resultado.contains(null));
    }
}


