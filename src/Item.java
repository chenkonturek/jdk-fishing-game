import java.util.Map;

public class Item {
    public enum ItemType { FISH_1, FISH_5, FISH_10, FISH_100, STINKY_SOCK }

    private static final Map<ItemType, int[]> VALUES = Map.of(
        ItemType.FISH_1,     new int[]{1},
        ItemType.FISH_5,     new int[]{5},
        ItemType.FISH_10,    new int[]{10},
        ItemType.FISH_100,   new int[]{100},
        ItemType.STINKY_SOCK, new int[]{-3}
    );

    private static final Map<ItemType, String> NAMES = Map.of(
        ItemType.FISH_1,     "\u00a31 Tiddler",
        ItemType.FISH_5,     "\u00a35 Bass",
        ItemType.FISH_10,    "\u00a310 Perch",
        ItemType.FISH_100,   "\u00a3100 Carp",
        ItemType.STINKY_SOCK, "Stinky Sock"
    );

    private static final Map<ItemType, Character> SYMBOLS = Map.of(
        ItemType.FISH_1,     'f',
        ItemType.FISH_5,     'F',
        ItemType.FISH_10,    '*',
        ItemType.FISH_100,   '$',
        ItemType.STINKY_SOCK, '~'
    );

    public final ItemType type;
    public final int value;
    public final String displayName;
    public final char symbol;

    private Item(ItemType type) {
        this.type = type;
        this.value = VALUES.get(type)[0];
        this.displayName = NAMES.get(type);
        this.symbol = SYMBOLS.get(type);
    }

    public static Item of(ItemType type) {
        return new Item(type);
    }

    public boolean isSock() {
        return type == ItemType.STINKY_SOCK;
    }
}