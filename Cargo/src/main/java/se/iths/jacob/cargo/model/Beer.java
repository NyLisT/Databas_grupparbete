package se.iths.jacob.cargo.model;

import org.jetbrains.annotations.NotNull;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Document(collection = "beer")
public class Beer {

    @Id
    private String id;
    private double percentage;

    private String name;
    private String type;


    public Beer(double percentage, String name, String type) {
        this.percentage = percentage;
        this.name = name;
        this.type = type;
    }

    @Override
    public String toString() {
        return "Beers{" +
                "name='" + percentage + '\'' +
                '}';
    }

    public String getId() {
        return id;
    }

    public double getPercentage() {
        return percentage;
    }

    public String getname() {
        return name;
    }

    public String getType() {
        return type;
    }
}

