package controller;
import dao.ProdutoDao;  // Importa a classe ProdutoDao do pacote 'dao', que será responsável pela manipulação de dados (acesso ao banco de dados).
import model.Produto;  // Importa a classe Produto do pacote 'model', que representa o modelo de dados (a entidade Pessoa).

public abstract class ProdutoController {

    // O método 'cadastrar' é um exemplo de operação de negócio que 
    // vai ser responsável por inserir uma pessoa no banco de dados.
    // Ele recebe um objeto 'Pessoa' como parâmetro e retorna um booleano
    // indicando o sucesso ou falha da operação.
    public static boolean cadastrar(Produto p) {
        
        // Cria um objeto 'pessoaDao' que será responsável por realizar
        // a operação de inserção no banco de dados.
        ProdutoDao produtoDao = new ProdutoDao();
        
        // Chama o método 'inserir' da classe PessoaDao, passando a 'Pessoa' p
        // e retorna o resultado (true ou false) que indica se a inserção foi 
        // bem-sucedida ou não.
        return produtoDao.inserir(p); // Retorna o resultado da operação de inserção.
    }
}