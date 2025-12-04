import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RestauranteTest {

    @Test
    void deveRetornarCardapioCompleto() {
        Combo comboExecutivo = new Combo("Executivo");
        Prato pratoEntrada = new Prato("Salada Caesar", 15.00);
        Prato pratoPrincipal = new Prato("File Mignon com Fritas", 45.00);
        Prato sobremesa = new Prato("Petit Gateau", 18.00);

        comboExecutivo.addItem(pratoEntrada);
        comboExecutivo.addItem(pratoPrincipal);
        comboExecutivo.addItem(sobremesa);

        Combo comboInfantil = new Combo("Kids");
        Prato pratoInfantil = new Prato("Nuggets com Batata", 22.00);
        Prato sobremesaInfantil = new Prato("Sorvete", 10.00);

        comboInfantil.addItem(pratoInfantil);
        comboInfantil.addItem(sobremesaInfantil);

        Combo cardapioCompleto = new Combo("Cardápio do Dia");
        cardapioCompleto.addItem(comboExecutivo);
        cardapioCompleto.addItem(comboInfantil);

        Restaurante restaurante = new Restaurante();
        restaurante.setCardapio(cardapioCompleto);

        assertEquals("Combo: Cardápio do Dia - R$ 110,00\n" +
                "  Combo: Executivo - R$ 78,00\n" +
                "  Prato: Salada Caesar - R$ 15,00\n" +
                "  Prato: File Mignon com Fritas - R$ 45,00\n" +
                "  Prato: Petit Gateau - R$ 18,00\n" +
                "  Combo: Kids - R$ 32,00\n" +
                "  Prato: Nuggets com Batata - R$ 22,00\n" +
                "  Prato: Sorvete - R$ 10,00\n", restaurante.getCardapio());
    }

    @Test
    void deveRetornarCardapioSimples() {
        Prato prato = new Prato("Feijoada Completa", 35.50);

        Restaurante restaurante = new Restaurante();
        restaurante.setCardapio(prato);

        assertEquals("Prato: Feijoada Completa - R$ 35,50\n", restaurante.getCardapio());
    }

    @Test
    void deveRetornarPrecoTotalCardapio() {
        Combo combo = new Combo("Almoço Executivo");
        Prato prato1 = new Prato("Arroz e Feijão", 20.00);
        Prato prato2 = new Prato("Bife Acebolado", 30.00);

        combo.addItem(prato1);
        combo.addItem(prato2);

        Restaurante restaurante = new Restaurante();
        restaurante.setCardapio(combo);

        assertEquals(50.00, restaurante.getPrecoTotal(), 0.01);
    }

    @Test
    void deveRetornarExcecaoRestauranteSemCardapio() {
        try {
            Restaurante restaurante = new Restaurante();
            restaurante.getCardapio();
            fail();
        } catch (NullPointerException e) {
            assertEquals("Restaurante sem cardápio", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoPrecoSemCardapio() {
        try {
            Restaurante restaurante = new Restaurante();
            restaurante.getPrecoTotal();
            fail();
        } catch (NullPointerException e) {
            assertEquals("Restaurante sem cardápio", e.getMessage());
        }
    }

    @Test
    void deveRetornarCombosAninhados() {
        Combo comboLanche = new Combo("Lanche Completo");
        Prato hamburguer = new Prato("X-Burger", 25.00);
        Prato batata = new Prato("Batata Frita Grande", 12.00);

        comboLanche.addItem(hamburguer);
        comboLanche.addItem(batata);

        Combo comboPromocao = new Combo("Promoção da Casa");
        comboPromocao.addItem(comboLanche);
        comboPromocao.addItem(new Prato("Refrigerante 2L", 8.00));

        Restaurante restaurante = new Restaurante();
        restaurante.setCardapio(comboPromocao);

        assertEquals(45.00, restaurante.getPrecoTotal(), 0.01);
        assertTrue(restaurante.getCardapio().contains("Combo: Promoção da Casa"));
        assertTrue(restaurante.getCardapio().contains("Combo: Lanche Completo"));
    }
}