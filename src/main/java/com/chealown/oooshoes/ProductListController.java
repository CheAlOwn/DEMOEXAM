package com.chealown.oooshoes;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductListController {

    @FXML
    private HBox SSFB;

    @FXML
    private Button addBtn;

    @FXML
    private Button exitBtn;

    @FXML
    private ListView<Node> listView;

    @FXML
    private Label nameLB;

    @FXML
    private Label roleLB;

    DBConnector connector = new DBConnector();
    User user = Service.getUser();


    @FXML
    void initialize() throws SQLException, IOException, ClassNotFoundException {
        connector.connect();
        exitBtn.setOnAction(aE -> {
            ((Stage) exitBtn.getScene().getWindow()).close();
            try {
                Service.switchPage("Авторизация","loginPage");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        if (user == null) {
            roleLB.setVisible(false);
            nameLB.setVisible(false);
            SSFB.setVisible(false);
            addBtn.setVisible(false);
        } else {
            roleLB.setText(user.getRole());
            nameLB.setText(user.getName());
            if (user.getRole().equals("Менеджер")) {
                addBtn.setVisible(false);
            } else if(user.getRole().equals("Авторизированный клиент")) {
                SSFB.setVisible(false);
                addBtn.setVisible(false);
            }
        }

        loadData();

    }

    void loadData() throws SQLException, IOException {
        String sql = String.format("SELECT article, pn.product_name, measure, price, \n" +
                "provider_name, m.manufcaturer_name, category_name, discount, quantity_store, description, photo\n" +
                "FROM product\n" +
                "inner join product_name pn on product.product_name = pn.id\n" +
                "inner join provider p on provider = p.id\n" +
                "inner join manufacturer m on manufacturer = m.id\n" +
                "inner join category c on category = c.id");

        listView.getItems().clear();
        ResultSet rs = connector.query(sql);
        while (rs.next()) {
            String article = rs.getString("article");
            String name = rs.getString("product_name");
            String category = rs.getString("category_name");
            String manufacturer = rs.getString("manufcaturer_name");
            String provider = rs.getString("provider_name");
            String measure = rs.getString("measure");
            int discount = rs.getInt("discount");
            int store = rs.getInt("quantity_store");
            float price = rs.getFloat("price");
            String description = rs.getString("description");
            String photo = rs.getString("photo");

            Product p = new Product(article, name, category, manufacturer, provider, measure, discount, store, price, description, photo);

            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("fxml/productCard.fxml"));
            Node node = loader.load();
            ProductCardController controller = loader.getController();
            controller.setData(p);
            listView.getItems().add(node);


        }
    }

}
