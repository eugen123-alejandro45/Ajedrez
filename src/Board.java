public class Board {
    private Piece[][] piece;

    public Board() {
        piece = new Piece[8][8];
        for (int i = 0; i < piece.length; i++) {
            for (int j = 0; j < piece[0].length; j++) {
                piece[i][j] = new Piece();
            }
        }
    }
}
