package Two_Pointers;

//02
//Move All Negative Numbers to the Left
//Input:
//        8
//        12 -5 7 -3 0 -8 4 9
//
//        Output:
//        -8 -5 -3 12 0 7 4 9


import java.util.*;

public class Ques2 {

    public static void solve(int[] arr) {

int  i =0;
int j = arr.length -1;

while (i <j)
{
    int temp =0;
    if(arr[i]<=0)
    {
        i++;
    }
    else if(arr[j]>=0)
    {
        j--;
    }

    else {
        temp = arr[i];
        arr[i] = arr[j];
        arr[j] =temp;
        i++;
        j--;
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