package CarDealer.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class PartDTO {
    private UUID id;
    private String name;
    private String category;
    private BigDecimal extraPrice;
}
