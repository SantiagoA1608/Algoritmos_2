import tads.*;
import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) { // TERMINADO
        boolean salida = true;
        Scanner s = new Scanner(System.in);
        int potencia = s.nextInt();
        int cantVirus = s.nextInt();
        PriorityQueue<Integer, Integer> cp = new Heap<Integer, Integer>(cantVirus, true);
        for (int i = 0; i < cantVirus; i++) {
            int v = s.nextInt();
            cp.push(v, v);
        }
        while (!cp.isEmpty() && salida) {
            int virus = cp.pop();
            if (potencia >= virus) {
                potencia += virus;
            } else {
                salida = false;
            }
        }
        if (salida == false) {
            System.out.println("false");
        } else {
            System.out.println("true");
        }
    }
}
