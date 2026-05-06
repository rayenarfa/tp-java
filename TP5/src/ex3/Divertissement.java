package ex3;
public class Divertissement extends Emission {
    private String animateur;
    public Divertissement(String nom, String animateur) {
        super(nom);
        this.animateur = animateur;
    }
    public int getDuree() {
        return 2;
    }
    public boolean peutEtreProgramme(int heure) {
        return heure >= 18 && heure <= 23;
    }
}