package sn.isep.isepcash;

public class Main {
    public static void main(String[] args) throws Exception {
        ConnexionBD bd = ConnexionBD.depuisFichier("db.properties");
        GestionComptes gc = new GestionComptes(bd);
        gc.creerTable();
        System.out.println(gc.ajouter(new Compte("771234567", "Awa Diop", "STD", 200000)));
        System.out.println(gc.ajouter(new Compte("781112233", "Moussa Fall", "PRM", 300000)));
        System.out.println(gc.ajouter(new Compte("701234500", "Fatou Sarr", "MAR", 15000)));
        System.out.println(gc.ajouter(new Compte("761010101", "Ibrahima Ndiaye", "STD", 0)));
        System.out.println(gc.ajouter(new Compte("751112222", "Khady Ba", "PRM", 0)));
        System.out.println(gc.ajouter(new Compte("771234567", "Doublon", "STD", 0)));

        System.out.println("Depot sur 761010101 : " + gc.deposer("761010101", 50000) + " ligne(s)");
        System.out.println("Depot sur 700000000 : " + gc.deposer("700000000", 50000) + " ligne(s)");
        System.out.println("Nouveau titulaire : " + gc.changerTitulaire("701234500", "Fatou Sarr Diallo") + " ligne(s)");
        System.out.println("Bonus PRM : " + gc.bonusParType("PRM", 1000) + " ligne(s)");
                System.out.println("Suppression 751112222 : " + gc.supprimer("751112222") + " ligne(s)");
        System.out.println("Suppression 751112222 : " + gc.supprimer("751112222") + " ligne(s)");
        gc.deposer("701234500", -15000);
        System.out.println("Soldes nuls supprimes : " + gc.supprimerSoldesNuls());
        for (Compte c : gc.lister()) System.out.println(c);
    }
}