package model;

public class Produto {

    private int codigo;   // Atributo 'codigo' (identificador único da pessoa, geralmente um ID).
    private String nome;  // Atributo 'nome' (guarda o nome completo da pessoa).
    private float preco;   // Atributo 'cpf' (guarda o número do CPF da pessoa).

    public Produto(){
    }
    
    public Produto(int codigo, String nome, float preco){
        this.codigo = codigo;
        this.nome = nome;  
        this.preco = preco;
    }
    
    public int getCodigo(){
        return codigo;
    }
    public void setCodigo(int codigo){
        this.codigo = codigo;
    }
    
    
    public String getNome(){
        return nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    
    
    public float getPreco(){
        return preco;
    }
    public void setPreco(float codigo){
        this.preco = preco;
    }
}