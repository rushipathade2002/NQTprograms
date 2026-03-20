public class armstrongNumber {
    
    public static void main(String args[]){
        
        int num=155;
        int num1=num;
        int sum =0;

        while(num>0){
            int digit= num%10;
            sum= sum+digit*digit*digit;
            num = num/10;
        }
        if(num1==sum){
            System.out.println("ArmStrong Number");
        }else{
            System.out.println("Not a Armstrong");
        }

    }
}
