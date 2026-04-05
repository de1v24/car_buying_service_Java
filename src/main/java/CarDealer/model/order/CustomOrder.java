package CarDealer.model.order;

import CarDealer.model.car.CarConfiguration;
import CarDealer.model.enums.OrderStatusCustom;
import CarDealer.model.user.Client;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@DiscriminatorValue("CUSTOM")
@Getter
@Setter
@NoArgsConstructor
public class CustomOrder extends Order {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "configuration_id")
    private CarConfiguration configuration;

    @Enumerated(EnumType.STRING)
    private OrderStatusCustom status;

    public CustomOrder(Client client, CarConfiguration configuration) {
        super(client);
        this.configuration = configuration;
        this.status = OrderStatusCustom.CREATED;
    }

}
