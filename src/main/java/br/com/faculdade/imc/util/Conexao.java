package br.com.faculdade.imc.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class Conexao {
    private static final String URL =
            "jdbc:mysql://localhost:3306/sistema_imc?useSSL=false&serverTimezone=America/Sao_Paulo&characterEncoding=UTF-8";
    private static final String USUARIO = "imc_app";
    private static final String SENHA = "TroqueEstaSenha123!";

    private Conexao() {}

    public static Connection obterConexao() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}
