import tads.*;
import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) { // TERMINADO
        Scanner s = new Scanner(System.in);
        int cantV = s.nextInt();
        int cantCalles = s.nextInt();
        s.nextLine();
        ListGraphCalle g = new ListGraphCalle(cantV);
        LinkedList<AristaCalle> camino = new LinkedList<>();
        for (int i = 0; i < cantCalles; i++) { // Inserta todas las calles al grafo
            String[] calle = s.nextLine().split(" ");
            int o = Integer.parseInt(calle[0]);
            int d = Integer.parseInt(calle[1]);
            int id = Integer.parseInt(calle[2]);
            int dist = Integer.parseInt(calle[3]);
            int flujo = Integer.parseInt(calle[4]);
            int estado = Integer.parseInt(calle[5]);
            g.insertCalle(o, d, id, dist, flujo, estado, false);
            g.insertCalle(d, o, id, dist, flujo, estado, true);
        }
        // Comienza la magia de kruskal O(n Log n)
        PriorityQueue<AristaCalle, AristaCalle> cp = new Heap<>(cantCalles, true);
        for (int i = 1; i < cantV; i++) {
            for (AristaCalle calle : g.calles(i)) { // Inserta todas las calles a la cp O(L log(B))
                cp.push(calle, calle);
            }
        }
        DisJointSet dj = new DisJointSet(cantV);
        while (!cp.isEmpty() && camino.size() < cantV) {
            AristaCalle a = cp.pop();
            if (!cp.isEmpty()) {
                if (dj.find(a.getO()) != dj.find(a.getD())) {// Termina kruskal con a primero
                    dj.join(a.getO(), a.getD());
                    camino.addEnd(a);
                }
            }

        }
        // FIN DE KRUSKAL ;(
        int dTotal = 0;
        int promedio = 0;
        int cantC = 0;
        for (AristaCalle calle : camino) {
            System.out.println(calle);
            dTotal += calle.getDistancia();
            promedio += calle.getEstado();
            cantC++;
        }
        System.out.println("Distancia total a reparar: " + dTotal);
        System.out.println("Estado promedio de las calles reparadas: " + (promedio / cantC));

        s.close();
    }

}
