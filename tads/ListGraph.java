package tads;

public class ListGraph extends ListaArista{
   public int cantVertices;
   public ListaArista[] from;

   public ListGraph(int size){
      cantVertices = size;
      ListaArista[] g = new ListaArista[size];
      from = g;
   }
 
   


   

}
