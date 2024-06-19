import java.util.Scanner;
import tads.*;

public class Ejercicio9 {
    public static void main(String[] args) { // TERMINADOOOO
        Scanner s = new Scanner(System.in);
        String[] dimensiones = s.nextLine().split(" ");
        int x = Integer.parseInt(dimensiones[0]);
        int y = Integer.parseInt(dimensiones[1]);

        System.out.println(caminosPrimos(x, y));

    }

    public static int caminosPrimos(int x, int y) {
        int[][] tab = new int[x][y];
        int m = max(x, y);
        tab[0][0] = 1; // caso base
        LinkedList<Integer> primos = getPrimos(m); // O(m log(log m))
        for (int i = 0; i < x; i++) { // O(x) => O(xyp)
            for (int j = 0; j < y; j++) {// O(y)
                for (int p : primos) {// O(p)
                    if ((j - p) >= 0 && (i - p) >= 0) {
                        tab[i][j] += tab[i][j - p] + tab[i - p][j];
                    } else { // se me fue de rango y me fijo cual de los 2 fue
                        if ((j - p) >= 0) {
                            tab[i][j] += tab[i][j - p];
                        }
                        if ((i - p) >= 0) {
                            tab[i][j] += tab[i - p][j];
                        }
                    }
                }
            }
        }
        return tab[x - 1][y - 1];
    }

    public static LinkedList<Integer> getPrimos(int n) {
        boolean[] esPrimo = new boolean[n + 1];
        for (int i = 2; i <= n; i++) {
            esPrimo[i] = true;
        }

        for (int i = 2; i * i <= n; i++) {// recorro el array viendo si la pos es prima

            if (esPrimo[i]) {// si es primo

                for (int j = i * i; j <= n; j += i) { // marco los multiplos como no primos

                    esPrimo[j] = false;
                }
            }
        }

        LinkedList<Integer> primos = new LinkedList<>();// los cargo a una lista
        for (int i = 2; i < n; i++) {
            if (esPrimo[i]) {
                primos.add(i);
            }
        }
        return primos;
    }

    public static int max(int a, int b) {
        if (a > b)
            return a;
        else
            return b;
    }
}
