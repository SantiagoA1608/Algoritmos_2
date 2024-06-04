import tads.*;
import java.util.Scanner;

public class Ejercicio2 { // TERMINADO
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int largo = n;
        Heap<Integer, Integer> h = new Heap<Integer, Integer>(largo, false);
        for (int i = 0; i < n; i++) { // ingresa todas las piedras
            int piedra = s.nextInt();
            h.push(piedra, piedra);
        }
        while (!h.isEmpty()) {
            int piedra1 = h.pop();
            if (!h.isEmpty()) {// checkeo que no me quede sin piedras
                int piedra2 = h.pop();
                int resto = abs((piedra1 - piedra2));
                if (resto != 0 || h.isEmpty()) {
                    h.push(resto, resto);
                }
            } else {
                System.out.println(piedra1);
            }

        }
    }

    public static int abs(int a) {
        if (a < 0)
            return (-1) * a;
        else
            return a;
    }
}
