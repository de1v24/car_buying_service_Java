package CarDealer.model.car;

import CarDealer.model.enums.BodyType;
import CarDealer.model.enums.DriveType;
import CarDealer.model.enums.FuelType;
import CarDealer.model.enums.TransmissionType;

import java.util.Map;

public class CarModel {
    private final String name;
    private final long basePrice;
    private final BodyType bodyType;
    private final FuelType fuelType;
    private final TransmissionType transmissionType;
    private final DriveType driveType;
    private final int horsePower;
    private final Map<String, Part> baseConfiguration;

    public CarModel(String name, long basePrice, BodyType bodyType, FuelType fuelType,
                    TransmissionType transmissionType, DriveType driveType, int horsePower, Map<String, Part> baseConfiguration) {
        this.name = name;
        this.basePrice = basePrice;
        this.bodyType = bodyType;
        this.fuelType = fuelType;
        this.transmissionType = transmissionType;
        this.driveType = driveType;
        this.horsePower = horsePower;
        this.baseConfiguration = baseConfiguration;
    }

    public String getName() {
        return name;
    }
    public long getBasePrice() {
        return  basePrice;
    }
    public BodyType getBodyType() {
        return bodyType;
    }
    public FuelType getFuelType() {
        return fuelType;
    }
    public TransmissionType getTransmissionType() {
        return transmissionType;
    }
    public DriveType getDriveType() {
        return driveType;
    }
    public int getHorsePower() {
        return horsePower;
    }
    public Map<String, Part> getBaseConfiguration() {
        return baseConfiguration;
    }
}
