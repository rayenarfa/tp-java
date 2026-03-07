public class Voiture {
    public String marque;
    public Double prix;
    public Voiture() {
    }
    public String getMarque() {
        return marque;
    }
    public void setMarque(String marque) {
        this.marque = marque;
    }
    public Double getPrix() {
        return prix;
    }
    public void setPrix(Double prix) {
        this.prix = prix;
    }
    public void afficher() {
        System.out.println("Marque : " + marque);
        System.out.println("Prix   : " + prix);
    }
}
