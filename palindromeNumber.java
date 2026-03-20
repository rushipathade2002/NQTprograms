public class palindromeNumber {

    public static void main(String[] args) {
        int num=25;
        int rev =0;
        int temp =num;

        while(num>0){
            int digit = num%10;
            rev = rev * 10 + digit;
            num = num/10;

        }

        if(temp == rev){
            System.out.println("Is a palindrome number");
        }else{
            System.out.println("Is not a palindrome number");
        }
    }
}