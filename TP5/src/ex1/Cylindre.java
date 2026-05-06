package ex1;

public class Cylindre extends Cercle {
    private double hauteur;

    public Cylindre(String couleur, double epaisseur, double rayon, double hauteur) {
        super(couleur, epaisseur, rayon);
        this.hauteur = hauteur;
    }


    public void affiche_nom() {
        System.out.println("Cylindre : ");
        System.out.println("Rayon : " + getRayon());
        System.out.println("Epaisseur : " +getEpaisseur());
        System.out.println("Couleur : " +getCouleur());
        System.out.println("Hauteur : " + hauteur);
    }

    public void changer_hauteur(double h) {
        this.hauteur = h;
    }
}