package br.edu.ifto.web.dao;

import br.edu.ifto.web.model.ItemCarrinho;
import br.edu.ifto.web.model.Produto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CarrinhoDAO {
    public List<ItemCarrinho> listar(String sessaoId) {
        List<ItemCarrinho> itens = new ArrayList<>();
        String sql = "SELECT p.id, p.nome, p.descricao, p.preco, i.quantidade " +
                "FROM itens_carrinho i JOIN produtos p ON p.id = i.produto_id " +
                "WHERE i.sessao_id = ? ORDER BY p.id";
        try (Connection con = new ConnectionFactory().getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, sessaoId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Produto produto = new Produto();
                    produto.setId(rs.getInt("id"));
                    produto.setNome(rs.getString("nome"));
                    produto.setDescricao(rs.getString("descricao"));
                    produto.setPreco(rs.getDouble("preco"));
                    ItemCarrinho item = new ItemCarrinho();
                    item.setProduto(produto);
                    item.setQuantidade(rs.getInt("quantidade"));
                    itens.add(item);
                }
            }
            return itens;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar o carrinho", e);
        }
    }

    public void adicionar(String sessaoId, int produtoId) {
        String atualizar = "UPDATE itens_carrinho SET quantidade = quantidade + 1 " +
                "WHERE sessao_id = ? AND produto_id = ?";
        String inserir = "INSERT INTO itens_carrinho (sessao_id, produto_id, quantidade) VALUES (?, ?, 1)";
        try (Connection con = new ConnectionFactory().getConnection();
             PreparedStatement stmt = con.prepareStatement(atualizar)) {
            stmt.setString(1, sessaoId);
            stmt.setInt(2, produtoId);
            // Se não havia esse produto no carrinho, cria o primeiro registro.
            if (stmt.executeUpdate() == 0) {
                try (PreparedStatement inclusao = con.prepareStatement(inserir)) {
                    inclusao.setString(1, sessaoId);
                    inclusao.setInt(2, produtoId);
                    inclusao.executeUpdate();
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao adicionar item ao carrinho", e);
        }
    }

    public void remover(String sessaoId, int produtoId) {
        String sql = "DELETE FROM itens_carrinho WHERE sessao_id = ? AND produto_id = ?";
        try (Connection con = new ConnectionFactory().getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, sessaoId);
            stmt.setInt(2, produtoId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao remover item do carrinho", e);
        }
    }

    public void limpar(String sessaoId) {
        String sql = "DELETE FROM itens_carrinho WHERE sessao_id = ?";
        try (Connection con = new ConnectionFactory().getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, sessaoId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao limpar o carrinho", e);
        }
    }
}
