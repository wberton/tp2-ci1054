// WILSON BERTONCELLO JUNIOR
// GRR20240430

package DNA;

import java.util.Scanner;

public final class Leitor {
    /* Atributos */
    private final Scanner input = new Scanner(System.in);

    /* Métodos */
    // Retorna um objeto fragmento com a string lida da entrada
    public Fragmento leFragmento () {
        // Devolve null se for apertado enter
        if (!(this.input.hasNextLine())) {
            return null;
        }

        // Remove o espaços
        String leitura = this.input.nextLine().replaceAll("\\s+", "");

        // Devolve null se for linha vazia
        return leitura.isEmpty() ? null : new Fragmento(leitura);
    }

    // Fecha o objeto input
    public void closeLeitor () {
        if (this.input != null) {
            this.input.close();
        }
    }
}  
