package ex1;

public class Cercle extends Figure {
    private double rayon;

    public Cercle(String couleur, double epaisseur, double rayon) {
        super(couleur, epaisseur);
        this.rayon = rayon;
    }


    public double getRayon() {
        return rayon;
    }

    public void affiche_nom() {
        System.out.println("Cercle : " );
        System.out.println("Rayon : " + rayon );
        System.out.println("Couleur : " + getCouleur() );
        System.out.println("Episseur : " + getEpaisseur());
    }

    public void changer_rayon(double r) {
        this.rayon = r;
    }
}