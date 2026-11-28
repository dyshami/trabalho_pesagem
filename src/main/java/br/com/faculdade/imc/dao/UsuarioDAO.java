package br.com.faculdade.imc.dao;

import br.com.faculdade.imc.util.Conexao;
import java.sql.*;
import java.util.Optional;

public class UsuarioDAO {
    public long inserir(String nome, String email, String login, String senhaHash) throws SQLException {
        String sql = "INSERT INTO usuario (nome, email, login, senha_hash) VALUES (?, ?, ?, ?)";
        try (Connection c = Conexao.obterConexao();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, nome);
            ps.setString(2, email);
            ps.setString(3, login);
            ps.setString(4, senhaHash);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getLong(1);
            }
        }
        throw new SQLException("Não foi possível obter o ID do usuário.");
    }

    public Optional<UsuarioDados> buscarPorLogin(String login) throws SQLException {
        String sql = "SELECT id, nome, login, senha_hash FROM usuario WHERE login = ?";
        try (Connection c = Conexao.obterConexao();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, login);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new UsuarioDados(
                            rs.getLong("id"), rs.getString("nome"),
                            rs.getString("login"), rs.getString("senha_hash")));
                }
            }
        }
        return Optional.empty();
    }

    public record UsuarioDados(long id, String nome, String login, String senhaHash) {}
}
