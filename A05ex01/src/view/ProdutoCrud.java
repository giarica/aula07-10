/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import controller.ProdutoController;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;
import model.Produto;
import util.Msg;

/**
 *
 * @author ALUNO
 */
public class ProdutoCrud {
    
    public static void main(String args[]){
        
        // instanciando objetos do meu model
        Produto leite = new Produto();
        Produto paoFrances = new Produto();
        Produto sucoLaranja = new Produto();
        Produto produto1 = new Produto();
        
        // instanciando objetos do meu model utilizando o construtor completo
        Date validade = new Date(); // data e hora atuais
        Produto produto2 = new Produto(0, "Macarrão", validade, (float)2.50, "Basilar", "Mercearia", true, "JUT9900");
        
        // exibir dados dos objetos
        System.out.println(produto1.getNome());
        System.out.println(produto2.getNome());
        System.out.println(produto2.getValidade());
        
        // testando o controller (salvar)
        boolean retornoDoCadastro = ProdutoController.cadastrar(produto2);
       
        // verifica se o produto foi cadastrado
        if (retornoDoCadastro == true){
            System.out.println("sucesso ao cadastrar o produto!");
        }
        else{
            System.out.println("Erro");
        }
        
        // testando o controller (deletar)
        boolean produtoDeletado = ProdutoController.remover(leite);
        if (produtoDeletado)
            System.out.println("deu certo");
        else
            System.out.println("deu ruim");
        
        // testando o controller (método alterar)
        produto2.setNome("Macarrão Parafuso 500g");
        if (ProdutoController.alterar(produto2)){
            //System.out.println("sim ok");
            //JOptionPane.showMessageDialog(null, "sim ok");
            Msg.info("sim ok");
        }
        else{
            System.out.println("não deu");
        }
        
        // testar o controller (método listar)
        ProdutoController.listar(""); // listar todos os itens
        ProdutoController.listar("a"); // listar os itens cujo nome contém a letra do filtro "a"
        List<Produto> listaDeProdutos = ProdutoController.listar(""); // listar os itens cujo nome contém a letra do filtro "macar"
        for (Produto produtoAtual : listaDeProdutos){
            System.out.println(produtoAtual.getNome() + " / " + produtoAtual.getMarca());
        }
        
        Msg.erro("testando mensagem de erro");
        
        String nota = Msg.entrada("Digite a nota do aluno:");
        System.out.println(nota);
        
        
        
    }
    
}
