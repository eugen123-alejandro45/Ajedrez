public class Game {
    private Board board;
    private  Movement[] movements;
    private int numMovements;

    public Game() {
        numMovements = 0;
        board = new Board();
        movements = new Movement[2000];
        for (int i = 0; i < movements.length; i++) {
            movements[i] = null;
        }
    }

    public void movePiece(Movement movement) {
        board.movePiece(movement);
        movements[numMovements] = movement;
        numMovements++;

    }
    
    @Override
    public String toString() {
        String s = board.toString();
        for (int i = 0; i < numMovements; i++) {
            s += movements[i].toString() + "\n";
        }
        return s;
    }
}
