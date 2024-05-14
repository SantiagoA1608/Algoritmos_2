package tads;

public class ListGraph extends Arista{
   public int cantNodos;
   public [] from;

   class listaArista{
      
   }

   public ListGraph(int size){
      cantNodos = size+1;
      for (int i = 0; i < size; i++) {
         from[i] = i;
      }
   }  

   

}
