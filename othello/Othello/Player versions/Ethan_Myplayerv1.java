import java.util.ArrayList;


public class MyPlayer implements OthelloPlayer {
    // Which side this object is playing as
    private OthelloSide side;
    // Which side this object's opponent is playing as
    private OthelloSide opponentSide;
    // Used to keep track of your and your opponent's moves
    private OthelloBoard board = new OthelloBoard();
    // Do not modify. If you use additional variables, set their initial values above.
    public MyPlayer() {
    }

    // Do not modify. Sets this.side and this.opponentSide to appropriate values.
    public void init(OthelloSide var1) {
        this.side = var1;
        if (var1 == OthelloSide.BLACK) {
            this.opponentSide = OthelloSide.WHITE;
        } else {
            this.opponentSide = OthelloSide.BLACK;
        }

    }

    /* Compute and execute your next move.
     *
     * A Move object contains two integer instance variables, x and y, which can be
     * accessed using getX() and getY()
     *
     * @param Move opponentsMove: the opponent's last move; you must update the
     * board correctly using that move before you begin to calculate your own move.
     * Note that your opponent could have passed on their previous turn, in which
     * case this Move will be null.
     *
     * @param long msLeft: The number of milliseconds of computation time remaining
     * for your side. Do not worry about this value unless you intend to enter the
     * time-restricted competition.
     *
     * @return: The move that you wish to play.
     *
     * NOTE: Returning an invalid move results in an automatic loss, so make sure
     * that you keep track of your board carefully!
     */

    public Move findBestMove (int depth){

        ArrayList<Move> possibleMoves = getMoveList(board, side);

        Move bestMove = null;
        int bestScore = Integer.MIN_VALUE;

        for (Move m : possibleMoves) {

            OthelloBoard temp = board.copy();
            temp.move(m, side);

            int score = minmax(temp, 2, opponentSide);

            if (score > bestScore) {
                bestScore = score;
                bestMove = m;
            }
        }

        return bestMove;
    }


            /*int index = (int)(Math.random() * possibleMoves.size());
            board.move(possibleMoves.get(index), side);
            return possibleMoves.get(index);
             */


    public boolean gameOver(OthelloBoard board) {

        ArrayList<Move> blackMoves = getMoveList(board, OthelloSide.BLACK);
        ArrayList<Move> whiteMoves = getMoveList(board, OthelloSide.WHITE);

        return blackMoves.isEmpty() && whiteMoves.isEmpty();
    }

    public int minmax(OthelloBoard b,int depth, OthelloSide currentSide){

        if(depth == 0 || gameOver(b)){
            return evaluateScore(b);
        }
        //if we are going
        if(currentSide == side){
            int bestScore = Integer.MIN_VALUE;
            ArrayList<Move> Moves = getMoveList(b, currentSide);
            for(Move m : Moves){
                OthelloBoard temp = b.copy();
                temp.move(m, currentSide);
                int score = minmax(temp, depth, currentSide);
                if(score > bestScore){
                    bestScore = score;

                }
            }
            return bestScore;
        }
        //if the opponent is going
        else{
            int bestScore = Integer.MAX_VALUE;
            ArrayList<Move> oppMoves = getMoveList(b , currentSide);

            for(Move m : oppMoves){
                OthelloBoard temp = b.copy();
                temp.move(m, currentSide);
                int score = minmax(temp, depth, currentSide);
                if(score < bestScore){
                    bestScore = score;
                }
            }
            return bestScore;
        }

    }

    public int evaluateScore(OthelloBoard b) {
        int myPieces;
        int opPieces;
        int score = 0;
        if (opponentSide == OthelloSide.WHITE) {
            myPieces = b.countBlack();
            opPieces = b.countWhite();
        }
        else {
            myPieces = b.countWhite();
            opPieces = b.countBlack();
        }
        score = myPieces-opPieces;
        if (b.get(side, 0, 0)) score += 25;
        if (b.get(side, 0, 7)) score += 25;
        if (b.get(side, 7, 0)) score += 25;
        if (b.get(side, 7, 7)) score += 25;

        if (b.get(opponentSide, 0, 0)) score -= 25;
        if (b.get(opponentSide, 0, 7)) score -= 25;
        if (b.get(opponentSide, 7, 0)) score -= 25;
        if (b.get(opponentSide, 7, 7)) score -= 25;
        return score;
    }

    public Move doMove(Move opponentsMove, long msLeft) {

        if (opponentsMove != null) {
            board.move(opponentsMove, opponentSide);
        }
        Move bestMove = findBestMove(2);
        if (bestMove != null) {
            board.move(bestMove, side);
        }
        return bestMove;
    }


    /* Returns an ArrayList containing all possible moves for the player represented
     * by OthelloSide s (either black or white) on the board b.
     */
    private ArrayList<Move> getMoveList(OthelloBoard b, OthelloSide s) {
        //TODO: Create an ArrayList of Moves to populate
        ArrayList<Move> MoveList = new ArrayList<Move>();
        //TODO: Check every possible space on the board
        // I wonder how to traverse a 2-D grid...

        for(int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Move tempMove = new Move(row, col);
                if (b.checkMove(tempMove, s)) {
                    MoveList.add(tempMove);
                }
            }
        }
        //TODO: Inside the loop, at every square, make a new Move at
        // the current square and check if it is valid

        //TODO: Check if the move is valid
        // OthelloBoard has a checkMove method that checks if a given move
        // for a given player/side is valid. If it is valid, add it to
        // the list of possible moves

        //TODO: Return the ArrayList of Moves
        return MoveList;
    }
}