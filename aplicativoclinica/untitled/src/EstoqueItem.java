public class EstoqueItem {
    String nome;
    int quantidade;

    public EstoqueItem(String nome, int quantidade) {
        this.nome = nome;
        this.quantidade = quantidade;
    }

    public String getNome() { return nome; }
    public int getQuantidade() { return quantidade; }

    @Override
    public String toString() {
        return nome + " — " + quantidade + " unidades";
    }
}