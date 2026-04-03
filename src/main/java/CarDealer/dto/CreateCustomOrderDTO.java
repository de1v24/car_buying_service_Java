package CarDealer.dto;

import lombok.Data;

import java.util.UUID;

@Data
public class CreateCustomOrderDTO {
    private UUID clientId;
    private UUID configurationId;
}
