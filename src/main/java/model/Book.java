package model;

/**
 * Book model - from pahanaedubookshop.
 * Books replace "Items" in the combined application.
 */
public class Book {
    private int id;
    private String name;
    private String description;
    private double price;

    public Book() {}

    public Book(int id, String name, String description, double price) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    // Alias for compatibility
    public double getPricePerUnit() { return price; }
    public int getItemId() { return id; }
}
