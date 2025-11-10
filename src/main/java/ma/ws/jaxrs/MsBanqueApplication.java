package ma.ws.jaxrs;

import ma.ws.jaxrs.entities.Compte;
import ma.ws.jaxrs.entities.TypeCompte;
import ma.ws.jaxrs.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

@SpringBootApplication
public class MsBanqueApplication {
    public static void main(String[] args) {
        SpringApplication.run(MsBanqueApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CompteRepository repo){
        return args -> {
            repo.save(new Compte(null, Math.random()*9000, LocalDate.now(), TypeCompte.EPARGNE));
            repo.save(new Compte(null, Math.random()*9000, LocalDate.now(), TypeCompte.COURANT));
            repo.save(new Compte(null, Math.random()*9000, LocalDate.now(), TypeCompte.EPARGNE));
            repo.findAll().forEach(System.out::println);
        };
    }
}
