package se.iths.jacob.cargo.model;

import org.jetbrains.annotations.NotNull;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Document(collection = "beer")
public class Beer {

    @Id
    private String id;
    @NotNull
    private String percentage;

    private String brand;
    private String type;


    public Beer(String percentage, String brand, String type) {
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

