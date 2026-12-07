package friendsofmine.m2.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;

@Entity
public class Utilisateur {
    @GeneratedValue
    @Id
    private Long id;
    @NotBlank
    private String nom ;
    @NotBlank
    private String prenom;
    @NotNull
    @Pattern(regexp = "M|F")
    private String sexe ;
    @NotNull
    @Email
    private String email ;
    public Utilisateur(){

    }
    public Utilisateur(String nom, String prenom, String email, String sexe){
        this.nom = nom ;
        this.prenom = prenom ;
        this.email  = email  ;
        this.sexe = sexe ;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }
    public String getSexe(){
        return sexe;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setSexe(String sexe) {
        this.sexe = sexe;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public Long getId() {
        return id;
    }
}
