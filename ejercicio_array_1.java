/*Realizar programa Java que permita cargar un vector numérico de 10 elementos desde teclado
y, posteriormente visualice el valor del elemento mayor y cuántas veces se repite en el
 vector este valor máximo. */
import java.util.Scanner;
public class ejercicio_array_1 {
    public static void main(String[]args){
        final Scanner SC = new Scanner(System.in);

            //Valores
            int [] lista = new int [10];

            //Programa
            System.out.println("Dame una lista de 10 numeros");
            for (int i = 0; i < 10; i++){
                lista[i] = SC.nextInt();    
            }   
            
            int mayor = 0;
            int repetido = 0;

            System.out.println(("Tu lista contiene:"));
            for (int i = 0; i < 10; i++){
                int termino_i = lista[1];
                if (termino_i > mayor){
                    mayor = termino_i;
                    repetido=1;
                }
                else if (termino_i==mayor){
                    repetido=repetido + 1;
                }
            }

            System.out.println("el numero mayor es" + mayor);
            System.out.println("se ha repetido" + repetido);

        SC.close();
    }
}
