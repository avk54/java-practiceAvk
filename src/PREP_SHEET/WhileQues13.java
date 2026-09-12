package PREP_SHEET;
//13. Check whether the given number is a palindrome.
public class WhileQues13 {

    static void main(String[] args) {
        int n =141;
        int original =n;
        int rev=0;
        while(n>0)
        {
            int digit = n%10;
            rev=rev*10+digit;
            n=n/10;


        }
        if(original==rev)
        {
            System.out.println("Palindrome");
        }
        else{
            System.out.println("not a palidnrome");
        }
    }
}
