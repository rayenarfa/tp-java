package p3a;

public class TestDate {

    public static void main(String[] args) {

        Date d1 = new Date(8, 11, 2019);


        Date d2 = new Date(10, 12, 2020);


        System.out.println("Date 1: " + d1.toString());
        System.out.println("Date 2: " + d2.toString());


        boolean result = d1.infeg(d2);

        if (result) {
            System.out.println("Date 1 est avant ou egale Date 2");
        } else {
            System.out.println("Date 1 est apres Date 2");
        }

    }
}
