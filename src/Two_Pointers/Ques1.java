// Input:8
//3 8 5 12 7 2 9 4

//Output:
//4 8 2 12 7 5 9 3

package Two_Pointers;
import java.util.*;

public class Ques1 {

    // 1. Main problem-solving logic
    public static void solve(int[] arr) {

        int left = 0;
        int n = arr.length;
        int right = n-1;
        int temp=0;
        while ( left < right)
        {
            if(arr[left]%2==0)
            {
               left++;
            }
            else if (arr[right]%2!=0){

                        right--;
            }
            else{
                temp = arr[left];
                arr[left] = arr[right];
                arr[right]=temp;
                left++;
                right--;
            }


        }
        System.out.println(Arrays.toString(arr));



    }

    // 2. Program execution starts here
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 3. Take array size
        int n = sc.nextInt();

        // 4. Take array input
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // 5. Call your solution
        solve(arr);

        sc.close();
    }
}

