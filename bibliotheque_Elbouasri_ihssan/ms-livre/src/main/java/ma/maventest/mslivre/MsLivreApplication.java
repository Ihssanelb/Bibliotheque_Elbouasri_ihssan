package ma.maventest.mslivre;
import ma.maventest.mslivre.entities.Livre10;
import ma.maventest.repositories.LivreRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.List;
@SpringBootApplication
public class MsLivreApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsLivreApplication.class, args);
    }


        @Bean
        CommandLineRunner start( LivreRepository livreRepository ) {
            return args -> {
                Livre10 l1 = Livre10.builder()
                        .nomL("les nuits blanches")
                        .nomAuteurL("fyodor")
                        .prixL(150.0)
                        .build();
                livreRepository.save(l1);

                Livre10 l2 = Livre10.builder()
                        .nomL("veronika decide to die")
                        .nomAuteurL("paulo coelho")
                        .prix(100.0)
                        .build();
                  livreRepository.save(l2);

                Livre10 l3 = Livre.builder()
                        .nomL("l'etranger")
                        .nomAuteur("albert camus")
                        .prix(160.0)
                        .build();
                livreRepository.save(l3);

                List<Livre10> lst = livreRepository.findAll();
                lst.forEach(livre -> {
                    System.out.println(livre.toString());
                });
            };
        }
    }
























}
