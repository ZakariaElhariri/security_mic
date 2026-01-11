package net.ElZakaria.orderservice.repsoitories;


import net.ElZakaria.orderservice.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, String> {
}
