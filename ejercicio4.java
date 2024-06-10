import java.util.Scanner;
import tads.*;

public class Ejercicio4 {

    public static void main(String args[]) { // solucionar iterator
        Scanner s = new Scanner(System.in);
        int cantV = s.nextInt();
        int cantA = s.nextInt();
        s.nextLine();
        ListGraph g = new ListGraph(cantV);
        for (int i = 0; i < cantA; i++) {// cargo las aristas al grafo
            String[] aux = s.nextLine().split(" ");
            int o = Integer.parseInt(aux[0]);
            int d = Integer.parseInt(aux[1]);
            g.insertArista(o, d, 1);
        }
        PriorityQueue<Integer, Integer> cola = new Heap<>(cantA, true);// creo la cola prioridad para bsf
        boolean[] llega = new boolean[cantV + 1];
        llega[1] = true;// marco punto de partida en true
        LinkedList<Arista> ari1 = g.aristas(1);
        for (Arista a : ari1.elem()) {// cargo los vertices vecinos de 1
            cola.push(a.getD(), 1); // agrego el vertice de destino a la cola
        }
        while (!cola.isEmpty()) {
            int v = cola.pop();
            if (llega[v] == false) {// si ya fue visitado no vuelvo a entrar
                llega[v] = true;
                for (Arista ari : g.ari(v)) {
                    cola.push(ari.getD(), 1);
                }
            }
        }
        int cantD = s.nextInt();
        for (int i = 1; i < cantD + 1; i++) {
            int v = s.nextInt();
            if (llega[v]) {
                System.out.println(v + " si");
            } else {
                System.out.println(v + " no");
            }

        }
    }

}
