package PREP_SHEET;
//10. Find and print the product of all digits of a given number.
public class WhileQues10 {
    static void main(String[] args) {
        int n = 2345;
        int product = 1;
        while (n > 0)

        {
            int digit = n%10;
            product =product*digit;

            n=n/10;






        }
        System.out.println(product);

    }
}