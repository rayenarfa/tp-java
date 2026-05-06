package ex1;
public class Test3 {
    public static void main(String[] args) {
        int[] tab = {1, 2, 3, 4, 5};
        int max = tab[0];
        for (int i = 1; i < tab.length; i++) {
            if (tab[i] > max) {
                max = tab[i];
            }
        }
        System.out.println("Le plus grand est : " + max);
    }
}


