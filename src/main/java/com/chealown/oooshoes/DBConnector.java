package com.chealown.oooshoes;

import javafx.scene.control.Alert;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DBConnector {
    Connection conn;

    public void connect() throws ClassNotFoundException {
        Class.forName("org.postgresql.Driver");

        try {
            conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/oooshoes", "postgres", "0");
        } catch (SQLException e) {
            Service.showAlert(Alert.AlertType.ERROR, "Соединение", "Не удалось подключиться к бд");
        }
    }

    public ResultSet query(String sql) throws SQLException {
        if (conn == null || conn.isClosed()) {
            Service.showAlert(Alert.AlertType.ERROR, "Соединение", "Не соединения с бд");

            return null;
        }
        return conn.createStatement().executeQuery(sql);
    }
}
