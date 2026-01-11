package net.ElZakaria.orderservice.repsoitories;

import net.ElZakaria.orderservice.entities.ProductItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductItemRepository extends JpaRepository<ProductItem, Long> {
}
