package com.sistemamvc.dao;

import com.sistemamvc.config.ConnectionFactory;
import com.sistemamvc.model.Pedido;
import com.sistemamvc.model.Usuario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO {

    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    public List<Pedido> findAll() throws SQLException {
        List<Pedido> lista = new ArrayList<>();
        String sql = "SELECT * FROM pedido";
        try (Connection conn = ConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Usuario usuario = usuarioDAO.findById(rs.getInt("usuario_id"));
                Pedido p = new Pedido(
                        rs.getInt("id"),
                        usuario,
                        rs.getDate("data"),
                        rs.getString("status"),
                        rs.getDouble("valorTotal"),
                        rs.getString("formaPagamento")
                );
                lista.add(p);
            }
        }
        return lista;
    }

    public double valorTotalPedidos() throws SQLException {
        String sql = "SELECT SUM(valorTotal) AS total FROM pedido";
        try (Connection conn = ConnectionFactory.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getDouble("total");
        }
        return 0.0;
    }

    public Pedido findById(int id) throws SQLException {
        String sql = "SELECT * FROM pedido WHERE id=?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Usuario usuario = usuarioDAO.findById(rs.getInt("usuario_id"));
                    return new Pedido(
                            rs.getInt("id"),
                            usuario,
                            rs.getDate("data"),
                            rs.getString("status"),
                            rs.getDouble("valorTotal"),
                            rs.getString("formaPagamento")
                    );
                }
            }
        }
        return null;
    }

    public void save(Pedido pedido) throws SQLException {
        if (pedido.getId() == 0) {
            String sql = "INSERT INTO pedido (usuario_id, data, status, valorTotal, formaPagamento) VALUES (?,?,?,?,?)";
            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, pedido.getUsuario().getId());
                ps.setDate(2, new java.sql.Date(pedido.getData().getTime()));
                ps.setString(3, pedido.getStatus());
                ps.setDouble(4, pedido.getValorTotal());
                ps.setString(5, pedido.getFormaPagamento());
                ps.executeUpdate();
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) pedido.setId(rs.getInt(1));
                }
            }
        } else {
            String sql = "UPDATE pedido SET usuario_id=?, data=?, status=?, valorTotal=?, formaPagamento=? WHERE id=?";
            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, pedido.getUsuario().getId());
                ps.setDate(2, new java.sql.Date(pedido.getData().getTime()));
                ps.setString(3, pedido.getStatus());
                ps.setDouble(4, pedido.getValorTotal());
                ps.setString(5, pedido.getFormaPagamento());
                ps.setInt(6, pedido.getId());
                ps.executeUpdate();
            }
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM pedido WHERE id=?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}

