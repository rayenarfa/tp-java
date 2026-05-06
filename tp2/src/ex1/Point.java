package ex1;

public class Point {
    double x;
    double y;
    public Point(double x, double y) {
        this.x=x;
        this.y=y;
    }
    public void translation(double x2, double y2) {
        this.x = x + x2;
        this.y = y + y2;
    }
    public void afficherAvantApres(double x2, double y2) {
        System.out.println("Avant translation : (" + x + " , " + y + ")");
        this.x = x + x2;
        this.y = y + y2;
        System.out.println("Après translation : (" + x + " , " + y + ")");
    }
    public void afficher() {
    System.out.println(" Avant Point (" + x + " , " + y +  " )" );
    }
}
