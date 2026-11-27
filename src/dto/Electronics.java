package dto;

public class Electronics extends Product {
    private final int warrantyMonths;

    public Electronics(int id, String name, int price, int stock, int warrantyMonths) {
        super(id, name, price, stock);
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public String getInfo() {
        return "Гарантия: " + warrantyMonths + " мес.";
    }
}