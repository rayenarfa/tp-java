package ex1;
import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Entrez votre nom : ");
        String nom = sc.nextLine();

        System.out.println("Bonjour " + nom + "!");

        sc.close();
    }
}