import java.util.Scanner;

public class FishingGame {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);

        Display.showWelcome();

        System.out.print("  Enter Player 1 name: ");
        String name1 = scanner.nextLine().trim();
        System.out.print("  Enter Player 2 name: ");
        String name2 = scanner.nextLine().trim();
        if (name1.isEmpty()) name1 = "Player 1";
        if (name2.isEmpty()) name2 = "Player 2";

        Pool pool = new Pool();
        Player[] players = { new Player(name1), new Player(name2) };
        GameEngine engine = new GameEngine(pool, players);

        while (!engine.isGameOver()) {
            Display.clearScreen();
            Display.renderPool(pool, players, engine.getCurrentRound(), engine.getMaxRounds());

            Player current = engine.getCurrentPlayer();
            System.out.printf("  %s's turn — press ENTER to cast...", current.getName());
            scanner.nextLine();

            Display.animateCast();
            GameEngine.TurnResult result = engine.executeDraw();
            Display.showCatch(result.caught());

            if (result.sockCaught()) {
                Display.showSockLoss(result.player());
                Display.showGameEnd(players, null);
                return;
            }

            System.out.println("  Press ENTER to continue...");
            scanner.nextLine();
            engine.advanceTurn();
        }

        Display.clearScreen();
        Display.showGameEnd(players, engine.getWinner());
    }
}
