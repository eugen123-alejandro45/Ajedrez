public class Piece {
    private Color color;
    private TypeOfPiece type;

    public Piece (Color color, TypeOfPiece type) {
        this.color = color;
        this.type = type;
    }

    @Override
    public String toString() {
        return color + " " + type;
    }

    public  String getIcon() {
        // ♙♖♘♗♕♔   ♟︎♜♞♝♛♚
        switch (type) {
            case KING -> {
                return color == Color.WHITE ? "♔ " : "♚ ";
            }
            case QUEEN -> {
                return color == Color.WHITE ? "♕ " : "♛ " ;
            }
            case TOWER -> {
                return color == Color.WHITE ? "♖ " : "♜ ";
            }
            case BISHOP -> {
                return color == Color.WHITE ? "♗ " : "♝ ";
            }
            case KNIGHT -> {
                return color == Color.WHITE ? "♘ " : "♞ ";
            }
            case PAWN -> {
                return color == Color.WHITE ? "♙ " : "♟ ";
            }

        }
        return " ";
    }

}
