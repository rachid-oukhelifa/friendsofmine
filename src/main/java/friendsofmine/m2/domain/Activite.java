package friendsofmine.m2.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@Entity
public class Activite {
    @Id
    @GeneratedValue
    private Long id;
    @NotEmpty
    private String titre;
    private String descriptif;
    @NotNull
    @ManyToOne
    private Utilisateur responsable;
    public Activite(){

    }
    public Activite (String titre, String descriptif, Utilisateur responsable){
        this.titre = titre ;
        this.descriptif = descriptif ;
        this.responsable = responsable;
        if(this.responsable != null){
            responsable.getActivites().add(this);
        }
    }
    public String getTitre(){
        return this.titre;
    }
    public String getDescriptif(){
        return this.descriptif;
    }
    public void setTitre(String titre){
        this.titre = titre ;
    }

    public void setDescriptif(String descriptif){
        this.descriptif = descriptif ;
    }

    public Long getId() {
        return id;
    }

    public Utilisateur getResponsable() {
        return responsable;
    }

    public void setResponsable(Utilisateur responsable) {
        this.responsable = responsable;
    }
}
