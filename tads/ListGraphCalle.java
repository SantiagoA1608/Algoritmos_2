package tads;

public class ListGraphCalle {

    public int cantVertices;
    public LinkedList<AristaCalle>[] vertices;

    public ListGraphCalle(int size) {
        cantVertices = size;
        LinkedList<AristaCalle>[] g = new LinkedList[size + 1];
        for (int i = 1; i < size + 1; i++) {
            g[i] = new LinkedList<AristaCalle>();
        }
        g[0] = null;
        vertices = g;
    }

    public int getVertices() {
        return cantVertices;
    }

    public void insertCalle(int o, int d, int dist, int id, int flujo, int estado, boolean inv) {
        AristaCalle a = new AristaCalle(o, d, dist, id, flujo, estado, inv);
        vertices[o].add(a);
    }

    public LinkedList<AristaCalle> calleDeBarrio(int V) {
        LinkedList<AristaCalle> ret = new LinkedList<AristaCalle>();
        for (AristaCalle a : calles(V)) {
            ret.add(a);
        }
        return ret;
    }

    public LinkedList<AristaCalle> todasLasAristas() {
        LinkedList<AristaCalle> ret = new LinkedList<AristaCalle>();

        for (int i = 0; i < vertices.length; i++) {
            LinkedList<AristaCalle> b = this.vertices[i];
            ret.merge(b);
        }
        return ret;
    }

    public Iterable<AristaCalle> calles(int v) {
        return ((LinkedList<AristaCalle>) (vertices[v]));
    }

}
