package br.com.faculdade.imc.dao;

import br.com.faculdade.imc.util.Conexao;
import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HistoricoIMCDAO {
    public void inserir(long usuarioId, BigDecimal peso, BigDecimal altura, BigDecimal imc)
            throws SQLException {
        String sql = "INSERT INTO historico_imc (usuario_id, peso, altura, imc) VALUES (?, ?, ?, ?)";
        try (Connection c = Conexao.obterConexao();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, usuarioId);
            ps.setBigDecimal(2, peso);
            ps.setBigDecimal(3, altura);
            ps.setBigDecimal(4, imc);
            ps.executeUpdate();
        }
    }

    public List<RegistroIMC> listarPorUsuario(long usuarioId) throws SQLException {
        String sql = """
            SELECT peso, altura, imc, data_registro
            FROM historico_imc
            WHERE usuario_id = ?
            ORDER BY data_registro DESC
            """;
        List<RegistroIMC> registros = new ArrayList<>();
        try (Connection c = Conexao.obterConexao();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, usuarioId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    registros.add(new RegistroIMC(
                            rs.getBigDecimal("peso"),
                            rs.getBigDecimal("altura"),
                            rs.getBigDecimal("imc"),
                            rs.getTimestamp("data_registro")));
                }
            }
        }
        return registros;
    }

    public record RegistroIMC(BigDecimal peso, BigDecimal altura,
                              BigDecimal imc, Timestamp dataRegistro) {}
}
