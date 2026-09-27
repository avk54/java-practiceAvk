package PREP_SHEET;

import java.util.Scanner;

// 18. Check whether the given number is a prime number.
public class WhileQues18 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i =1;
        boolean isPrime=true;
        if(n<2)
        {
           isPrime = false;
        }
        else {
            int j =2;

            while(j<n)
            {
                if(n%j==0)
                {
                    isPrime = false;
                    break;
                }
                j++;
            }
        }
        if(isPrime){
            System.out.println("Prime Number");
        }
        else System.out.println("NOt a prime ");
    }
}

