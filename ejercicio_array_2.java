/*Realizar programa Java que permita cargar un vector numérico de 10 elementos desde teclado
y, posteriormente visualice el valor del elemento mayor y cuántas veces se repite en el
 vector este valor máximo. */
import java.util.Scanner;
public class ejercicio_array_2 {
    public static void main(String[]args){
        final Scanner SC = new Scanner(System.in);

            int [] v1 = new int[15];
            int [] v2 = new int[15];

            for (int i = 0; i < v1.length; i++){
                v1[i] = (int)(Math.random()*101);
                v1[i] = (int)(Math.random()*101);

            }

            int [] v = new int[15];
            for (int i = 0; i < v1.length; i++){
                v[i] = v1[i] + v2[i];
                System.out.println(v1[i]+ "+" + v2[i] + "=" + v[i]);
            }
 
        SC.close();
    }
}
