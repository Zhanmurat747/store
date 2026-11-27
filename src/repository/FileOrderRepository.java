package repository;

import dto.Order;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class FileOrderRepository implements OrderRepository {
    private final Path file = Path.of("orders.txt");

    @Override
    public boolean save(Order order) {
        StringBuilder line = new StringBuilder();
        line.append(order.getTotal());

        for (int id : order.getItems().keySet()) {
            line.append(" ").append(id);
            line.append(" ").append(order.getItems().get(id));
        }

        try {
            Files.writeString(file, line + System.lineSeparator(),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            return true;
        } catch (IOException e) {
            System.out.println("Не удалось сохранить заказ: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Order> load() {
        List<Order> orders = new ArrayList<>();

        if (Files.notExists(file)) {
            return orders;
        }

        try {
            int lineNumber = 0;

            for (String line : Files.readAllLines(file)) {
                lineNumber++;
                Order order = readOrder(line);

                if (order == null) {
                    System.out.println("Проверь строку " + lineNumber + " в orders.txt.");
                    return null;
                }

                orders.add(order);
            }
        } catch (IOException e) {
            System.out.println("Не удалось прочитать файл: " + e.getMessage());
            return null;
        }

        return orders;
    }

    private Order readOrder(String line) {
        try (Scanner row = new Scanner(line)) {
            if (!row.hasNextLong()) {
                return null;
            }

            long total = row.nextLong();
            Map<Integer, Integer> items = new LinkedHashMap<>();

            while (row.hasNext()) {
                if (!row.hasNextInt()) {
                    return null;
                }
                int id = row.nextInt();

                if (!row.hasNextInt()) {
                    return null;
                }
                int quantity = row.nextInt();

                if (id <= 0 || quantity <= 0 || items.containsKey(id)) {
                    return null;
                }

                items.put(id, quantity);
            }

            if (total < 0 || items.isEmpty()) {
                return null;
            }

            return new Order(total, items);
        }
    }
}