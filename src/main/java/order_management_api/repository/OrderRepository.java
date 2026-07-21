package order_management_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import order_management_api.model.User;
import java.util.List;
import order_management_api.model.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser(User user);
   // Optional<Order> findByUser(User user);
}

