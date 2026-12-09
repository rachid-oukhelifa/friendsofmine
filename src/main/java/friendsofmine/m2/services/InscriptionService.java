package friendsofmine.m2.services;

import friendsofmine.m2.domain.Inscription;
import friendsofmine.m2.repositories.InscriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class InscriptionService {
    InscriptionRepository inscription;
    public Inscription saveInscription(Inscription insc) {
        if(insc == null){
            throw new IllegalArgumentException("erreur");
        }
        if(insc.getDateInscription() == null){
            insc.setDateInscription(new Date());
        }
        return inscription.save(insc);
    }

    public long countInscription() {
        return inscription.count();
    }

    public Inscription findInscriptionById(Long idAvantMiseAJour) {
            return inscription.findById(idAvantMiseAJour).orElse(null);
    }


    public void deleteInscription(Long id) {
        inscription.deleteById(id);
    }
    @Autowired
    public void setInscription(InscriptionRepository inscription) {
        this.inscription = inscription;
    }
}
