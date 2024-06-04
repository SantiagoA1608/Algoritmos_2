import tads.*;
import java.util.*;
import functions.HashFunc;
import functions.IntHashFunc;

public class Ejercicio1 { // Solucionar toString
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String linea = s.nextLine();
        int largo = Integer.parseInt(linea);
        HashFunc<Integer> h1 = new IntHashFunc();
        OpenHashMap<Integer, String> h = new OpenHashMap<Integer, String>(h1, largo);
        for (int i = 0; i < largo; i++) {
            String cadena = s.nextLine();
            String[] arr = cadena.split(" ");
            String estado = arr[0];
            int key = Integer.parseInt(arr[1]);
            if (estado == "A") {
                ArrayList<String> pedidio = new ArrayList<>();
                int aux = 2;
                while ((arr.length - 1) > aux) {
                    h.set(key, arr[aux]);
                    aux++;
                }
            }
            if (estado == "Q") {
                if (h.get(key) == null) {
                    System.out.println("Pedido no encontrado");
                } else {
                    System.out.println(h.get(key));
                }
            }
            if (estado == "E") {
                h.delete(key);
                h.set(key, "Entregado");
            }

        }
        s.close();
    }
}
