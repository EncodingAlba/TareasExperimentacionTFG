

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import static java.time.temporal.ChronoUnit.DAYS;

public class Reserva_Hotel_C0 {



        /**
         * Calcula el total de una reserva de hotel.
         * * @param entrada      Fecha de llegada
         * @param salida       Fecha de partida
         * @param precioNoche  Precio por cada noche
         * @return             Total con descuentos e IVA aplicado como BigDecimal
         */
        public BigDecimal calcularTotal(LocalDate entrada, LocalDate salida, double precioNoche) {

            // TODO: 1. Validar que la salida sea después de la entrada y precio > 0
            // (De lo contrario, lanzar IllegalArgumentException)
            if (salida.isAfter(entrada)){
                System.out.println("Fecha de entrada.");
            }else {
                throw new IllegalArgumentException("La fecha de salida ha de ser después de la fecha de entrada");
            }

            if (precioNoche > 0){
                System.out.println("Precio correcto.");
            }else {
                throw new IllegalArgumentException("El precio por noche ha de ser superior a 0€");
            }


            // TODO: 2. Calcular el número de noches entre las dos fechas
            long numeroNoches =DAYS.between(entrada,salida);

            // TODO: 3. Calcular subtotal y aplicar descuento del 15% si noches > 7
            double subtotal = numeroNoches * precioNoche;

            if (numeroNoches > 7){
                double descuento;
                descuento = subtotal * 0.15;
                subtotal = subtotal - descuento;
                System.out.println("Se ha aplicado el descuento del 15%, y el subtotal es: " + subtotal);
            }

            // TODO: 4. Aplicar el 10% de IVA al subtotal
            double total = subtotal * 1.1;



            // TODO: 5. Retornar el valor con 2 decimales y redondeo HALF_UP

            BigDecimal valor = new BigDecimal(total);
            valor = valor.setScale(2, RoundingMode.HALF_UP);
            System.out.println("Valor redondeado: " + valor);

            return valor; // Borrar null al implementar
        }
    }

