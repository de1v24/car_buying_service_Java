package CarDealer.dto;

import lombok.Data;

import java.util.UUID;

@Data
public class CreateInStockOrderDTO {
    private UUID carId;
    private UUID clientId;
}
