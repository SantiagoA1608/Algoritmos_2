import tads.*;
import java.util.*;
import functions.HashFunc;
import functions.IntHashFunc;
public class ejercicio1 {
    public static void main(String[] args){
        Scanner s= new Scanner(System.in);
        int linea = s.nextInt();
        HashFunc<Integer> h1= new IntHashFunc();
        OpenHashMap h = new OpenHashMap<>(h1, linea);
    }
}
