// WILSON BERTONCELLO JUNIOR
// GRR20240430

package GrafoDeFragmentos;

public class Arco {
    /* Atributos */
    private Vertice origem;
    private Vertice destino;
    private int peso;

    /* Construtor */
    public Arco (Vertice origem, Vertice destino, int peso) {
        this.origem = origem;
        this.destino = destino;
        this.peso = peso;
    }

    /* Setters */
    public void setOrigem (Vertice origem) {
        this.origem = origem;
    }

    public void setDestino (Vertice destino) {
        this.destino = destino;
    }

    public void setPeso (int peso) {
        this.peso = peso;
    }

    /* Getters */
    public Vertice getOrigem () {
        return this.origem;
    }

    public Vertice getDestino () {
        return this.destino;
    }

    public int getPeso () {
        return this.peso;
    }

    /* Métodos */
    @Override 
    public String toString () {
        return  (this.origem.toString()) +
                ("---(PESO: " + this.peso + ")--->") +
                (this.destino.toString());
    }
}
