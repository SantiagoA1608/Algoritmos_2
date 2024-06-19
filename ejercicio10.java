import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        s.nextLine();
        String[] aux = new String[n];
        boolean[][] origen = new boolean[n][n];
        boolean[][] destino = origen;
        for (int i = 0; i < destino.length; i++) {
            for (int j = 0; j < destino.length; j++) {
                destino[i][j] = true;
            }
        }
        boolean ret = caballoBT(origen, destino, origen);

    }

    public static boolean caballoBT(boolean[][] origen, boolean[][] destino, boolean[][] solCandidata) {
        if (esSolucion(origen, destino)) {
            return true;
        }
        boolean[][] sol = solCandidata;
        int[][] movs = { { -1, -2 }, { 1, -2 }, { -1, 2 }, { 1, 2 }, { -2, -1 }, { 2, -1 }, { -2, 1 }, { 2, 1 } };
        for (int[] mov : movs) {
            if (esMovimientoValido(mov) && todaviaNoPase(mov, solCandidata)) {
                agregarASol(mov, sol);
                sol = caballoBT(sol, destino, sol);
                quitarDeSolCandidata(mov, solCandidata);
                if (esSolucion(sol)) {
                    return sol;
                }
            }
        }
        return false;
    }

    public static boolean esSolucion(boolean[][] origen, boolean[][] sol) {
        if (origen == sol)
            return true;
        else
            return false;
    }

}
