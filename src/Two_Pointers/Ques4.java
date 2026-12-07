package Two_Pointers;
// 04
//Move Zeroes to the End
//
//Move all zeroes to the end without changing the relative order of non-zero elements.
//Input:
//        7
//        0 1 0 3 12 0 5
//
//        Output:
//        1 3 12 5 0 0 0

import java.util.*;

public class Ques4 {

    public static void solve(int[] arr) {

        int i =0;
        int j =0;


         while (j<arr.length)
         {
             if(arr[j]!=0)
             {
                int temp = arr[i];
                arr[i]=arr[j];
                arr[j] =temp;


                 i++;
                 j++;
             }
             else {
                 j++;
             }
         }
        System.out.println(Arrays.toString(arr));

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        solve(arr);

        sc.close();
    }
}

