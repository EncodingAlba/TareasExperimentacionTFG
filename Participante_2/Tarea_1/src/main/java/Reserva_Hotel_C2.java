
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
public class Reserva_Hotel_C2 {




        private static final BigDecimal DESCUENTO_LONG_STAY = BigDecimal.valueOf(0.15);
        private static final BigDecimal IVA = BigDecimal.valueOf(0.10);
        private static final int ESCALA = 2;
        private static final RoundingMode REDONDEO = RoundingMode.HALF_UP;

        public BigDecimal calcularTotal(LocalDate entrada, LocalDate salida, double precioNoche) {
            // Guard Clauses para validaciones
            Objects.requireNonNull(entrada, "La fecha de entrada no puede ser null.");
            Objects.requireNonNull(salida, "La fecha de salida no puede ser null.");

            if (!salida.isAfter(entrada)) {
                throw new IllegalArgumentException("La fecha de salida debe ser posterior a la de entrada.");
            }

            if (precioNoche <= 0) {
                throw new IllegalArgumentException("El precio por noche debe ser mayor que cero.");
            }

            // Convertimos el precio a BigDecimal desde el inicio
            BigDecimal precioPorNoche = BigDecimal.valueOf(precioNoche);

            // Cálculo de noches
            long numeroNoches = ChronoUnit.DAYS.between(entrada, salida);
            BigDecimal totalBase = precioPorNoche.multiply(BigDecimal.valueOf(numeroNoches));

            // Aplicamos descuento si corresponde
            if (numeroNoches > 7) {
                BigDecimal descuento = totalBase.multiply(DESCUENTO_LONG_STAY);
                totalBase = totalBase.subtract(descuento);
            }

            // Aplicamos IVA
            BigDecimal totalConIVA = totalBase.multiply(BigDecimal.ONE.add(IVA));

            // Redondeamos el resultado final
            return totalConIVA.setScale(ESCALA, REDONDEO);
        }
    }

    //Prompt Estructurado C2

