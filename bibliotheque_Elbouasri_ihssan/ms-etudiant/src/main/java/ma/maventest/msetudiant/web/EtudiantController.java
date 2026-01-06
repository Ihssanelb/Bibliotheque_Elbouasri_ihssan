package ma.maventest.msetudiant.web;
import ma.maventest.msetudiant.entities.Etudiant10;
import ma.maventest.msetudiant.repositories.EtudiantRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
public class EtudiantController {
        private final EtudiantRepository etudiantRepository;

        public EtudiantController(EtudiantRepository etudiantRepository) {
            this.etudiantRepository = etudiantRepository;
        }

        @GetMapping("/etudiants")
        public List<Etudiant10> etudiants() {
            return etudiantRepository.findAll();
        }

        @GetMapping("/etudiants/{id}")
        public Etudiant10 etudiantById(@PathVariable Long id) {
            return etudiantRepository.findById(id).orElse(null);
        }

        @PostMapping("/etudiants")
        public Etudiant10 save(@RequestBody Etudiant10 etudiant) {
            return etudiantRepository.save(etudiant);
        }

        @PutMapping("/etudiants/{id}")
        public Etudiant10 update(@RequestBody Etudiant10 etudiant, @PathVariable Long id) {

            Etudiant10 et = etudiantRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Etudiant not found"));

            if (etudiant.getNomEtud() != null) {
                et.setNomEtud(etudiant.getNomEtud());
            }

            if (etudiant.getEmailEtud() != null) {
                et.setEmailEtud(etudiant.getEmailEtud());
            }

            return etudiantRepository.save(et);
        }

        @DeleteMapping("/etudiants/{id}")
        public void delete(@PathVariable Long id) {
            etudiantRepository.deleteById(id);
        }
    }








}
