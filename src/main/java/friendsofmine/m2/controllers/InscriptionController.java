package friendsofmine.m2.controllers;

import friendsofmine.m2.domain.Activite;
import friendsofmine.m2.domain.Inscription;
import friendsofmine.m2.domain.Utilisateur;
import friendsofmine.m2.services.ActiviteService;
import friendsofmine.m2.services.InscriptionService;
import friendsofmine.m2.services.UtilisateurService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class InscriptionController {

    ActiviteService activiteService;
    UtilisateurService utilisateurService;
    InscriptionService inscriptionService;

    public  InscriptionController(ActiviteService activiteService, UtilisateurService utilisateurService, InscriptionService inscriptionService){
        this.inscriptionService=inscriptionService;
        this.utilisateurService=utilisateurService;
        this.activiteService=activiteService;
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping(value ="/api/inscription" )
    public Inscription addInscription(@RequestParam Long utilisateur_id, @RequestParam Long activite_id) {
        Utilisateur user = utilisateurService.findUtilisateurById(utilisateur_id);
        Activite act = activiteService.findActiviteById(activite_id);
        Inscription inscription = new Inscription(user,act,null);
        return this.inscriptionService.saveInscription(inscription);
    }

    @DeleteMapping(value = "/api/inscription/{id}")
    public void deleteInscription(@PathVariable Long id) {
        inscriptionService.deleteInscription(id);
    }

    @GetMapping("/api/inscription/{id}")
    public Inscription inscriptionId(@PathVariable Long id){
        Inscription inscription = inscriptionService.findInscriptionById(id);
        if(inscription==null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        return inscription;
    }

}
