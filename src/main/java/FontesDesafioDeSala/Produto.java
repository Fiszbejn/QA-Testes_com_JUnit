package FontesDesafioDeSala;

public class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    // Importante: sobrescrevemos equals e hashCode para comparação em testes pois, por padrão, quando usamos Java, o método equals (herdado de Object) compara referências de memória, e não o conteúdo dos atributos. Sem hashCode sobrescrito, você poderia ter dois objetos considerados "iguais" no equals, mas tratados como diferentes em coleções baseadas em hash. Sobrescrição de String não é obrigatório, mas possibilita melhor visualização de LOGS.
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Produto)) return false;
        Produto outro = (Produto) obj;
        return this.nome.equals(outro.nome) && this.preco == outro.preco;
    }

    @Override
    public int hashCode() {
        return nome.hashCode() + (int) preco;
    }

    @Override
    public String toString() {
        return nome + " - " + preco;
    }
}
