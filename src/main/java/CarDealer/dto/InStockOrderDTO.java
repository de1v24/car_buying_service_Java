package CarDealer.dto;

import CarDealer.model.enums.OrderStatusInStock;
import lombok.Data;

import java.util.UUID;

@Data
public class InStockOrderDTO {
    private UUID id;
    private UUID clientId;
    private UUID managerId;
    private UUID carId;
    private OrderStatusInStock status;
}
