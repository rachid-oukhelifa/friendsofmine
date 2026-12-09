package friendsofmine.m2.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;

@Entity
public class Inscription {
    @Id
    @GeneratedValue
    private Long id;
    @NotNull
    @ManyToOne
    Activite activite;
    @NotNull
    @ManyToOne
    Utilisateur participant;
    Date dateInscription;

    public Inscription(){

    }

    public void setActivite(Activite activite) {
        this.activite = activite;
    }

    public void setDateInscription(Date dateInscription) {
        this.dateInscription = dateInscription;
    }

    public void setParticipant(Utilisateur participant) {
        this.participant = participant;
    }
}
