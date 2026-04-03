package CarDealer.dto;

import CarDealer.model.enums.OrderStatusCustom;
import lombok.Data;

import java.util.UUID;

@Data
public class CustomOrderDTO {
    private UUID id;
    private UUID clientId;
    private UUID managerId;
    private UUID configurationId;
    private OrderStatusCustom status;
}
