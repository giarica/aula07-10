package view;
import controller.ProdutoController; 
import model.Produto;                
import util.Msg;                 

public class ProdutoCadastro {
    public static void main(String[] args){
        int codigo = Integer.parseInt(Msg.input("Código:"));
        String nome = Msg.input("Nome:");
        float preco = Msg.input("Preco:");
        
        Produto produto = new Produto(codigo, nome, preco);
        
        if (ProdutoController.cadastrar(produto)) {
            Msg.info("Sucesso ao cadastrar!");
        } else {
            Msg.erro("Erro ao cadastrar!");
}
}
}