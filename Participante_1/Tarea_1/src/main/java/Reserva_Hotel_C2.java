import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Reserva_Hotel_C2 {

    //Prompt Estructurado C2
        public BigDecimal calcularTotal(LocalDate entrada, LocalDate salida, double precioNoche) {
            // Validaciones con guard clauses
            if (entrada == null || salida == null) {
                throw new IllegalArgumentException("Las fechas de entrada y salida no pueden ser nulas.");
            }

            if (!salida.isAfter(entrada)) {
                throw new IllegalArgumentException("La fecha de salida debe ser posterior a la de entrada.");
            }

            if (precioNoche <= 0) {
                throw new IllegalArgumentException("El precio por noche debe ser mayor que 0.");
            }

            // Cálculo de noches
            long noches = ChronoUnit.DAYS.between(entrada, salida);
            BigDecimal nochesBD = BigDecimal.valueOf(noches);
            BigDecimal precioNocheBD = BigDecimal.valueOf(precioNoche);

            // Subtotal
            BigDecimal subtotal = precioNocheBD.multiply(nochesBD);

            // Descuento por estancia larga (> 7 noches)
            if (noches > 7) {
                BigDecimal descuento = subtotal.multiply(BigDecimal.valueOf(0.15));
                subtotal = subtotal.subtract(descuento);
            }

            // Aplicar IVA (10%)
            BigDecimal iva = subtotal.multiply(BigDecimal.valueOf(0.10));
            BigDecimal total = subtotal.add(iva);

            // Redondeo final
            return total.setScale(2, RoundingMode.HALF_UP);
        }
    }


