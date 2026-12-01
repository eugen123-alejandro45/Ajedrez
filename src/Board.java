public class Board {
    private Piece[][] board;

    public Board() {
        board = new Piece[8][8];
        for (int row = 2; row <= 5; row++) {
            for (int col = 0; col < board[0].length; col++) {
                board[row][col] = null;
            }
        }
        for (int i = 0; i < board[0].length; i++) {

            board[1][i] = new Piece(Color.WHITE, TypeOfPiece.PAWN);
            board[6][i] = new Piece(Color.BLACK, TypeOfPiece.PAWN);

            board[0][0] = new Piece(Color.WHITE, TypeOfPiece.TOWER);
            board[0][1] = new Piece(Color.WHITE, TypeOfPiece.KNIGHT);
            board[0][2] = new Piece(Color.WHITE, TypeOfPiece.BISHOP);
            board[0][3] = new Piece(Color.WHITE, TypeOfPiece.QUEEN);
            board[0][4] = new Piece(Color.WHITE, TypeOfPiece.KING);
            board[0][5] = new Piece(Color.WHITE, TypeOfPiece.BISHOP);
            board[0][6] = new Piece(Color.WHITE, TypeOfPiece.KNIGHT);
            board[0][7] = new Piece(Color.WHITE, TypeOfPiece.TOWER);

            board[0][0] = new Piece(Color.BLACK, TypeOfPiece.TOWER);
            board[0][1] = new Piece(Color.BLACK, TypeOfPiece.KNIGHT);
            board[0][2] = new Piece(Color.BLACK, TypeOfPiece.BISHOP);
            board[0][3] = new Piece(Color.BLACK, TypeOfPiece.QUEEN);
            board[0][4] = new Piece(Color.BLACK, TypeOfPiece.KING);
            board[0][5] = new Piece(Color.BLACK, TypeOfPiece.BISHOP);
            board[0][6] = new Piece(Color.BLACK, TypeOfPiece.KNIGHT);
            board[0][7] = new Piece(Color.BLACK, TypeOfPiece.TOWER);
        }
    }

    @Override
    public String toString() {
        String s = "";
        for (int row =  board.length - 1; row >= 0; row--) {
            s += (row + 1) + " ";
            for (int col = 0; col < board[0].length; col++) {
                if (board[row][col] == null) {
                    s += ". ";
                } else {
                    s += board[row][col].getIcon();
                }
                s += "\n";
            }
        }
        s += " ";
        for (char c = 'A'; c <= 'H'; c++) {
            s += c + " ";
        }
        return s;
    }

    public boolean movePiece(Movement movement) {
        if (!board[movement.originRow][movement.originCol].toString().equals(movement.piece.toString())
            || movement.originRow < 1 || movement.originRow > 8 ||
            movement.originCol < 1 || movement.originCol > 8 ||
            movement.endRow < 1 || movement.endRow > 8 ||
            movement.endCol < 1 || movement.endCol > 8) {
            return false;
        }
        board[movement.endRow - 1][movement.endCol - 1] = movement.piece;
        board[movement.originRow - 1][movement.originCol - 1] = null;
        return true;
    }
}
