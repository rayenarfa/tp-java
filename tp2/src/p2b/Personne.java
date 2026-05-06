package p2b;
public class Personne {
    String nom;
    String prenom;
    String sexe;
    int anneeNaissance;
    String etatCivil;
    boolean conjoint;
    public Personne(String nom, String prenom, String sexe, int anneeNaissance, String etatCivil, boolean conjoint) {
        this.nom = nom;
        this.prenom = prenom;
        this.sexe = sexe;
        this.anneeNaissance = anneeNaissance;
        this.etatCivil = etatCivil;
        this.conjoint = conjoint;
    }
    public void retourneInfo() {
        String titre = "";
        String pronom = "";
        String ne = "";
        if (sexe.equals("male")) {
            titre = "M.";
            pronom = "il";
            ne = "ne";
        } else {
            pronom = "elle";
            ne = "nee";
            if (etatCivil.equals("celibataire")) {
                titre = "Mlle.";
            } else {
                titre = "Mme.";
            }
        }
        System.out.println(titre + " " + nom + " " + prenom + " est " + ne + " en " + anneeNaissance + ", " + pronom + " est " + etatCivil + ".");
    }
    public int age() {
        int anneeActuelle = 2026;
        int age = anneeActuelle - anneeNaissance;
        return age;
    }
    public static void marier(Personne p1, Personne p2) {
        if (p1.conjoint == false && p2.conjoint == false) {
            p1.etatCivil = "marie";
            p2.etatCivil = "marie";
            p1.conjoint = true;
            p2.conjoint = true;

            if (p1.sexe.equals("femelle") && p2.sexe.equals("male")) {
                p1.nom = p2.nom + " " + p1.nom;
                System.out.println("-------------------------");
                System.out.println("Mariage Success");
            } else if (p1.sexe.equals("male") && p2.sexe.equals("femelle")) {
                p2.nom = p1.nom + " " + p2.nom;
                System.out.println("-------------------------");
                System.out.println("Mariage Success");
            }
        } else {
            System.out.println("-------------------------");
            System.out.println("Mariage impossible car l'une ou l'autre des personnes est déjà mariée.");
        }
    }
}