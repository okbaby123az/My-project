package model;

public class Product {
    private int id;
    private String name;
    private String sku;
    private int quantity;
    private int minQuantity;
    private double price;
    private String location;

    public Product() {}

    public Product(String name, String sku, int quantity, int minQuantity, double price, String location) {
        this.name = name;
        this.sku = sku;
        this.quantity = quantity;
        this.minQuantity = minQuantity;
        this.price = price;
        this.location = location;
    }

    // getters & setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public int getMinQuantity() { return minQuantity; }
    public void setMinQuantity(int minQuantity) { this.minQuantity = minQuantity; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
}
