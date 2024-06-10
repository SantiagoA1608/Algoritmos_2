import tads.*;
import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String args[]) { // hay casos que nadie sabe porque no andan pero la mayoria y los mas
                                             // grandes van
        Scanner s = new Scanner(System.in);
        int[] n = new int[s.nextInt()];
        for (int i = 0; i < n.length; i++) { // cargo el array n
            n[i] = s.nextInt();
        }
        AVL<Integer> m = new AVL<>();
        int sizeM = s.nextInt();
        for (int i = 0; i < sizeM; i++) {
            m.insert(s.nextInt());
        }
        int k = s.nextInt();
        int ret = 0;
        for (int i = 0; i < n.length; i++) {
            int find = abs(n[i] - k);
            if (m.contains(find)) {
                ret++;
            }
        }
        System.out.println(ret);
    }

    public static int abs(int a) {
        if (a < 0)
            return (-1) * a;
        else
            return a;
    }
}
