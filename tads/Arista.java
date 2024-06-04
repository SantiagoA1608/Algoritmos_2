package tads;

public class Arista {

    int origen;
    int destino;
    int peso;

    public Arista(int o, int d, int p) {
        origen = o;
        destino = d;
        peso = p;
    }

    public int getO() {
        return origen;
    }

    public int getD() {
        return destino;
    }
}
