import java.io.PrintStream;

public class PrimeNumbers {
    public static void main(String[] args){
        PrintStream out = System.out;

        for (int i = 2; i <= 100; i++) {
            boolean isPrime = true;
            for (int l = 2; l<=Math.sqrt(i); l++){
                if(i%l==0){
                    isPrime = false;
                    break;
                }
            }
            if(isPrime)out.printf("%d ", i);
        }
    }
}
