public class reverseNumber {
    public static void main(String args[]){
        int num=123456789;
        int temp= num;
        int sum=0;

        while(num>0){
            int digit = num%10;
            sum = sum * 10+digit;
            num = num/10;
        }
        System.out.println(temp+ " reverse number is "+ sum);

    }
}
