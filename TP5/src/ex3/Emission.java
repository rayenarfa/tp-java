package ex3;
public abstract class Emission {
    protected String nom;
    protected int heureDebut;
    protected int heureFin;
    public Emission(String nom) {
        this.nom = nom;
    }
    public abstract boolean peutEtreProgramme(int heure);
    public abstract int getDuree();
    public boolean programmer(int heure) {
        if (peutEtreProgramme(heure)) {
            this.heureDebut = heure;
            this.heureFin = heure + getDuree();
            return true;
        }
        return false;
    }
    public void afficher() {
        System.out.println(nom + " : " + heureDebut + "h - " + heureFin + "h");
    }
}