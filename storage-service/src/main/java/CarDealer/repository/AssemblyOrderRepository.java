package CarDealer.repository;

import CarDealer.model.AssemblyOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AssemblyOrderRepository extends JpaRepository<AssemblyOrder, UUID> {
}
