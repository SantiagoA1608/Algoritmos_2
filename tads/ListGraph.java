package tads;

import java.util.LinkedList;

public class ListGraph extends LinkedList{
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
      
   }

   /*public ListaArista aristasV(int V){
      
   }

   */
 
   


   

}
