package PREP_SHEET;
// 15. Check whether the given number is an Armstrong number
public class WhileQues15 {
    static void main(String[] args) {
        int n = 153;
        int arms = n;
        int armssum=0;

        while(n>0)
        {
            int digit = n%10;
            int number = digit*digit*digit;
            armssum = armssum+number;
            n=n/10;
        }
        if(arms == armssum)
        {
            System.out.println("Armstrong");
        }
        else {
            System.out.println("Not a armsstiong");
        }
    }
}
