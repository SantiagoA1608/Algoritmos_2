import java.util.Scanner;

public class Ejercicio8 {

    public static void main(String args[]) { // TERMINADO
        Scanner s = new Scanner(System.in);
        int[] arr = new int[s.nextInt()];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = s.nextInt();
        }
        int ret = DAC(arr);
        System.out.println(ret);
        s.close();
    }

    public static int DAC(int[] arr) {
        int ret = 0;
        int mid = (arr.length / 2);
        int pos = mid % 3;
        if (arr.length <= 2) { // Caso Base
            ret = arr[0];
        } else {

            // DIV

            if (pos == 1) { // Caso quedo en medio de dos
                if (arr[mid] == arr[mid + 1] && arr[mid - 1] == arr[mid]) {
                    return DAC(reSize(arr, mid + 2, arr.length)); // DIV
                } else { // el error esta a la izquierda
                    int aux = 0;
                    while (arr.length >= (mid + aux) + 1 && arr[mid] == arr[mid + aux]) { // me fijo donde esta el
                                                                                          // distino
                        aux++;
                    }
                    if (arr.length <= mid + aux) {
                        ret = arr[0];
                    } else {
                        return DAC(reSize(arr, 0, mid + aux));
                    }
                }
                // El infiltrado esta a la izq
            }
            if (pos == 2) {
                if (arr[mid] == arr[mid - 2]) {
                    return DAC(reSize(arr, mid + 1, arr.length));
                } else { // el error esta a la izquierda
                    int aux = 0;
                    while (arr.length >= (mid + aux) + 1 && arr[mid] == arr[mid + aux]) { // me fijo donde esta el
                                                                                          // distino
                        aux++;
                    }
                    if (arr.length <= mid + aux) {
                        ret = arr[0];
                    } else {
                        return DAC(reSize(arr, 0, mid + aux));
                    }
                }
            }

            if (pos == 0) {
                if (arr[mid] == arr[mid + 2]) {
                    return DAC(reSize(arr, mid + 3, arr.length));
                } else { // el error esta a la izquierda
                    int aux = 0;
                    while (arr.length >= (mid + aux) + 1 && arr[mid] == arr[mid + aux]) { // me fijo donde esta el
                                                                                          // distino
                        aux++;
                    }
                    if (arr.length <= mid + aux) {
                        ret = arr[0];
                    } else {
                        return DAC(reSize(arr, 0, mid + aux));
                    }
                }
            }
        }

        // MERGE
        return ret;

    }

    public static int[] reSize(int[] arr, int ini, int fin) { // O(n/2)
        int[] newArr = new int[(fin - ini)];
        int j = 0;
        for (int i = ini; i < fin; i++) {
            newArr[j] = arr[i];
            j++;
        }
        return newArr;
    }

}
