package util;
import javax.swing.JOptionPane;

public abstract class Msg {

    private static String titulo = "Sistema";

    public static String input(String texto) {
    return JOptionPane.showInputDialog(
                null,                // O primeiro parâmetro é o componente pai (null = tela principal).
                texto,               // O texto que será mostrado na caixa de diálogo.
                titulo,              // O título da janela (usando a variável 'titulo' declarada acima).
                JOptionPane.QUESTION_MESSAGE  // Tipo de ícone exibido (ícone de pergunta).
        );
    }
        public static void erro(String texto) {
        // Método estático 'erro' que exibe uma mensagem de erro.
        // Parâmetro 'texto' é o conteúdo da mensagem.
        JOptionPane.showMessageDialog(
                null,                // Nenhum componente pai (janela centralizada).
                texto,               // Texto da mensagem.
                titulo,              // Título da janela.
                JOptionPane.ERROR_MESSAGE  // Ícone de erro (símbolo de "X" vermelho).
        );
    }
}
