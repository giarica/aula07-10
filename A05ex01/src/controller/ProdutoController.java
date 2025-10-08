package controller;

import dao.ProdutoDao;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import model.Produto;

/**
 *
 * @author ALUNO
 */
public abstract class ProdutoController {
    
    final private static ProdutoDao dao = new ProdutoDao();
    
    public static boolean cadastrar(Produto produto){
        return dao.salvar(produto);
    }
    
    public static boolean alterar(Produto produto){
        return dao.alterar(produto);
    }
    
    public static boolean remover(Produto produto){
        return dao.excluir(produto);
    }
    
    public static List<Produto> listar(String filtro){
        return dao.buscar(filtro);        
    }
    
}
