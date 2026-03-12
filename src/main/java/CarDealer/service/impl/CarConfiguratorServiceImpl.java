package CarDealer.service.impl;

import CarDealer.exception.DomainValidationException;
import CarDealer.exception.IncompatibleComponentException;
import CarDealer.model.car.CarConfiguration;
import CarDealer.model.car.CarModel;
import CarDealer.model.car.Part;
import CarDealer.service.CarConfiguratorService;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class CarConfiguratorServiceImpl implements CarConfiguratorService {

    @Override
    public CarConfiguration configureCar(CarModel model, List<Part> selectedParts) {
        selectedParts.stream().filter(part -> !part.isCompatibleWith(model.getName()))
                .findFirst().ifPresent(part -> {throw new IncompatibleComponentException("Нельзя поставить данный узел " + part.getName() + " на эту машину " + model.getName());
                });

        Map<String, Part> configMap = selectedParts.stream()
                .collect(Collectors.toMap(Part::getCategory, part -> part));

        Set<String> requiredCategories = model.getBaseConfiguration().keySet();

        requiredCategories.stream().filter(category -> !configMap.containsKey(category))
                .findFirst().ifPresent(category-> {throw new DomainValidationException("Отсутсвует обязательный узел: " + category);
                });

        return new CarConfiguration(model, configMap);
    }
}
