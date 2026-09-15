import java.util.Scanner;

public class ComputeSumOfDigits {
    public static void main(String[] args) throws Exception {
        Scanner s = new Scanner(System.in);
        System.out.print("Type an integer: ");
        int inint = s.nextInt();
        int counter = 0;
        int intsum = 0;
        while (inint > 0){
            int intlast = inint%10;
//            int intsum = 0;
            intsum = intsum + intlast;
            int inintcopy = inint;
            inint /= 10;

        }
        System.out.println("Digit sum is " + intsum);
    }
}
