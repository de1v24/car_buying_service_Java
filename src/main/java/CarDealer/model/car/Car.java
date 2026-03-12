package CarDealer.model.car;

import CarDealer.model.enums.BodyType;
import CarDealer.model.enums.DriveType;
import CarDealer.model.enums.FuelType;
import CarDealer.model.enums.TransmissionType;

public class Car {

    private final Long id;
    private final CarModel model;
    private final String vin;
    private final String color;
    private final double engineVolume;

    public Car(Long id, CarModel model, String vin, String color, double engineVolume) {
        this.id = id;
        this.model = model;
        this.vin = vin;
        this.color = color;
        this.engineVolume = engineVolume;
    }

    public Long getId() {
        return id;
    }
    public CarModel getModel() {
        return model;
    }
    public String getVin() {
        return vin;
    }
    public String getColor() {
        return color;
    }
    public double getEngineVolume() {
        return engineVolume;
    }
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
