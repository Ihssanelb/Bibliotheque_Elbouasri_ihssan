package ma.maventest.msemprunt.modele;
import lombok.*;

@Setter @Getter @NoArgsConstructor @AllArgsConstructor
@Builder @ToString
public class Livre10 {
    private Long    idLivre;
    private String  nomL;
    private String  nomAuteurL;
    private Double  prixL;
}
