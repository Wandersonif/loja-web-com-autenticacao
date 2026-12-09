package br.edu.ifto.web.dao;

import br.edu.ifto.web.model.Carrinho;
import br.edu.ifto.web.model.ItemCarrinho;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public class PedidoDAO {
    public int gravar(int usuarioId, List<ItemCarrinho> itens) throws SQLException {
        String sqlPedido = "INSERT INTO pedido (usuario_id, total) VALUES (?, ?)";
        String sqlItem = "INSERT INTO pedido_item (pedido_id, produto_id, quantidade, preco_unitario) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = new ConnectionFactory().getConnection()) {
            con.setAutoCommit(false);
            try {
                int pedidoId;
                try (PreparedStatement stmt = con.prepareStatement(sqlPedido, Statement.RETURN_GENERATED_KEYS)) {
                    stmt.setInt(1, usuarioId);
                    stmt.setBigDecimal(2, Carrinho.calcularTotal(itens));
                    stmt.executeUpdate();
                    try (ResultSet chaves = stmt.getGeneratedKeys()) {
                        if (!chaves.next()) {
                            throw new SQLException("Identificador do pedido não retornado.");
                        }
                        pedidoId = chaves.getInt("id");
                    }
                }

                try (PreparedStatement stmt = con.prepareStatement(sqlItem)) {
                    for (ItemCarrinho item : itens) {
                        stmt.setInt(1, pedidoId);
                        stmt.setInt(2, item.getProduto().getId());
                        stmt.setInt(3, item.getQuantidade());
                        stmt.setBigDecimal(4, item.getProduto().getPreco());
                        stmt.executeUpdate();
                    }
                }

                con.commit();
                return pedidoId;
            } catch (SQLException | RuntimeException erro) {
                try {
                    con.rollback();
                } catch (SQLException falhaRollback) {
                    erro.addSuppressed(falhaRollback);
                }
                throw erro;
            }
        }
    }
}
