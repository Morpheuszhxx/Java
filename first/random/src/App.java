import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
//        System.out.println("This is a calculator!!1!1");

        Calculator calc = new Calculator();
        while (true) {
//            System.out.println("Choose operation: 1 for addition, 2 for subtraction, 3 for multiplication, 4 for division");
            Scanner s = new Scanner(System.in);
//            int operation = s.nextInt();

            System.out.println("enter a number");
            int intone = s.nextInt();
            System.out.println("enter another number");
            int inttwo = s.nextInt();
            

            
            
            calc.add(intone, inttwo);
            calc.multiply(intone, inttwo);
        }
    }
}

    class Calculator {
        int x;

        public Calculator(){
            x = 5;
            System.out.println("welcome to calculator");

        }

        public void add(int num1, int num2) {

            System.out.println("The sum of " + num1 + " " + "and " + num2 + " " + "is " + (num1+num2));
        
//        public void multiply(int num1, num2) {
//
//            System.out.println("The product of " + num1 + " "+ "and" + num2 + " " + "is " + (num1*num2));
        }
        
        public void multiply(int num1, int num2) {

            System.out.println("The product of " + num1 + " " + "and " + num2 + " " + "is " + (num1*num2));
        }
        public void subtract(int num1, int num2) {

            System.out.println("The difference of " + num1 + " " + "and " + num2 + " " + "is " + (num1-num2));
        }    
        public void divide(int num1, int num2) {
            
            System.out.println("The quotient of " + num1 + " " + "and " + num2 + " " + "is" + (num1/num2));
         
        }    
            //System.out.printl
        }
        


