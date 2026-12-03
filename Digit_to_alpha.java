import java.util.*;
public class Digit_to_alpha {
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);

        // n=5
        // 66 
        // 67
        // 68
        // 69
        // 70

    int n=sc.nextInt();
    int[] arr=new int[n];

    for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
    }


    for(int i=0;i<arr.length;i++){
        char letter=(char)(arr[i]);
        System.out.println(arr[i] + "-" + letter);
    }

        //output:
        // 66-B
        // 67-C
        // 68-D
        // 69-E
        // 70-F


}
}