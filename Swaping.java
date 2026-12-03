import java.util.*;
public class Swaping {

    public static void main(String[] args) {

        String s = "MERCER";
        int[] arr = {1, 1, 2};

        char[] str = s.toCharArray();

        int n = str.length;

        for (int j = 0; j < arr.length; j++) {

            if (arr[j] == 1) {

                // Operation 1: Swap first and last characters
                char temp = str[0];
                str[0] = str[n - 1];
                str[n - 1] = temp;

            } else if (arr[j] == 2) {

                // Operation 2: Swap first half and second half
                for (int i = 0; i < n / 2; i++) {

                    char temp = str[i];
                    str[i] = str[i + n / 2];
                    str[i + n / 2] = temp;
                }
            }
        }

        s = new String(str);

        System.out.println(s);
    }
}
