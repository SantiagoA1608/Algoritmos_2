import tads.*;
import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        int potencia = s.nextInt();
        int cantVirus = s.nextInt();
        PriorityQueue<Integer, Integer> cp = new Heap<Integer, Integer>(cantVirus, true);
        for (int i = 0; i < cantVirus; i++) {
            int v = s.nextInt();
            cp.push(v, v);
        }
        while (potencia > 0 && !cp.isEmpty()) {
            potencia = potencia - cp.pop();
        }
        if (potencia < 0) {
            System.out.println("false");
        } else {
            System.out.println("true");
        }
    }
}
