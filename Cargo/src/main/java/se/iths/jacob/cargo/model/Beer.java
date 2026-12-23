package se.iths.jacob.cargo.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Document(collection = "beer")
public class Beer {

    @Id
    private String id;
    private String percentage;
    private String brand;
    private String type;

    public Beer() {
    }

    public Beer(String percentage, String brand, String type) {
    }


    public Beer(String id, String percentage, String brand, String type) {
        this.id = id;
        this.percentage = percentage;
        this.brand = brand;
        this.type = type;
    }

    @Override
    public String toString() {
        return "Beers{" +
                "percentage='" + percentage + '\'' +
                '}';
    }

    public String getId() {
        return id;
    }

    public String getPercentage() {
        return percentage;
    }

    public String getBrand() {
        return brand;
    }

    public String getType() {
        return type;
    }
}

