import java.util.*;

public class Game {
    int[][] board = {{0, 1, 0, 1, 0, 1, 0, 1}, {1, 0, 1, 0, 1, 0, 1, 0}, {0, 1, 0, 1, 0, 1, 0, 1},     //white side
            {0, 0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0},                    //middle
            {2, 0, 2, 0, 2, 0, 2, 0}, {0, 2, 0, 2, 0, 2, 0, 2}, {2, 0, 2, 0, 2, 0, 2, 0}};//black side
    int gameState = 0;
    Scanner User = new Scanner(System.in);

    boolean isBlackTurn = true;

    public void game() {
        while (gameState == 0) {
            //printing the board
            int temp = 1;
            String temp1 = "";
            boolean temp2 = false;
            System.out.println("0 blank 1 white 2 black");
            if(isBlackTurn){
                temp1 = "black";
            }
            else{
                temp1 = "white";
            }

            System.out.println("turn: " + temp1);
            System.out.println("1  2  3  4  5  6  7  8");
            System.out.println("-------------------------");

            for (int[] a : board) {
                for (int b : a) {
                    System.out.print(b + "  ");
                }
                System.out.print("| " + temp);
                System.out.println();
                temp++;
            }
            temp = 1;

            if (isBlackTurn) {
                int userInput1 = 0;
                int userInput2 = 0;
                int userInput3 = 0;
                int userInput4 = 0;
                System.out.println("Select: row");
                if (User.hasNextInt()) {
                    userInput1 = User.nextInt()-1;
                } else {
                    System.out.println("Returned is not of expected type, Auto-adjusted to 1");
                }
                System.out.println("Select: column");
                if (User.hasNextInt()) {
                    userInput2 = User.nextInt()-1;
                } else {
                    System.out.println("Returned is not of expected, Auto-adjusted to 1");
                }

                System.out.println("Move: row");
                userInput3 = User.nextInt()-1;
                System.out.println("Move: column");
                userInput4 = User.nextInt()-1;
                temp2 = checkInputs(userInput1, userInput2, userInput3, userInput4);
                if (temp2) {
                    movement(userInput3, userInput4, userInput1, userInput2);
                    capture(userInput3, userInput4, userInput1, userInput2);
                }
                else if (temp2 == false){
                    System.out.println("Your inputs do not work, all ");
                    continue;
                }
                System.out.println("\n \n \n \n");

                isBlackTurn = false;
            }

            System.out.println("0 blank 1 white 2 black");
            if(isBlackTurn){
                temp1 = "black";
            }
            else{
                temp1 = "white";
            }

            System.out.println("turn: " + temp1);
            System.out.println("1  2  3  4  5  6  7  8");
            System.out.println("-------------------------");

            for (int[] a : board) {
                for (int b : a) {
                    System.out.print(b + "  ");
                }
                System.out.print("| " + temp);
                System.out.println();
                temp++;
            }
            
            if(!isBlackTurn){
                int userInput1 = 0;
                int userInput2 = 0;
                int userInput3 = 0;
                int userInput4 = 0;
                System.out.println("Select: row");
                if (User.hasNextInt()) {
                    userInput1 = User.nextInt() + 1;
                } else {
                    System.out.println("Returned is not of expected type, Auto-adjusted to 1");
                }
                System.out.println("Select: column");
                if (User.hasNextInt()) {
                    userInput2 = User.nextInt() + 1;
                } else {
                    System.out.println("Returned is not of expected, Auto-adjusted to ");
                }

                System.out.println("Move: row");
                userInput3 = User.nextInt() + 1;
                System.out.println("Move: column");
                userInput4 = User.nextInt() + 1;
                movement(userInput3, userInput4, userInput1, userInput2);
                capture(userInput3, userInput4, userInput1, userInput2);
                System.out.println("\n \n \n \n");
                
                isBlackTurn = true;

            }

        }
    }

    private void movement(int row, int column, int piecerow, int piececolumn) {
        if (board[row][column] == 0) {
            if (isBlackTurn == true) {
                if (column <= 8 && column >= 0 && row <= 8 && row >= 0) {
                board[row][column] = 2;
                board[piecerow][piececolumn] = 0;
                }
            } else {
                if (column <= 8 && column >= 0 && row <= 8 && row >= 0) {
                    board[row][column] = 1;
                    board[piecerow][piececolumn] = 0;
                }
            }
        }
    }

    private void capture(int row, int column, int piecerow, int piececolumn) {
        if (isBlackTurn == true) {
            if (board[((row + piecerow) / 2)][((column + piececolumn) / 2)] == 1) {
                board[piecerow][piececolumn] = 0;
                board[((row + piecerow) / 2)][((column + piececolumn) / 2)] = 0;
            }
        } else {
            if (board[((row + piecerow) / 2)][((column + piececolumn) / 2)] == 2) {
                board[piecerow][piececolumn] = 0;
                board[((row + piecerow) / 2)][((column + piececolumn) / 2)] = 0;
            }
        }
    }

    private boolean checkInputs(int input1, int input2, int input3, int input4){
        if((input1 > 8 || input1 < 1) && (input2 > 8 || input2 < 1) && (input3 > 8 || input3 < 1) && (input4 > 8 || input1 < 1)){
            return false;
        }
        else {
            return true;
        }
    }

    private boolean gameEnd(int[][] board){
        int piececount = 0;
        for(int[] a : board){
            for(int i = 0; i > a.length - 1; i++){
                if (a[i] != 0){
                    piececount++;
                }
            }
        }
        if(piececount == 0) {
            return true;
        }
        else {
            piececount = 0;
            return false;
        }
    }
}
