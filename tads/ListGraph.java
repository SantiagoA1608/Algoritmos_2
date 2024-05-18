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

   public LinkedList<Arista> aristas(int V){
      LinkedList<Arista> retur = new LinkedList<Arista>();
      for (int i = 0; i < vertices[V].size(); i++) {
         retur.add(vertices[V].get(i));
      }
      return retur;
   }
   public LinkedList<Arista> todasLasAristas(){
      LinkedList<Arista> retur = new LinkedList<Arista>();

      for (int i = 0; i < vertices.length; i++) {
         LinkedList<Arista> b = this.vertices[i];
         retur.unir();
      }
   }

   


 
   


   

}
