package se.iths.jacob.cargo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.jacob.cargo.model.Beer;
import se.iths.jacob.cargo.model.Electronics;
import se.iths.jacob.cargo.model.Produce;
import se.iths.jacob.cargo.repository.BeerRepository;
import se.iths.jacob.cargo.repository.ElectronicsRepository;
import se.iths.jacob.cargo.repository.ProduceRepository;

import java.time.LocalDate;

@SpringBootApplication
public class CargoApplication implements CommandLineRunner {

    private final ElectronicsRepository eR;
    private final BeerRepository bR;
    private final ProduceRepository pR;

    @Value("${app.run.enabled:true}")
    private boolean runEnabled;

    public CargoApplication(ElectronicsRepository eR, BeerRepository bR, ProduceRepository pR) {
        this.eR = eR;
        this.bR = bR;
        this.pR = pR;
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

        pR.save(new Produce("Cucumber", LocalDate.parse("2027-02-15"),35,100));

        for(Produce produce : pR.findAll()){
            IO.println(produce);
        }

    }
}

