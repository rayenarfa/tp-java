package exCONTINUEbreak;

public class tiayay {
    public static void main(String[] args) {

        outer:
     for (int i =0; i<10;i++){
         for (int j=20;j>4;j--){
             if (i==5) continue ;
             if (i==7) break outer ;
             System.out.println("the value is "+i+","+j);
         }
     }
    }
    }

