import java.util.ArrayList;
import java.util.List;

public class Combo extends ItemCardapio {
    private List<ItemCardapio> itens;

    public Combo(String descricao) {
        super(descricao);
        this.itens = new ArrayList<ItemCardapio>();
    }

    public void addItem(ItemCardapio item) {
        this.itens.add(item);
    }

    public double getPreco() {
        double total = 0;
        for (ItemCardapio item : itens) {
            total += item.getPreco();
        }
        return total;
    }

    public String getDetalhes() {
        String saida = "";
        saida = "Combo: " + this.getDescricao() +
                " - R$ " + String.format("%.2f", this.getPreco()) + "\n";
        for (ItemCardapio item : itens) {
            saida += "  " + item.getDetalhes();
        }
        return saida;
    }
}