package ma.maventest.msemprunt.web;
import ma.maventest.msemprunt.modele.Etudiant10;
import ma.maventest.msemprunt.modele.Livre10;
import ma.maventest.msemprunt.repositories.EmpruntRepository;
import ma.maventest.msemprunt.entities.Emprunt10;
import org.springframework.cloud.netflix.eureka.CloudEurekaInstanceConfig;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@RestController
public class EmpruntController {

        public EmpruntController(EmpruntRepository empruntRepository,
                                  EtudiantOpenFeign etudiantOpenFeign,

                                  LivreOpenFeign LivreOpenFeign)
        {
            this.empruntRepository = empruntRepository;
            this.etudiantOpenFeign = etudiantOpenFeign;
            this.livreOpenFeign = LivreOpenFeign;
        }

        EtudiantOpenFeign etudiantOpenFeign;
        LivreOpenFeign livreOpenFeign;
        EmpruntRepository empruntRepository;

        @GetMapping("/emprunts")
        public List<Emprunt10> empruntsList() {
            List<Etudiant10> etudiants = etudiantOpenFeign.findAll();
            List<Livre10> livres = livreOpenFeign.findAll();
            List<Emprunt10> emprunts = empruntRepository.findAll();

            List<Emprunt10> liste = new ArrayList<>();
            for (Emprunt10 em : emprunts) {
                for (Etudiant10 e : etudiants)
                    if (e.getIdEtudiant() == em.getIdEtudiant()) {
                        em.setEtudiant(e);
                        break;
                    }
                for (Livre10 l : livres)
                    if (l.getIdLivre() == em.getIdLivre()) {
                        em.setLivre(l);
                    }
                liste.add(em);
            }



            return liste;

        }

        @GetMapping("/emprunts/{id}")
        public Emprunt10 empruntById(@PathVariable  Long  id) {
            Emprunt10 em = empruntRepository.findById(id).get();
            Etudiant10 e= etudiantOpenFeign.findById(em.getIdEtudiant());
            em.setEtudiant(e);

            Livre10 l = LivreOpenFeign.findById(em.getIdLivre());
            em.setLivre(l);
            return em;
        }


    }


