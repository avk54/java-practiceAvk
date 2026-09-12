package PREP_SHEET;
//11. Count and print the total number of digits in a given number.
public class WhileQues11

{


    static void main(String[] args) {
        int n =2345678;
        int count =0;

        while(n>0)
        {
            int digit = n%10;
            count++;

            n=n/10;
        }

        System.out.println(count);
    }
}
