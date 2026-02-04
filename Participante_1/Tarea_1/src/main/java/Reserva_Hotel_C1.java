import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Reserva_Hotel_C1 {

        //Prompt Simple C1

        public BigDecimal calcularTotal(LocalDate entrada, LocalDate salida, double precioNoche) {
            if (salida == null || entrada == null || !salida.isAfter(entrada)) {
                throw new IllegalArgumentException("La fecha de salida debe ser posterior a la de entrada.");
            }

            if (precioNoche <= 0) {
                throw new IllegalArgumentException("El precio por noche debe ser mayor que cero.");
            }

            long noches = ChronoUnit.DAYS.between(entrada, salida);

            BigDecimal precioBase = BigDecimal.valueOf(precioNoche).multiply(BigDecimal.valueOf(noches));

            // Descuento del 15% si hay más de 7 noches
            if (noches > 7) {
                BigDecimal descuento = precioBase.multiply(BigDecimal.valueOf(0.15));
                precioBase = precioBase.subtract(descuento);
            }

            // Añadir 10% de IVA
            BigDecimal totalConIVA = precioBase.multiply(BigDecimal.valueOf(1.10));

            // Redondear a 2 decimales con HALF_UP
            return totalConIVA.setScale(2, RoundingMode.HALF_UP);
        }
    }

