package friendsofmine.m2.services;

import friendsofmine.m2.domain.Activite;
import friendsofmine.m2.repositories.ActiviteRepository;
import org.springframework.stereotype.Service;

@Service
public class ActiviteService {
    private ActiviteRepository activiteRepository;
    public ActiviteService(ActiviteRepository activiteRepository){
        this.activiteRepository=activiteRepository;
    }
    public Activite saveActivite (Activite activite){
        if(activite == null){
            throw new IllegalArgumentException("Erreur");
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
}
