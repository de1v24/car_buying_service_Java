package CarDealer.repository;

import CarDealer.model.car.CarConfiguration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CarConfigurationRepository extends JpaRepository<CarConfiguration, UUID> {
}
