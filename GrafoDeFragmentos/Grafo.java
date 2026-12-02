// WILSON BERTONCELLO JUNIOR
// GRR20240430

package GrafoDeFragmentos;

import DNA.Fragmento;
import java.util.ArrayList;

public class Grafo {
    /* Atributos */
    private ArrayList<Vertice> vertices;

    /* Construtor */
    public Grafo (ArrayList<Fragmento> frags) {
        this.vertices = new ArrayList<>();
        
        // v<0> vazio
        vertices.add(new Vertice(new Fragmento(), 0));

        int id = 1;
        
        if (frags != null) {
            for (Fragmento aux : frags) {
                if (aux != null && !aux.isVazio()) {
                    vertices.add(new Vertice(aux, id));
                    id++;
                }
            }
        }

        for (Vertice origem : this.vertices) {
            for (Vertice destino : this.vertices) {
                if (origem == destino) {
                    continue;
                }

                // Peso do arco = tamanho da origem - tamanho da sobreposição
                int peso = origem.getConteudo().getSize() - origem.getConteudo().calcularSobreposicao(destino.getConteudo());
                origem.addArco(destino, peso);
            }
        }
    }

    /* Getters */
    public ArrayList<Vertice> getVertices () {
        return this.vertices;    
    }

    public Vertice getVertice (int id) {
        return this.vertices.get(id);
    }

    public int getSize () {
        return this.vertices.size();
    }

    /* Métodos */
    @Override
    public String toString () {
        String saida = "";

        for (Vertice vertice : this.vertices) {
            if (vertice != null) {
                for (Arco arco : vertice.getArcos()) {
                    if (arco != null) {
                        saida += arco.toString() + "\n";
                    }
                }
            }
        }

        return saida;
    }
}