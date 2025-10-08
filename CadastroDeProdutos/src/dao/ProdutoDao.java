package dao;

import java.util.List;  // Importa a interface List da biblioteca Java, que será usada para armazenar listas de objetos 'Pessoa' (como o retorno do método 'buscar').
import java.util.ArrayList;  // Importa a classe ArrayList do pacote java.util
import model.Produto;  // Importa a classe 'Produto' do pacote 'model', que é a entidade que será manipulada pela camada de acesso a dados.


public class ProdutoDao {
    public boolean inserir(Produto p){
        return true;
    }
    
    public boolean excluir(Produto p){
        return true;
    }

    public boolean alterar(Produto p){
        return true;
    }

    public List<Produto> buscar(Produto p) {
        return new ArrayList<Produto>();  // Retorna uma lista vazia de objetos 'Pessoa', simulando uma consulta ao banco.
    }
}