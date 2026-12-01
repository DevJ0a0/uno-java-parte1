import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            definirLookAndFeel();
            new Tela();
        });
    }

    // O visual multiplataforma respeita as cores de fundo dos botões em qualquer sistema.
    private static void definirLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (ClassNotFoundException | InstantiationException
                 | IllegalAccessException | UnsupportedLookAndFeelException e) {
            System.err.println("Não foi possível aplicar o visual padrão: " + e.getMessage());
        }
    }
}
