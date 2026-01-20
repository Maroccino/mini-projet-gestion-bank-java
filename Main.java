import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Création du client
        Client client = new Client(1, "Lionel", "Messi");

        // Création des comptes
        CompteCourant cc1 = new CompteCourant(101, 500, 200);
        CompteCourant cc2 = new CompteCourant(102, 1000, 300);
        CompteEpargne ce = new CompteEpargne(201, 2000, 2.5f);

        // Ajout des comptes
        client.ajouterCompteCourant(cc1);
        client.ajouterCompteCourant(cc2);
        client.ajouterCompteEpargne(ce);

        boolean quitter = false;

        while (!quitter) {
            System.out.println("\n=========================");
            System.out.println("   BANQUE - MENU CLIENT   ");
            System.out.println("=========================");
            System.out.println("1. Consulter les comptes");
            System.out.println("2. Créditer un compte");
            System.out.println("3. Débiter un compte");
            System.out.println("4. Virement entre comptes");
            System.out.println("5. Quitter");
            System.out.print("Choix : ");

            int choix = sc.nextInt();
            sc.nextLine(); // Consommer la fin de ligne

            switch (choix) {
                case 1:
                    client.consulter();
                    break;

                case 2:
                    System.out.print("ID du compte à créditer : ");
                    int idCredit = sc.nextInt();
                    System.out.print("Montant à créditer : ");
                    float montantCredit = sc.nextFloat();
                    Compte compteC = client.getCompte(idCredit);
                    if (compteC != null) {
                        compteC.crediter(montantCredit);
                        System.out.println("✅ Crédit effectué avec succès !");
                    } else {
                        System.out.println("❌ Compte introuvable !");
                    }
                    break;

                case 3:
                    System.out.print("ID du compte à débiter : ");
                    int idDebit = sc.nextInt();
                    System.out.print("Montant à débiter : ");
                    float montantDebit = sc.nextFloat();
                    Compte compteD = client.getCompte(idDebit);
                    if (compteD != null) {
                        if (compteD.debiter(montantDebit)) {
                            System.out.println("✅ Débit effectué !");
                        } else {
                            System.out.println("❌ Solde insuffisant !");
                        }
                    } else {
                        System.out.println("❌ Compte introuvable !");
                    }
                    break;

                case 4:
                    System.out.print("ID du compte source : ");
                    int idSource = sc.nextInt();
                    System.out.print("ID du compte destination : ");
                    int idDest = sc.nextInt();
                    System.out.print("Montant à virer : ");
                    float montantV = sc.nextFloat();

                    Compte src = client.getCompte(idSource);
                    Compte dest = client.getCompte(idDest);

                    if (src != null && dest != null) {
                        if (src.debiter(montantV)) {
                            dest.crediter(montantV);
                            System.out.println("✅ Virement effectué !");
                        } else {
                            System.out.println("❌ Solde insuffisant pour le virement !");
                        }
                    } else {
                        System.out.println("❌ Compte source ou destination introuvable !");
                    }
                    break;

                case 5:
                    quitter = true;
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("❌ Choix invalide !");
            }
        }

        sc.close();
    }
}
