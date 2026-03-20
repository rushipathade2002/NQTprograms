public class FindLargestAndSmallestElement {
    

    public static int LargestElement(int arr[]){
        int largeNum = 0;
        for(int i =0; i<arr.length;i++){
            if(arr[i]>largeNum){
                largeNum = arr[i];
            }

        }
        return largeNum;
    }
    
    public static int SmallestElement(int arr[]){
        int SmallNum=1;
        for(int i=0; i<arr.length; i++){
            if(arr[i]<SmallNum){
                SmallNum= arr[i];

            }
            
        }
        return SmallNum;
    }
    public static void main(String args[]){
        int arr[]={1,3,5,2,16,0,7,8,12,13,20};
        
        int largeNum = LargestElement(arr);
        System.out.println("The Largest Element of Array is "+largeNum);
        
        int SmallNum = SmallestElement(arr);
        System.out.println("The Smallest Element of array is "+ SmallNum);

        
    }
}
