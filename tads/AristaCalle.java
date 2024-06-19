package tads;

public class AristaCalle implements Comparable<AristaCalle> {
    int origen;
    int destino;
    int distancia;
    int idCalle;
    int flujo;
    int estado;
    boolean inv;

    public AristaCalle(int o, int d, int id, int dist, int fluj, int esta, boolean inversa) {
        origen = o;
        destino = d;
        distancia = dist;
        idCalle = id;
        flujo = fluj;
        estado = esta;
        inv = inversa;
    }

    public int getO() {
        return origen;
    }

    public int getD() {
        return destino;
    }

    public int getId() {
        return this.idCalle;
    }

    public int getDistancia() {
        return this.distancia;
    }

    public int getFlujo() {
        return this.flujo;
    }

    public int getEstado() {
        return this.estado;
    }

    public String toString() {
        if (this.inv == false) {
            return this.getO() + " " + this.getD() + " " + this.getId() + " " + this.getDistancia() + " "
                    + this.getFlujo()
                    + " "
                    + this.getEstado();
        } else {
            return this.getD() + " " + this.getO() + " " + this.getId() + " " + this.getDistancia() + " "
                    + this.getFlujo()
                    + " "
                    + this.getEstado();
        }
    }

    public int compareTo(AristaCalle b) {
        int ret = 0;
        if (this.distancia > b.distancia) {
            return ret = 1;
        } else if (this.distancia < b.distancia) {
            return ret = (-1);
        }
        if (this.distancia == b.distancia) {
            if (this.estado < b.estado) {
                return ret = -1;
            } else if (this.estado > b.estado) {
                return ret = 1;
            }
            if (this.estado == b.estado) {
                if (this.flujo > b.flujo) {
                    return ret = -1;
                } else if (this.flujo < b.flujo) {
                    return ret = (1);
                }
                if (this.flujo == b.flujo) {
                    if (this.idCalle < b.idCalle) {
                        return ret = (1);
                    } else if (this.idCalle > b.idCalle) {
                        return ret = (-1);
                    }
                }
            }

        }
        return ret;
    }

}
