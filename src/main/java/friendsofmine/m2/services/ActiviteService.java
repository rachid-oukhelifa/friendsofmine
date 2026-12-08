package friendsofmine.m2.services;

import friendsofmine.m2.domain.Activite;
import friendsofmine.m2.domain.Utilisateur;
import friendsofmine.m2.repositories.ActiviteRepository;
import friendsofmine.m2.repositories.UtilisateurRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;

import static org.hibernate.internal.util.collections.ArrayHelper.forEach;

@Service
public class ActiviteService {
    private UtilisateurRepository utilisateurRepository;
    private ActiviteRepository activiteRepository;
    public ActiviteService(ActiviteRepository activiteRepository, UtilisateurRepository utilisateurRepository){
        this.activiteRepository=activiteRepository;
        this.utilisateurRepository=utilisateurRepository;
    }
    public Activite saveActivite (Activite activite){
        if(activite == null){
            throw new IllegalArgumentException("Erreur");
        }
        Utilisateur responsable = activite.getResponsable();
        utilisateurRepository.save(responsable);
        if(!responsable.getActivites().contains(activite)){
            responsable.getActivites().add(activite);
        }
        return activiteRepository.save(activite);
    }
    public Activite findActiviteById(Long id){
        return  activiteRepository.findById(id).orElse(null);
    }
    public long countActivite(){
        return activiteRepository.count();
    }


    public ActiviteRepository getActiviteRepository(){
        return activiteRepository;
    }

    public UtilisateurRepository getUtilisateurRepository() {
        return this.utilisateurRepository;
    }

    public ArrayList<Activite> findAllActivites() {
        ArrayList<Activite> activites = new ArrayList<>();
        activiteRepository.findAll().forEach(activite -> activites.add(activite));
        activites.sort(Comparator.comparing((Activite activite)-> activite.getTitre()));
        return activites;
    }
}
