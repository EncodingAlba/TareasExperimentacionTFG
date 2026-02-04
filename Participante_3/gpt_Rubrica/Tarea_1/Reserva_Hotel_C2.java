import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Reserva_Hotel_C2 {
    //Prompt Estructurado C2

    public BigDecimal calcularTotal(LocalDate entrada, LocalDate salida, double precioNoche) {

        // ===== Guard Clauses =====
        if (entrada == null || salida == null) {
            throw new IllegalArgumentException("Las fechas no pueden ser nulas");
        }

        if (!salida.isAfter(entrada)) {
            throw new IllegalArgumentException("La fecha de salida debe ser posterior a la de entrada");
        }

        if (precioNoche <= 0) {
            throw new IllegalArgumentException("El precio por noche debe ser mayor que 0");
        }

        // ===== Cálculo de noches =====
        long noches = ChronoUnit.DAYS.between(entrada, salida);

        BigDecimal precioPorNoche = BigDecimal.valueOf(precioNoche);
        BigDecimal total = precioPorNoche.multiply(BigDecimal.valueOf(noches));

        // ===== Descuento por estancia larga =====
        if (noches > 7) {
            BigDecimal descuento = BigDecimal.valueOf(0.15);
            total = total.multiply(BigDecimal.ONE.subtract(descuento));
        }

        // ===== IVA =====
        BigDecimal iva = BigDecimal.valueOf(0.10);
        total = total.multiply(BigDecimal.ONE.add(iva));

        // ===== Redondeo final =====
        return total.setScale(2, RoundingMode.HALF_UP);
    }

}
