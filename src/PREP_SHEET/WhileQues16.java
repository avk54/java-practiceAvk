package PREP_SHEET;
//16. Check whether the given number is a Perfect number.
public class WhileQues16 {
    static void main(String[] args) {
        int n=6;
        int i=1;

        int sum=0;
        while(i<n)
        {
            if(n% i ==0)
            {
                sum=sum+i;
            }
            i++;
        }
        if(sum==n)
        {
            System.out.println("Perfect number ");
        }
        else{
            System.out.println("NON perfeect number ");
        }

    }
}
