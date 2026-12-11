import java.util.Scanner;
public class array {
    public static void main(String[]args){
        final Scanner SC = new Scanner(System.in);

        System.out.println("introduce longitud");
        int longitud =SC.nextInt();
        int [] lista = new int [longitud];
       
        for (int i = 0; i < 4; i++){
            System.out.println("Dame 4 numeros para mi lista");
            lista[i] = SC.nextInt();       
        }

        //Salida
        System.out.println(("Tu lista contiene:"));
        for (int i = 0; i < 4; i++){
            int v = lista[i];
            System.out.println("posicion" + i + ":" + v);
                  
        }
        SC.close();
    }
}
