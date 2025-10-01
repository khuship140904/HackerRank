import java.io.*;
import java.util.*;


public class JavaStringTokens {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String s = scan.nextLine();
       // scan.next();
        
        String[] y= s.split("[ !,?._'@]+");
       // String[] y= s.split("[\\p{Punct}][\\p{Blank}]");
       
       System.out.println(y.length);
        
        
        for(String next:y){
            System.out.println(next);
        }
        // Write your code here.
       scan.close();
    }
}


    

