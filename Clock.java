import java.io.PrintStream;
import java.util.Scanner;

public class Clock {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        PrintStream out = System.out;

        out.print("Input seconds: ");
        int seconds = in.nextInt();
        int hours = seconds/3600;
        int minutes = seconds/60 % 60;
        seconds = seconds % 60;

        for (int h = 0; h <= hours; h++) {
            int minute60 = h==hours?minutes:59;
            for (int m = 0; m <= minute60; m++) {
                int second60 = m==minutes?seconds:59;
                for (int s = 0; s <= second60; s++) {
                    out.printf("%02d:%02d:%02d%n",h,m,s);
                }
            }
        }
    }
}
