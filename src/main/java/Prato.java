public class Prato extends ItemCardapio {
    private double preco;

    public Prato(String descricao, double preco) {
        super(descricao);
        this.preco = preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public double getPreco() {
        return preco;
    }

    public String getDetalhes() {
        return "Prato: " + this.getDescricao() + " - R$ " +
                String.format("%.2f", this.preco) + "\n";
    }
}
