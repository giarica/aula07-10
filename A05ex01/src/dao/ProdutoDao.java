/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import model.Produto;

/**
 *
 * @author ALUNO
 */
public class ProdutoDao {
    
    public boolean salvar(Produto produto){
        return true;
    }
    
    public boolean alterar(Produto produto){
        return true;
    }
    
    public boolean excluir(Produto produto){
        return true;
    }
    
    public List<Produto> buscar(String filtro){
        // lista fictícia de produtos
        Produto p1 = new Produto(0, "Arroz", new Date(), (float)2.50, "Tio João", "Mercearia", true, "JUT9900");
        Produto p2 = new Produto(0, "Feijão", new Date(), (float)3.10, "Teste", "Mercearia", true, "444");
        Produto p3 = new Produto(0, "Batata", new Date(), (float)1.30, "Outro", "Mercearia", true, "asdf");
        List<Produto> listaFicticia = new ArrayList();
        listaFicticia.add(p1);
        listaFicticia.add(p2);
        listaFicticia.add(p3);
        return listaFicticia;
    }
    
}
