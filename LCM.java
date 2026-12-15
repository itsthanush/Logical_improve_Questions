import java.util.*;
public class LCM {

    static int gcd(int a,int b){
        while (b!=0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return  a;
    }

    static int lcm(int a,int b){
        return (a/gcd(a,b)) * b;
    }

    public static void main(String[] args){
        int a=6;
        int b=4;

        System.out.print(lcm(a,b));
    }

}
