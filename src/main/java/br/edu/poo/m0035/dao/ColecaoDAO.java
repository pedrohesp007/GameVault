package br.edu.poo.m0035.dao;

import br.edu.poo.m0035.config.Conexao;
import br.edu.poo.m0035.model.Colecao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ColecaoDAO {

    public void inserir(Colecao colecao) throws SQLException {
        String sql = "INSERT INTO colecoes (nome, descricao, data_criacao) VALUES (?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, colecao.getNome());
            stmt.setString(2, colecao.getDescricao());
            stmt.setDate(3, Date.valueOf(colecao.getDataCriacao()));

            stmt.executeUpdate();
        }
    }

    public List<Colecao> listar() throws SQLException {
        List<Colecao> colecoes = new ArrayList<>();
        String sql = "SELECT * FROM colecoes";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Colecao colecao = new Colecao();

                colecao.setId(rs.getInt("id"));
                colecao.setNome(rs.getString("nome"));
                colecao.setDescricao(rs.getString("descricao"));
                colecao.setDataCriacao(
                        rs.getDate("data_criacao").toLocalDate()
                );

                colecoes.add(colecao);
            }
        }

        return colecoes;
    }

    public boolean atualizar(Colecao colecao) throws SQLException {
        String sql = "UPDATE colecoes SET nome = ?, descricao = ? WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, colecao.getNome());
            stmt.setString(2, colecao.getDescricao());
            stmt.setInt(3, colecao.getId());

            return stmt.executeUpdate() > 0;
        }
    }

    public boolean excluir(int id) throws SQLException {
        String sql = "DELETE FROM colecoes WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            return stmt.executeUpdate() > 0;
        }
    }
}