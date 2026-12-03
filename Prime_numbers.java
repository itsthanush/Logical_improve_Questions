import java.util.*;
public class Prime_numbers {

    static boolean isPrime(int n) {

        if (n < 2) {
            return false;               // 0 and 1 are not prime
        }

        for (int i = 2; i * i <= n; i++) {

            if (n % i == 0) {
               return false;
            }
        }
    return true;
    }


    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);
        int input1=sc.nextInt();
        int input2=sc.nextInt();

        if (input1 <= 0 || input2 <= 0) {
            System.out.print("Values range should be positive");
            sc.close();
            return;                      // stop only on invalid input
        }

        if (input1 >= input2) {
            System.out.print("The values should be in proper range");
            sc.close();
            return;
        }


        for(int n=input1;n<=input2;n++) {
            if (isPrime(n)) {
                System.out.print(n + " ");
            }
        }
        sc.close();

    }
}
