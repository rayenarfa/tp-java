package ex1;

public class classe {
    public static void main( String[] args ) {
        int[] tab = { 1, 8, 0, 4 };
        int i ;
        System.out.print( tab[ 0]+ " + ");
        for( i = 1; i < tab.length -1; ++i ) {
            if (tab[i]!= 0)
                System.out.print( tab[ i]+ "* x^"+ i + " + ");
        }
        System.out.print( tab[i]+ "* x^"+i);
    }}
