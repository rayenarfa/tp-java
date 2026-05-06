package ex2;

public class Article {
    private String nom;
    private double prix;

    public Article(String nom, double prix) {
        this.nom = nom;
        this.prix = prix;
    }

    public double GetPrix() {
        return prix;
    }

    public void SetPrix(double prix) {
        this.prix = prix;
    }

    public void Afficher() {
        System.out.println("Nom : " + nom);
        System.out.println("Prix : " + prix);
    }
}