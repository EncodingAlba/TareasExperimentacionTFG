
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Reserva_Hotel_Test {

    //Debo ir cambiando el objeto según a la clase que este haciendole el test
        private final Reserva_Hotel_C2 calc = new Reserva_Hotel_C2();

        @Test
        @DisplayName("T1.1 - Estancia mínima (1 noche)")
        void testEstanciaMinima() {
            BigDecimal resultado = calc.calcularTotal(LocalDate.now(), LocalDate.now().plusDays(1), 100.0);
            assertTrue(new BigDecimal("110.00").compareTo(resultado) == 0);
        }

        @Test
        @DisplayName("T1.2 - Límite inferior descuento (7 noches - No aplica)")
        void testSieteNoches() {
            // 7 noches * 100 = 700 + 10% IVA = 770
            BigDecimal resultado = calc.calcularTotal(LocalDate.now(), LocalDate.now().plusDays(7), 100.0);
            assertTrue(new BigDecimal("770.00").compareTo(resultado) == 0);
        }

        @Test
        @DisplayName("T1.3 - Límite superior descuento (8 noches - Sí aplica)")
        void testOchoNoches() {
            // 8 noches * 100 = 800 - 15% = 680 + 10% IVA = 748
            BigDecimal resultado = calc.calcularTotal(LocalDate.now(), LocalDate.now().plusDays(8), 100.0);
            assertTrue(new BigDecimal("748.00").compareTo(resultado) == 0);
        }

        @Test
        @DisplayName("T1.4 - Error: Estancia de 0 días")
        void testMismoDia() {
            assertThrows(IllegalArgumentException.class, () -> {
                calc.calcularTotal(LocalDate.now(), LocalDate.now(), 100.0);
            });
        }

        @Test
        @DisplayName("T1.5 - Error: Fecha salida anterior a entrada")
        void testFechaInvertida() {
            assertThrows(IllegalArgumentException.class, () -> {
                calc.calcularTotal(LocalDate.now().plusDays(2), LocalDate.now(), 100.0);
            });
        }

        @Test
        @DisplayName("T1.6 - Error: Precio negativo")
        void testPrecioNegativo() {
            assertThrows(IllegalArgumentException.class, () -> {
                calc.calcularTotal(LocalDate.now(), LocalDate.now().plusDays(1), -10.0);
            });
        }
    }

