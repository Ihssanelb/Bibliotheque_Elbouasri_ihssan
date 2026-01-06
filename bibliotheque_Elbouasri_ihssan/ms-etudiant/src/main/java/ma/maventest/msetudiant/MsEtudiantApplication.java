package ma.maventest.msetudiant;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import ma.maventest.msetudiant.entities.Etudiant;
import ma.maventest.msetudiant.repositories.EtudiantRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class MsEtudiantApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsEtudiantApplication.class, args);
    }
        @Bean
        public CommandLineRunner start(EtudiantRepository etudiantRepository) {
            return args -> {

                Etudiant e1 = Etudiant.builder()
                        .nomEtud("ihssanelbouasri")
                        .emailEtud("ihssan@gmail.com")
                        .build();
                etudiantRepository.save(e1);

                Etudiant e2 = Etudiant.builder()
                        .nomEtud("nouhaila")
                        .emailEtud("nouha@gmail.com")
                        .build();
                etudiantRepository.save(e2);

                Etudiant e3 = Etudiant.builder()
                        .nomEtud("merry")
                        .emailEtud("merry@gmail.com")
                        .build();
                etudiantRepository.save(e3);

                System.out.println("Liste des etudiants:\n ======================");
                etudiantRepository.findAll().forEach(e -> {
                    System.out.println("Nom etudiant : " + e.getNomEtud());
                });
            };
        }
    }

