package CarDealer.model.TestDrive;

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
import java.util.UUID;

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

    @Column(name = "car_id")
    private UUID carId;

    private LocalDateTime requestedDateTime;

    @Enumerated(EnumType.STRING)
    private TestDriveStatus status;

    public TestDriveRequest(Client client, UUID carId, LocalDateTime dateTime, TestDriveStatus status) {
        this.client = client;
        this.carId = carId;
        this.requestedDateTime = dateTime;
        this.status = status;
    }
}