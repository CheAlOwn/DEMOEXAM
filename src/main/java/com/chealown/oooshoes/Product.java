package com.chealown.oooshoes;

public class Product {
    String article ;
    String name ;
    String category ;
    String manufacturer ;
    String provider ;
    String measure;
    int discount ;
    int store ;
    float price ;
    String description ;
    String photo;

    public Product(String article, String name, String category, String manufacturer, String provider, String measure, int discount, int store, float price, String description, String photo) {
        this.article = article;
        this.name = name;
        this.category = category;
        this.manufacturer = manufacturer;
        this.provider = provider;
        this.measure = measure;
        this.discount = discount;
        this.store = store;
        this.price = price;
        this.description = description;
        this.photo = photo;
    }

    public String getArticle() {
        return article;
    }

    public void setArticle(String article) {
        this.article = article;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

    public String getMeasure() {
        return measure;
    }

    public void setMeasure(String measure) {
        this.measure = measure;
    }

    public int getDiscount() {
        return discount;
    }

    public void setDiscount(int discount) {
        this.discount = discount;
    }

    public int getStore() {
        return store;
    }

    public void setStore(int store) {
        this.store = store;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }
}
