package ex1;
import java.util.Scanner;
public class Test2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Entrez un nombre : ");
        int num = sc.nextInt();
        if (num % 2 == 0) {
            System.out.println(num + " est pair");
        } else {
            System.out.println(num + " est impair");
        }
        sc.close();
    }
}
