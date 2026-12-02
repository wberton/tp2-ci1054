// WILSON BERTONCELLO JUNIOR
// GRR20240430

package Main;

import DNA.Fragmento;
import DNA.Leitor;
import GrafoDeFragmentos.Grafo;
import java.util.ArrayList;

public class Main {
    public static void main (String[] args) {
        Leitor input = new Leitor();
        ArrayList<Fragmento> substrings = new ArrayList<>();
        Algoritmo branchBound;

        System.out.println("\nDigite as substrings uma por linha:");
        System.out.println("\n[ aceita somente \"ATCG\", enter finaliza ]\n\n");

        while (true) {
            Fragmento frag = input.leFragmento();

            if (frag == null) {
                break;
            }

            if (frag.isVazio()) {
                System.out.println("Entrada inválida!");
            }
            else {
                /* Precisa verificar se é repetido? */
                //
                // boolean repetido = false;
                // 
                // for (Fragmento aux : substrings) {
                //     if (aux.getFrag().contains(frag.getFrag())) {
                //         repetido = true;
                //         break;
                //     }
                // }
                // 
                // if (!repetido) {
                     substrings.add(frag);
                // }
            }
        }

        input.closeLeitor();

        Grafo grafo = new Grafo(substrings);

        System.out.println("Grafo criado:\n" + grafo.toString());

        branchBound = new Algoritmo(grafo);

        long inicio = System.nanoTime();

        branchBound.resolver();
        
        long fim = System.nanoTime();

        branchBound.resultados();

        double tempo = (fim - inicio) / 1000000.0;
        System.out.printf("Tempo de execução: %.4f ms%n", tempo);
        
    }
}