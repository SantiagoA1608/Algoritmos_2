import tads.*;
import java.util.Scanner;

public class Ejercicio7 {
    Scanner s = new Scanner(System.in);
    int potencia = s.nextInt();
    int cantVirus = s.nextInt();
    PriorityQueue<Integer,Integer> cP = new Heap<Integer,Integer>(cantVirus, false); //
    for(
    int i = 0;i<cantVirus;i++)
    {

        int v = s.nextInt();
        cP.push(v, v);
    }while(potencia>0&&!cP.isEmpty())
    {
        potencia -= cP.pop();
    }if(potencia<0)
    {
        System.out.println("false");
    }else
    {
        System.out.println("true");
    }
}
