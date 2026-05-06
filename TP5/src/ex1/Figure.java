package ex1;

public class Figure {
    private String couleur;
    private double epaisseur;

    public Figure(String couleur, double epaisseur) {
        this.couleur = couleur;
        this.epaisseur = epaisseur;
    }

    public void affiche_nom() {
        System.out.println("Je suis une figure");
    }
    public String getCouleur() {
        return couleur;
    }
    public double getEpaisseur() {
        return epaisseur;
    }
    public void changer_couleur(String c) {
        this.couleur = c;
    }

    public void changer_epaisseur(double e) {
        this.epaisseur = e;
        e = 10;
        System.out.println("epaisseur : " + e );
    }
}