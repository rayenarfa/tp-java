package ex1;

public class Point {
    private double abscisse;
    private double ordonnee;

    public Point(double abscisse, double ordonnee) {
        this.abscisse = abscisse;
        this.ordonnee = ordonnee;
    }

    public void affiche_nom() {
        System.out.println("Point :" );
        System.out.println("X : " + abscisse);
        System.out.println("Y : " + ordonnee);
    }

    public void changer_coord(double x, double y) {
        this.abscisse = x;
        this.ordonnee = y;
    }
}