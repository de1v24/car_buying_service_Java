package CarDealer.service;

import CarDealer.model.car.CarConfiguration;
import CarDealer.model.car.CarModel;
import CarDealer.model.car.Part;

import java.util.List;

public interface CarConfiguratorService {
    CarConfiguration configureCar(CarModel model, List<Part> selectedParts);
}
