import java.io.PrintStream;
import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        PrintStream out = System.out;

        int number = in.nextInt();
        if(number==0){
            out.println("Please enter a positive integer!");
            return;
        }
        int length =(int) Math.floor(Math.log10(number))+1;
        boolean palindrome = true;

        for (int i = 0; i < length/2; i++) {
            int n1 = number%10;
            int n2 = number/(int)(Math.pow(10, length - i*2 -1)) %10;
            if(n1!=n2){
                palindrome = false;
                break;
            }
            number/=10;
        }
        if(palindrome){
            out.println("Palindrome");
        }else{
            out.println("Not a Palindrome");
        }
    }
}
