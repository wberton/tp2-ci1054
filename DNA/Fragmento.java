// WILSON BERTONCELLO JUNIOR
// GRR20240430

package DNA;

public final class Fragmento {
    /* Atributos */
    private String frag;
    private int size;

    /* Construtores */
    public Fragmento () {
        this.frag = "";
        this.size = 0;
    }

    public Fragmento (String frag) {
        this.setFrag(frag);
    }

    /* Getters */
    public String getFrag () {
        return this.frag;
    }

    public int getSize () {
        return this.size;
    }

    /* Setter */
    public void setFrag (String frag) {
        // Descarta se não tiver A T C ou G
        if (frag == null || !(frag.trim().matches("[ATCGatcg]+"))) {
            this.frag = "";
            this.size = 0;
        }
        else {
            this.frag = frag.trim().toUpperCase();
            this.size = this.frag.length();
        }
    }

    /* Métodos */
    // Retorna true se fragmento está vazio
    public boolean isVazio () {
        return this.size == 0;
    }

    /*
       Retorna o valor da sobreposição máxima do sufixo próprio da origem com o prefixo do destino
       Compara os últimos i caracteres da origem com os primeiros i caracteres do destino
       
       Exemplo:
       maxSobreposicao = menor(tam - 1, tamDest)
       s<1>: [ATGC] s<2>: [TGCT]
       i = menor(3, 4)
       j = 4 - 3 = 1
       Se s<1> a partir do indice 1 é igual que s<2> a partir do indice 0, devolve 3
    */
    public int calcularSobreposicao (Fragmento destino) {
        if (destino == null || this.size == 0 || destino.getSize() == 0) {
            return 0;
        }

        int maxSobreposicao = Math.min(this.size - 1, destino.getSize());

        for (int i = maxSobreposicao; i > 0; i--){
            int j = this.frag.length() - i;

            if (this.frag.regionMatches(j, destino.frag, 0, i)) {
                return i;
            }
        }

        return 0;
    }

    /* 
        Retorna a string de destino sem a sobreposição

        origem = s<1>: [ATGC] destino = s<2>: [TGCT]
        destino.substring(3) = T

        Na hora de montar a superstring: ATGC + T
    */

    public String sufixoSemSobreposicao (Fragmento destino) {
        if (destino == null) {
            return "";
        }

        return destino.frag.substring(this.calcularSobreposicao(destino));
    }

    @Override 
    public String toString () {
        return (this.size == 0) ? "Vazio" : this.frag;
    }
}
