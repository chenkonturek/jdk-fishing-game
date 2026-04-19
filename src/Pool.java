import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.stream.Collectors;

public class Pool {
    private final ArrayList<Item> items = new ArrayList<>();

    public Pool() {
        addItems(Item.ItemType.FISH_1,     24);
        addItems(Item.ItemType.FISH_5,     10);
        addItems(Item.ItemType.FISH_10,     5);
        addItems(Item.ItemType.FISH_100,    1);
        addItems(Item.ItemType.STINKY_SOCK, 2);
        Collections.shuffle(items);
    }

    private void addItems(Item.ItemType type, int count) {
        for (int i = 0; i < count; i++) items.add(Item.of(type));
    }

    public Item draw() {
        return items.remove(items.size() - 1);
    }

    public int remaining() { return items.size(); }

    public Map<Item.ItemType, Long> getCounts() {
        return items.stream().collect(Collectors.groupingBy(i -> i.type, Collectors.counting()));
    }
}
