import java.util.*;
class PushZerosEnd{
    public static void movesZeroToEnd(int[] arr){
        int index =0;
        for(int i=0; i<arr.length; i++){
            if(arr[i] != 0){
                arr[index] = arr[i];
                index++;
            }
        }
        
        while(index<arr.length){
            arr[index]= 0;
            index++;
        }
    }
    public static void main(String args[]){
        int arr[] = {1,3,4,0,6,3,0,0,3};
        movesZeroToEnd(arr);
        System.out.println(Arrays.toString(arr));

    }
}