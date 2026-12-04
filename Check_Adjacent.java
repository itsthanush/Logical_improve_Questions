import java.util.*;
public class Check_Adjacent {

    public static int[] checkAdjacent(int arr[]){


        int[] res=new int[arr.length];
        int n=arr.length;

        for(int i=0;i<arr.length;i++){
            int count=0;

            //Case1:compare the zero'th elment with first and last:
            if(i==0){
                if(arr[1]>arr[0]){
                    count++;
                }
                if(arr[n-1] > arr[0]){
                    count++;
                }
            }
            //Case2: compare the last element with zero'th and second last
            else if(i== n-1){
                if(arr[0]>arr[n-1]){
                    count++;
                }
                if(arr[n - 2]>arr[n-1]){
                    count++;
                }
            }

            //Case3: remaining middle elements
            else {

                if(arr[i-1]> arr[i]){
                    count++;
                }
                if(arr[i+1]>arr[i]){
                    count++;
                }
            }
            res[i]=count;

        }
        return  res;

    }

    public static void main(String[] args){

        int[] arr={10,15,12,9,14};

        int count=0;
        int n=arr.length;

        int[] res = checkAdjacent(arr);
        for(int x:res){
            System.out.print( x+ " ");
        }

    }
}
