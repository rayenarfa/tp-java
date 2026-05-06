package p2b;

public class TestPersonne {
    public static void main(String[] args) {

        Personne p1 = new Personne("ABIDI", "Ali", "male", 1975, "celibataire", false);
        Personne p2 = new Personne("AMRI", "Sarra", "femelle", 1970, "marie", true);
        Personne p3 = new Personne("ALLANI", "Wassila", "femelle", 1980, "celibataire", false);
        System.out.println("-------------------------");
        p1.retourneInfo();
        p2.retourneInfo();
        p3.retourneInfo();

        Personne homme = new Personne("ABIDI", "Ali", "male", 1995, "celibataire", false);
        Personne femme = new Personne("ALLANI", "Wassila", "femelle", 1998, "celibataire", false);

        System.out.println("-------------------------");
        System.out.println("Avant mariage :");
        homme.retourneInfo();
        femme.retourneInfo();

        Personne.marier(homme, femme);
        System.out.println("-------------------------");
        System.out.println("Après mariage :");
        homme.retourneInfo();
        femme.retourneInfo();
        System.out.println("-------------------------");
        System.out.println("Age : ");
        System.out.println("Age de " + homme.prenom + " : " + homme.age() + " ans");
        System.out.println("Age de " + femme.prenom + " : " + femme.age() + " ans");

    }
}
