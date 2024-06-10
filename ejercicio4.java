import java.util.Scanner;
import tads.*;

public class Ejercicio4 {

    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);
        int vertices = s.nextInt();
        ListGraph g = new ListGraph(vertices);
        boolean[] llega = new boolean[vertices + 1];// O(V)
        llega[1] = true;
        int cantA = s.nextInt();
        PriorityQueue<Integer, Integer> cA = new Heap<Integer, Integer>(vertices, true);
        int[] a = new int[2];
        s.nextLine();
        for (int i = 0; i < cantA; i++) {// O(A)
            String[] Sa = s.nextLine().split(" ");
            a[0] = Integer.parseInt(Sa[0]);
            a[1] = Integer.parseInt(Sa[1]);
            g.insertArista(a[0], a[1], 1);// inserto todas las aristas al grafo

        }
        LinkedList<Arista> aList = new LinkedList<>();
        aList = g.aristas(1);
        for (int i = 0; i < aList.size() - 1; i++) {
            cA.push(aList.get(i).getD(), 1);// inserto arista sin importar la prioridad
        }
        while (!cA.isEmpty()) {// veo que llegue
            int v = cA.pop();
            if (llega[v] != true) {
                llega[v] = true;// marco que llegue
                aList = g.aristas(v);
                for (int i = 0; i < aList.size() - 1; i++) {
                    cA.push(aList.get(i).getD(), 1);// inserto vertices sin importar la prioridad
                }
            }
        }
        int destinos = s.nextInt();
        for (int i = 1; i < destinos + 1; i++) {
            int v = s.nextInt();
            if (llega[v]) {
                System.out.println(v + " si");
            } else {
                System.out.println(v + " no");
            }

        }
    }

}
