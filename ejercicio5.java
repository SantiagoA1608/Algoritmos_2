import java.util.Scanner;
import tads.*;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String[] aux = s.nextLine().split(" ");
        ListGraph g = new ListGraph(Integer.parseInt(aux[0]));
        int[] importante = new int[Integer.parseInt(aux[0]) + 1];
        PriorityQueue<Integer, Integer> colaImportantes = new Heap<>(Integer.parseInt(aux[0]), false);
        int cantA = 0;
        for (int i = 0; i < Integer.parseInt(aux[1]); i++) {// recorro las lineas y cargo todas las aristas al grafo
            String[] aux2 = s.nextLine().split(" ");
            int j = 0;
            while (Integer.parseInt(aux2[j + 1]) != 0) {// si el siguiente es 0
                g.insertArista(Integer.parseInt(aux2[j]), Integer.parseInt(aux2[j + 1]), 1);
                importante[Integer.parseInt(aux2[j])]++;
                j++;
                cantA++;
                if (importante[Integer.parseInt(aux2[j])] > 1) {// si llegue a el mas de una vez lo agrego a la cola de
                                                                // importantes
                    colaImportantes.push(Integer.parseInt(aux2[j]), 1);
                }
            }
            importante[Integer.parseInt(aux2[j])]++;// sumo el pen ultimo ya que cuando sea 0 no va a entrar al while
            if (importante[Integer.parseInt(aux2[j])] > 1) {// me fijo si el ultimo es importante
                colaImportantes.push(Integer.parseInt(aux2[j]), 1);
            }
        }
        PriorityQueue<Integer, Integer> cp = new Heap<>(cantA, false);
        int costoMin = Integer.MAX_VALUE;
        int vLadron = 0;
        while (!colaImportantes.isEmpty()) {// O(C(V+A))
            boolean[] visitados = new boolean[Integer.parseInt(aux[0]) + 1];
            int costoActual = 0;
            int v = colaImportantes.pop();
            visitados[v] = true;
            for (Arista a : g.ari(v)) {
                cp.push(a.getD(), 1);// cargo las aristas del vertice importante

            }
            while (!cp.isEmpty()) {
                int vActual = cp.pop();
                if (visitados[vActual] == false) {
                    visitados[vActual] = true;
                    costoActual++;
                }
            }
            if (costoActual < costoMin) {// si el acutal es menor al minimo cambio el minimo y guardo el vertice
                costoMin = costoActual;
                vLadron = v;
            }
        }
        System.out.println("El ladron se encuentra en: " + vLadron);
    }
}
