import tads.*;
import java.util.*;
import functions.HashFunc;
import functions.IntHashFunc;

public class ejercicio1 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String linea = s.nextLine();
        int largo = Integer.parseInt(linea);
        HashFunc<Integer> h1 = new IntHashFunc();
        OpenHashMap h = new OpenHashMap<>(h1, largo);
        for (int i = 0; i < largo; i++) {
            Scanner cadena = new Scanner(linea);
            String estado = cadena.nextLine();
            int key = cadena.nextInt();
            if (estado == "A") {
                ArrayList<String> pedidio = new ArrayList<>();
                while (cadena.hasNext()) {
                    h.set(key, cadena.nextLine());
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
