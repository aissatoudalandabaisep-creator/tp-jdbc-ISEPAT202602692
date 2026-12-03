package sn.isep.isepcash;

import java.util.Map;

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

        for (Compte c : gc.lister()) System.out.println(c);
        System.out.println("Recherche 781112233 : " + gc.trouver("781112233"));
        System.out.println("Recherche 700000000 : " + gc.trouver("700000000"));
        System.out.println("Comptes STD :");
        for (Compte c : gc.listerParType("STD")) System.out.println(c);
        System.out.println("Solde >= 100000 :");
        for (Compte c : gc.soldeAuMoins(100000)) System.out.println(c);
        for (Map.Entry<String, long[]> e : gc.statistiquesParType().entrySet()) {
            System.out.println(e.getKey() + " : " + e.getValue()[0] + " compte(s), " + e.getValue()[1] + " FCFA");
        }
    }
}