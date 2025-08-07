import java.util.ArrayList;

public class SistemaCadastro<T extends Generica> {
    private final ArrayList<T> listas;

    //Construtor da classe SistemaCadastro
    public SistemaCadastro() {
        this.listas = new ArrayList<>();
    }

    //Metodo para adicionar variáveis do tipo cliente ou produto ao ArrayList previamente criado
    public void adicionar(T Generica) {
        listas.add(Generica);
        System.out.println("Cadastrado com sucesso.");
    }
    //Metodo para buscar dentro do arraylist cliente ou produto se encontra algum, nome conforme buscado. Caso positivo, retorna uma variável do tipo Cliente ou Produto
    public T buscarPorNome(String nomeBusca) {
        for (T Generica: listas) {
            if (Generica.getNome().equalsIgnoreCase(nomeBusca)) {
                return Generica; // Cliente ou Produto encontrado
            }
        }
        return null; // cliente não encontrado
    }
    //Metodo para buscar o nome do item e a quantidade, correspondente ao que foi solicitado no cardápio
    public void buscarCardapio(String nomeBusca, int quantidade) {
        for (int i = 0; i < listas.size(); i++) {
            T Generica = listas.get(i);
            if (Generica.getNome().equalsIgnoreCase(nomeBusca) && Generica.getQtd() >= quantidade) {
                System.out.println("Receita disponível");
                System.out.println("Ingredientes:\n");
                System.out.println(Generica.getNome());
                System.out.println(Generica.getQtd());
            }else{
                System.out.println("Receita indisponível"); // cliente não encontrado
            }
        }
    }

    //Metodo para mostrar tudo que está cadastrado
    public ArrayList<T> getListas() {
        return listas;
    }
    public void listarTodos() {
        if (listas.isEmpty()) {
            System.out.println("Nenhum item cadastrado.");
        } else {
            int i=1;
            for (T item : listas) {
                System.out.println(i+"°" + " - " + item.getFullDetalhes());
                i++;
            }
        }
    }
}
