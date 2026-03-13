package CarDealer.model.car;

import CarDealer.model.enums.BodyType;
import CarDealer.model.enums.DriveType;
import CarDealer.model.enums.FuelType;
import CarDealer.model.enums.TransmissionType;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Car {

    private final Long id;
    private final CarModel model;
    private final String vin;
    private final String color;
    private final double engineVolume;

    public String getName() {
        return model.getName();
    }
    public BodyType getBodyType() {
        return model.getBodyType();
    }
    public FuelType getFuelType() {
        return model.getFuelType();
    }
    public TransmissionType getTransmissionType() {
        return model.getTransmissionType();
    }
    public DriveType getDriveType() {
        return model.getDriveType();
    }
}
