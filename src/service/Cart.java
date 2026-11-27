package service;

import dto.Product;

import java.util.LinkedHashMap;
import java.util.Map;

public class Cart {
    private final Map<Product, Integer> items = new LinkedHashMap<>();

    public void add(Product product, int quantity) {
        if (quantity <= 0) {
            System.out.println("Количество должно быть больше нуля.");
            return;
        }

        int inCart = items.getOrDefault(product, 0);
        int available = product.getStock() - inCart;

        if (quantity > available) {
            System.out.println("Можно добавить ещё: " + available + " шт.");
            return;
        }

        items.put(product, inCart + quantity);
        System.out.println("Товар добавлен.");
    }

    public void remove(Product product) {
        if (items.containsKey(product)) {
            items.remove(product);
            System.out.println("Позиция удалена.");
        } else {
            System.out.println("Этого товара нет в корзине.");
        }
    }

    public long getTotal() {
        long total = 0;

        for (Product product : items.keySet()) {
            int quantity = items.get(product);
            total += (long) product.getPrice() * quantity;
        }

        return total;
    }

    public void show() {
        if (items.isEmpty()) {
            System.out.println("Корзина пуста.");
            return;
        }

        for (Product product : items.keySet()) {
            int quantity = items.get(product);
            System.out.println(product.getName() + " — " + quantity + " шт.");
        }

        System.out.println("Сумма: " + getTotal() + " ₸");
    }

    public Map<Product, Integer> getItems() {
        return Map.copyOf(items);
    }

    public void clear() {
        items.clear();
    }
}