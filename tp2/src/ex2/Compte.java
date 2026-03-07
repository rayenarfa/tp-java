package ex2;
public class Compte {
    public Double solde;
    public Compte(Double solde) {
        this.solde = solde;
    }
    public void deposer(Double montant) {
        solde = solde + montant;
    }
    public void retirer(Double montant) {
        solde = solde - montant;
    }
    public void afficher() {
        System.out.println("Solde = " + solde);
    }
}

