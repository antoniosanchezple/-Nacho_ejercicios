/*Hacer un programa que realice las siguientes funciones:
 1- Llenar un array con las estaturas de los alumnos de una clase (Previamente
habremos pedido que se introduzca por teclado en número de alumnos de la clase).
 2- Suma de todas las estaturas de la clase.
 3- Calculo de la media de estaturas.
 4- Visualizar cuántos son más altos que la media y cuantos más bajos.*/

import java.util.Scanner;
public class ejercicio_array_5 {
    public static void main(String[]args){
        final Scanner SC = new Scanner(System.in);

            System.out.println("Cuantos alumnos");
                int n = SC.nextInt();
                int [] lista_alumnos = new int[n];

            for (int i = 0; i < n; i++){
                System.out.println("¿que altura tienen?");
                lista_alumnos[i] = SC.nextInt();
            }

            int suma_alturas = 0;
            int media_alturas = 0;
            int c_alturas=0;
            int altos = 0;
            int bajos = 0;

            for (int i=0; i<n; i++){
                suma_alturas = suma_alturas + lista_alumnos[i];
                c_alturas++;

                if (lista_alumnos[i] > media_alturas){
                    altos++;
                    System.out.println("el alumno "+lista_alumnos[i] + "es mas alto que la media");
                } else if (lista_alumnos[i] < media_alturas){
                    bajos++;
                    System.out.println("el alumno "+lista_alumnos[i] + "es mas bajo que la media");
                }
            }

            media_alturas = suma_alturas / c_alturas;
            System.out.println("suma alturas " + suma_alturas);
            System.out.println("media alturas= " + media_alturas);
            System.out.println("n alumnos sobre la media " + altos);
            System.out.println("n alumnos bajo la media= " + bajos);

        SC.close();
    }
}