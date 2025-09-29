public class Emprunt {

    private final String titre;
    private final String date;

    public Emprunt(String titre, String date) {
        this.titre = titre;
        this.date = date;
    }

    public String getTitre() {
        return titre;
    }

    public String getDate() {
        return date;
    }

    @Override
    public String toString() {
        return this.titre + " (" + this.date + ")";
    }
}
