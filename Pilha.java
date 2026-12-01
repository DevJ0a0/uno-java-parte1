public class Pilha {
    private static final int CAPACIDADE = 108;

    private final Carta[] cartas;
    private int quantidade;

    public Pilha() {
        cartas = new Carta[CAPACIDADE];
        quantidade = 0;
    }

    public void empilhar(Carta carta) {
        if (carta == null || quantidade >= cartas.length) {
            return;
        }
        cartas[quantidade] = carta;
        quantidade++;
    }

    public Carta desempilhar() {
        if (quantidade == 0) {
            return null;
        }
        quantidade--;
        Carta carta = cartas[quantidade];
        cartas[quantidade] = null;
        return carta;
    }

    public Carta verTopo() {
        return quantidade == 0 ? null : cartas[quantidade - 1];
    }

    public int getQuantidade() {
        return quantidade;
    }
}
