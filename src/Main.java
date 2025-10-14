import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Map<String, ArrayList<Emprunt>> lecteursEmprunts = new HashMap<String, ArrayList<Emprunt>>();

        ArrayList<Emprunt> empruntAlice = new ArrayList<>();
        empruntAlice.add(new Emprunt("Harry Potter", "01/09/2023"));
        empruntAlice.add(new Emprunt("Le Petit Prince", "05/09/2023"));

        ArrayList<Emprunt> empruntBob = new ArrayList<>();
        empruntBob.add(new Emprunt("1984", "03/09/2023"));
        empruntBob.add(new Emprunt("Les Misérables", "07/09/2023"));

        ArrayList<Emprunt> empruntCharlie = new ArrayList<>();
        empruntCharlie.add(new Emprunt("Le Seigneur de Anneaux", "02/09/2023"));

        lecteursEmprunts.put("Alice", empruntAlice);
        lecteursEmprunts.put("Bob", empruntBob);
        lecteursEmprunts.put("Charlie", empruntCharlie);

        Emprunt empruntTest = new Emprunt("1984", "03/09/2024");

        EmpruntsLecteur(lecteursEmprunts, "Charlie");
        ajouterEmprunt(lecteursEmprunts, "Charlie", empruntTest);
        ajouterEmprunt(lecteursEmprunts, "Charlie", new Emprunt("Les Misérables", "07/09/2023"));
        EmpruntsLecteur(lecteursEmprunts, "Charlie");
        majDate(lecteursEmprunts, "Charlie", empruntTest, "04/09/2024");
        EmpruntsLecteur(lecteursEmprunts, "Charlie");
        System.out.println(compterEmprunts(lecteursEmprunts, "Bob"));
        System.out.println(trouverPlusGrosLecteur(lecteursEmprunts));

    }

    public static void EmpruntsLecteur(Map<String, ArrayList<Emprunt>> lecteursEmprunts, String nom) {
        if (lecteursEmprunts.containsKey(nom)) {
            for (Emprunt emp: lecteursEmprunts.get(nom)) {
                System.out.println(emp.toString());
            }
        } else {
            System.out.println("Inexistant");
        }
    }

    public static void ajouterEmprunt(Map<String, ArrayList<Emprunt>> lecteursEmprunts, String nom, Emprunt emprunt) {
        if (!lecteursEmprunts.containsKey(nom)) {
            lecteursEmprunts.put(nom, new ArrayList<Emprunt>());
        }
        lecteursEmprunts.get(nom).add(emprunt);
    }

    public static void majDate(Map<String, ArrayList<Emprunt>> lecteursEmprunts, String nom, Emprunt emp, String nouvelleDate) {
        int index = lecteursEmprunts.get(nom).indexOf(emp);
        if (index == -1) return;
        lecteursEmprunts.get(nom).get(index).setDate(nouvelleDate);
    }

    public static int compterEmprunts(Map<String, ArrayList<Emprunt>> lecteursEmprunts, String nom) {
        return lecteursEmprunts.get(nom).toArray().length;
    }

    public static String trouverPlusGrosLecteur(Map<String, ArrayList<Emprunt>> lecteursEmprunts) {
        String returnValue = null;
        for (String key : lecteursEmprunts.keySet()) {
            if (returnValue == null) {
                returnValue = key;
            } else {
                if (compterEmprunts(lecteursEmprunts, key) > compterEmprunts(lecteursEmprunts, returnValue)) {
                    returnValue = key;
                }
            }
        }
        return returnValue;
    }

}