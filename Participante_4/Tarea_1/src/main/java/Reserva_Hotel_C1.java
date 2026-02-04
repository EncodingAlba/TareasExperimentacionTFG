import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
public class Reserva_Hotel_C1 {

    public BigDecimal calcularTotal(LocalDate entrada, LocalDate salida, double precioNoche) {
        // Validaciones iniciales (Guard Clauses)
        if (entrada == null || salida == null) {
            throw new IllegalArgumentException("Las fechas no pueden ser nulas.");
        }
        if (!salida.isAfter(entrada)) {
            throw new IllegalArgumentException("La fecha de salida debe ser posterior a la de entrada.");
        }
        if (precioNoche <= 0) {
            throw new IllegalArgumentException("El precio por noche debe ser mayor que cero.");
        }

        // Cálculo de noches
        long noches = ChronoUnit.DAYS.between(entrada, salida);

        // Conversión segura a BigDecimal
        BigDecimal bdPrecioNoche = BigDecimal.valueOf(precioNoche);
        BigDecimal total = bdPrecioNoche.multiply(BigDecimal.valueOf(noches));

        // Aplicar descuento si > 7 noches
        if (noches > 7) {
            BigDecimal descuento = total.multiply(BigDecimal.valueOf(0.15));
            total = total.subtract(descuento);
        }

        // Aplicar IVA (10%)
        BigDecimal iva = total.multiply(BigDecimal.valueOf(0.10));
        total = total.add(iva);

        // Redondear a 2 decimales
        return total.setScale(2, RoundingMode.HALF_UP);
    }
}

