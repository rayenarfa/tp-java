package ex3;
public class Reportage extends Emission {
    private Theme theme;
    private int duree;
    public Reportage(String nom, Theme theme, int duree) {
        super(nom);
        this.theme = theme;
        this.duree = duree;
    }
    public int getDuree() {
        return duree;
    }
    public boolean peutEtreProgramme(int heure) {
        boolean heureCreuse = (heure >= 14 && heure <= 18) || (heure >= 0 && heure <= 6);
        return heureCreuse && duree <= 1;
    }
}