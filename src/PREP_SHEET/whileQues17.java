package PREP_SHEET;
//17. Print all prime numbers between 1 and 100.


public class whileQues17 {
    static void main(String[] args) {
       int i =1;
       
       while(i<=100)
       {
         int j =2;
         boolean isPrime= true;

         while(j<i)
         {
             if(i%j==0)
             {
                 isPrime= false;
                 break;
             }
             j++;
         }
         if(isPrime)
         {
             System.out.println(i);
         }
i++;
       }
        
       
       

    }
}
