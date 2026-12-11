/*Realizar programa Java que permita cargar un vector numérico de 10 elementos desde teclado
y, posteriormente visualice la media de los elementos que se encuentran en las posiciones
pares (0,2,4,….) y la media de los elementos que se encuentran en las posiciones impares(1,
3, 5…..) del vector. La tabla sólo debe ser recorrida una vez.*/

import java.util.Scanner;
public class ejercicio_array_4 {
    public static void main(String[]args){
        final Scanner SC = new Scanner(System.in);

            int [] lista = new int[10];

            System.out.println("dame 10 numeros");
            for (int i = 0; i < 10; i++){
                lista[i] = SC.nextInt();
            }

            int media_pares = 0;
            int media_impares = 0;
            int c_par=0;
            int c_impar=0;

            for (int i=0; i<10; i++){
                
                if (i % 2 == 0){
                    media_pares = media_pares + lista[i];
                    c_par++;
                    
                } else if (i % lista[i] != 0){
                    System.out.println("las posiciones impares son "+i);
                    media_pares = media_impares + lista[i];
                    c_impar++;
                }
            }
            media_pares = media_pares/c_par;
            media_impares = media_impares/c_impar;
            System.out.println("media valores posiciones pares=" + media_pares);
            System.out.println("media valores posiciones pares=" + media_impares);

        SC.close();
    }
}