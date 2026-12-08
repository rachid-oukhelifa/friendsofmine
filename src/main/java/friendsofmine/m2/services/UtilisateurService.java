package friendsofmine.m2.services;

import friendsofmine.m2.domain.Activite;
import friendsofmine.m2.domain.Utilisateur;
import friendsofmine.m2.repositories.UtilisateurRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class UtilisateurService {
    UtilisateurRepository utilisateurRepository;
    public UtilisateurService(UtilisateurRepository utilisateurRepository){
        this.utilisateurRepository= utilisateurRepository;
    }

    public Utilisateur findUtilisateurById(Long id){
        return utilisateurRepository.findById(id).orElse(null);
    }
    public long countUtilisateur(){
        return utilisateurRepository.count();
    }

    public Utilisateur saveUtilisateur(Utilisateur utilisateur){
        if(utilisateur == null){
            throw new IllegalArgumentException("Ereeur");
        }
        return utilisateurRepository.save(utilisateur);
    }

    public UtilisateurRepository getUtilisateurRepository() {
        return utilisateurRepository;
    }

    public void deleteUtilisateur(Utilisateur user) {
        for(Activite act : user.getActivites() ){
            act.setResponsable(null);
        }
        utilisateurRepository.save(user);
        utilisateurRepository.delete(user);
    }
    @Cacheable("findUser")
    public Utilisateur findUtilisateurByEmail(String email) {
        // simulate slow service
        try {
            long time = 3000L;
            Thread.sleep(time);
        } catch (InterruptedException e) {
            throw new IllegalStateException(e);
        }

        return utilisateurRepository.findByEmail(email);
    }
}
