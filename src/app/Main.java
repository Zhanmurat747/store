package app;

import dto.Product;
import repository.FileOrderRepository;
import service.Cart;
import service.Discount;
import service.NoDiscount;
import service.Store;
import service.StudentDiscount;

import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Store store = new Store(new FileOrderRepository());
        Cart cart = new Cart();

        if (!store.loadHistory()) {
            System.out.println("Проверь файл заказов и запусти программу снова.");
            return;
        }

        while (true) {
            System.out.println("\n--- МАГАЗИН ---");
            System.out.println("1. Каталог");
            System.out.println("2. Каталог по цене");
            System.out.println("3. Добавить товар");
            System.out.println("4. Показать корзину");
            System.out.println("5. Удалить позицию");
            System.out.println("6. Оформить заказ");
            System.out.println("7. Отчёт о продажах");
            System.out.println("0. Выход");

            Integer choice = readInt("Выбери пункт: ");

            if (choice == null || choice == 0) {
                return;
            }

            switch (choice) {
                case 1:
                    store.showCatalog();
                    break;

                case 2:
                    store.showByPrice();
                    break;

                case 3:
                    Product product = chooseProduct(store);

                    if (product != null) {
                        Integer quantity = readInt("Количество: ");

                        if (quantity != null) {
                            cart.add(product, quantity);
                        }
                    }
                    break;

                case 4:
                    cart.show();
                    break;

                case 5:
                    Product selected = chooseProduct(store);

                    if (selected != null) {
                        cart.remove(selected);
                    }
                    break;

                case 6:
                    if (cart.getItems().isEmpty()) {
                        System.out.println("Корзина пуста.");
                        break;
                    }

                    Integer answer = readInt("Скидка 10%? 1 — да, 2 — нет: ");

                    if (answer == null) {
                        return;
                    }

                    Discount discount;

                    if (answer == 1) {
                        discount = new StudentDiscount();
                    } else if (answer == 2) {
                        discount = new NoDiscount();
                    } else {
                        System.out.println("Выбери 1 или 2.");
                        break;
                    }

                    store.checkout(cart, discount);
                    break;

                case 7:
                    store.showReport();
                    break;

                default:
                    System.out.println("Такого пункта нет.");
            }
        }
    }

    private static Product chooseProduct(Store store) {
        Integer id = readInt("ID товара: ");

        if (id == null) {
            return null;
        }

        Product product = store.findProduct(id);

        if (product == null) {
            System.out.println("Товар с таким ID не найден.");
        }

        return product;
    }

    private static Integer readInt(String message) {
        while (true) {
            System.out.print(message);

            if (!scanner.hasNextLine()) {
                return null;
            }

            String line = scanner.nextLine();

            try (Scanner number = new Scanner(line)) {
                if (number.hasNextInt()) {
                    int value = number.nextInt();

                    if (!number.hasNext()) {
                        return value;
                    }
                }
            }

            System.out.println("Введи одно целое число.");
        }
    }
}