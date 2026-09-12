package PREP_SHEET;
import java.util.Scanner;

//6. Calculate and print the sum of the first n natural numbers.
class WhileQues6 {


    static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);

        int n = sc.nextInt();
        int i=1;
        int sum = 0;
        while(i<=n)
        {

            sum=sum+i;

            i++;

        }
        System.out.println(sum);

    }

}
