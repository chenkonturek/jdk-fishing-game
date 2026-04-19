public class GameEngine {
    public record TurnResult(Player player, Item caught, boolean sockCaught) {}

    private static final int MAX_ROUNDS = 10;

    private final Pool pool;
    private final Player[] players;
    private int currentRound = 1;
    private int currentPlayerIndex = 0;

    public GameEngine(Pool pool, Player[] players) {
        this.pool = pool;
        this.players = players;
    }

    public TurnResult executeDraw() {
        Player player = players[currentPlayerIndex];
        Item caught = pool.draw();
        player.addItem(caught);
        return new TurnResult(player, caught, caught.isSock());
    }

    public void advanceTurn() {
        currentPlayerIndex++;
        if (currentPlayerIndex >= players.length) {
            currentPlayerIndex = 0;
            currentRound++;
        }
    }

    public boolean isGameOver() { return currentRound > MAX_ROUNDS; }

    public Player getCurrentPlayer() { return players[currentPlayerIndex]; }
    public int getCurrentRound() { return currentRound; }
    public int getMaxRounds() { return MAX_ROUNDS; }
    public Pool getPool() { return pool; }
    public Player[] getPlayers() { return players; }

    public Player getWinner() {
        if (players[0].getScore() > players[1].getScore()) return players[0];
        if (players[1].getScore() > players[0].getScore()) return players[1];
        return null;
    }
}
