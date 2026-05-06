package ex2;
public class Vehicule {
    private String marque;
    private String dateDachat;
    private double prixCourant;
    private double prixInitial;

    public Vehicule(String marque, String dateDachat, double prix) {
        this.marque = marque;
        this.dateDachat = dateDachat;
        this.prixInitial = prix;
        this.prixCourant = prix;
    }
    public void setPrixCourant(double prixCourant) {
        if (prixCourant > 0) {
            this.prixCourant = prixCourant;
        } else {
            System.out.println("Le prix courant doit etre superieur a 0.");
        }
    }
    public String getMarque() {
        return marque;
    }
    public String getDateDachat() {
        return dateDachat;
    }
    public double getPrixCourant() {
        return prixCourant;
    }

    public void affiche() {
        System.out.println("Marque : " + marque);
        System.out.println("Date d'achat : " + dateDachat);
        System.out.println("Prix initial : " + prixInitial);
        System.out.println("Prix courant : " + prixCourant);
    }
    public static void main(String[] args) {
        Vehicule maVoiture = new Vehicule("Toyota", "2020-01-01", 50000.0);

        maVoiture.setPrixCourant(25000.0);

        System.out.println("informations du vehicule :");
        maVoiture.affiche();
    }
}