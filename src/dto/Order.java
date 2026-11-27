package dto;

import java.util.Map;

public class Order {
    private final long total;
    private final Map<Integer, Integer> items;

    public Order(long total, Map<Integer, Integer> items) {
        this.total = total;
        this.items = Map.copyOf(items);
    }

    public long getTotal() {
        return total;
    }

    public Map<Integer, Integer> getItems() {
        return items;
    }

    public int countItems() {
        int count = 0;

        for (int quantity : items.values()) {
            count += quantity;
        }

        return count;
    }
}