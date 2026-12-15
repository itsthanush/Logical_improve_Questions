import java.util.*;
public class Library_books {


    //to find the prime number for the index
    static boolean isPrime(int n){
        if(n<2){
            return false;
        }

        for(int i=2;i*i<=n;i++){
            if(n % i ==0){
                return false;
            }
        }
        return true;
    }


    public static void main(String[] args){
        int[] arr={3,7,5,6};
        int k=5;
        int total_books=0;

        for(int i=0;i<arr.length;i++){
            if(isPrime(i + 1)){
                total_books+=Math.min(arr[i],k);
            }
        }
        System.out.print(total_books);
    }
}
