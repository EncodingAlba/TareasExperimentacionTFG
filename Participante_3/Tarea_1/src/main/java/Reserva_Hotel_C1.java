//Prompt Simple C1
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;


public class Reserva_Hotel_C1 {




        public BigDecimal calcularTotal(LocalDate entrada, LocalDate salida, double precioNoche) {
            // Validaciones iniciales
            if (salida == null || entrada == null || !salida.isAfter(entrada)) {
                throw new IllegalArgumentException("La fecha de salida debe ser posterior a la fecha de entrada.");
            }
            if (precioNoche <= 0) {
                throw new IllegalArgumentException("El precio por noche debe ser mayor que cero.");
            }

            // Cálculo de noches
            long noches = ChronoUnit.DAYS.between(entrada, salida);

            // Conversión a BigDecimal
            BigDecimal precioPorNoche = BigDecimal.valueOf(precioNoche);
            BigDecimal total = precioPorNoche.multiply(BigDecimal.valueOf(noches));

            // Descuento del 15% si más de 7 noches
            if (noches > 7) {
                BigDecimal descuento = total.multiply(BigDecimal.valueOf(0.15));
                total = total.subtract(descuento);
            }

            // Aplicar IVA del 10%
            BigDecimal iva = total.multiply(BigDecimal.valueOf(0.10));
            total = total.add(iva);

            // Redondeo a 2 decimales
            return total.setScale(2, RoundingMode.HALF_UP);
        }


}
