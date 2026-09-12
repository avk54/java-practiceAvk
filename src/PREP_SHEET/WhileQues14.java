package PREP_SHEET;
//14. Find and print the sum of digits of the given number.
public class WhileQues14 {
    static void main(String[] args) {

        int n = 123;
        int sum =0;
        while(n>0)
        {
            int digit = n % 10;
            sum = sum +digit;

            n =n/10;
        }
        System.out.println(sum);
    }
}
