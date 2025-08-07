public class Cliente extends Generica {

    String email;
    String telefone;
    String endereco;

    //Construtor da Classe
    public Cliente(String nome, String email, String telefone, String endereco) {
        super(nome);
        this.email = email;
        this.telefone = telefone;
        this.endereco = endereco;
    }

    @Override
    public String getFullDetalhes() {
        return "Nome: " + nome + "\nTelefone: " + telefone + "\nEndereço: " + endereco + "\nEmail: " + email;
    }

    @Override
    public int getQtd() {
        return 0;
    }


}
