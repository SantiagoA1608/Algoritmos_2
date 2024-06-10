import java.util.Scanner;
import tads.*;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String[] aux = s.nextLine().split(" ");
        ListGraph g = new ListGraph(Integer.parseInt(aux[0]));
        int[] importante = new int[Integer.parseInt(aux[0])];
        for (int i = 0; i < Integer.parseInt(aux[1]); i++) {// recorro las lineas y cargo todas las aristas al grafo
            String[] aux2 = s.nextLine().split(" ");
            int j = 0;
            while (Integer.parseInt(aux2[j + 1]) != 0) {// si el siguiente es 0
                g.insertArista(Integer.parseInt(aux2[j]), Integer.parseInt(aux2[j + 1]), 1);

                j++;
            }
        }

    }
}
