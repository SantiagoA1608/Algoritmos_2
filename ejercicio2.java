import tads.*;
import java.util.Scanner;

public class ejercicio2 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int largo = n;
        PriorityQueue<Integer, Integer> cp = new Heap<Integer, Integer>(n, false);
        for (int i = 0; i < n; i++) { // ingresa todas las piedras
            int piedra = s.nextInt();
            cp.push(piedra, piedra);
        }
        while (!cp.isEmpty()) {
            int piedra1 = cp.pop();
            if (!cp.isEmpty()) {// checkeo que no me quede sin piedras
                int piedra2 = cp.pop();
                int resto = abs((piedra1 - piedra2));
                cp.push(resto, resto);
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
