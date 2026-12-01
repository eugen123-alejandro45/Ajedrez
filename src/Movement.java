public class Movement {
    public Piece piece;
    public char originCol;
    public int originRow;
    public char endCol;
    public int endRow;

    @Override
    public String toString() {
        return piece + " from " + originCol + originCol + " to " +
                endCol + endRow;
    }
}
