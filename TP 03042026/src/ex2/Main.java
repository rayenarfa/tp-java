package ex2;

public class Main {
    public static void main(String[] args) {
        Vehicule maVoiture = new Vehicule("Toyota", "2020-01-01", 50000.0);

        maVoiture.setPrixCourant(25000.0);

        System.out.println("informations du vehicule :");
        maVoiture.affiche();
    }
}

