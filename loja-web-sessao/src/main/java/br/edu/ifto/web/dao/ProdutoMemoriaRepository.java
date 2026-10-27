package br.edu.ifto.web.dao;

import br.edu.ifto.web.model.Produto;
import java.util.ArrayList;
import java.util.List;

public class ProdutoMemoriaRepository {
    private final List<Produto> produtos = new ArrayList<>();

    public ProdutoMemoriaRepository() {
        produtos.add(new Produto(1, "Notebook", "Notebook para trabalho e estudos.", 3500.00));
        produtos.add(new Produto(2, "Mouse", "Mouse óptico USB.", 80.00));
        produtos.add(new Produto(3, "Teclado Mecânico", "Teclado mecânico para produtividade.", 250.00));
        produtos.add(new Produto(4, "Monitor", "Monitor para estação de trabalho.", 1200.00));
        produtos.add(new Produto(5, "Headset", "Headset para aulas e reuniões.", 180.00));
    }

    public List<Produto> listar() { return produtos; }

    public Produto buscarPorId(int id) {
        for (Produto produto : produtos) {
            if (produto.getId() == id) {
                return produto;
            }
        }
        return null;
    }
}
