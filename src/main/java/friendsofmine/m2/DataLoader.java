package friendsofmine.m2;

import friendsofmine.m2.domain.Activite;
import friendsofmine.m2.domain.Inscription;
import friendsofmine.m2.domain.Utilisateur;
import friendsofmine.m2.services.ActiviteService;
import friendsofmine.m2.services.InscriptionService;
import friendsofmine.m2.services.UtilisateurService;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements ApplicationRunner {
    private Utilisateur thom;
    private Utilisateur ed;
    private Utilisateur karen;
    private Utilisateur julian;

    private Activite guitare;
    private Activite muscu;
    private Activite poker;
    private Activite pingPong;
    private Activite jogging;
    private Activite philo;
    private Activite procrastination;
    private Inscription thomAuPingPong;
    private Inscription thomALaProcrastination;
    private Inscription edAuJogging;
    private Inscription karenALaPhilo;
    private Inscription karenAuPingPong;


    ActiviteService activiteService;
    UtilisateurService utilisateurService;
    InscriptionService inscriptionService;
    public DataLoader(UtilisateurService utilisateurService,InscriptionService inscriptionService){
        this.utilisateurService = utilisateurService;
        this.inscriptionService=inscriptionService;
    }

    public void initInscriptions(){
        thomAuPingPong        = new Inscription(thom, pingPong, null);
        thomALaProcrastination = new Inscription(thom, procrastination, null);
        edAuJogging           = new Inscription(ed, jogging, null);
        karenALaPhilo         = new Inscription(karen, philo, null);
        karenAuPingPong       = new Inscription(karen, pingPong, null);
    }

    public void initUtilisateurs(){
        thom = new Utilisateur("Yorke","Thom","thom@rh.com","M");
        ed     = new Utilisateur("Obrien", "Ed", "ed@rh.com", "M");
        karen  = new Utilisateur("Orzolek", "Karen", "karen@yyy.com", "F");
        julian = new Utilisateur("Casablancas", "Julian", "jc@ts.com", "M");
    }

    public void initActivites() {
        guitare         = new Activite("Guitare", "Matériel non fourni",thom);
        muscu           = new Activite("Muscu", "Créneau réservé le mardi",ed);
        poker           = new Activite("Poker", "Petite blind à 1 euro", karen);
        pingPong        = new Activite("Ping Pong", "Matériel non fourni", julian);
        jogging         = new Activite("Jogging", "Tous les midis", ed);
        philo           = new Activite("Philo", "Le club des admirateurs de Socrate", thom);
        procrastination = new Activite("Procrastination", "On verra demain", thom);
    }

    public Utilisateur getThom() { return thom; }
    public Utilisateur getEd() { return ed; }
    public Utilisateur getKaren() { return karen; }
    public Utilisateur getJulian() { return julian; }

    public Activite getGuitare() { return guitare; }
    public Activite getMuscu() { return muscu; }
    public Activite getPoker() { return poker; }
    public Activite getPingpong() { return pingPong; }
    public Activite getJogging() { return jogging; }
    public Activite getPhilo() { return philo; }
    public Activite getProcrastination() { return procrastination; }

    public Inscription getEdAuJogging() {
        return edAuJogging;
    }
    public Inscription getThomAuPingPong(){
        return thomAuPingPong;
    }

    public Inscription getThomALaProcrastination() {
        return thomALaProcrastination;
    }

    public Inscription getKarenALaPhilo() {
        return karenALaPhilo;
    }

    public Inscription getKarenAuPingPong() {
        return karenAuPingPong;
    }

    @Override
    public void run(ApplicationArguments args) {
        initUtilisateurs();
        initActivites();
        initInscriptions();
        saveUtilisateursAndActivitesAndInscriptions();
    }

    public void saveUtilisateursAndActivitesAndInscriptions() {
        thom.getActivites().add(guitare);
        thom.getActivites().add(philo);
        thom.getActivites().add(procrastination);
        ed.getActivites().add(muscu);
        ed.getActivites().add(jogging);
        karen.getActivites().add(poker);
        julian.getActivites().add(pingPong);
        utilisateurService.saveUtilisateur(thom);
        utilisateurService.saveUtilisateur(ed);
        utilisateurService.saveUtilisateur(karen);
        utilisateurService.saveUtilisateur(julian);
        inscriptionService.saveInscription(thomAuPingPong);
        inscriptionService.saveInscription(thomALaProcrastination);
        inscriptionService.saveInscription(edAuJogging);
        inscriptionService.saveInscription(karenALaPhilo);
        inscriptionService.saveInscription(karenAuPingPong);
    }
}
