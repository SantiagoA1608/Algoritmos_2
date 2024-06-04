import tads.*;
import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String args[]) { // Ver Arreglar insertar
        Scanner s = new Scanner(System.in);
        int largoA = s.nextInt();
        int[] a = new int[largoA + 1];
        AVL<Integer> b = new AVL<>();
        for (int i = 1; i < a.length; i++) {// lleno a con todos sus datos
            int dato = s.nextInt();
            a[i] = dato;
        }
        int largoB = s.nextInt();
        for (int i = 0; i < largoB; i++) {// cargo todos los datos de b
            b.insert(s.nextInt());
        }
        int k = s.nextInt();// el maldito numero de la suma
        int cant = 0;
        for (int i = 1; i < a.length; i++) {
            int resto = abs(a[i] - k);
            if (b.contains(resto)) {
                cant++;
            }
        }
        System.out.println(cant);
    }

    public static int abs(int a) {
        if (a < 0)
            return (-1) * a;
        else
            return a;
    }
}
