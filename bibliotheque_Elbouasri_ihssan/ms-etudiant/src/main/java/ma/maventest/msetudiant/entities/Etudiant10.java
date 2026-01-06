package ma.maventest.msetudiant.entities;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@ToString  @Builder
public class Etudiant10 {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long idEtudiant;
        private String nomEtud;
        private String emailEtud;

    }


