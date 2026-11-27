package dto;

public class Clothing extends Product {
    private final String size;

    public Clothing(int id, String name, int price, int stock, String size) {
        super(id, name, price, stock);
        this.size = size;
    }

    @Override
    public String getInfo() {
        return "Размер: " + size;
    }
}