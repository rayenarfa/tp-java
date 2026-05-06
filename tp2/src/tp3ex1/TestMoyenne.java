package tp3ex1;
public class TestMoyenne {
    public static void main(String[] args) {
        int X = 7;
        int Y = 11;
        Moyenne m = new Moyenne();
        int result = m.calculerMoyenne(X, Y);
        System.out.println("X = " + X);
        System.out.println("Y = " + Y);
        System.out.println("La Resultat est: " + result);
    }
}
