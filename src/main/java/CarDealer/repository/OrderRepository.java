package CarDealer.repository;

import CarDealer.model.order.CustomOrder;
import CarDealer.model.order.InStockOrder;
import CarDealer.model.order.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface OrderRepository extends JpaRepository<Order, UUID> {
    @Query("SELECT o FROM InStockOrder o")
    List<InStockOrder> findAllInStockOrders();

    @Query("SELECT o FROM CustomOrder o")
    List<CustomOrder> findAllCustomOrder();
}
