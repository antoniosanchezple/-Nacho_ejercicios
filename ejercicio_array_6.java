/*Realizar un programa Java que cargue un vector con las notas de los 40 alumnos de una clase
y visualice el número de alumnos aprobados, el número de alumnos suspensos y la nota media
de la clase, y el número de calificaciones superiores a la media.*/

import java.util.Scanner;
public class ejercicio_array_6 {
    public static void main(String[]args){
        final Scanner SC = new Scanner(System.in);

            int [] lista_alumnos = new int[40];

            System.out.println("¿que notas tienen?");
            for (int i = 0; i < 40; i++){
                lista_alumnos[i] = (int)(Math.random()*10+1);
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

