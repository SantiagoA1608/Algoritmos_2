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
            if (estado != "E") {
                ArrayList<String> pedidio = new ArrayList<>();
                while (cadena.hasNext()) {
                    h.set(key, cadena.nextLine());

                }
            }

        }
        s.close();
    }
}
