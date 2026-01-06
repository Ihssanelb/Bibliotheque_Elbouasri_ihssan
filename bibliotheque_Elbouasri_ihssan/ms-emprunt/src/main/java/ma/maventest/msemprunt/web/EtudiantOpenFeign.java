package ma.maventest.msemprunt.web;

import ma.maventest.msemprunt.modele.Etudiant10;
import org.springframework.cloud.openfeign.FeignEtudiant;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;
    @FeignClient(name="MS-ETUDIANT")

    public interface EtudiantOpenFeign {


        @GetMapping("/etudiants")
        public List<Etudiant10> findAll();
        @GetMapping("/etudiants/{id}")
        public Etudiant10 findById(@PathVariable Long id)
                ;
    }


