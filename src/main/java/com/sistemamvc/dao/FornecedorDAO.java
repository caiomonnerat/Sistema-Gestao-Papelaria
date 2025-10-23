package com.sistemamvc.dao;

import com.sistemamvc.config.ConnectionFactory;
import com.sistemamvc.model.Fornecedor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FornecedorDAO {

    public List<Fornecedor> findAll() throws SQLException {
        List<Fornecedor> lista = new ArrayList<>();
        String sql = "SELECT * FROM fornecedor";
        try (Connection conn = ConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Fornecedor(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("cnpj"),
                        rs.getString("telefone"),
                        rs.getString("endereco")
                ));
            }
        }
        return lista;
    }

    public Fornecedor findById(int id) throws SQLException {
        String sql = "SELECT * FROM fornecedor WHERE id=?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Fornecedor(
                            rs.getInt("id"),
                            rs.getString("nome"),
                            rs.getString("cnpj"),
                            rs.getString("telefone"),
                            rs.getString("endereco")
                    );
                }
            }
        }
        return null;
    }

    public void save(Fornecedor fornecedor) throws SQLException {
        if (fornecedor.getId() == 0) {
            String sql = "INSERT INTO fornecedor (nome, cnpj, telefone, endereco) VALUES (?,?,?,?)";
            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, fornecedor.getNome());
                ps.setString(2, fornecedor.getCnpj());
                ps.setString(3, fornecedor.getTelefone());
                ps.setString(4, fornecedor.getEndereco());
                ps.executeUpdate();
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) fornecedor.setId(rs.getInt(1));
                }
            }
        } else {
            String sql = "UPDATE fornecedor SET nome=?, cnpj=?, telefone=?, endereco=? WHERE id=?";
            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, fornecedor.getNome());
                ps.setString(2, fornecedor.getCnpj());
                ps.setString(3, fornecedor.getTelefone());
                ps.setString(4, fornecedor.getEndereco());
                ps.setInt(5, fornecedor.getId());
                ps.executeUpdate();
            }
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM fornecedor WHERE id=?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
