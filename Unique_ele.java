//A HashSet stores unique elements only.
// It has no duplicates, no index, and no guaranteed order.
//Its strength is speed: add, remove, and contains all take O(1) on average.


//Unique Elements by Anagram Group
import java.util.*;

public class Unique_ele {
    public static void main(String[] args){

        String[] arr={"abc", "bca", "cdb", "bcd"};

        //Use hashset for the find the unique values
        //use linkedhashset for to maintain the order of the values
        Set<String>set=new HashSet<>();

        for(int i=0;i<arr.length;i++){
            char temparray[]=arr[i].toCharArray();
            Arrays.sort(temparray);
            set.add(new String(temparray));
        }

        System.out.println(set);
        System.out.print(set.size());

    }

}
