package com.sistemamvc.dao;

import com.sistemamvc.model.ItemPedido;
import com.sistemamvc.model.Produto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ItemPedidoDAO {

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/seubanco", "root", "senha");
    }

    public List<ItemPedido> findAllByPedido(int pedidoId) {
        List<ItemPedido> lista = new ArrayList<>();
        String sql = "SELECT i.id, i.quantidade, i.preco, p.id as produto_id, p.nome " +
                     "FROM item_pedido i " +
                     "JOIN produto p ON i.produto_id = p.id " +
                     "WHERE i.pedido_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, pedidoId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Produto produto = new Produto();
                produto.setId(rs.getInt("produto_id"));
                produto.setNome(rs.getString("nome"));

                ItemPedido item = new ItemPedido(
                        rs.getInt("id"),
                        produto,
                        rs.getInt("quantidade"),
                        rs.getDouble("preco")
                );
                lista.add(item);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public void save(int pedidoId, ItemPedido item) {
        String sql;
        boolean novo = (item.getId() == 0);

        if (novo) {
            sql = "INSERT INTO item_pedido (pedido_id, produto_id, quantidade, preco) VALUES (?, ?, ?, ?)";
        } else {
            sql = "UPDATE item_pedido SET produto_id=?, quantidade=?, preco=? WHERE id=?";
        }

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            if (novo) {
                ps.setInt(1, pedidoId);
                ps.setInt(2, item.getProduto().getId());
                ps.setInt(3, item.getQuantidade());
                ps.setDouble(4, item.getPreco());
            } else {
                ps.setInt(1, item.getProduto().getId());
                ps.setInt(2, item.getQuantidade());
                ps.setDouble(3, item.getPreco());
                ps.setInt(4, item.getId());
            }

            ps.executeUpdate();

            if (novo) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    item.setId(rs.getInt(1));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM item_pedido WHERE id=?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
