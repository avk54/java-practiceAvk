package PREP_SHEET;

import java.util.Scanner;

// 9. Calculate and print the factorial of a given number.
public class WhileQues9
{

    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number : ");
        int n =sc.nextInt();

        int i=1;
        int factorial=1;
        while(i<=n)
        {
            factorial = factorial * i;

            i++;
        }
        System.out.println(factorial);
    }
}
