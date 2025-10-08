/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import javax.swing.JOptionPane;

/**
 *
 * @author ALUNO
 */
public abstract class Msg {
    
    final private static String titulo = "NOVO TÍTULO";
    
    public static void info(String textoDaMensagem){
        JOptionPane.showMessageDialog(null, textoDaMensagem, titulo, JOptionPane.INFORMATION_MESSAGE);
    }
    
    public static void erro(String textoDaMensagem){
        JOptionPane.showMessageDialog(null, textoDaMensagem, titulo, JOptionPane.ERROR_MESSAGE);
    }
    
    public static String entrada(String textoDaEntrada){
        return JOptionPane.showInputDialog(null, textoDaEntrada, titulo, JOptionPane.QUESTION_MESSAGE);
    }
}
