package tads;

public class ListGraph {
   public int cantVertices;
   public LinkedList<Arista>[] vertices;

   public ListGraph(int size) {
      cantVertices = size;
      LinkedList<Arista>[] g = new LinkedList[size + 1];
      for (int i = 1; i < size + 1; i++) {
         g[i] = new LinkedList<Arista>();
      }
      vertices = g;
   }

   public void insertArista(int o, int d, int p) {
      Arista a = new Arista(o, d, p);
      vertices[o].add(a);
   }

   public LinkedList<Arista> aristas(int V) {
      LinkedList<Arista> ret = new LinkedList<Arista>();
      for (int i = 0; i < vertices[V].size(); i++) {
         ret.add(vertices[V].get(i));
      }
      return ret;
   }

   public LinkedList<Arista> todasLasAristas() {
      LinkedList<Arista> ret = new LinkedList<Arista>();

      for (int i = 0; i < vertices.length; i++) {
         LinkedList<Arista> b = this.vertices[i];
         ret.merge(b);
      }
      return ret;
   }
}