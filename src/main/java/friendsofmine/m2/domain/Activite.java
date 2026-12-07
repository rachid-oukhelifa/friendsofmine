package friendsofmine.m2.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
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
    public Activite(){

    }
    public Activite (String titre, String descriptif){
        this.titre = titre ;
        this.descriptif = descriptif ;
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
}
