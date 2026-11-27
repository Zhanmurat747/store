package service;

import dto.Clothing;
import dto.Food;
import dto.Headphones;
import dto.Order;
import dto.Product;
import repository.OrderRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Store {
    private final List<Product> catalog = new ArrayList<>();
    private final List<Order> orders = new ArrayList<>();
    private final OrderRepository repository;

    public Store(OrderRepository repository) {
        this.repository = repository;

        catalog.add(new Clothing(1, "Футболка", 5000, 3, "M"));
        catalog.add(new Headphones(2, "Наушники", 15000, 5, 12, true));
        catalog.add(new Food(3, "Молоко", 650, 8, LocalDate.of(2026, 12, 10)));
    }

    public Product findProduct(int id) {
        for (Product product : catalog) {
            if (product.getId() == id) {
                return product;
            }
        }

        return null;
    }

    public boolean loadHistory() {
        List<Order> savedOrders = repository.load();

        if (savedOrders == null) {
            return false;
        }

        for (Order order : savedOrders) {
            for (int id : order.getItems().keySet()) {
                Product product = findProduct(id);
                int quantity = order.getItems().get(id);

                if (product == null || !product.sell(quantity)) {
                    System.out.println("Заказы в файле не совпадают с каталогом.");
                    return false;
                }
            }
        }

        orders.addAll(savedOrders);
        return true;
    }

    public void showCatalog() {
        Collections.sort(catalog);
        printList(catalog);
    }

    public void showByPrice() {
        List<Product> sorted = catalog.stream()
                .sorted(Comparator.comparingInt(Product::getPrice))
                .toList();

        printList(sorted);
    }

    private <T> void printList(List<T> list) {
        for (T item : list) {
            System.out.println(item);
        }
    }

    public void checkout(Cart cart, Discount discount) {
        Map<Product, Integer> cartItems = cart.getItems();

        if (cartItems.isEmpty()) {
            System.out.println("Корзина пуста.");
            return;
        }

        Map<Integer, Integer> bought = new LinkedHashMap<>();

        for (Product product : cartItems.keySet()) {
            int quantity = cartItems.get(product);

            if (quantity > product.getStock()) {
                System.out.println("Недостаточно товара: " + product.getName());
                return;
            }

            bought.put(product.getId(), quantity);
        }

        long total = discount.apply(cart.getTotal());
        Order order = new Order(total, bought);

        if (!repository.save(order)) {
            return;
        }

        orders.add(order);

        for (Product product : cartItems.keySet()) {
            product.sell(cartItems.get(product));

            if (product.getStock() <= 2) {
                System.out.println("Мало товара: " + product.getName()
                        + " — осталось " + product.getStock() + " шт.");
            }
        }

        cart.clear();
        System.out.println("Заказ оформлен. Итого: " + total + " ₸");
    }

    public void showReport() {
        long revenue = orders.stream()
                .mapToLong(Order::getTotal)
                .sum();

        long sold = orders.stream()
                .mapToLong(Order::countItems)
                .sum();

        Set<Integer> differentProducts = new HashSet<>();

        for (Order order : orders) {
            differentProducts.addAll(order.getItems().keySet());
        }

        System.out.println("Заказов: " + orders.size());
        System.out.println("Продано единиц: " + sold);
        System.out.println("Разных товаров продано: " + differentProducts.size());
        System.out.println("Выручка: " + revenue + " ₸");
    }
}