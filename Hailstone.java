import java.io.PrintStream;
import java.util.Scanner;

public class Hailstone {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        PrintStream out = System.out;
        int number = in.nextInt();
        int steps = 0;

        out.print(number);
        while(number>1){
            steps++;
            if(number%2==0){
                number/=2;
            }else {
                number=3*number+1;
            }
            out.printf(" → %d", number);
        }
        out.printf("%nTotal Steps: %d%n",steps);
    }
}
