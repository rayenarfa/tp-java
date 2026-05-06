package ex2;
public class TestCompte {
    public static void main(String[] args) {
        Compte c = new Compte(1000.0);
        c.afficher();
        c.deposer(200.0);
        c.afficher();
        c.retirer(500.0);
        c.afficher();
    }
}
