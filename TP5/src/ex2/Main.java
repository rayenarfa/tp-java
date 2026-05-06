package ex2;
public class Main {
    public static void main(String[] args) {
        System.out.println("------------------");

        System.out.println("Article normal");
        Article a = new Article("Livre", 50);
        a.Afficher();
        System.out.println("------------------");


        System.out.println("Article en solde");
        ArticleEnSolde s = new ArticleEnSolde("Chaussures", 100, 20);
        s.Afficher();
        System.out.println("------------------");

    }
}