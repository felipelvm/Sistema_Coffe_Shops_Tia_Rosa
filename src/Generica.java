public abstract class Generica {

    String nome;

    //Construtor da Classe
    public Generica(String nome) {
        this.nome = nome;
    }
    //getters and setters
    public String getNome() {
        return nome;
    }

    public abstract String getFullDetalhes();

    public abstract int getQtd();
}
