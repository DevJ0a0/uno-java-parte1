import java.util.concurrent.ThreadLocalRandom;

public class Baralho {
    private static final int TOTAL_CARTAS = 108;
    private static final int COPIAS_CORINGA = 4;
    private static final String SEM_COR = "Sem cor";
    private static final String CORINGA = "Coringa";
    private static final String CORINGA_MAIS_4 = "Coringa +4";
    private static final String[] ACOES = {"Bloqueio", "Inverter", "+2"};

    private final Carta[] cartas;
    private int quantidade;

    public Baralho() {
        cartas = new Carta[TOTAL_CARTAS];
        quantidade = 0;
        preencher();
    }

    private void preencher() {
        for (String cor : Carta.getCores()) {
            adicionar(cor, "0");
            for (int numero = 1; numero <= 9; numero++) {
                adicionar(cor, String.valueOf(numero));
                adicionar(cor, String.valueOf(numero));
            }
            for (String acao : ACOES) {
                adicionar(cor, acao);
                adicionar(cor, acao);
            }
        }
        for (int i = 0; i < COPIAS_CORINGA; i++) {
            adicionar(SEM_COR, CORINGA);
            adicionar(SEM_COR, CORINGA_MAIS_4);
        }
    }

    public void adicionar(String cor, String valor) {
        if (quantidade >= cartas.length) {
            throw new IllegalStateException("O baralho já está completo.");
        }
        cartas[quantidade] = new Carta(cor, valor);
        quantidade++;
    }

    public void embaralhar() {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        for (int i = quantidade - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            Carta temporaria = cartas[i];
            cartas[i] = cartas[j];
            cartas[j] = temporaria;
        }
    }

    public Carta comprar() {
        if (quantidade == 0) {
            return null;
        }
        quantidade--;
        Carta carta = cartas[quantidade];
        cartas[quantidade] = null;
        return carta;
    }

    public int getQuantidade() {
        return quantidade;
    }
}
