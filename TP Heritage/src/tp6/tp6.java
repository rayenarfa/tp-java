package tp6;
class Article {
    protected double prixAchat;
    protected double prixVente;
    protected String nom;
    protected String fournisseur;
    public Article(String nom, String fournisseur, double prixAchat, double prixVente) {
        this.nom = nom;
        this.fournisseur = fournisseur;
        this.prixAchat = prixAchat;
        this.prixVente = prixVente;
    }
    public double calculerRendement() {
        return prixVente - prixAchat;
    }
    public void afficher() {
        System.out.println("Nom: " + nom);
        System.out.println("Fournisseur: " + fournisseur);
        System.out.println("Prix Achat: " + prixAchat);
        System.out.println("Prix Vente: " + prixVente);
        System.out.println("Rendement: " + calculerRendement());
    }
}
class Electromenager extends Article {
    private int stock;
    public Electromenager(String nom, String fournisseur, double prixAchat, double prixVente) {
        super(nom, fournisseur, prixAchat, prixVente);
        stock = 0;
    }
    public void remplirStock(int qte) {
        stock += qte;
    }
    public double vendre(int qte) {
        if (qte <= stock) {
            stock -= qte;
            return qte * prixVente;
        }
        return 0;
    }
    public void afficher() {
        super.afficher();
        System.out.println("Stock: " + stock);
    }
}
class Primeur extends Article {
    private double stock;
    public Primeur(String nom, String fournisseur, double prixAchat, double prixVente) {
        super(nom, fournisseur, prixAchat, prixVente);
        stock = 0;
    }
    public void remplirStock(double qte) {
        stock += qte;
    }
    public double vendre(double qte) {
        if (qte <= stock) {
            stock -= qte;
            return qte * prixVente;
        }
        return 0;
    }
    public void afficher() {
        super.afficher();
        System.out.println("Stock: " + stock + " kg");
    }
}
class Magasin {
    double depenses = 0;
    double revenus = 0;
    Electromenager[] electros = new Electromenager[2];
    Primeur[] primeurs = new Primeur[2];
    public void afficher() {
        System.out.println("Depenses: " + depenses);
        System.out.println("Revenus: " + revenus);
        System.out.println("Rendement: " + (revenus - depenses));
    }
}
public class tp6 {
    public static void main(String[] args) {
        Magasin m = new Magasin();
        m.electros[0] = new Electromenager("TV", "Samsung", 1000, 1200);
        m.primeurs[0] = new Primeur("Pomme", "Ferme", 2, 3);
        m.electros[0].remplirStock(10);
        m.primeurs[0].remplirStock(50);
        m.depenses += 10 * 1000;
        m.depenses += 50 * 2;
        m.revenus += m.electros[0].vendre(2);
        m.revenus += m.primeurs[0].vendre(10);
        System.out.println("--ELECTROMENAGER--");
        m.electros[0].afficher();
        System.out.println("--PRIMEUR--");
        m.primeurs[0].afficher();
        System.out.println("--MAGASIN--");
        m.afficher();
    }
}