package ex3;
class Personne {
    protected String nom;
    protected int age;
    public Personne(String nom, int age) {
        this.nom = nom;
        this.age = age;
    }
    public void afficher() {
        System.out.println("Nom: " + nom);
        System.out.println("Age: " + age);
    }
}
class Etudiant extends Personne {
    private String filiere;
    public Etudiant(String nom, int age, String filiere) {
        super(nom, age);
        this.filiere = filiere;
    }
    public void afficher() {
        super.afficher(); // affiche nom + age
        System.out.println("Filiere: " + filiere);
    }
}
public class ex3 {
    public static void main(String[] args) {
        Etudiant e = new Etudiant("Karim", 23, "Informatique");
        e.afficher();
    }
}