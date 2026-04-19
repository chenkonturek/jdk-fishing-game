import java.util.ArrayList;
import java.util.List;

public class Player {
    private final String name;
    private int totalScore;
    private final List<Item> caughtItems = new ArrayList<>();

    public Player(String name) {
        this.name = name;
    }

    public void addItem(Item item) {
        caughtItems.add(item);
        totalScore += item.value;
    }

    public int getScore() { return totalScore; }
    public String getName() { return name; }
    public List<Item> getCaughtItems() { return caughtItems; }

    public int getFishCount() {
        return (int) caughtItems.stream().filter(i -> !i.isSock()).count();
    }
}
