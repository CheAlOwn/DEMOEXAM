package com.chealown.oooshoes;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginController {

    @FXML
    private Button entryBtn;

    @FXML
    private Hyperlink guestHL;

    @FXML
    private TextField loginTF;

    @FXML
    private PasswordField passwordTF;

    DBConnector connector = new DBConnector();

    public void initialize() throws ClassNotFoundException {
        connector.connect();

        entryBtn.setOnAction(aE -> {
            try {
                if (checkUser()) {
                    try {
                        Service.switchPage("Список товаров", "productList");
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                    ((Stage) entryBtn.getScene().getWindow()).close();
                } else {
                    Service.showAlert(Alert.AlertType.WARNING, "Авторизация", "Неверные логин или пароль");
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        });

        guestHL.setOnAction(aE -> {
            Service.setUser(null);
            try {
                Service.switchPage("Список товаров", "productList");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            ((Stage) entryBtn.getScene().getWindow()).close();

        });
    }

    private boolean checkUser() throws SQLException {
        String sql = String.format("SELECT role_name, second_name, first_name, patronymic, u.id, login\n" +
                "FROM \"user\" u\n" +
                "inner join \"role\" r on \"role\" = r.id\n" +
                "where login = '%s' and password = '%S'", loginTF.getText(), passwordTF.getText());

        ResultSet rs = connector.query(sql);

        if (rs.next()) {
            Service.setUser(new User(
                    rs.getString("second_name") + " " + rs.getString("first_name") + " " + rs.getString("patronymic"),
                    rs.getString("login"),
                    rs.getString("role_name"),
                    rs.getInt("id")
            ));
            return true;
        }
        return false;

    }

}
