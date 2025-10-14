public class Emprunt {

    private final String titre;
    private String date;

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

    public void setDate(String newDate) {
        this.date = newDate;
    }

    @Override
    public String toString() {
        return this.titre + " (" + this.date + ")";
    }
}
