package CarDealer.repository;

import CarDealer.model.TestDrive.TestDriveRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TestDriveRepository extends JpaRepository<TestDriveRequest, UUID> {

}
