package com.sistemamvc.dao;

import com.sistemamvc.config.ConnectionFactory;
import com.sistemamvc.model.Produto;
import com.sistemamvc.model.Categoria;
import com.sistemamvc.model.Fornecedor;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProdutoDAO {

    private CategoriaDAO categoriaDAO = new CategoriaDAO();
    private FornecedorDAO fornecedorDAO = new FornecedorDAO();

    public List<Produto> findAll() throws SQLException {
        List<Produto> lista = new ArrayList<>();
        String sql = "SELECT * FROM produto";
        try (Connection conn = ConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Categoria categoria = categoriaDAO.findById(rs.getInt("categoria_id"));
                Fornecedor fornecedor = fornecedorDAO.findById(rs.getInt("fornecedor_id"));

                lista.add(new Produto(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getDouble("preco"),
                        rs.getInt("quantidade"),
                        rs.getString("marca"),
                        rs.getString("tipo"),
                        categoria,
                        fornecedor
                ));
            }
        }
        return lista;
    }

    public Map<Categoria, List<Produto>> produtosPorCategoria() throws SQLException {
        Map<Categoria, List<Produto>> map = new HashMap<>();
        String sql = "SELECT * FROM produto";
        try (Connection conn = ConnectionFactory.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Categoria categoria = categoriaDAO.findById(rs.getInt("categoria_id"));
                Fornecedor fornecedor = fornecedorDAO.findById(rs.getInt("fornecedor_id"));
                Produto produto = new Produto(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getDouble("preco"),
                        rs.getInt("quantidade"),
                        rs.getString("marca"),
                        rs.getString("tipo"),
                        categoria,
                        fornecedor
                );

                map.computeIfAbsent(categoria, k -> new ArrayList<>()).add(produto);
            }
        }
        return map;
    }

    public Produto findById(int id) throws SQLException {
        String sql = "SELECT * FROM produto WHERE id=?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Categoria categoria = categoriaDAO.findById(rs.getInt("categoria_id"));
                    Fornecedor fornecedor = fornecedorDAO.findById(rs.getInt("fornecedor_id"));
                    return new Produto(
                            rs.getInt("id"),
                            rs.getString("nome"),
                            rs.getDouble("preco"),
                            rs.getInt("quantidade"),
                            rs.getString("marca"),
                            rs.getString("tipo"),
                            categoria,
                            fornecedor
                    );
                }
            }
        }
        return null;
    }

    public void save(Produto produto) throws SQLException {
        if (produto.getId() == 0) {
            String sql = "INSERT INTO produto (nome, preco, quantidade, marca, tipo, categoria_id, fornecedor_id) VALUES (?,?,?,?,?,?,?)";
            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, produto.getNome());
                ps.setDouble(2, produto.getPreco());
                ps.setInt(3, produto.getQuantidade());
                ps.setString(4, produto.getMarca());
                ps.setString(5, produto.getTipo());
                ps.setInt(6, produto.getCategoria().getId());
                ps.setInt(7, produto.getFornecedor() != null ? produto.getFornecedor().getId() : 0);
                ps.executeUpdate();
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) produto.setId(rs.getInt(1));
                }
            }
        } else {
            String sql = "UPDATE produto SET nome=?, preco=?, quantidade=?, marca=?, tipo=?, categoria_id=?, fornecedor_id=? WHERE id=?";
            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, produto.getNome());
                ps.setDouble(2, produto.getPreco());
                ps.setInt(3, produto.getQuantidade());
                ps.setString(4, produto.getMarca());
                ps.setString(5, produto.getTipo());
                ps.setInt(6, produto.getCategoria().getId());
                ps.setInt(7, produto.getFornecedor() != null ? produto.getFornecedor().getId() : 0);
                ps.setInt(8, produto.getId());
                ps.executeUpdate();
            }
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM produto WHERE id=?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}

