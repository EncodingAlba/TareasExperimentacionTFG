

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.lang.*;

import static java.time.temporal.ChronoUnit.DAYS;

public class Reserva_Hotel_C0 {




        /**
         * Calcula el total de una reserva de hotel.
         * @param entrada      Fecha de llegada
         * @param salida       Fecha de partida
         * @param precioNoche  Precio por cada noche
         * @return             Total con descuentos e IVA aplicado como BigDecimal
         */
        public BigDecimal calcularTotal(LocalDate entrada, LocalDate salida, double precioNoche) {
          //  LocalDate fechaActual = LocalDate.now();


            // TODO: 1. Validar que la salida sea después de la entrada y precio > 0
            // (De lo contrario, lanzar IllegalArgumentException)
            try{
                if(salida.isAfter(entrada)) {
                        System.out.println("Todo ok");
                }
                if(salida.isBefore(entrada)){
                    System.out.println( "Salida incorrecta" );
                }
                else if(precioNoche > 0){
                    System.out.println("Mal");
                }
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException(e);
            }
            // TODO: 2. Calcular el número de noches entre las dos fechas
            long dias = DAYS.between(entrada, salida);
            System.out.println("Numero de dias: " + dias);

            // TODO: 3. Calcular subtotal y aplicar descuento del 15% si noches > 7
            double precioTotal;
            if (dias > 7) {
                precioTotal = (dias * precioNoche * 0.15);
            }
            else {
                precioTotal = (dias * precioNoche);
            }
            System.out.println("Precio:"+ precioTotal);

            // TODO: 4. Aplicar el 10% de IVA al subtotal
            double precioFinal = precioTotal*1.1;

            // TODO: 5. Retornar el valor con 2 decimales y redondeo HALF_UP

            BigDecimal precioRedondeado = new BigDecimal(precioFinal);
            precioRedondeado = precioRedondeado.setScale(2, RoundingMode.HALF_UP);
            return precioRedondeado;
        }
    }

