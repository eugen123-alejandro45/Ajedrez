public class Main {
    public static void main(String[] args) {
        Game game = new Game();
        Movement movement1 = new Movement();
        movement1.originRow = 2;
        movement1.originCol = 'D';
        movement1.endRow = 3;
        movement1.endCol = 'D';
        movement1.piece = new Piece(Color.WHITE, TypeOfPiece.PAWN);
        game.movePiece(movement1);
        System.out.println(game);
    }
}
