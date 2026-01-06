package ma.maventest.msemprunt.web;
import ma.maventest.msemprunt.modele.Etudiant10;
import ma.maventest.msemprunt.modele.Livre10;
import org.springframework.cloud.openfeign.FeignEtudiant;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;
@FeignClient(name="MS-LIVRE")

public interface LivreOpenFeign {


        @GetMapping("/LIVRES")
        public List<Livre10> findAll();
        @GetMapping("/livres/{id}")
        public Livre10 findById(@PathVariable Long id)
                ;
    }


