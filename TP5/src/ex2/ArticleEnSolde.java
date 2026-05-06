package ex2;

public class ArticleEnSolde extends Article {
    private int remise;

    public ArticleEnSolde(String nom, double prix, int remise) {
        super(nom, prix);
        this.remise = remise;
    }
    public void SetRemise(int remise) {
        this.remise = remise;
    }


    public double GetPrix() {
        double prixOriginal = super.GetPrix();
        return prixOriginal - (prixOriginal * remise / 100);
    }


    public void Afficher() {
        System.out.println("Nom : article en solde");
        System.out.println("Prix original : " + super.GetPrix());
        System.out.println("Remise : " + remise + "%");
        System.out.println("Prix final : " + GetPrix());
    }
}