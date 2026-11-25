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
}
