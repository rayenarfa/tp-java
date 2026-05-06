package ex1;
class forme {
    protected String couleur;
    public forme(String couleur) {
        this.couleur = couleur;
    }
    public double calculerAire() {
        return 0;
    }
    public void afficher() {
        System.out.println("Couleur: " + couleur);
        System.out.println("Aire: " + calculerAire());
    }
}
class Rectangle extends forme {
    private double longueur;
    private double largeur;
    public Rectangle(String couleur, double longueur, double largeur) {
        super(couleur);
        this.longueur = longueur;
        this.largeur = largeur;
    }
    public double calculerAire() {
        return longueur * largeur;
    }
}
class Cercle extends forme {
    private double rayon;
    public Cercle(String couleur, double rayon) {
        super(couleur);
        this.rayon = rayon;
    }
    public double calculerAire() {
        return 3.14 * rayon * rayon;
    }
}
public class ex1 {
    public static void main(String[] args) {
        forme[] formes = new forme[2];
        formes[0] = new Rectangle("Bleu", 2.5, 2.6);
        formes[1] = new Cercle("Rose", 4);
        for (int i = 0; i < formes.length; i++) {
            formes[i].afficher();
        }
    }
}