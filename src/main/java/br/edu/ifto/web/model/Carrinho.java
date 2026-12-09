package br.edu.ifto.web.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Carrinho {
    private final List<ItemCarrinho> itens = new ArrayList<>();

    public synchronized void adicionar(Produto produto) {
        for (ItemCarrinho item : itens) {
            if (item.getProduto().getId() == produto.getId()) {
                item.setQuantidade(item.getQuantidade() + 1);
                return;
            }
        }
        ItemCarrinho item = new ItemCarrinho();
        item.setProduto(produto);
        item.setQuantidade(1);
        itens.add(item);
    }

    public synchronized void remover(int id) {
        for (int i = 0; i < itens.size(); i++) {
            if (itens.get(i).getProduto().getId() == id) {
                itens.remove(i);
                return;
            }
        }
    }

    public synchronized void limpar() {
        itens.clear();
    }

    public synchronized List<ItemCarrinho> listar() {
        List<ItemCarrinho> copia = new ArrayList<>();
        for (ItemCarrinho item : itens) {
            ItemCarrinho novo = new ItemCarrinho();
            novo.setProduto(item.getProduto());
            novo.setQuantidade(item.getQuantidade());
            copia.add(novo);
        }
        return copia;
    }

    public static BigDecimal calcularTotal(List<ItemCarrinho> itens) {
        BigDecimal total = BigDecimal.ZERO;
        for (ItemCarrinho item : itens) {
            total = total.add(item.getSubtotal());
        }
        return total;
    }
}
