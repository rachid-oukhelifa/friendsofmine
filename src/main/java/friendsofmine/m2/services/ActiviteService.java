package friendsofmine.m2.services;

import friendsofmine.m2.domain.Activite;
import friendsofmine.m2.domain.Utilisateur;
import friendsofmine.m2.repositories.ActiviteRepository;
import friendsofmine.m2.repositories.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;

import static org.hibernate.internal.util.collections.ArrayHelper.forEach;

@Service
public class ActiviteService {
    private ActiviteRepository activiteRepository;
    public ActiviteService(){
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

    @Autowired
    public void setActiviteRepository(ActiviteRepository activiteRepository) {
        this.activiteRepository = activiteRepository;
    }

    public ArrayList<Activite> findAllActivites() {
        return new ArrayList<>(activiteRepository.findAll());
    }
}
