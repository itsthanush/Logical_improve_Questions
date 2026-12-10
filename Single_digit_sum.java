import java.util.*;
public class Single_digit_sum {
    public static void main(String[] args){

        int n=3;
       int temp=n;

//       if(n<10){
//           System.out.print(n);
//       }

        while(temp>=10){

            int sum=0;

            while(temp>0){
                int digit=temp % 10;
                sum+=digit;
                temp/=10;
            }
            temp=sum;
        }

        System.out.print(temp);

    }
}
