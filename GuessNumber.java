import java.io.PrintStream;
import java.util.Scanner;

public class GuessNumber {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        PrintStream out = System.out;

        int points = 100;
        int number = (int) (Math.random()*100) + 1;
        out.println("I have picked a number between 1 and 100.");

        while(points>0){
            out.print("Guess: ");
            int guess = in.nextInt();
            if(guess==number){
                out.println("Correct!");
                break;
            }else if(guess<number){
                out.println("Higher!");
            }else{
                out.println("Lower!");
            }
            points-=10;
        }
        if(points<=0){
            out.println("Loose!");
        }else{
            out.printf("Final Score: %d%n",points);
        }
    }
}
