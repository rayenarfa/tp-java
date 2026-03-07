package tp3ex1;

public class Moyenne {
    public int calculerMoyenne(int X, int Y) {
        int somme = 0;
        for (int i = X + 1; i < Y; i++) {
            somme = somme + i;
        }
        return somme;
    }
}
