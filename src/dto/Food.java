package dto;

import java.time.LocalDate;

public class Food extends Product {
    private final LocalDate expirationDate;

    public Food(int id, String name, int price, int stock, LocalDate expirationDate) {
        super(id, name, price, stock);
        this.expirationDate = expirationDate;
    }

    @Override
    public String getInfo() {
        return "Годен до: " + expirationDate;
    }
}