import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Map<String, ArrayList<Emprunt>> lecteursEmprunts = new HashMap<String, ArrayList<Emprunt>>();

        ArrayList<Emprunt> empruntAlice = new ArrayList<Emprunt>();
        empruntAlice.add(new Emprunt("Harry Potter", "01/09/2023"));
        empruntAlice.add(new Emprunt("Le Petit Prince", "05/09/2023"));

        ArrayList<Emprunt> empruntBob = new ArrayList<Emprunt>();
        empruntBob.add(new Emprunt("1984", "03/09/2023"));
        empruntBob.add(new Emprunt("Les Misérables", "07/09/2023"));

        ArrayList<Emprunt> empruntCharlie = new ArrayList<Emprunt>();
        empruntCharlie.add(new Emprunt("Le Seigneur de Anneaux", "02/09/2023"));

    }
}