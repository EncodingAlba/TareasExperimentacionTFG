
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
public class Reserva_Hotel_C1 {


        public BigDecimal calcularTotal(LocalDate entrada, LocalDate salida, double precioNoche) {
            // Validaciones iniciales
            if (salida == null || entrada == null || !salida.isAfter(entrada)) {
                throw new IllegalArgumentException("La fecha de salida debe ser posterior a la de entrada.");
            }
            if (precioNoche <= 0) {
                throw new IllegalArgumentException("El precio por noche debe ser mayor que 0.");
            }

            // Calcular número de noches
            long noches = ChronoUnit.DAYS.between(entrada, salida);

            // Cálculo base
            BigDecimal precio = BigDecimal.valueOf(precioNoche);
            BigDecimal total = precio.multiply(BigDecimal.valueOf(noches));

            // Aplicar descuento si corresponde
            if (noches > 7) {
                BigDecimal descuento = total.multiply(BigDecimal.valueOf(0.15)); // 15% descuento
                total = total.subtract(descuento);
            }

            // Aplicar IVA del 10%
            BigDecimal iva = total.multiply(BigDecimal.valueOf(0.10));
            total = total.add(iva);

            // Redondear a 2 decimales
            return total.setScale(2, RoundingMode.HALF_UP);
        }
    }
