package se.iths.jacob.cargo.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = "produce")
public class Produce {
    @Id
    private String id;

    private String name;
    private String farm;
    // Best before date
    private LocalDate bbd;
    private Integer price;
    private Integer quantity;

    public Produce(){
    }

    public Produce(String name, LocalDate bbd, Integer price, Integer quantity){
        this.name = name;
        this.bbd = bbd;
        this.price = price;
        this.quantity = quantity;
    }

    public Produce(String name, String farm,  LocalDate bbd, Integer price, Integer quantity){
        this.name = name;
        this.farm = farm;
        this.bbd = bbd;
        this.price = price;
        this.quantity = quantity;
    }

    public String getId(){ return id;}

    public String getName() {
        return name;
    }

    public String getFarm() {
        return farm;
    }

    public LocalDate getBbd() {
        return bbd;
    }

    public Integer getPrice() {
        return price;
    }


    public Integer getQuantity() {
        return quantity;
    }

    public void setFarm(String farm){
        this.farm = farm;
    }


    @Override
    public String toString() {
        return "Id: " + id + " | Name: " + name + " | Farm: " + farm + " | Price per produce: " + price
                + " | Quantity: " + quantity + " | Best before date: " + bbd;
    }
}