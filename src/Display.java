import java.util.Map;
import java.util.Random;

public class Display {
    private static final Random RNG = new Random();

    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void showWelcome() {
        clearScreen();
        System.out.println("  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("  ~   Welcome to the JDK Fishing Game!  ~");
        System.out.println("  ~  Two players, one pool, one big sock ~");
        System.out.println("  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println();
    }

    public static void renderPool(Pool pool, Player[] players, int round, int maxRounds) {
        System.out.println("  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("  " + buildPondRow(pool));
        System.out.println("  " + buildPondRow(pool));
        System.out.println("  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.printf("  Remaining: %d items%n", pool.remaining());
        System.out.println();

        Map<Item.ItemType, Long> counts = pool.getCounts();
        String[] countLines = {
            String.format("  \u00a31   Tiddler  : %2d", counts.getOrDefault(Item.ItemType.FISH_1, 0L)),
            String.format("  \u00a35   Bass     : %2d", counts.getOrDefault(Item.ItemType.FISH_5, 0L)),
            String.format("  \u00a310  Perch    : %2d", counts.getOrDefault(Item.ItemType.FISH_10, 0L)),
            String.format("  \u00a3100 Carp     : %2d", counts.getOrDefault(Item.ItemType.FISH_100, 0L)),
            String.format("  -\u00a33 Sock  ~  : %2d", counts.getOrDefault(Item.ItemType.STINKY_SOCK, 0L))
        };

        String[] scoreLines = {
            "FISH COUNTS:          SCORES:",
            String.format("%s    %s: \u00a3%d", countLines[0].substring(2), players[0].getName(), players[0].getScore()),
            String.format("%s    %s: \u00a3%d", countLines[1].substring(2), players[1].getName(), players[1].getScore()),
            String.format("%s    Round: %d / %d", countLines[2].substring(2), round, maxRounds),
            countLines[3].substring(2),
            countLines[4].substring(2)
        };

        System.out.println("  " + scoreLines[0]);
        for (int i = 1; i < scoreLines.length; i++) {
            System.out.println("  " + scoreLines[i]);
        }
        System.out.println();
    }

    private static String buildPondRow(Pool pool) {
        char[] row = new char[40];
        row[0] = '~'; row[39] = '~';
        for (int i = 1; i < 39; i++) row[i] = ' ';
        char[] symbols = {'f', 'F', '*', '$', '~'};
        int placed = 0;
        while (placed < 6) {
            int pos = 1 + RNG.nextInt(38);
            if (row[pos] == ' ') {
                row[pos] = symbols[RNG.nextInt(symbols.length)];
                placed++;
            }
        }
        return new String(row);
    }

    public static void animateCast() throws InterruptedException {
        System.out.println();
        for (int i = 1; i <= 3; i++) {
            System.out.print("  Casting" + ".".repeat(i) + "\r");
            System.out.flush();
            Thread.sleep(400);
        }
        System.out.println();
    }

    public static void showCatch(Item item) {
        System.out.println();
        System.out.println("  You reached in and pulled out...");
        System.out.println();
        if (item.isSock()) {
            showSockArt();
        } else {
            System.out.printf("  >>> %s! (worth \u00a3%d) <<<%n", item.displayName, item.value);
        }
        System.out.println();
    }

    public static void showSockPenalty(Player player) {
        showSockArt();
        System.out.println();
        System.out.printf("  %s caught a Stinky Sock! -\u00a33 penalty.%n", player.getName());
        System.out.println();
    }

    private static void showSockArt() {
        System.out.println("       ,/|");
        System.out.println("      //||   S T I N K Y   S O C K");
        System.out.println("     // ||");
        System.out.println("  __|/  ||___");
    }

    public static void showGameEnd(Player[] players, Player winner) {
        System.out.println("  ====== FINAL SCORES ======");
        for (Player p : players) {
            System.out.printf("  %-8s:  %-5s |  %d fish%n",
                p.getName(), formatPounds(p.getScore()), p.getFishCount());
        }
        System.out.println("  ==========================");
        if (winner != null) {
            System.out.printf("  WINNER: %s with \u00a3%d!%n", winner.getName(), winner.getScore());
        } else {
            System.out.println("  It's a tie!");
        }
        System.out.println();
    }

    private static String formatPounds(int v) {
        return v < 0 ? "-\u00a3" + (-v) : "\u00a3" + v;
    }
}
