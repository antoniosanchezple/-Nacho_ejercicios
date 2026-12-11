/*Realizar un programa Java que pida un número entero positivo de 10 cifras, y que compruebe
si el número es capicúa */

import java.util.Scanner;
public class ejercicio_array_10 {
    public static void main(String[]args){
        final Scanner SC = new Scanner(System.in);

            //Valores
            System.out.println("introduce numero/palabra");
            String numero = SC.nextLine();

            char [] numero_str = new char[numero.length()];

            for (int i=0; i < numero_str.length; i++){
                numero_str[i] = numero.charAt(i);
            }
            
            boolean capicula = true;
            for (int i = 0; i < numero_str.length/2; i++){
                if (numero_str[i] != numero_str[numero_str.length - 1 - i]){
                    capicula = false;
                }
            }
            
            if (capicula){
                System.out.println("es capicua");
            }
                else{
                    System.out.println("no lo es");
                }
            
        SC.close();
    }
}
