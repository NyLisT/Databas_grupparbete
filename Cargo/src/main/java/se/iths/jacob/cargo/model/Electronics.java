package se.iths.jacob.cargo.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "electronics")
public class Electronics {
    @Id
    private String id;

    private String name;
    private Double price;
    private Integer quantity;

    public Electronics(String name, Double price, Integer quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Double getPrice() {
        return price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | Pris: " + price + " | Antal: " + quantity;
    }
}