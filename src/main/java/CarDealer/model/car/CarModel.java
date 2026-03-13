package CarDealer.model.car;

import CarDealer.model.enums.BodyType;
import CarDealer.model.enums.DriveType;
import CarDealer.model.enums.FuelType;
import CarDealer.model.enums.TransmissionType;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.Map;

@Getter
@AllArgsConstructor

public class CarModel {
    private final String name;
    private final BigDecimal basePrice;
    private final BodyType bodyType;
    private final FuelType fuelType;
    private final TransmissionType transmissionType;
    private final DriveType driveType;
    private final int horsePower;
    private final Map<String, Part> baseConfiguration;
}
