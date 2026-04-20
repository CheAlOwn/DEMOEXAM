package com.chealown.oooshoes;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Text;

import java.util.Objects;

public class ProductCardController {

    public Text discountLB;
    @FXML
    private Text categoryLB;

    @FXML
    private Text descriptionLB;

    @FXML
    private Text manufacturerLB;

    @FXML
    private Text measureLB;

    @FXML
    private Text nameLB;

    @FXML
    private Text newPriceLB;

    @FXML
    private Text oldPriceLB;

    @FXML
    private AnchorPane pane;

    @FXML
    private ImageView photo;

    @FXML
    private Text providerLB;

    @FXML
    private Text storeLB;

    public void setData(Product product) {
        categoryLB.setText(product.getCategory());
        descriptionLB.setText(product.getDescription());
        manufacturerLB.setText(product.getManufacturer());
        measureLB.setText(product.getMeasure());
        nameLB.setText(product.getName());
        oldPriceLB.setText(String.valueOf(product.getPrice()));
        providerLB.setText(product.getProvider());
        storeLB.setText(String.valueOf(product.getStore()));
        discountLB.setText(String.valueOf(product.getDiscount()));

        if (!product.getPhoto().isEmpty()) {
            photo.setImage(new Image(Objects.requireNonNull(HelloApplication.class.getResource("/com/chealown/oooshoes/images/" + product.getPhoto())).toExternalForm()));
        }

        if (product.getDiscount() > 0) {
            newPriceLB.setVisible(true);
            newPriceLB.setText(String.valueOf(product.getPrice() - product.getPrice() * product.getDiscount() / 100));
            oldPriceLB.setStrikethrough(true);
            oldPriceLB.setStyle("-fx-fill:red");
        }

        if (product.getDiscount() > 15) {
            pane.setStyle("-fx-background-color: #2E8B57");
        }
        if (product.getStore() == 0) {
            pane.setStyle("-fx-background-color: lightblue");
        }
    }
}
