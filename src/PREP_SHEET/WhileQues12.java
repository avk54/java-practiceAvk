package PREP_SHEET;
//12. Reverse the given number and print the reversed value.
public class WhileQues12 {

    static void main(String[] args) {
        int n =23456;
        int rev=0;

        while (n>0)
        {
            int digit = n % 10;
            rev = rev*10+digit;
            n=n/10;
        }
        System.out.println(rev);
    }
}
