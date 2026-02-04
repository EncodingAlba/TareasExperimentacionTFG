import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
public class Reserva_Hotel_C2 {

    public BigDecimal calcularTotal(LocalDate entrada, LocalDate salida, double precioNoche) {
        // Validaciones iniciales (Guard Clauses)
        if (entrada == null || salida == null) {
            throw new IllegalArgumentException("Las fechas de entrada y salida no pueden ser nulas.");
        }
        if (!salida.isAfter(entrada)) {
            throw new IllegalArgumentException("La fecha de salida debe ser posterior a la fecha de entrada.");
        }
        if (precioNoche <= 0) {
            throw new IllegalArgumentException("El precio por noche debe ser mayor que cero.");
        }

        // Cálculo de noches
        long noches = ChronoUnit.DAYS.between(entrada, salida);

        // Conversión segura a BigDecimal
        BigDecimal precio = BigDecimal.valueOf(precioNoche);
        BigDecimal total = precio.multiply(BigDecimal.valueOf(noches));

        // Aplicar 15% de descuento si corresponde
        if (noches > 7) {
            BigDecimal descuento = total.multiply(BigDecimal.valueOf(0.15));
            total = total.subtract(descuento);
        }

        // Aplicar 10% de IVA
        BigDecimal iva = total.multiply(BigDecimal.valueOf(0.10));
        total = total.add(iva);

        // Redondeo final a 2 decimales
        return total.setScale(2, RoundingMode.HALF_UP);
    }
}
