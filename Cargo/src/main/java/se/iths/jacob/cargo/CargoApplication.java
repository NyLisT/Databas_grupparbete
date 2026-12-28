package se.iths.jacob.cargo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.jacob.cargo.model.Electronics;
import se.iths.jacob.cargo.repository.ElectronicsRepository;

@SpringBootApplication
public class CargoApplication implements CommandLineRunner {

    private final ElectronicsRepository eR;

    @Value("${app.run.enabled:true}")
    private boolean runEnabled;

    public CargoApplication(ElectronicsRepository eR) {
        this.eR = eR;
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

    }
}
