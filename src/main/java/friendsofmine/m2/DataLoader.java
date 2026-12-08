package friendsofmine.m2;

import friendsofmine.m2.domain.Activite;
import friendsofmine.m2.domain.Utilisateur;
import friendsofmine.m2.services.ActiviteService;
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
    ActiviteService activiteService;
    UtilisateurService utilisateurService;
    public DataLoader(ActiviteService activiteService, UtilisateurService utilisateurService){
        this.activiteService = activiteService;
        this.utilisateurService = utilisateurService;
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
    @Override
    public void run(ApplicationArguments args) {
        initUtilisateurs();
        initActivites();
        saveUtilisateursAndActivites();
    }

    public void saveUtilisateursAndActivites() {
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
    }
}
