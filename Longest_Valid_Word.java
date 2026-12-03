import java.util.*;
public class Longest_Valid_Word {
    public static void main(String[] args){


        String s="elephant dog umbrella ink at";
        String[] words=s.split(" ");

        String longest = "00";
        int maxLength = 0;

        for(String word:words){
            char ch = Character.toLowerCase(word.charAt(0));
            boolean isVowel = ch == 'a' || ch == 'e' ||
                    ch == 'i' || ch == 'o' ||
                    ch == 'u';

            boolean isEven = word.length() % 2 == 0;

            if (isVowel && isEven) {

                if (word.length() > maxLength) {

                    maxLength = word.length();
                    longest = word;

                }
            }


        }
        System.out.println(longest);

    }
}


