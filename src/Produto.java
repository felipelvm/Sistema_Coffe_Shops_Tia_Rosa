public class Produto extends Generica{

    String preco;
    int qtd;

    //Construtor da Classe
    public Produto(String nome, String preco, int qtd) {
        super(nome);
        this.preco = preco;
        this.qtd = qtd;
    }

    public String getPreco() {
        return preco;
    }

    @Override
    public int getQtd() {
        return qtd;
    }

    public String getNome(){
        return nome;
    }

    @Override
    public String getFullDetalhes() {
        return "Nome: " + nome + "\nPreço: " + preco + "\nQuantidade: " + qtd;
    }

}