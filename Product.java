package klh.edu.Lab2HibernateCRUD;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

/*
 * Product Entity
 * Maps Java class to database table
 */
@Entity
public class Product {

    @Id
    private int id;
    private String name;
    private String description;
    private double price;
    private int quantity;

    // Default constructor (required by Hibernate)
    public Product() {}

    // Parameterized constructor
    public Product(int id, String name, String description, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}
