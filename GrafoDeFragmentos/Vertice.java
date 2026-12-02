// WILSON BERTONCELLO JUNIOR
// GRR20240430

package GrafoDeFragmentos;

import DNA.Fragmento;
import java.util.ArrayList;

public class Vertice {
    /* Atributos */
    private final int id;
    private final ArrayList<Arco> arcos;
    private Fragmento conteudo;

    /* Construtor */
    public Vertice (Fragmento conteudo, int id) {
        this.id = id;
        this.conteudo = conteudo;
        this.arcos = new ArrayList<>();
    }

    /* Getters */
    public int getId () {
        return this.id;
    }

    public Fragmento getConteudo () {
        return this.conteudo;
    }

    public ArrayList<Arco> getArcos () {
        return this.arcos;
    }

    /* Setter */
    public void setConteudo (Fragmento conteudo) {
        this.conteudo = conteudo;
    }

    /* Métodos */
    // Adiciona um arco, recebe o objeto de destino e o peso do arco
    public void addArco (Vertice destino, int peso) {
        if (destino == null || this == destino || this.existeArco(destino)) {
            return;
        }

        this.arcos.add(new Arco(this, destino, peso));
    }

    // Recebe o destino e, se existir, retorna o arco this --> destino
    public Arco buscarArco (Vertice destino) {
        if (destino == null) {
            return null;
        }

        for (Arco arco : this.getArcos()) {
            if (arco.getDestino() == destino) {
                return arco;
            }
        }
        
        return null;
    }

    // Retorna true se existir arco this --> destino
    private boolean existeArco (Vertice destino) {
        if (destino == null) {
            return false;
        }

        return this.buscarArco(destino) != null;
    }

    @Override
    public String toString () {
        return "{ v<" + this.id + ">: \"" + this.conteudo.toString() + "\" }";
    }
}