package ex2;
class Vehicule {
    protected String matriculation;
    protected String marque;
    public Vehicule(String matriculation, String marque) {
        this.matriculation = matriculation;
        this.marque = marque;
    }
    public double calculerCout(double distance) {
        return 0;
    }
    public void afficher(double distance) {
        System.out.println("Matricule: " + matriculation);
        System.out.println("Marque: " + marque);
        System.out.println("Cout pour " + distance + " km : " + calculerCout(distance));
    }
}
class Voiture extends Vehicule {
    public Voiture(String matriculation, String marque) {
        super(matriculation, marque);
    }
    public double calculerCout(double distance) {
        return 0.5 * distance;
    }
}
class Camion extends Vehicule {
    public Camion(String matriculation, String marque) {
        super(matriculation, marque);
    }
    public double calculerCout(double distance) {
        return 1.2 * distance + 50;
    }
}
public class ex2 {
    public static void main(String[] args) {
        Vehicule[] vehicules = new Vehicule[4];
        vehicules[0] = new Voiture("259 TU", "Audi");
        vehicules[1] = new Camion("182 TN", "Volvo");
        vehicules[2] = new Voiture("119 TU", "BMW");
        vehicules[3] = new Camion("233 TN", "Scania");
        double distance = 100;
        for (int i = 0; i < vehicules.length; i++) {
            vehicules[i].afficher(distance);
            System.out.println("------");
        }
    }
}