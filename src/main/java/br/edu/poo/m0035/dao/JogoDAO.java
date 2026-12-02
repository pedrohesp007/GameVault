package br.edu.poo.m0035.dao;

import br.edu.poo.m0035.config.Conexao;
import br.edu.poo.m0035.model.Colecao;
import br.edu.poo.m0035.model.Jogo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JogoDAO {

    public void inserir(Jogo jogo) throws SQLException {
        String sql = """
                INSERT INTO jogos
                (titulo, genero, plataforma, nota,
                horas_jogadas, status, colecao_id)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, jogo.getTitulo());
            stmt.setString(2, jogo.getGenero());
            stmt.setString(3, jogo.getPlataforma());
            stmt.setDouble(4, jogo.getNota());
            stmt.setDouble(5, jogo.getHorasJogadas());
            stmt.setString(6, jogo.getStatus());
            stmt.setInt(7, jogo.getColecao().getId());

            stmt.executeUpdate();
        }
    }

    public List<Jogo> listar() throws SQLException {
        List<Jogo> jogos = new ArrayList<>();

        String sql = """
                SELECT j.*, c.nome AS nome_colecao
                FROM jogos j
                INNER JOIN colecoes c ON j.colecao_id = c.id
                """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Colecao colecao = new Colecao();
                colecao.setId(rs.getInt("colecao_id"));
                colecao.setNome(rs.getString("nome_colecao"));

                Jogo jogo = new Jogo();

                jogo.setId(rs.getInt("id"));
                jogo.setTitulo(rs.getString("titulo"));
                jogo.setGenero(rs.getString("genero"));
                jogo.setPlataforma(rs.getString("plataforma"));
                jogo.setNota(rs.getDouble("nota"));
                jogo.setHorasJogadas(rs.getDouble("horas_jogadas"));
                jogo.setStatus(rs.getString("status"));
                jogo.setColecao(colecao);

                jogos.add(jogo);
            }
        }

        return jogos;
    }

    public boolean atualizar(Jogo jogo) throws SQLException {
        String sql = """
                UPDATE jogos SET titulo = ?, genero = ?,
                plataforma = ?, nota = ?, horas_jogadas = ?,
                status = ?, colecao_id = ?
                WHERE id = ?
                """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, jogo.getTitulo());
            stmt.setString(2, jogo.getGenero());
            stmt.setString(3, jogo.getPlataforma());
            stmt.setDouble(4, jogo.getNota());
            stmt.setDouble(5, jogo.getHorasJogadas());
            stmt.setString(6, jogo.getStatus());
            stmt.setInt(7, jogo.getColecao().getId());
            stmt.setInt(8, jogo.getId());

            return stmt.executeUpdate() > 0;
        }
    }

    public boolean excluir(int id) throws SQLException {
        String sql = "DELETE FROM jogos WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            return stmt.executeUpdate() > 0;
        }
    }
}