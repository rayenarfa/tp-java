package ex3;
public class Fiction extends Emission {
    private int annee;
    private String realisateur;
    private boolean rediffusion;
    public Fiction(String nom, int annee, String realisateur, boolean rediffusion) {
        super(nom);
        this.annee = annee;
        this.realisateur = realisateur;
        this.rediffusion = rediffusion;
    }
    public int getDuree() {
        return 2;
    }
    public boolean peutEtreProgramme(int heure) {
        if (!rediffusion) {
            return heure == 21;
        } else {
            return true;
        }
    }
}