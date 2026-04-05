package CarDealer.model.TestDrive;

import CarDealer.model.car.Car;
import CarDealer.model.entity.BaseEntity;
import CarDealer.model.enums.TestDriveStatus;
import CarDealer.model.user.Client;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.time.LocalDateTime;

@Entity
@Table(name = "test_drive_requests")
@SQLDelete(sql = "UPDATE test_drive_requests SET removed = true WHERE id=?")
@SQLRestriction("removed = false")
@Getter
@Setter
@NoArgsConstructor // Обязательно для JPA
public class TestDriveRequest extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id")
    private Client client;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "car_id")
    private Car car;

    private LocalDateTime requestedDateTime;

    @Enumerated(EnumType.STRING)
    private TestDriveStatus status;

    public TestDriveRequest(Client client, Car car, LocalDateTime dateTime, TestDriveStatus status) {
        this.client = client;
        this.car = car;
        this.requestedDateTime = dateTime;
        this.status = status;
    }
}