package PREP_SHEET;
//5. Print the multiplication table of a given number from n × 1 to n × 10.
import java.util.Scanner;

public class WhileQues5 {
    static void main(String[] args) {
           Scanner sc = new Scanner(System.in);
           int n = sc.nextInt();
           int i=1;
           while(i<=10)
           {
               int table = n*i;
               System.out.println(n+" x "+ i+"= "+table);
               i++;
           }

    }
}
