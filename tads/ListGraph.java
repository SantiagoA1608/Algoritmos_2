package tads;

import java.util.LinkedList;

public class ListGraph{
   public int cantVertices;
   public LinkedList<Arista>[] vertices;

   private class Arista{
      int origen;
      int destino;
      int peso;
      public Arista(int o,int d,int p){
          origen = o;
          destino = d;
          peso = p;
      }
   }

   public ListGraph(int size){
      cantVertices = size;
      LinkedList<Arista>[] g = new LinkedList[size];
      for(int i = 1; i < size;i++){
         g[i]= null;
      }
      vertices = g;
   }

   public void insertarArista(Arista a, int V){
      this.vertices[V].add(a);
   }

   public int cantAristas(int V){
      int ret=0;
      this.vertices[V].cantNodos();
   }
 
   


   

}
