package service;

public class NoDiscount implements Discount {
    @Override
    public long apply(long sum) {
        return sum;
    }
}
