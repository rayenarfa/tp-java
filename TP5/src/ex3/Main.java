package ex3;
public class Main {
    public static void main(String[] args) {
        ProgrammeTV p = new ProgrammeTV(10);
        Emission e1 = new Divertissement("Jeu TV", "Ali");
        Emission e2 = new Fiction("Film X", 2020, "Director Y", false);
        Emission e3 = new Reportage("Nature", Theme.ANIMALIER, 1);
        e1.programmer(19);
        e2.programmer(21);
        e3.programmer(15);
        p.ajouter(e1);
        p.ajouter(e2);
        p.ajouter(e3);
        System.out.println("Liste des emissions :");
        p.afficher();
        System.out.println("\nChevauchement ? " + p.chevauchement());
        System.out.println("\nProgramme heure par heure :");
        p.afficherParHeure();
    }
}