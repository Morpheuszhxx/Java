import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        Calculator calc = new Calculator();
        while (true) {
            Scanner s = new Scanner(System.in);
            System.out.println("enter a number");
            int myint = s.nextInt();
            System.out.println("enter another number");
            int myint2 = s.nextInt();
            calc.add(myint, myint2);
        }
    }
}

    class Calculator {
        int x;

        public Calculator(){
            x = 5;
            System.out.println("Welcome to calculator");

        }

        public void add(int num1, int num2) {

            System.out.println("The sum of " + num1 + " " + "and " + num2 + " " + "is " + (num1+num2));
        

        }
    }
        


