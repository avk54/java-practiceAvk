package PREP_SHEET;
//4. Print all odd numbers between 1 and 100.


public class WhileQues4 {

    static void main(String[] args) {
      int i =1;

      while(i<=100)
      {
          if(i%2==1)
          {
              System.out.print(i+" ");
          }
          i++;
      }
    }
}
