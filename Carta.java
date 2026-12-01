public class Carta {
    private static final String SEM_COR = "Sem cor";
    private static final String CORINGA = "Coringa";
    private static final String CORINGA_MAIS_4 = "Coringa +4";
    private static final String[] CORES = {"Vermelho", "Amarelo", "Verde", "Azul"};

    private final String cor;
    private final String valor;

    public Carta(String cor, String valor) {
        if (cor == null || cor.isBlank() || valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("Cor e valor da carta são obrigatórios.");
        }
        this.cor = cor;
        this.valor = valor;
    }

    public String getCor() {
        return cor;
    }

    public String getValor() {
        return valor;
    }

    public boolean isSemCor() {
        return SEM_COR.equals(cor);
    }

    public boolean isCoringa() {
        return CORINGA.equals(valor);
    }

    public boolean isCoringaMais4() {
        return CORINGA_MAIS_4.equals(valor);
    }

    public String mostrar() {
        return isSemCor() ? valor : cor + " " + valor;
    }

    public static String[] getCores() {
        return CORES.clone();
    }
}
