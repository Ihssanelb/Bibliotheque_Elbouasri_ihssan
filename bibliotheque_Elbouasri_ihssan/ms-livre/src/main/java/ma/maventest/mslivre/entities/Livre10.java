package ma.maventest.mslivre.entities;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Getter @Setter @AllArgsConstructor  @NoArgsConstructor
@ToString @Builder
@Entity
public class Livre10 {
        @Id @GeneratedValue (strategy = GenerationType.IDENTITY)
        private Long    idLivre;
        private String  nomL;
        private String  nomAuteurL;
        private Double  prixL;
    }


