import java.util.Scanner;
public class App {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String input;
        boolean playAgain = true;
        boolean gameOver;
        double x = (Math.random()*100);
        x = (int)x;
        while(playAgain){
            gameOver = false;
            while(gameOver == false){
                //double x = (Math.random()*100);
                //x = (int)x;
                System.out.println("Enter one number; wether it is greater or lesser is returned.");
                int y = s.nextInt();
                if (y > x){
                    System.out.println("lesser");
                }
                else if (y < x){
                    System.out.println("greater");
                }
                
                /*else if (y++ == x) {   
                    System.out.println("Game Over");
                    gameOver = true;
                }
                else if (y-- == x){
                    System.out.println("Game Over");
                    gameOver = true;
                }*/
                else if (y == x){
                    System.out.println("Game over");
                    gameOver = true;
                }

            }
            boolean isValid = false;
            while(!isValid) {
                System.out.println("Do you want to play another game? (y/n)");
                s.nextLine();
                input=s.nextLine();
                if (input.equals("y")) {
                    playAgain = true;
                    isValid = true;
                } else if (input.equals("n")) {
                    playAgain = false;
                    isValid = true;
                } else {
                    System.out.println("Invalid response.");
                }
            }
        }
    }
}
