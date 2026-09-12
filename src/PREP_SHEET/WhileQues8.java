package PREP_SHEET;

import java.util.Scanner;

// 8. Calculate the sum of all odd numbers from 1 up to n.
public class WhileQues8 {

    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n = sc.nextInt();
        int i=1;
        int sum=0;

        while(i<=n)
        {
            if(i%2==1)
            {
                sum=sum+i;

            }
            i++;
        }
        System.out.println(sum);
    }
}
