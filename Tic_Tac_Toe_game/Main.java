package Tic_Tac_Toe_game;
import java.util.*;

class Move {
    private Players player;
    private int row;
    private int col;

    public Move(Players player, int row, int col) {
        this.player = player;
        this.row = row;
        this.col = col;
    }

    public Players getPlayer() {
        return this.player;
    }

    public int getRow() {
        return this.row;
    }

    public int getCol() {
        return this.col;
    }
}

class Board {
    private int size;
    private Symbol[][] grid;

    public Board(int size) {
        this.size = size;
        grid = new Symbol[size][size];

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                grid[i][j] = Symbol.EMPTY;
            }
        }
    }

    public int getSize() {
        return size;
    }

    public Boolean checkMove(int currRow, int currCol) {
        if (currRow < 0 || currRow >= size || currCol < 0 || currCol >= size)
            return false;
        else
            return true;
    }

    public Boolean isCellEmpty(int row, int col) {
        return grid[row][col] == Symbol.EMPTY;
    }

    public void startMove(Move move) {
        grid[move.getRow()][move.getCol()] = move.getPlayer().getSymbol();
    }

    public Symbol getCellSymbol(int row, int col) {
        return grid[row][col];
    }

    public Boolean isFull() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (grid[i][j] == Symbol.EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }
}

class Players {
    private int playerId;
    private Symbol symbols;

    public Players(int playerId, Symbol symbols) {
        this.playerId = playerId;
        this.symbols = symbols;
    }

    public int getPlayerId() {
        return this.playerId;
    }

    public Symbol getSymbol() {
        return this.symbols;
    }
}

interface GameController {
    Boolean checkWinner(Board board, Move move);
}


class CheckWinner implements GameController {
    @Override 
    public Boolean checkWinner(Board board, Move move) {
        int row = move.getRow();
        int col = move.getCol();

        Symbol symbol = move.getPlayer().getSymbol();
        int n = board.getSize();

        // check row
        boolean win = true;

        for (int i = 0; i < n; i++) {
            if (board.getCellSymbol(row, i) != symbol) {
                win = false;
                break;
            }
        }

        if (win)
            return true;

        // check column
        win = true;

        for (int i = 0; i < n; i++) {
            if (board.getCellSymbol(i, col) != symbol) {
                win = false;
                break;
            }
        }

        if (win)
            return true;

        // check main diagonal 
        if (row == col) {
            win = true;

            for (int i = 0; i < n; i++) {
                if (board.getCellSymbol(i, i) != symbol) {
                    win = false;
                    break;
                }
            }
            if (win)
                return true;
        }

        // check anti-diagonal
        if (row + col == n - 1) {
            win = true;

            for (int i = 0; i < n; i++) {
                if (board.getCellSymbol(i, n - i - 1) != symbol) {
                    win = false;
                    break;
                }
            }
            if (win)
                return true;
        }
        return false;
    }
}

class Game {

    private List<Players> players;
    private Board board;
    private Players currPlayer;
    private GameController gameController;
    private GameStatus status;
    private Players winner;

    public Game(Players p1, Players p2, int size, GameController control) {
        board = new Board(size);
        players = Arrays.asList(p1, p2);
        currPlayer = p1;
        gameController = control;
        status = GameStatus.IN_PROGRESS;
    }
    
    public boolean makeMove(int row, int col) {
        // check game status
        if (status != GameStatus.IN_PROGRESS)
            return false;

        // check valid cell 
        if (!board.checkMove(row, col))
            return false;

        // check cell available
        if (!board.isCellEmpty(row, col))
            return false;

        // take move
        Move move = new Move(currPlayer, row, col);

        // Set move
        board.startMove(move);

        // check winner
        if (gameController.checkWinner(board, move)) {
            status = GameStatus.WON;
            winner = currPlayer;
            return true;
        }

        // check draw
        if (board.isFull()) {
            status = GameStatus.DRAW;
            return true;
        }

        // Switch player
        switchTurn();

        return true;
    }
    
    private void switchTurn() {
        currPlayer = (currPlayer == players.get(0)) ? players.get(1) : players.get(0);
    }

    public GameStatus gameStatus() {
        return status;
    }

    public Players getWinner() {
        return winner;
    }

    public Board getBoard() {
        return board;
    }

    public Players getCurrPlayers() {
        return currPlayer;
    }
}

public class Main {

    public static void main(String[] args){
        
    }
}
