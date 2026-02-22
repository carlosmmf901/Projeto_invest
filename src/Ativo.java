public class Ativo {

    private String codigo;
    private String nome;
    private double preco;
    private String categoria;

    public Ativo(String codigo, String nome, double preco, String categoria) {
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
        this.categoria = categoria;
    }

    public String getCodigo() {
        return codigo;
    }

    public String toString() {
        return codigo + " - " + nome + " | R$ " + preco + " | " + categoria;
    }
}