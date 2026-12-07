package Two_Pointers;

        // Problem 03 — Remove Duplicates From Sorted Array
//Input:
//9
//1 1 2 2 3 3 3 4 5

//Expected output:
//Unique count: 5
//Unique elements: 1 2 3 4 5


import java.util.*;

public class Ques3 {

    public static int  solve(int[] arr) {

    int i =0;
    int j = 1;
    int n =arr.length;

    while (j<n)
    {

        if(arr[i]!=arr[j])
        {
           i++;
           arr[i]=arr[j];
        }

        else {

            j++;
        }
    }
    return i+1;
    }



    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int unique =solve(arr);
        System.out.println("Unique count: " + unique);
        System.out.print("Unique elements: ");
        for (int i = 0; i < unique; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}