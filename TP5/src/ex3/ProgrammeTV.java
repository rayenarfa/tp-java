package ex3;
public class ProgrammeTV {
    private Emission[] emissions;
    private int count;
    public ProgrammeTV(int taille) {
        emissions = new Emission[taille];
        count = 0;
    }
    public void ajouter(Emission e) {
        if (count < emissions.length) {
            emissions[count++] = e;
        }
    }
    public void afficher() {
        for (int i = 0; i < count; i++) {
            emissions[i].afficher();
        }
    }
    public boolean chevauchement() {
        for (int i = 0; i < count; i++) {
            for (int j = i + 1; j < count; j++) {
                if (emissions[i].heureFin > emissions[j].heureDebut &&
                        emissions[i].heureDebut < emissions[j].heureFin) {
                    return true;
                }
            }
        }
        return false;
    }
    public void afficherParHeure() {
        for (int h = 0; h < 24; h++) {
            System.out.println("Heure " + h + "h :");
            for (int i = 0; i < count; i++) {
                if (emissions[i].heureDebut <= h && emissions[i].heureFin > h) {
                    System.out.println("  - " + emissions[i].nom);
                }
            }
        }
    }
}