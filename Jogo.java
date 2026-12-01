public class Jogo {
    private static final int CAPACIDADE_MAO = 108;
    private static final int CARTAS_INICIAIS = 7;

    private final Baralho baralho;
    private final Pilha pilhaJogo;
    private final Carta[] mao;
    private int quantidadeMao;
    // Cor em vigor; null significa "livre" (pilha iniciada por coringa sem cor escolhida).
    private String corAtual;

    public Jogo() {
        baralho = new Baralho();
        baralho.embaralhar();
        pilhaJogo = new Pilha();
        mao = new Carta[CAPACIDADE_MAO];
        quantidadeMao = 0;

        for (int i = 0; i < CARTAS_INICIAIS; i++) {
            comprar();
        }

        Carta inicial = baralho.comprar();
        pilhaJogo.empilhar(inicial);
        corAtual = (inicial == null || inicial.isSemCor()) ? null : inicial.getCor();
    }

    public void comprar() {
        if (quantidadeMao >= mao.length) {
            return;
        }
        Carta carta = baralho.comprar();
        if (carta == null) {
            return;
        }
        mao[quantidadeMao] = carta;
        quantidadeMao++;
    }

    /** Retorna null se a jogada é válida; caso contrário, o motivo da rejeição. */
    public String validarJogada(int indice) {
        if (indice < 0 || indice >= quantidadeMao) {
            return "Essa carta não existe na mão.";
        }
        Carta carta = mao[indice];
        Carta topo = pilhaJogo.verTopo();

        if (carta.isCoringaMais4()) {
            return temCartaDaCorAtual()
                    ? "Coringa +4 só pode ser jogado sem nenhuma carta da cor " + corAtual + " na mão."
                    : null;
        }
        if (carta.isCoringa() || corAtual == null || carta.getCor().equals(corAtual)) {
            return null;
        }
        if (topo != null && carta.getValor().equals(topo.getValor())) {
            return null;
        }
        return "Jogada inválida: a carta deve ser " + corAtual
                + (topo != null ? " ou ter o valor \"" + topo.getValor() + "\"." : ".");
    }

    public void jogar(int indice) {
        jogar(indice, null);
    }

    /** corEscolhida só é usada quando a carta jogada é um coringa. */
    public void jogar(int indice, String corEscolhida) {
        String motivo = validarJogada(indice);
        if (motivo != null) {
            throw new IllegalStateException(motivo);
        }
        Carta carta = mao[indice];

        for (int i = indice; i < quantidadeMao - 1; i++) {
            mao[i] = mao[i + 1];
        }
        quantidadeMao--;
        mao[quantidadeMao] = null;

        pilhaJogo.empilhar(carta);
        corAtual = carta.isSemCor() ? corEscolhida : carta.getCor();
    }

    private boolean temCartaDaCorAtual() {
        if (corAtual == null) {
            return false;
        }
        for (int i = 0; i < quantidadeMao; i++) {
            if (mao[i].getCor().equals(corAtual)) {
                return true;
            }
        }
        return false;
    }

    public Carta getCartaMao(int indice) {
        if (indice < 0 || indice >= quantidadeMao) {
            throw new IndexOutOfBoundsException("Índice de carta inválido: " + indice);
        }
        return mao[indice];
    }

    public Carta getTopoJogo() {
        return pilhaJogo.verTopo();
    }

    public String getCorAtual() {
        return corAtual;
    }

    public int getQuantidadeMao() {
        return quantidadeMao;
    }

    public int getQuantidadeBaralho() {
        return baralho.getQuantidade();
    }
}
