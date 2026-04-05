package CarDealer.dto;

import CarDealer.model.enums.BodyType;
import CarDealer.model.enums.DriveType;
import CarDealer.model.enums.FuelType;
import CarDealer.model.enums.TransmissionType;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

@Data
public class CarModelDTO {
    private UUID id;
    private String name;
    private BigDecimal basePrice;
    private BodyType bodyType;
    private FuelType fuelType;
    private TransmissionType transmissionType;
    private DriveType driveType;
    private int horsePower;
    private Map<String, PartDTO> baseConfiguration;
}
