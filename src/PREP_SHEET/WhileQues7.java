package PREP_SHEET;
//7. Calculate the sum of all even numbers from 1 up to n.

import java.util.Scanner;

public class WhileQues7 {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n = sc.nextInt();
        int i=1;
        int sum=0;

        while(i<=n)
        {
            if(i%2==0)
            {
                sum=sum+i;

            }
            i++;
        }
        System.out.println(sum);
    }
}
