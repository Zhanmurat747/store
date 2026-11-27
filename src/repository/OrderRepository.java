package repository;

import dto.Order;
import java.util.List;

public interface OrderRepository {
    List<Order> load();
    boolean save(Order order);
}