import java.util.ArrayList;
import java.util.List;

public class Client {
    private int identifiant; // Identifiant unique du client
    private String nom;
    private String prenom;
    private List<CompteCourant> comptesCourants;
    private CompteEpargne compteEpargne;

    public Client(int identifiant, String nom, String prenom) {
        this.identifiant = identifiant;
        this.nom = nom;
        this.prenom = prenom;
        this.comptesCourants = new ArrayList<>();
    }

    public int getIdentifiant() {
        return identifiant;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public boolean ajouterCompteCourant(CompteCourant compte) {
        if (comptesCourants.size() < 3) {
            comptesCourants.add(compte);
            return true;
        }
        return false;
    }

    public boolean ajouterCompteEpargne(CompteEpargne compte) {
        if (this.compteEpargne == null) {
            this.compteEpargne = compte;
            return true;
        }
        return false;
    }
public CompteCourant getCompteCourant(int id) {
    for (CompteCourant cc : comptesCourants) {
        if (cc.getIdentifiant() == id) {
            return cc;
        }
    }
    return null;
}
public CompteEpargne getCompteEpargne(int id) {
    if (compteEpargne != null && compteEpargne.getIdentifiant() == id) {
        return compteEpargne;
    }
    return null;
}
public Compte getCompte(int id) {
    for (CompteCourant cc : comptesCourants) {
        if (cc.getIdentifiant() == id) {
            return cc; // CompteCourant est un Compte
        }
    }

    if (compteEpargne != null && compteEpargne.getIdentifiant() == id) {
        return compteEpargne; // CompteEpargne est un Compte
    }

    return null;
}
public boolean virement(int idSource, int idDestination, float montant) {
    Compte src = getCompte(idSource);
    Compte dest = getCompte(idDestination);

    if (src == null || dest == null) return false;
    if (montant <= 0) return false;

    if (src.debiter(montant)) {
        dest.crediter(montant);
        return true;
    }

    return false; // solde insuffisant
}


    public void consulter() {
        System.out.println("Client ID: " + identifiant);
        System.out.println("Nom: " + nom + " " + prenom);
        System.out.println("Comptes Courants :");
        for (CompteCourant cc : comptesCourants) {
            System.out.println("- Compte Courant ID: " + cc.getIdentifiant() + ", Solde: " + cc.getSolde() + ", Découvert: " + cc.getDecouvert());
        }
        if (compteEpargne != null) {
            System.out.println("Compte Epargne :");
            System.out.println("- Compte Epargne ID: " + compteEpargne.getIdentifiant() + ", Solde: " + compteEpargne.getSolde() + ", Taux d'intérêt: " + compteEpargne.getTauxInteret());
        }
    }
}
