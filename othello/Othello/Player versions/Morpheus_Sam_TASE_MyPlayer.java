import java.util.ArrayList;
/*import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
*/
import java.util.concurrent.*;

/*           -----------------------------------------
             |                                       |
             |                                       |
             {   @authors Sam Cha && Morpheus Zhang  }
             |               6/3/2026                |
             |       TestAgainstSimple Version       |
             |                                       |
             |                                       |
             -----------------------------------------
 */
public class MyPlayer implements OthelloPlayer {
    // Which side this object is playing as
    private OthelloSide side;
    // Which side this object's opponent is playing as
    private OthelloSide opponentSide;
    // Used to keep track of your and your opponent's moves
    private OthelloBoard board = new OthelloBoard();

    //used for minimax
    // *deprecated* private boolean maximizingPlayer = true;

    //thread allocation for multithreaded processing
    private final ExecutorService threadPool = Executors.newFixedThreadPool(6);

    // Do not modify. If you use additional variables, set their initial values above.
    public MyPlayer() {
    }

    // Do not modify. Sets this.side and this.opponentSide to appropriate values.
    public void init(OthelloSide var1) {
        this.side = var1;
        if (var1== OthelloSide.BLACK) {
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

    public Move doMove(Move opponentsMove, long msLeft) {


        // arraylist for later use, improved
        ArrayList<Move> improvedList = new ArrayList<>();
        //best move for heuristic use
        Move bestMove = null;
        //TODO: Update board with opponent's last move                                  OK
        // Examine the documentation for OthelloBoard and determine how to use the
        // move() method to update the board with your opponent's move.
        // OK

        if (opponentsMove!= null) {
            board.move(opponentsMove, opponentSide);
        }

        //TODO: Get a list of all possible moves for your side                         OK
        // If only there were a helper method somewhere that did this...                        OK
        ArrayList<Move> movesavail = getMoveList(board,side);
        if (movesavail== null) {
            return null;
        }

        //TODO: Choose a move
        // If there are legal moves for you to make, choose one at random
        // Remember, you must update your board with this move, then return it.
        // Otherwise, you cannot move and must return null.

        // check if better moves exist with helper heuristic function
        int maxScore = Integer.MIN_VALUE;
        int depth = 6;
        ArrayList<Callable<moveEval>> callabletasks = new ArrayList<Callable<moveEval>>();
        for (Move tempMove : movesavail) {
            // multhithreaded operation
            final Move moveReference = tempMove;
            callabletasks.add(new Callable<moveEval>() {
                public moveEval call() {
                    final OthelloBoard simulatedBoard = board.copy();
                    simulatedBoard.move(moveReference, side);
                    // cores processing assignment
                    int score = alphaBeta(simulatedBoard, depth - 1, Integer.MIN_VALUE, Integer.MAX_VALUE, false);
                    return new moveEval(moveReference, score);
                }
            });


            //copy a temp board to simulate the game state
            OthelloBoard simulatedBoard = board.copy();
            simulatedBoard.move(tempMove, side);
            // alpha beta implementaion
            int score = alphaBeta(simulatedBoard, depth - 1, Integer.MIN_VALUE, Integer.MAX_VALUE, false);
            if (score > maxScore) {
                maxScore = score;
                bestMove = tempMove;
            }
            //tiebreaker so one move isn't always played
            else if (score == maxScore) {
                if (Math.random() > 0.5) {
                    bestMove = tempMove;
                }
            }
        }

        if (bestMove != null) {
            board.move(bestMove, side);
            return bestMove;
        }

        //fallback if no bestmove
        if (movesavail.size() >= 1) {
            int selected = (int) (Math.random() * movesavail.size());
            board.move(movesavail.get(selected), side);
            return movesavail.get(selected);
        }
        // Return null by default
        return null;
    }

    //container for multithreaded returning
    private static class moveEval {
        final Move move;
        final int score;
        moveEval(Move m, int s) {
            move = m;
            score = s;
        }
    }
    //board weights
    private int[][] BOARD_WEIGHTS = {
            { 1000, -300,  100,   80,   80,  100, -300, 1000},
            {-300,  -500,  -20,  -20,  -20,  -20,  -500, -300},
            {  100,  -20,   20,    5,    5,   20,   -20,  100},
            {   80,  -20,    5,    3,    3,    5,   -20,   80},
            {   80,  -20,    5,    3,    3,    5,   -20,   80},
            {  100,  -20,   20,    5,    5,   20,   -20,  100},
            {-300,  -500,  -20,  -20,  -20,  -20,  -500, -300},
            { 1000, -300,  100,   80,   80,  100, -300, 1000}};



    /* Returns an ArrayList containing all possible moves for the player represented
     * by OthelloSide s (either black or white) on the board b.
     */
    private ArrayList<Move> getMoveList(OthelloBoard b, OthelloSide s) {
        //TODO: Create an ArrayList of Moves to populate
        ArrayList<Move> list = new ArrayList<>();
        //TODO: Check every possible space on the board
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Move checkPlaceholder = new Move(row, col);
                if (b.checkMove(checkPlaceholder, s)) {
                    int weight = BOARD_WEIGHTS[row][col];
                    if (weight >= 100) {
                        list.add(0, checkPlaceholder);
                    } else {
                        list.add(checkPlaceholder);
                    }
                }
            }
        }
        if (list.size() != 0) return list;
        //TODO: Inside the loop, at every square, make a new Move at
        // the current square and check if it is valid

        //TODO: Check if the move is valid
        // OthelloBoard has a checkMove method that checks if a given move
        // for a given player/side is valid. If it is valid, add it to
        // the list of possible moves

        //TODO: Return the ArrayList of Moves
        return null;
    }
    //move heuristic
    private int evaluate(Move m) {
        int score = 0;
        int x = m.getX();
        int y = m.getY();
        if ((x == 7 && y == 7) || (x == 0 && y == 0) || (x == 7 && y == 0) || (x == 0 && y == 7))
            score += 1000;
        if (x == 7 || x == 0 || y == 0 || y == 7)
            score += 100;
        if ((x == 1 && y == 1) || (x == 6 && y == 6) || (x == 1 && y == 6) || (x == 6 && y == 1))
            score -= 500;
        if (((x == 0 || x == 7) && (y == 1 || y == 6)) || ((y == 0 || y == 7) && (x == 1 || x == 6)))
            score -= 300;
        try {
            if (getMoveList(board, side).size() > getMoveList(board, opponentSide).size()) {
                score += 250;
            }
            else{
                score -= 250;
            }
        }
        catch(NullPointerException n){}
        return score;
    }

    //minimax
    private int moveScorer(OthelloBoard b, int depth) {
        int score = 0;
        int myPieces = 0;
        int oppPieces = 0;
        if (side == OthelloSide.BLACK) {
            myPieces = b.countBlack();
            oppPieces = b.countWhite();
        } else {
            myPieces = b.countWhite();
            oppPieces = b.countBlack();
        }
        int totalPieces = myPieces + oppPieces;
        ArrayList<Move> myMoves = getMoveList(b, side);
        ArrayList<Move> oppMoves = getMoveList(b, opponentSide);
        int myMobility = 0;
        if (myMoves != null) {
            myMobility = myMoves.size();
        }

        int oppMobility = 0;
        if (oppMoves != null) {
            oppMobility = oppMoves.size();
        }

        //mobility heuristic
        if (totalPieces < 20) {
            score += (oppPieces - myPieces)* 40;
            score += (myMobility - oppMobility) * 350;
        } else if (totalPieces < 50) {
            score += (myMobility - oppMobility) * 200;
        } else {
            score += (myPieces - oppPieces) * 1500;
        }

        // positional heuristic
        if (myMoves != null) {
            for (Move m : myMoves) {
                score += BOARD_WEIGHTS[m.getX()][m.getY()];
            }
        }
        if (oppMoves != null) {
            for (Move m : oppMoves) {
                score -= BOARD_WEIGHTS[m.getX()][m.getY()];
            }
        }
        if (myMobility == 0 && oppMobility == 0) {
            score += (myPieces - oppPieces) * 50000;
        }
        return score;
    }

    private int alphaBeta(OthelloBoard b, int depth, int alpha, int beta, boolean maximizingPlayer) {
        if (depth == 0) {
            return moveScorer(b, depth);
        }
        ArrayList<Move> moves = null;
        if (maximizingPlayer) {
            int maxEval = Integer.MIN_VALUE;
            moves = getMoveList(b, side);
            if (moves == null || moves.size() == 0) return alphaBeta(b, depth - 1, alpha, beta, false);
            for (Move move : moves) {
                OthelloBoard c = b.copy();
                c.move(move, side);
                int eval = alphaBeta(c, depth - 1, alpha, beta, false);
                maxEval = Math.max(maxEval, eval);
                alpha = Math.max(alpha, eval);
                if (beta <= alpha) break;
            }
            return maxEval;
        }
        else {
            int minEval = Integer.MAX_VALUE;
            moves = getMoveList(b, opponentSide);
            if (moves == null || moves.size() == 0) return alphaBeta(b, depth - 1, alpha, beta, true);
            for (Move move : moves) {
                OthelloBoard c = b.copy();
                c.move(move, opponentSide);
                int eval = alphaBeta(c, depth - 1, alpha, beta, true);
                minEval = Math.min(minEval, eval);
                beta = Math.min(beta, eval);
                if (beta <= alpha) break;
            }
            return minEval;
        }
    }


}

