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
        System.out.println(gc.ajouter(new Compte("700000001", "Ndeye N'Diaye", "STD", 0)));
    }
}