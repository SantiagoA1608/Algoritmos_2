import tads.*;
import java.util.*;
import functions.HashFunc;
import functions.IntHashFunc;

public class Ejercicio1 { // Terminado (Hay pedidos que ni dios sabe como no encuentra)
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

            if (estado.equals("A")) {
                int aux = 2;
                String value = "";
                while ((arr.length) > aux) {

                    value = value + arr[aux];
                    if (aux < arr.length - 1) {
                        value += " ";
                    }
                    aux++;
                }
                h.set(key, value);// carga el pedido cuando este armado el string
            }
            if (estado.equals("Q")) {
                if (!h.has(key)) {
                    System.out.println("Pedido no encontrado");
                } else {
                    System.out.println(h.get(key));
                }
            }
            if (estado.equals("E")) {
                if (h.has(key)) {
                    h.delete(key);
                    h.set(key, "Entregado");
                }
            }

        }
        s.close();
    }
}
