package ma.maventest.mslivre.web;
import  ma.maventest.mslivre.entities.Livre10;
import  ma.maventest.mslivre.repositories.LivreRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
@RestController
public class LivreControlleur {

     public LivreControlleur(LivreRepository LivreRepository) {
            this.livreRepository = livreRepository;
        }

        LivreRepository livreRepository;

        @GetMapping("/livres")
        public  List<Livre10>     allLivres(){
            return livreRepository.findAll();

        }

        @GetMapping("/livres/{id}")
        public Livre10 findById(@PathVariable Long id){
            return livreRepository.findById(id).get();

        }

    }


