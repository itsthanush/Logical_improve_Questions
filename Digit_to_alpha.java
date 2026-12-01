import java.util.*;
public class Digit_to_alpha {
public static void main(String[] args) {
    

    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int[] arr=new int[n];

    for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
    }


    for(int i=0;i<arr.length;i++){
        char letter=(char)(arr[i]);
        System.out.println(arr[i] + "-" + letter);
    }
    

}
}