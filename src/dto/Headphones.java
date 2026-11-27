package dto;

public class Headphones extends Electronics {
    private final boolean wireless;

    public Headphones(int id, String name, int price, int stock,
                      int warrantyMonths, boolean wireless) {
        super(id, name, price, stock, warrantyMonths);
        this.wireless = wireless;
    }

    @Override
    public String getInfo() {
        if (wireless) {
            return super.getInfo() + ", беспроводные";
        }

        return super.getInfo() + ", проводные";
    }
}