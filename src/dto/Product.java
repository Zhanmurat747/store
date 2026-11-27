package dto;

public abstract class Product implements Comparable<Product> {
    private final int id;
    private final String name;
    private final int price;
    private int stock;

    public Product(int id, String name, int price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public boolean sell(int quantity) {
        if (quantity <= 0 || quantity > stock) {
            return false;
        }

        stock -= quantity;
        return true;
    }

    public abstract String getInfo();

    @Override
    public int compareTo(Product other) {
        return Integer.compare(id, other.id);
    }

    @Override
    public String toString() {
        return id + ". " + name + " | " + price + " ₸ | Остаток: "
                + stock + " | " + getInfo();
    }
}