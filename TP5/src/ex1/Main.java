package ex1;

public class Main {
    public static void main(String[] args) {
        System.out.println("------------------");
        System.out.println("Test des classes :");
        System.out.println("------------------");
        Point p = new Point(2, 3);
        p.affiche_nom();
        p.changer_coord(5, 6);

        System.out.println("------------------");

        Cercle c = new Cercle("Bleu", 1.5, 12);
        c.affiche_nom();
        c.changer_rayon(15);
        System.out.println("------------------");

        Cylindre cyl = new Cylindre("Rouge", 2.0, 5, 10);
        cyl.affiche_nom();
        cyl.changer_hauteur(20);
        System.out.println("------------------");

    }
}

