package friendsofmine.m2.controllers;

import friendsofmine.m2.domain.Activite;
import friendsofmine.m2.services.ActiviteService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ActiviteController {

    ActiviteService activiteService;
    public ActiviteController(ActiviteService activiteService){
        this.activiteService = activiteService;
    }

    @GetMapping(value = "/activitesWithResponsable", produces = "application/json;charset=UTF-8")
    public List<Activite> findAllActivitesWithResponsable() {
        return activiteService.findAllActivites();
    }
}
