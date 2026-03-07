package tp3ex3;

public class Tri {
    public static void main(String[] args) {
        int a = 72;
        int b = 3;
        int c = 120;
        int sub;
        if (a > b) {
            sub = a;
            a = b;
            b = sub;
        }
        if (a > c) {
            sub = a;
            a = c;
            c = sub;
        }
        if (b > c) {
            sub = b;
            b = c;
            c = sub;
        }
        System.out.println("Nombres tries:");
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }
}
