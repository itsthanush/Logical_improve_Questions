import java.util.*;
public class Ascii_product {

    public static void main(String[] args){

        String s="JAMES";
        int sum=0;

        for(int i=1;i<s.length();i++){
            char ch=s.charAt(i);

            int num=(char)(ch);
            sum=sum + num*i;
        }

        System.out.println(sum);


    }

}
