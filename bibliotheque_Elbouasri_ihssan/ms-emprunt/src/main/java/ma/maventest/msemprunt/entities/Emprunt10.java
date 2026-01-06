package ma.maventest.msemprunt.entities;
import com.ouahidi.mscommande.Modele.Client;
import com.ouahidi.mscommande.Modele.Produit;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@ToString  @Builder
public class Emprunt10 {
        @Id  @GeneratedValue(strategy = GenerationType.IDENTITY)

        private Long idEmprunt;
        private Long idLivre;
        private LocalDate dateEmprunt;
        private LocalDate dateRetour;
        @Transient
        private Livre10 livre ;


        private Long idEtud;
        @Transient
        private Etudiant10 etudiant;

    }





}
