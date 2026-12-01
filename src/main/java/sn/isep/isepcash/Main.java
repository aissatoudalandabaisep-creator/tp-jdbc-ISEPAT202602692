package sn.isep.isepcash;

public class Main {
    public static void main(String[] args) throws Exception {
        ConnexionBD bd = ConnexionBD.depuisFichier("db.properties");
        GestionComptes gc = new GestionComptes(bd);
        gc.creerTable();
        for (String c : gc.colonnes()) {
            System.out.println(c);
        }
    }
}