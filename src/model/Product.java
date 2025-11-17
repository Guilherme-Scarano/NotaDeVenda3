package model;

public class Product {

    private String code;
    private String description;
    private double price;
    private int stock;

    public Product(String code) {
        this.code = code;
        ProductData data = DBMock.selectProduct(code);

        if (data == null)
            throw new IllegalArgumentException("Código inválido: " + code);

        this.description = data.description;
        this.price = data.price;
        this.stock = data.stock;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }
}
