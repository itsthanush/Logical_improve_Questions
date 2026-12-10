//
//Enter the sentence:
//java is an object oriented programming language
//
//Unique characters:


import java.util.*;
public class unique_characters {
    public static void main(String[] args){

        String s="java is an object oriented programming language";

        HashMap<Character,Integer>map=new LinkedHashMap<>();
        for(char ch:s.toCharArray()){
            if(Character.isDigit(ch)){
                System.out.print("false");
            }
            else if(!Character.isWhitespace(ch)){
                    map.put(ch,map.getOrDefault(ch,0) + 1);
                }
            }

        //return the char which are unique means thir key == 1
        //and the LinkedHashMap() is used to maintain the order of the unique values to get print in
        //order

        for(char ch:map.keySet()){
            if(map.get(ch)==1){
                System.out.print(ch + " ");
            }
        }

        }

    }

