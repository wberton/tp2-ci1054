// WILSON BERTONCELLO JUNIOR
// GRR20240430

package Main;

import DNA.Fragmento;
import GrafoDeFragmentos.*;

public class Algoritmo {
    /* Atributos */
    private final int INFINITO = Integer.MAX_VALUE;
    private final Grafo grafoFrags;
    private final int qtdeVertices;
    private final boolean visitado[];
    private final int[] caminhoAtual, melhorCaminho;
    private final int menorSaida[];
    private int menorCusto;
    private long podasFactibilidade, podasOtimalidade, chamadasRecursivas;
    
    /* Construtor */
    public Algoritmo (Grafo grafoFrags) {
        this.grafoFrags = grafoFrags;

        this.qtdeVertices = this.grafoFrags.getSize() - 1;      // - 1,  ignorando v<0> Vazio
        this.visitado = new boolean[this.qtdeVertices + 1];     // + 1, this.visitado[idDestino]
        this.caminhoAtual = new int[this.qtdeVertices];
        this.melhorCaminho = new int[this.qtdeVertices];

        this.menorSaida = this.cotaInferior();

        this.menorCusto = this.INFINITO;
    }

    /* Getters */
    public Grafo getGrafo () {
        return this.grafoFrags;
    }

    public int getQtdeVertices () {
        return this.qtdeVertices;
    }

    public int[] getMelhorCaminho () {
        return this.melhorCaminho;
    }

    public int getMenorCusto () {
        return this.menorCusto;
    }

    /* Métodos */
    // Chamada do algoritmo para resolver o problema
    public void resolver() {
        if (this.qtdeVertices == 0) {
            this.menorCusto = 0;

            return;
        }

        // Inicializando variáveis
        this.menorCusto = this.INFINITO;

        for (int i = 0; i < this.visitado.length; i++) {
            this.visitado[i] = false;
        }

        this.chamadasRecursivas = 0;
        this.podasFactibilidade = 0;
        this.podasOtimalidade = 0;

        // Chamada do algoritmo recursivo
        branchBound(0, this.grafoFrags.getVertice(0), 0);
    }

    // Algoritmo recursivo
    private void branchBound (int posicao, Vertice ultimoVertice, int custoParcial) {
        this.chamadasRecursivas++;

        // Poda por otimalidade
        // limiteInferior: custoParcial + peso mais barato dos vértices que ainda precisam ser visitados        
        // Se limiteInferior for mais caro ou empata com o menor, descarta
        if (limiteInferior(ultimoVertice, custoParcial) >= this.menorCusto) {
            this.podasOtimalidade++;
            return;
        }

        // Caso base: chegou no final do grafo
        // posicao == qtdeVertices: todos os vértices já foram visitados
        if (posicao == this.qtdeVertices) {
            // Preenche com o arco de volta do último vértice para o começo
            Arco arcoRetorno = ultimoVertice.buscarArco(this.grafoFrags.getVertice(0));

            if (arcoRetorno != null) {
                int custoTotal = custoParcial + arcoRetorno.getPeso();

                // Se o custo total for melhor que o menor salva cópia da sequência de vértices
                if (custoTotal < this.menorCusto) {
                    this.menorCusto = custoTotal;
                    System.arraycopy(this.caminhoAtual, 0, this.melhorCaminho, 0, this.qtdeVertices);
                }
            }

            return;
        }

        // Percorre todos os arcos de saída do vertice
        for (Arco arco : ultimoVertice.getArcos()) {
            Vertice destino = arco.getDestino();
            int idDestino = destino.getId();

            // Ignora o retorno precoce para v<0> antes de completar o caminho
            if (idDestino == 0) {
                continue;
            }

            // Poda por factibilidade: não deixa entrar vértices já visitados
            if (!this.visitado[idDestino]) {
                // Marca vértice como visitado e salva a posição no vetor do caminho atual
                this.visitado[idDestino] = true;
                this.caminhoAtual[posicao] = idDestino;

                // Acumula custo parcial + custo do arco atual
                int novoCusto = custoParcial + arco.getPeso();

                // Chamada recursiva para a próxima posição
                branchBound(posicao + 1, destino, novoCusto);

                // Reset do boolean caso caminho tenha sido podado (se não fizer isso não libera o vértice para futuros caminhos)
                this.visitado[idDestino] = false;
            }
            else {
                this.podasFactibilidade++;
            }
        }
    }

    // Retorna o vetor com o peso de saída mais barato de cada vértice
    private int[] cotaInferior() {
        int cotaInf[] = new int[this.grafoFrags.getSize()];

        for (int i = 0; i < this.grafoFrags.getSize(); i++) {
            int menor = this.INFINITO;

            for (Arco arco : this.grafoFrags.getVertice(i).getArcos()) {
                if (arco.getPeso() < menor) {
                    menor = arco.getPeso();
                }
            }

            cotaInf[i] = (menor == this.INFINITO) ? 0 : menor;
        }

        return cotaInf;
    }

    // Custo parcial = soma dos pesos dos arcos percorridos até chegar em ultimoVertice
    private long limiteInferior(Vertice ultimoVertice, int custoParcial) {
        // Limite do que pode ser gasto:
        // Soma dos pesos dos arcos percorridos até chegar em ultimoVertice + peso do arco mais barato de ultimoVertice
        long limite = (long) custoParcial + this.menorSaida[ultimoVertice.getId()];

        // Soma com o peso dos arcos mais baratos dos vértices que ainda precisam ser visitados
        for (int i = 1; i <= this.qtdeVertices; i++) {
            if (!this.visitado[i]) {
                limite += this.menorSaida[i];
            }
        }

        return limite;
    }

    // Imprime os resultados da execução do algoritmo na tela
    public void resultados () {
        System.out.println("Menor superstring gerada: " + this.superstring() + ", com " + this.superstring().length() + " caracteres.");

        System.out.println( "Algoritmo resolvido em: " + this.chamadasRecursivas + " chamadas recursivas, \n" +
                            this.podasFactibilidade + " podas por factibilidade e " +
                            this.podasOtimalidade + " podas por otimalidade.");
    }

    // Monta a supersting passando pelo vetor do melhor caminho
    private String superstring () {
        if ((this.qtdeVertices == 0) || (this.menorCusto == this.INFINITO)) {
            return "";
        }

        // Primeiro fragmento do melhor caminho: começo da superstring
        String superstring = getFragMelhor(0).getFrag();

        for (int i = 1; i < this.qtdeVertices; i++) {
            superstring += getFragMelhor(i - 1).sufixoSemSobreposicao(getFragMelhor(i));
        }

        return superstring;
    }

    // Retorna o Fragmento de determinada posição do vetor de melhorCaminho
    private Fragmento getFragMelhor (int pos) {
        return this.grafoFrags.getVertice(this.melhorCaminho[pos]).getConteudo();
    }
}