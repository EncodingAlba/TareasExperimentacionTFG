

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import static java.time.temporal.ChronoUnit.DAYS;

public class Reserva_Hotel_C0 {


    private double precioFinal;
    private double iva = 1.1;
    private double descuento = 0.15;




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
            try{


                if(salida.isAfter(entrada)){
                    System.out.println( "Fecha Correcta para hacer la reserva");

                    if(precioNoche > 0){
                        System.out.println("Precio noche correcto");
                    }

                }else{
                    throw new IllegalArgumentException("Fecha reserva incorrecta");


                }


            }catch(IllegalArgumentException e){
                System.out.println("Error al configurar fecha: " + e);
            }

            // TODO: 2. Calcular el número de noches entre las dos fechas

                long dias = DAYS.between(entrada, salida);
            System.out.println("El número de noches de la reserva es: "+ dias);


            // TODO: 3. Calcular subtotal y aplicar descuento del 15% si noches > 7
            if(dias > 7) {
                System.out.println("Tu reserva tiene descuento del 15%");
                double precioReserva = (precioNoche * dias);
                double precioNocheDescuento = precioReserva - (precioReserva * 0.15);// double precioNOcheDescuento = precionochedescuento - (precionochedescuento* descuento)
                System.out.println("Tu precio de reserva con descuento sin iva es: " + precioNocheDescuento);
                precioFinal = precioNocheDescuento * iva;


            }else if(dias <=0){
                System.out.println("No se puede hare tu reserva");
            } else{
                System.out.println("Tu reserva no es superior a 7 días, no tienes descuento");
                System.out.println("Tu reserva por noche cuesta: " + precioNoche);
                precioFinal = (precioNoche * dias) + iva;
            }

            // TODO: 4. Aplicar el 10% de IVA al subtotal





            // TODO: 5. Retornar el valor con 2 decimales y redondeo HALF_UP
            BigDecimal mValue = new BigDecimal(precioFinal);
            mValue = mValue.setScale(2, RoundingMode.HALF_UP);


            return mValue; // Borrar null al implementar
        }
    }

