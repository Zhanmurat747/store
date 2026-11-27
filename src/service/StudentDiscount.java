package service;

public class StudentDiscount implements Discount {
    @Override
    public long apply(long sum) {
        return Math.round(sum * 0.9);
    }
}
