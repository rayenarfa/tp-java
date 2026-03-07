package p3a;

public class Date {

    private int jour;
    private int mois;
    private int an;
    public Date(int jour, int mois, int an) {
        boolean dateInvalide = mois < 1 || mois > 12
                || jour < 1 || jour > 31
                || jour > 30 && (mois == 4 || mois == 6 || mois == 9 || mois == 11)
                || jour > 29 && mois == 2
                || jour > 28 && mois == 2 && !(an % 4 == 0 && an % 100 != 0 || an % 400 == 0);
        if (dateInvalide) {
            System.out.println("Date invalide !");
        } else {
            this.jour = jour;
            this.mois = mois;
            this.an = an;
        }
    }
    public int getJour() {
        return jour;
    }
    public int getMois() {
        return mois;
    }
    public int getAn() {
        return an;
    }
    public String toString() {

        String nomMois = "";
        if (mois == 1) {
            nomMois = "janvier";
        }
        if (mois == 2) {
            nomMois = "fevrier";
        }
        if (mois == 3) {
            nomMois = "mars";
        }
        if (mois == 4) {
            nomMois = "avril";
        }
        if (mois == 5) {
            nomMois = "mai";
        }
        if (mois == 6) {
            nomMois = "juin";
        }
        if (mois == 7) {
            nomMois = "juillet";
        }
        if (mois == 8) {
            nomMois = "aout";
        }
        if (mois == 9) {
            nomMois = "septembre";
        }
        if (mois == 10) {
            nomMois = "octobre";
        }
        if (mois == 11) {
            nomMois = "novembre";
        }
        if (mois == 12) {
            nomMois = "decembre";
        }
        return jour + " / " + nomMois + " / " + an;
    }
    public boolean infeg(Date d) {
        if (this.an < d.an) {
            return true;
        }
        if (this.an == d.an) {
            if (this.mois < d.mois) {
                return true;
            }
            if (this.mois == d.mois) {
                if (this.jour <= d.jour) {
                    return true;
                }
            }
        }
        return false;
    }
}
