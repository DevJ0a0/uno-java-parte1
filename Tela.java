import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;

public class Tela {
    private static final Color COR_NEUTRA = new Color(60, 60, 60);

    private final Jogo jogo;
    private final JFrame janela;
    private final JPanel painelCentro;
    private final JPanel painelMao;
    private final JButton botaoBaralho;
    private final JLabel textoPilhaJogo;

    public Tela() {
        jogo = new Jogo();
        janela = new JFrame("UNO - Parte 1");
        painelCentro = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 40));
        painelMao = new JPanel();
        painelMao.setLayout(new BoxLayout(painelMao, BoxLayout.X_AXIS));

        botaoBaralho = criarBotaoBaralho();
        textoPilhaJogo = criarTextoPilha();
        painelCentro.add(botaoBaralho);
        painelCentro.add(textoPilhaJogo);

        JScrollPane rolagemMao = new JScrollPane(painelMao,
                ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER,
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        rolagemMao.setBorder(BorderFactory.createTitledBorder("Sua mão"));
        rolagemMao.setPreferredSize(new Dimension(0, 190));

        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLayout(new BorderLayout());
        janela.add(painelCentro, BorderLayout.CENTER);
        janela.add(rolagemMao, BorderLayout.SOUTH);
        janela.setSize(900, 480);
        janela.setLocationRelativeTo(null);

        atualizarTela();
        janela.setVisible(true);
    }

    private JButton criarBotaoBaralho() {
        JButton botao = new JButton();
        botao.setPreferredSize(new Dimension(120, 160));
        botao.setBackground(COR_NEUTRA);
        botao.setForeground(Color.WHITE);
        botao.setOpaque(true);
        botao.setFocusPainted(false);
        botao.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
        botao.addActionListener(e -> comprarCarta());
        return botao;
    }

    private JLabel criarTextoPilha() {
        JLabel texto = new JLabel("", SwingConstants.CENTER);
        texto.setPreferredSize(new Dimension(120, 160));
        texto.setOpaque(true);
        texto.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        texto.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        return texto;
    }

    public void atualizarTela() {
        botaoBaralho.setText(formatar("BARALHO", jogo.getQuantidadeBaralho() + " cartas"));
        atualizarPilhaJogo();

        painelMao.removeAll();
        for (int i = 0; i < jogo.getQuantidadeMao(); i++) {
            adicionarBotaoCarta(i);
            painelMao.add(Box.createHorizontalStrut(8));
        }
        painelMao.revalidate();
        painelMao.repaint();
    }

    public void adicionarBotaoCarta(int indice) {
        Carta carta = jogo.getCartaMao(indice);
        JButton botao = new JButton(formatar(carta.getValor(), null));
        botao.setPreferredSize(new Dimension(100, 130));
        botao.setMaximumSize(new Dimension(100, 130));
        botao.setBackground(converterCor(carta.getCor()));
        botao.setForeground(corDoTexto(carta.getCor()));
        botao.setOpaque(true);
        botao.setFocusPainted(false);
        botao.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
        botao.setToolTipText(carta.mostrar());
        botao.addActionListener(e -> jogarCarta(indice));
        painelMao.add(botao);
    }

    private void atualizarPilhaJogo() {
        Carta topo = jogo.getTopoJogo();
        String corAtual = jogo.getCorAtual();
        String valor = topo == null ? "-" : topo.getValor();
        textoPilhaJogo.setText(formatar(valor, "cor: " + (corAtual == null ? "livre" : corAtual)));
        textoPilhaJogo.setBackground(converterCor(corAtual));
        textoPilhaJogo.setForeground(corDoTexto(corAtual));
    }

    private void comprarCarta() {
        int antes = jogo.getQuantidadeMao();
        jogo.comprar();
        if (jogo.getQuantidadeMao() == antes) {
            exibirAviso("Não foi possível comprar: o baralho está vazio ou a mão está cheia.");
        }
        atualizarTela();
    }

    private void jogarCarta(int indice) {
        String motivo = jogo.validarJogada(indice);
        if (motivo != null) {
            exibirAviso(motivo);
            return;
        }

        String corEscolhida = null;
        if (jogo.getCartaMao(indice).isSemCor()) {
            corEscolhida = escolherCor();
            if (corEscolhida == null) {
                return;
            }
        }

        try {
            jogo.jogar(indice, corEscolhida);
        } catch (IllegalStateException | IndexOutOfBoundsException e) {
            exibirAviso(e.getMessage());
        }
        atualizarTela();
    }

    private String escolherCor() {
        String[] cores = Carta.getCores();
        int escolha = JOptionPane.showOptionDialog(janela, "Escolha a cor que passa a valer:",
                "Coringa", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,
                null, cores, cores[0]);
        return escolha < 0 ? null : cores[escolha];
    }

    private void exibirAviso(String mensagem) {
        JOptionPane.showMessageDialog(janela, mensagem, "Aviso", JOptionPane.WARNING_MESSAGE);
    }

    private String formatar(String linha1, String linha2) {
        String html = "<html><center>" + linha1.replace(" ", "<br>");
        if (linha2 != null) {
            html += "<br><font size='3'>" + linha2 + "</font>";
        }
        return html + "</center></html>";
    }

    private Color converterCor(String cor) {
        if (cor == null) {
            return COR_NEUTRA;
        }
        switch (cor) {
            case "Vermelho": return new Color(200, 30, 30);
            case "Amarelo":  return new Color(250, 210, 40);
            case "Verde":    return new Color(40, 150, 60);
            case "Azul":     return new Color(30, 90, 200);
            default:         return COR_NEUTRA;
        }
    }

    private Color corDoTexto(String cor) {
        return "Amarelo".equals(cor) ? Color.BLACK : Color.WHITE;
    }
}
