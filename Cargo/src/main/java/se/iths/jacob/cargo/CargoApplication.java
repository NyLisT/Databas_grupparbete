package se.iths.jacob.cargo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.jacob.cargo.model.Beer;
import se.iths.jacob.cargo.model.Electronics;
import se.iths.jacob.cargo.repository.BeerRepository;
import se.iths.jacob.cargo.repository.ElectronicsRepository;

@SpringBootApplication
public class CargoApplication implements CommandLineRunner {

    private final ElectronicsRepository eR;
    private final BeerRepository bR;

    @Value("${app.run.enabled:true}")
    private boolean runEnabled;

    public CargoApplication(ElectronicsRepository eR, BeerRepository bR) {
        this.eR = eR;
        this.bR = bR;
    }

    public static void main() {
        SpringApplication.run(CargoApplication.class);
    }

    @Override
    public void run(String... args) {

        if (!runEnabled) {
            return;
        }

        eR.save(new Electronics("Tv", 7999.0, 10));

        for (Electronics electronics : eR.findAll()) {
            IO.println(electronics);
        }


        bR.save(new Beer(7.2, "Sjukommatvåan", "Lager"));

        for (Beer beer : bR.findAll()) {
            IO.println(beer);
        }

    }
}

