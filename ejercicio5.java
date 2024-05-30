import java.util.Scanner;
import tads.*;

public class ejercicio5 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        LinkedList<Integer> vImportantes = new LinkedList<Integer>();
        String[] sv = s.nextLine().split(" ");
        int[] v = new int[Integer.parseInt(sv[0]) + 1]; // O(V)
        for (int i = 0; i < Integer.parseInt(sv[1]); i++) { // recorro la cantidad de lineas y todas las artistas O(E)
            String[] sa = s.nextLine().split(" ");
            int j = 0;
            while (Integer.parseInt(sa[j]) != 0) {// recorro la linea hasta encontrar el 0
                int vertice = Integer.parseInt(sa[j]);
                if (v[vertice] != 1) { // chequeo si lo visite antes
                    v[vertice]++;// sumo uno al vertice para ver si es parada importante
                } else {
                    vImportantes.add(v[vertice]);
                } // Lo agrego a la lista de los importantes
                j++;
            }

        }
    }
}
