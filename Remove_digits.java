import java.util.*;
public class Remove_digits {
    public static void main(String[] args){

        String s="99990";
        int sum=0;

        for(int i=0;i<s.length();i++){

            if(s.charAt(i)!=0){
            int digit=s.charAt(i) - '0';
            sum+=(digit + 1);
            }
            else{
                sum+=s.charAt(i);
            }
        }

        System.out.print(sum);

    }
}
