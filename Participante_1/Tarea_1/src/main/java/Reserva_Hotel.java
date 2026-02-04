import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import static java.time.temporal.ChronoUnit.DAYS;

public class Reserva_Hotel {
        /**
         * Calcula el total de una reserva de hotel.
         * @param entrada     Fecha de llegada
         * @param salida       Fecha de partida
         * @param precioNoche  Precio por cada noche (double)
         * @return             Total con descuentos e IVA aplicado como BigDecimal
         */

        public BigDecimal calcularTotal(LocalDate entrada, LocalDate salida, double precioNoche) {

            // TODO: 1. Validar que la salida sea después de la entrada y precio > 0
            // (De lo contrario, lanzar IllegalArgumentException)

                if (salida.isAfter(entrada)) {
                    System.out.println("Fechas correctas.");
                } else {
                    throw new IllegalArgumentException("La fecha de llegada no puede ser posterior a la fecha de entrada.");
                }

                if (precioNoche > 0) {
                    System.out.println("Precio correcto.");
                } else {
                    throw new IllegalArgumentException("El precio no puede ser 0.");
                }


            // TODO: 2. Calcular el número de noches entre las dos fechas

                long duracion = DAYS.between(entrada,salida);

            // TODO: 3. Calcular subtotal y aplicar descuento del 15% si noches > 7

            double subtotal = duracion * precioNoche;

            if (duracion > 7) {
                subtotal = subtotal - (subtotal*0.15);
            }

            // TODO: 4. Aplicar el 10% de IVA al subtotal

            double total = subtotal * 1.1;

            // TODO: 5. Retornar el valor con 2 decimales y redondeo HALF_UP
            BigDecimal totalRedondeado = new BigDecimal(total);
            totalRedondeado=totalRedondeado.setScale(2, RoundingMode.HALF_UP);

            return totalRedondeado; // Borrar esto al implementar, el null
        }

    }

