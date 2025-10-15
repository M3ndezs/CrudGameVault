/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.ulbra.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author Dell
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public abstract class AbstractDAO {
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver"; // Atualizado!
    private static final String URL = "jdbc:mysql://localhost:3306/crudgamevault?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName(DRIVER); // Carrega o driver
            return DriverManager.getConnection(URL, USER, PASS); // Conecta ao banco
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver JDBC não encontrado: " + e.getMessage(), e);
        } catch (SQLException e) {
            throw new SQLException("Erro ao conectar ao banco: " + e.getMessage(), e);
        }
    }
}

