package br.edu.ifto.web.dao;

import br.edu.ifto.web.model.Produto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {
    public List<Produto> listar() {
        return listarPorNome(null);
    }

    public List<Produto> listarPorNome(String filtro) {
        List<Produto> produtos = new ArrayList<>();
        boolean temFiltro = filtro != null && !filtro.isBlank();
        String sql = "SELECT id, nome, descricao, preco FROM produto WHERE ativo" +
                (temFiltro ? " AND LOWER(nome) LIKE LOWER(?)" : "") + " ORDER BY id";
        try (Connection con = new ConnectionFactory().getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            if (temFiltro) {
                stmt.setString(1, "%" + filtro + "%");
            }
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    produtos.add(mapear(rs));
                }
            }
            return produtos;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar produtos", e);
        }
    }

    public Produto buscarPorId(int id) {
        String sql = "SELECT id, nome, descricao, preco FROM produto WHERE ativo AND id = ?";
        try (Connection con = new ConnectionFactory().getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
                return null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar produto", e);
        }
    }

    private Produto mapear(ResultSet rs) throws SQLException {
        Produto produto = new Produto();
        produto.setId(rs.getInt("id"));
        produto.setNome(rs.getString("nome"));
        produto.setDescricao(rs.getString("descricao"));
        produto.setPreco(rs.getBigDecimal("preco"));
        return produto;
    }
}
