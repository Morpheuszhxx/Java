import java.util.*;

public class Game {
    //declare board
    int[][] board = {{0,1,0,1,0,1,0,1},{1,0,1,0,1,0,1,0},{0,1,0,1,0,1,0,1},
            {0,0,0,0,0,0,0,0},{0,0,0,0,0,0,0,0},
            {2,0,2,0,2,0,2,0},{0,2,0,2,0,2,0,2},{2,0,2,0,2,0,2,0}};
    //gamestate 0 running
    //gamestate 1 stopped
    //gamestate -1 stopped (bug)
    int gameState = 0;
    Scanner User = new Scanner(System.in);
    boolean isBlackTurn = true;

    public void game() {

        while (gameState == 0) {
            printBoard();
            if (isBlackTurn) {
                int userInput1 = 0; //gather userinputs
                int userInput2 = 0;
                int userInput3 = 0;
                int userInput4 = 0;

                try {
                    System.out.println("Select: row");
                    userInput1 = User.nextInt() - 1;
                    System.out.println("Select: column");
                    userInput2 = User.nextInt() - 1;
                    System.out.println("Move: row");
                    userInput3 = User.nextInt() - 1;
                    System.out.println("Move: column");
                    userInput4 = User.nextInt() - 1;
                }
                catch(InputMismatchException e){
                    System.out.println("your inputs were not an int.");
                    break;
                }
                //check inputs for legality then run input
                if(!checkInputs(userInput1,userInput2,userInput3,userInput4)){
                    System.out.println("try again");
                    continue;
                }

                if(board[userInput1][userInput2] != 2){
                    System.out.println("piece attempted to be moved is from other team");
                    continue;
                }

                if(checkMoveAndCapture(userInput1, userInput2, userInput3, userInput4) == false){
                    System.out.println("doesnt work, try again");
                    continue;
                }


                movement(userInput3,userInput4,userInput1,userInput2, 2);
                capture(userInput3,userInput4,userInput1,userInput2, 2);

                isBlackTurn = false;

                if(gameEnd(board)) {
                    return;
                }
            } else {

                int userInput1 = 0;
                int userInput2 = 0;
                int userInput3 = 0;
                int userInput4 = 0;

                try {
                    System.out.println("Select: row");
                    userInput1 = User.nextInt() - 1;
                    System.out.println("Select: column");
                    userInput2 = User.nextInt() - 1;
                    System.out.println("Move: row");
                    userInput3 = User.nextInt() - 1;
                    System.out.println("Move: column");
                    userInput4 = User.nextInt() - 1;
                }
                catch(InputMismatchException e){
                    System.out.println("input was not int");
                    break;
                }
                //check inputs and then move/capture
                if(checkInputs(userInput1,userInput2,userInput3,userInput4) == false){
                    System.out.println("input is wrong");
                    continue;
                }
                if(board[userInput1][userInput2] != 1) {
                    System.out.println("piece attempted to move is other team");
                    continue;
                }
                if(checkMoveAndCapture(userInput1, userInput2, userInput3, userInput4) == false){
                    System.out.println("doesn't work, try again");
                    continue;
                }

                movement(userInput3,userInput4,userInput1,userInput2,1);
                capture(userInput3,userInput4,userInput1,userInput2, 1);

                isBlackTurn = true;

                if(gameEnd(board)) {
                    return;
                }
            }
        }
    }

    private void printBoard(){
        int temp = 1;
        String temp1;
        System.out.println("0 blank 1 white 2 black");
        if(isBlackTurn){
            temp1 = "black";
        } else {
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
    }

    private void movement(int row, int column, int piecerow, int piececolumn, int pieceteam) {
        //check for outofboundexception
        if(row <0 || row > 7 || column < 0 || column >7 ){
            return;
        }
        if(board[row][column] != 0){
            return;
        }
        board[row][column] = pieceteam;
        board[piecerow][piececolumn] = 0;
    }

    private void capture(int row, int column, int piecerow, int piececolumn, int pieceteam){
        int rowmiddle = (row + piecerow) / 2;
        int columnmiddle = (column + piececolumn) / 2;
        // locate piece to capture, check availability and check team
        if(Math.abs(row - piecerow) == 2 && Math.abs(column - piececolumn) == 2) {
            if(pieceteam == 2 && board[rowmiddle][columnmiddle] == 1){
                board[rowmiddle][columnmiddle] = 0;
            }
            if(pieceteam == 1 && board[rowmiddle][columnmiddle] == 2){
                board[rowmiddle][columnmiddle] = 0;
            }
        }
    }

    private boolean checkInputs(int input1, int input2, int input3, int input4){ //bounds error checking
        if(input1 <0 || input1 >7){
            return false;
        }
        if(input2 <0 || input2 >7){
            return false;
        }
        if(input3 <0 || input3 >7){
            return false;
        }
        if(input4 <0 || input4 >7) {
            return false;
        }
        return true;
    }

    private boolean gameEnd(int[][] board){ //check for game end through lack of pieces
        int whitecount = 0;
        int blackcount = 0;
        String winner = "";
        for(int[] row : board){
            for(int a : row){
                if(a == 1){
                    whitecount++;
                }
                if(a == 2){
                    blackcount++;
                }
            }
        }
        if(blackcount == 0){
            winner = "white";
        }
        if(whitecount == 0){
            winner = "black";
        }
        if(blackcount == 0 || whitecount == 0){
            System.out.println("Game over, " + winner + " wins.");
            gameState = 1;
            return true;
        }
        return false;
    }

    private boolean checkMoveAndCapture(int pieceRow, int pieceCol, int moveRow, int moveCol) {
        if(moveRow < 0 || moveRow > 7 || moveCol < 0 || moveCol > 7){
            return false;
        }
        if(board[moveRow][moveCol] != 0){
            return false;
        }
        int rowDiff = moveRow - pieceRow;
        int colDiff = moveCol - pieceCol;
        if(Math.abs(rowDiff) != Math.abs(colDiff)){
            return false;
        }
        //check capture
        if(Math.abs(rowDiff) == 2) {
            int rowMiddle = (pieceRow + moveRow) / 2;
            int colMiddle = (pieceCol + moveCol) / 2;
            if(isBlackTurn) {
                if(board[rowMiddle][colMiddle] != 1){
                    return false;
                }
            } else {
                if(board[rowMiddle][colMiddle] != 2) {
                    return false;
                }
            }
            return true;
        }
        else if(Math.abs(rowDiff) == 1) {
            if(isBlackTurn && rowDiff != -1) {
                return false;
            }
            if(isBlackTurn == false && rowDiff != 1) {
                return false;
            }
            return true;
        }
        return false;
    }
}