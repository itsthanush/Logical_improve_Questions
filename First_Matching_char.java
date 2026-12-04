import java.util.*;
public class First_Matching_char {


    public static int firstMatchingIndex(String s){

        //change the string to char array
        char[] str=s.toCharArray();

        //use two pointers
        int i=0;
        int left=0;
        int right=str.length - 1;
        int n=str.length;

        while(left<=right){
            if(str[i] == str[n - i - 1]){
                return i;
            }
            left++;
            right--;
            i++;
        }
        return -1;
    }

    public static void main(String[] args){

        String s="abcacbd";
        //String s="abcdab";//for another test case:-1
        System.out.print(firstMatchingIndex(s));

    }
}
