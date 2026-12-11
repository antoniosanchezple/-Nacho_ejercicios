/*Realizar un programa Java que inicialice un array numérico de 10 elementos y visualizar los
elementos que sean par y la posición en que se encuentra. */

import java.util.Scanner;
public class ejercicio_array_3 {
    public static void main(String[]args){
        final Scanner SC = new Scanner(System.in);

            int [] lista = new int[10];

            System.out.println("dame 10 numeros");
            for (int i = 0; i < 10; i++){
                lista[i] = SC.nextInt();
            }

            //int posicion = 0;

            for (int i=0; i<10; i++){
                int valor = lista[i];
                if (valor % 2 == 0){
                    System.out.println("Es n par el " + valor + " en la posición "+i);
                } 
            }

        SC.close();
    }
}
