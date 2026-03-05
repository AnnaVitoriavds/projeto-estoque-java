import java.io.Serializable;

public class Produto implements Serializable {

    String nome;
    double preco;
    int quantidade;
    String categoria;

    public Produto(String nome,double preco,int quantidade,String categoria){

        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
        this.categoria = categoria;
    }

    public double valorTotal(){

        return preco * quantidade;
    }
}