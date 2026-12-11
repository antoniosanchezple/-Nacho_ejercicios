

import java.util.Scanner;
public class ejercicio_array_7 {
    public static void main(String[]args){
        final Scanner SC = new Scanner(System.in);

            //Valores
            int [] lista = new int [10];

            System.out.println("mete valor");
            int n =SC.nextInt();
            
            for (int i = 0; i < lista.length; i++){
                lista[i] = (int)(Math.random()*100+1);
            }   

            Arrays.sort(lista);

            boolean cambiado = false;
            for (int i = 0; i < lista.length; i++){
                if (lista[i] < n && cambiado == false){
                    lista[i] = n;
                    cambiado = true;
                    //break;
                }
            }

            for (int i = 0; i < lista.length; i++){
                System.out.println(lista[i]);
            } 

        SC.close();
    }
}
